package com.heytap.mspsdk.core.crash;

import android.content.Context;
import android.content.IntentFilter;
import androidx.appcompat.app.l0;
import androidx.appcompat.app.n;
import com.heytap.mspsdk.constants.Constants;
import com.heytap.mspsdk.core.MspCoreState;
import com.heytap.mspsdk.executor.ThreadExecutor;
import com.heytap.mspsdk.log.MspLog;
import com.heytap.mspsdk.util.SharedPreferencesHelper;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class AppCrashManager {
    private static final String KEY_CRASH_COUNT = "key_crash_count";
    private static final String KEY_LAUNCH_COUNT = "key_launch_count";
    private static final String KEY_PROCESS_NAME = "key_process_name";
    private static final String KEY_VERSION_CODE = "key_version_code";
    private static final String KEY_VERSION_NAME = "key_version_name";
    private static final String TAG = "AppCrashManager";
    private static AppCrashReceiver sAppCrashReceiver = new AppCrashReceiver();
    private static Map<String, List<MspCrashListener>> sCrashListMap;

    public static class AppCrashManagerHolder {
        private static final AppCrashManager INSTANCE = new AppCrashManager();

        private AppCrashManagerHolder() {
        }
    }

    private void checkAppRecover(Context context) {
        ThreadExecutor.getInstance().execute(new l0(14, this, context));
    }

    public static AppCrashManager getInstance() {
        return AppCrashManagerHolder.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$checkAppRecover$0(Context context) {
        int iIntValue = ((Integer) new SharedPreferencesHelper(context, Constants.SP_COMMON_FILE, 0).getValue(KEY_VERSION_CODE, 0)).intValue();
        if (iIntValue > 0) {
            MspCoreState mspCoreStateOf = MspCoreState.of(context);
            int iVersionCode = mspCoreStateOf.versionCode();
            String strVersionName = mspCoreStateOf.versionName();
            if (iVersionCode > iIntValue) {
                onMspProcessCrashRecover(context, iVersionCode, strVersionName);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onSaveMspProcessCrashMsg$1(Context context, String str, int i9, int i10, int i11, String str2) {
        try {
            SharedPreferencesHelper sharedPreferencesHelper = new SharedPreferencesHelper(context, Constants.SP_COMMON_FILE, 0);
            sharedPreferencesHelper.putValue(KEY_PROCESS_NAME, str);
            sharedPreferencesHelper.putValue(KEY_CRASH_COUNT, Integer.valueOf(i9));
            sharedPreferencesHelper.putValue(KEY_LAUNCH_COUNT, Integer.valueOf(i10));
            sharedPreferencesHelper.putValue(KEY_VERSION_CODE, Integer.valueOf(i11));
            sharedPreferencesHelper.putValue(KEY_VERSION_NAME, str2);
            sharedPreferencesHelper.apply();
        } catch (Exception e3) {
            MspLog.e(TAG, e3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$removeCrashMsg$2(Context context) {
        try {
            new SharedPreferencesHelper(context, Constants.SP_COMMON_FILE, 0).removeValue(KEY_VERSION_CODE).removeValue(KEY_VERSION_NAME).removeValue(KEY_CRASH_COUNT).removeValue(KEY_LAUNCH_COUNT).removeValue(KEY_PROCESS_NAME).apply();
        } catch (Exception e3) {
            MspLog.e(TAG, e3);
        }
    }

    private synchronized void onSaveMspProcessCrashMsg(final Context context, final String str, final int i9, final int i10, final int i11, final String str2) {
        ThreadExecutor.getInstance().execute(new Runnable() { // from class: com.heytap.mspsdk.core.crash.a
            @Override // java.lang.Runnable
            public final void run() {
                AppCrashManager.lambda$onSaveMspProcessCrashMsg$1(context, str, i9, i10, i11, str2);
            }
        });
    }

    private synchronized void removeCrashMsg(Context context) {
        ThreadExecutor.getInstance().execute(new n(context, 2));
    }

    public static String resetMspCorePkgName(Context context, String str) {
        return str.contains("com.heytap.htms") ? str.replace("com.heytap.htms", MspCoreState.of(context).packageName()) : str;
    }

    private static void setsCrashListMap(Map<String, List<MspCrashListener>> map) {
        sCrashListMap = map;
    }

    public synchronized void addMspProcessCrashListener(Context context, String str, MspCrashListener mspCrashListener) {
        try {
            MspLog.d(TAG, "addMspProcessCrashListener:" + str);
            if (sCrashListMap == null) {
                setsCrashListMap(new ConcurrentHashMap());
            }
            List<MspCrashListener> copyOnWriteArrayList = sCrashListMap.containsKey(str) ? sCrashListMap.get(str) : null;
            if (copyOnWriteArrayList == null) {
                copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            }
            if (copyOnWriteArrayList.size() > 10) {
                return;
            }
            copyOnWriteArrayList.add(mspCrashListener);
            sCrashListMap.put(str, copyOnWriteArrayList);
            checkAppRecover(context);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void handleCrashMsg(Context context, String str, int i9, int i10, int i11, String str2) {
        onSaveMspProcessCrashMsg(context, str, i9, i10, i11, str2);
        if (sCrashListMap.containsKey(str)) {
            List<MspCrashListener> list = sCrashListMap.get(str);
            if (list != null && list.size() > 0) {
                Iterator<MspCrashListener> it = list.iterator();
                while (it.hasNext()) {
                    it.next().onMspProcessCrash(i10, i9, str, i11, str2);
                }
            }
        }
    }

    public synchronized void onMspProcessCrashRecover(Context context, int i9, String str) {
        removeCrashMsg(context);
        for (String str2 : sCrashListMap.keySet()) {
            List<MspCrashListener> list = sCrashListMap.get(str2);
            if (list != null && list.size() > 0) {
                Iterator<MspCrashListener> it = list.iterator();
                while (it.hasNext()) {
                    it.next().onMspProcessRecover(str2, i9, str);
                }
            }
        }
    }

    public void registerCrashReceiver(Context context) {
        MspLog.d(TAG, "registerCrashReceiver");
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(CrashConstant.SUB_PROCESS_CRASH_ACTION);
        context.getApplicationContext().registerReceiver(sAppCrashReceiver, intentFilter, 4);
    }
}
