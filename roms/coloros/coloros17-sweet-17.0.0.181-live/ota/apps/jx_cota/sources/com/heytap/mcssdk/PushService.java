package com.heytap.mcssdk;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import com.heytap.mcssdk.constant.MessageConstant;
import com.heytap.mcssdk.e.d;
import com.heytap.mcssdk.utils.StatUtil;
import com.heytap.mcssdk.utils.Utils;
import com.heytap.mcssdk.utils.g;
import d7.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;
import r8.g0;

/* JADX INFO: loaded from: classes.dex */
public class PushService implements b {
    private static final String ACTION_NOTIFICATION_ADVANCE = "com.heytap.mcs.action.NOTIFICATION_ADVANCE";
    private static final int ANDROID_T_SDK_VERSION_CODE = 32;
    private static final String APP_PACKAGE = "appPackage";
    private static final String APP_VERSION_CODE = "versionCode";
    private static final String APP_VERSION_NAME = "versionName";
    private static final int DEFAULT_API_MAX_COUNT = 2;
    private static final String EVENT_ID = "eventID";
    private static final String EXTRA = "extra";
    private static final String GLOBAL_ID = "globalID";
    private static final String KEY_CALLBACK = "result_callback";
    private static final int MAX_HOUR_IN_DAY = 23;
    private static final int MAX_MIN_IN_HOUR = 59;
    private static final int MCS_SUPPORT_VERSION = 1019;
    private static final String MESSAGE_ID = "messageID";
    private static final String MESSAGE_TYPE = "messageType";
    public static final String MINI_PROGRAM_PKG = "miniProgramPkg";
    private static final String NEW_MCS_RECEIVE_SDK_ACTION_Base64 = "Y29tLm1jcy5hY3Rpb24uUkVDRUlWRV9TREtfTUVTU0FHRQ==";
    private static final String PUSH_SDK_VERSION = "pushSdkVersion";
    private static final int SDK_INT_24 = 24;
    private static final String SUPPORT_OPEN_PUSH = "supportOpenPush";
    private static final int SYSTEM_UID = 1000;
    private static final String TAG = "PushService";
    private static final String TASK_ID = "taskID";
    private static final String TYPE = "type";
    private static boolean sIsNewMcsPkg;
    private static String sMcsPkgName;
    private ConcurrentHashMap<Integer, com.heytap.mcssdk.c.a> mAppLimitMap;
    private String mAuthCode;
    private Context mContext;
    private d7.a mICallBackResultService;
    private d7.c mIGetAppNotificationCallBackService;
    private e mISetAppNotificationCallBackService;
    private List<d> mParsers;
    private PermissionCallbackProxy mPermissionCallback;
    private List<com.heytap.mcssdk.f.c> mProcessors;
    private String mRegisterID;
    private String mVerifyCode;
    private boolean needStaticRegister;
    private static final int[] OLD_MCS_PACKAGE = {99, 111, 109, 46, 99, 111, 108, 111, 114, 111, 115, 46, 109, 99, 115};
    private static final int[] OLD_MCS_RECEIVE_SDK_ACTION = {99, 111, 109, 46, 99, 111, 108, 111, 114, 111, 115, 46, 109, 99, 115, 115, 100, 107, 46, 97, 99, 116, 105, 111, 110, 46, 82, 69, 67, 69, 73, 86, 69, 95, 83, 68, 75, 95, 77, 69, 83, 83, 65, 71, 69};
    private static final int[] NEW_MCS_PACKAGE = {99, 111, 109, 46, 104, 101, 121, 116, 97, 112, 46, 109, 99, 115};
    private static String NEW_MCS_RECEIVE_SDK_ACTION = "";
    private static int sCount = 0;

    public static final class PermissionCallbackProxy extends com.mcs.aidl.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final long f4946a = 2000;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private d7.d f4947b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f4948c;

        public PermissionCallbackProxy() {
            attachInterface(this, "com.mcs.aidl.INotifiPermissionCallback");
            this.f4948c = 0L;
        }

        private boolean b() {
            return SystemClock.elapsedRealtime() - this.f4948c <= f4946a;
        }

        private void c() {
            this.f4948c = SystemClock.elapsedRealtime();
        }

        private void d() {
            this.f4948c = 0L;
        }

        public void a() {
            d();
        }

        @Override // com.mcs.aidl.f
        public void onFail(int i7, String str) {
            d();
        }

        @Override // com.mcs.aidl.f
        public void onSuccess() {
            d();
        }

        public boolean a(d7.d dVar) {
            if (b()) {
                return false;
            }
            c();
            return true;
        }
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final PushService f4949a = new PushService();

        private a() {
        }
    }

    private PushService() {
        this.mProcessors = new ArrayList();
        this.mParsers = new ArrayList();
        this.mRegisterID = null;
        this.needStaticRegister = true;
        this.mPermissionCallback = new PermissionCallbackProxy();
        synchronized (PushService.class) {
            int i7 = sCount;
            if (i7 > 0) {
                throw new RuntimeException("PushService can't create again!");
            }
            sCount = i7 + 1;
        }
        addParser(new com.heytap.mcssdk.e.b());
        addParser(new com.heytap.mcssdk.e.a());
        addProcessor(new com.heytap.mcssdk.f.b());
        addProcessor(new com.heytap.mcssdk.f.a());
        this.mAppLimitMap = new ConcurrentHashMap<>();
    }

    private com.heytap.mcssdk.c.a addCommandToMap(int i7) {
        String str;
        if (!this.mAppLimitMap.containsKey(Integer.valueOf(i7))) {
            com.heytap.mcssdk.c.a aVar = new com.heytap.mcssdk.c.a(System.currentTimeMillis(), 1);
            this.mAppLimitMap.put(Integer.valueOf(i7), aVar);
            com.heytap.mcssdk.utils.d.b("addCommandToMap :appBean is null");
            return aVar;
        }
        com.heytap.mcssdk.c.a aVar2 = this.mAppLimitMap.get(Integer.valueOf(i7));
        if (checkTimeNeedUpdate(aVar2)) {
            aVar2.a(1);
            aVar2.a(System.currentTimeMillis());
            str = "addCommandToMap : appLimitBean.setCount(1)";
        } else {
            aVar2.a(aVar2.b() + 1);
            str = "addCommandToMap :appLimitBean.getCount() + 1";
        }
        com.heytap.mcssdk.utils.d.b(str);
        return aVar2;
    }

    private synchronized void addParser(d dVar) {
        if (dVar != null) {
            this.mParsers.add(dVar);
        }
    }

    private synchronized void addProcessor(com.heytap.mcssdk.f.c cVar) {
        if (cVar != null) {
            this.mProcessors.add(cVar);
        }
    }

    private boolean checkAll() {
        return checkContext() && checkRegisterID();
    }

    private boolean checkContext() {
        return this.mContext != null;
    }

    private boolean checkRegisterID() {
        return this.mRegisterID != null;
    }

    private boolean checkTimeNeedUpdate(com.heytap.mcssdk.c.a aVar) {
        long jA = aVar.a();
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.heytap.mcssdk.utils.d.b("checkTimeNeedUpdate : lastedTime " + jA + " currentTime:" + jCurrentTimeMillis);
        return jCurrentTimeMillis - jA > 1000;
    }

    private boolean checkTop(Activity activity) {
        ActivityManager activityManager = (ActivityManager) activity.getSystemService("activity");
        List<ActivityManager.AppTask> appTasks = activityManager.getAppTasks();
        if (appTasks != null && appTasks.size() > 0) {
            ActivityManager.AppTask appTask = appTasks.get(0);
            if (appTask.getTaskInfo().topActivity != null) {
                return activity.getClass().getName().equals(appTask.getTaskInfo().topActivity.getClassName());
            }
        }
        List<ActivityManager.RunningTaskInfo> runningTasks = activityManager.getRunningTasks(1);
        if (runningTasks == null || runningTasks.size() <= 0) {
            return false;
        }
        return activity.getClass().getName().equals(runningTasks.get(0).topActivity.getClassName());
    }

    public static PushService getInstance() {
        return a.f4949a;
    }

    private Intent getIntent(int i7, String str, JSONObject jSONObject) {
        Intent intent = new Intent();
        intent.setAction(getReceiveSdkAction(this.mContext));
        intent.setPackage(getMcsPackageName(this.mContext));
        intent.putExtra("type", i7);
        JSONObject jSONObject2 = new JSONObject();
        try {
            Context context = this.mContext;
            jSONObject2.putOpt(APP_VERSION_NAME, Utils.getVersionName(context, context.getPackageName()));
            Context context2 = this.mContext;
            jSONObject2.putOpt(APP_VERSION_CODE, Integer.valueOf(Utils.getVersionCode(context2, context2.getPackageName())));
            if (jSONObject != null) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject2.putOpt(next, jSONObject.get(next));
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            intent.putExtra(EXTRA, jSONObject2.toString());
            throw th;
        }
        intent.putExtra(EXTRA, jSONObject2.toString());
        intent.putExtra(com.heytap.mcssdk.constant.b.D, str);
        intent.putExtra("appPackage", this.mContext.getPackageName());
        intent.putExtra(com.heytap.mcssdk.constant.b.f5056z, this.mAuthCode);
        intent.putExtra(com.heytap.mcssdk.constant.b.A, this.mVerifyCode);
        intent.putExtra(com.heytap.mcssdk.constant.b.B, this.mRegisterID);
        intent.putExtra(com.heytap.mcssdk.constant.b.C, getSDKVersionName());
        intent.putExtra(com.heytap.mcssdk.constant.b.E, getUserId(this.mContext));
        return intent;
    }

    private String getMcsPackageNameInner(Context context) {
        String str = TAG;
        com.heytap.mcssdk.utils.d.b(str, "getMcsPackageNameInner -- ");
        PackageManager packageManager = context.getPackageManager();
        String str2 = null;
        try {
            try {
                try {
                    String string = Utils.getString(NEW_MCS_PACKAGE);
                    ApplicationInfo applicationInfo = packageManager.getApplicationInfo(string, 0);
                    if (applicationInfo == null) {
                        return null;
                    }
                    boolean z10 = (applicationInfo.flags & 1) == 1;
                    int packageUid = packageManager.getPackageUid("android", 0);
                    int i7 = applicationInfo.uid;
                    int iA = g.a();
                    str2 = (z10 || (g.a(i7, iA) == packageUid)) ? string : null;
                    com.heytap.mcssdk.utils.d.b(str, "getMcsPackageNameInner packageUid = " + i7 + ", systemUid = " + packageUid + ", userId = " + iA);
                    return str2;
                } catch (Exception e10) {
                    com.heytap.mcssdk.utils.d.e(TAG, "Error in get mcs package name:" + e10.getMessage());
                    return str2;
                }
            } catch (PackageManager.NameNotFoundException e11) {
                com.heytap.mcssdk.utils.d.e(TAG, "NameNotFoundException in get mcs package name:" + e11.getMessage());
                return str2;
            }
        } catch (Throwable unused) {
            return str2;
        }
    }

    public static int getSDKVersionCode() {
        return com.heytap.mcssdk.a.f4954f;
    }

    public static String getSDKVersionName() {
        return com.heytap.mcssdk.a.f4955g;
    }

    private int getUserId(Context context) {
        try {
            return ((Integer) Context.class.getMethod("getUserId", null).invoke(context, null)).intValue();
        } catch (Exception unused) {
            return 0;
        }
    }

    private boolean isSupportPushInner(Context context) {
        if (this.mContext == null) {
            this.mContext = context.getApplicationContext();
        }
        String mcsPackageName = getMcsPackageName(this.mContext);
        boolean z10 = Utils.isExistPackage(this.mContext, mcsPackageName) && Utils.getVersionCode(this.mContext, mcsPackageName) >= MCS_SUPPORT_VERSION && Utils.isSupportPush(this.mContext, mcsPackageName, SUPPORT_OPEN_PUSH);
        com.heytap.mcssdk.utils.d.b(TAG, "isSupportPushInner -- " + z10);
        return z10;
    }

    @Deprecated
    private static void onAppStart(Context context) {
        StatUtil.statisticMessage(context, new f7.c(context.getPackageName(), "app_start", null));
    }

    private void startMcsService(int i7, String str, JSONObject jSONObject) {
        if (checkCommandLimit(i7)) {
            if (this.mICallBackResultService != null) {
                ((h8.a) this.mICallBackResultService).a(getErrorCode(i7), "api_call_too_frequently", this.mContext.getPackageName(), getMiniProgramPkgFromJSON(jSONObject));
                return;
            }
            return;
        }
        try {
            this.mContext.startService(getIntent(i7, str, jSONObject));
        } catch (Exception e10) {
            com.heytap.mcssdk.utils.d.e("startMcsService--Exception" + e10.getMessage());
        }
    }

    public void bindMcsService(int i7) {
        if (!checkCommandLimit(i7)) {
            final Intent intent = getIntent(i7, "", null);
            this.mContext.bindService(intent, new ServiceConnection() { // from class: com.heytap.mcssdk.PushService.1
                @Override // android.content.ServiceConnection
                public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                    com.mcs.aidl.c cVar;
                    Bundle bundle = new Bundle();
                    bundle.putAll(intent.getExtras());
                    try {
                        int i10 = com.mcs.aidl.b.f5109a;
                        if (iBinder == null) {
                            cVar = null;
                        } else {
                            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.mcs.aidl.IMcsSdkService");
                            if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof com.mcs.aidl.c)) {
                                com.mcs.aidl.a aVar = new com.mcs.aidl.a();
                                aVar.f5108a = iBinder;
                                cVar = aVar;
                            } else {
                                cVar = (com.mcs.aidl.c) iInterfaceQueryLocalInterface;
                            }
                        }
                        ((com.mcs.aidl.a) cVar).c(bundle);
                    } catch (Exception e10) {
                        com.heytap.mcssdk.utils.d.b("bindMcsService exception:" + e10);
                    }
                    PushService.this.mContext.unbindService(this);
                }

                @Override // android.content.ServiceConnection
                public void onServiceDisconnected(ComponentName componentName) {
                }
            }, 1);
            return;
        }
        d7.a aVar = this.mICallBackResultService;
        if (aVar != null) {
            ((h8.a) aVar).a(getErrorCode(i7), "api_call_too_frequently", this.mContext.getPackageName(), "");
        }
    }

    @Override // com.heytap.mcssdk.b
    public void cancelNotification(JSONObject jSONObject) {
        if (checkAll()) {
            startMcsService(MessageConstant.CommandId.COMMAND_CANCEL_NOTIFICATION, jSONObject);
        } else {
            com.heytap.mcssdk.utils.d.e(com.heytap.mcssdk.utils.d.f5090a, "please call the register first!");
        }
    }

    public boolean checkCommandLimit(int i7) {
        return (i7 == 12291 || i7 == 12312 || addCommandToMap(i7).b() <= 2) ? false : true;
    }

    @Override // com.heytap.mcssdk.b
    public void clearNotificationAdvanceCallback() {
        this.mPermissionCallback.a();
    }

    @Override // com.heytap.mcssdk.b
    public void clearNotificationType() {
        clearNotificationType(null);
    }

    @Override // com.heytap.mcssdk.b
    public void clearNotifications() {
        clearNotifications(null);
    }

    @Override // com.heytap.mcssdk.b
    public void disableAppNotificationSwitch(e eVar) {
        if (checkContext()) {
            startMcsService(MessageConstant.CommandId.COMMAND_APP_NOTIFICATION_CLOSE, null);
        } else if (getPushCallback() != null) {
            throw null;
        }
    }

    @Override // com.heytap.mcssdk.b
    public void enableAppNotificationSwitch(e eVar) {
        if (checkContext()) {
            startMcsService(MessageConstant.CommandId.COMMAND_APP_NOTIFICATION_OPEN, null);
        }
    }

    public Map<Integer, com.heytap.mcssdk.c.a> getAppLimitMap() {
        return this.mAppLimitMap;
    }

    @Override // com.heytap.mcssdk.b
    public void getAppNotificationSwitch(d7.c cVar) {
        if (checkContext()) {
            startMcsService(MessageConstant.CommandId.COMMAND_APP_NOTIFICATION_GET, null);
        }
    }

    public Context getContext() {
        return this.mContext;
    }

    public int getErrorCode(int i7) {
        switch (i7) {
            case MessageConstant.CommandId.COMMAND_REGISTER /* 12289 */:
                return -1;
            case MessageConstant.CommandId.COMMAND_UNREGISTER /* 12290 */:
                return -2;
            case MessageConstant.CommandId.COMMAND_STATISTIC /* 12291 */:
                return -14;
            default:
                switch (i7) {
                    case MessageConstant.CommandId.COMMAND_SET_PUSH_TIME /* 12298 */:
                        return -11;
                    case MessageConstant.CommandId.COMMAND_PAUSE_PUSH /* 12299 */:
                        return -3;
                    case MessageConstant.CommandId.COMMAND_RESUME_PUSH /* 12300 */:
                        return -4;
                    default:
                        switch (i7) {
                            case MessageConstant.CommandId.COMMAND_GET_PUSH_STATUS /* 12306 */:
                                return -10;
                            case MessageConstant.CommandId.COMMAND_SET_NOTIFICATION_TYPE /* 12307 */:
                                return -6;
                            case MessageConstant.CommandId.COMMAND_CLEAR_NOTIFICATION_TYPE /* 12308 */:
                                return -7;
                            case MessageConstant.CommandId.COMMAND_GET_NOTIFICATION_STATUS /* 12309 */:
                                return -5;
                            case MessageConstant.CommandId.COMMAND_SET_NOTIFICATION_SETTINGS /* 12310 */:
                                return -8;
                            case MessageConstant.CommandId.COMMAND_CLEAR_PKG_NOTIFICATION /* 12311 */:
                                return -9;
                            case MessageConstant.CommandId.COMMAND_SEND_INSTANT_ACK /* 12312 */:
                                return -13;
                            case MessageConstant.CommandId.COMMAND_NOTIFICATION_ALLOWANCE /* 12313 */:
                                return -12;
                            default:
                                switch (i7) {
                                    case MessageConstant.CommandId.COMMAND_APP_NOTIFICATION_OPEN /* 12316 */:
                                        return -15;
                                    case MessageConstant.CommandId.COMMAND_APP_NOTIFICATION_CLOSE /* 12317 */:
                                        return -16;
                                    case MessageConstant.CommandId.COMMAND_APP_NOTIFICATION_GET /* 12318 */:
                                        return -17;
                                    default:
                                        return 0;
                                }
                        }
                }
        }
    }

    public String getMcsPackageName(Context context) {
        boolean z10;
        if (sMcsPkgName == null) {
            String mcsPackageNameInner = getMcsPackageNameInner(context);
            if (mcsPackageNameInner == null) {
                sMcsPkgName = Utils.getString(OLD_MCS_PACKAGE);
                z10 = false;
            } else {
                sMcsPkgName = mcsPackageNameInner;
                z10 = true;
            }
            sIsNewMcsPkg = z10;
        }
        return sMcsPkgName;
    }

    public String getMiniProgramPkgFromJSON(JSONObject jSONObject) {
        try {
            if (jSONObject == null) {
                return "";
            }
            try {
                return jSONObject.optString("miniProgramPkg");
            } catch (Exception e10) {
                com.heytap.mcssdk.utils.d.b("Error happened in getMiniProgramPkgFromJSON() :" + e10.getMessage());
                return "";
            }
        } catch (Throwable unused) {
            return "";
        }
    }

    @Override // com.heytap.mcssdk.b
    public void getNotificationStatus() {
        getNotificationStatus(null);
    }

    public List<d> getParsers() {
        return this.mParsers;
    }

    public List<com.heytap.mcssdk.f.c> getProcessors() {
        return this.mProcessors;
    }

    public d7.a getPushCallback() {
        return this.mICallBackResultService;
    }

    public d7.c getPushGetAppNotificationCallBack() {
        return null;
    }

    public e getPushSetAppNotificationCallBack() {
        return null;
    }

    public void getPushStatus() {
        if (checkAll()) {
            startMcsService(MessageConstant.CommandId.COMMAND_GET_PUSH_STATUS, null);
        } else if (getPushCallback() != null) {
            ((h8.a) getPushCallback()).getClass();
            g0.a("PushCallBack", "onGetPushStatus: responseCode=-2, status=0");
        }
    }

    public int getPushVersionCode() {
        if (!checkContext()) {
            return 0;
        }
        Context context = this.mContext;
        return Utils.getVersionCode(context, getMcsPackageName(context));
    }

    public String getPushVersionName() {
        if (!checkContext()) {
            return "";
        }
        Context context = this.mContext;
        return Utils.getVersionName(context, getMcsPackageName(context));
    }

    public String getReceiveSdkAction(Context context) {
        if (sMcsPkgName == null) {
            getMcsPackageNameInner(context);
        }
        if (!sIsNewMcsPkg) {
            return Utils.getString(OLD_MCS_RECEIVE_SDK_ACTION);
        }
        if (TextUtils.isEmpty(NEW_MCS_RECEIVE_SDK_ACTION)) {
            NEW_MCS_RECEIVE_SDK_ACTION = new String(com.heytap.mcssdk.a.a.b(NEW_MCS_RECEIVE_SDK_ACTION_Base64));
        }
        return NEW_MCS_RECEIVE_SDK_ACTION;
    }

    @Override // com.heytap.mcssdk.b
    public void getRegister() {
        getRegister(null);
    }

    @Override // com.heytap.mcssdk.b
    public String getRegisterID() {
        return this.mRegisterID;
    }

    public PushService init(Context context, boolean z10) {
        if (context == null) {
            throw new IllegalArgumentException("context can't be null");
        }
        innerInit(context);
        com.heytap.mcssdk.utils.d.f(z10);
        return this;
    }

    public void innerInit(Context context) {
        boolean z10;
        this.mContext = context.getApplicationContext();
        if (sMcsPkgName == null) {
            String mcsPackageNameInner = getMcsPackageNameInner(context);
            if (mcsPackageNameInner == null) {
                sMcsPkgName = Utils.getString(OLD_MCS_PACKAGE);
                z10 = false;
            } else {
                sMcsPkgName = mcsPackageNameInner;
                z10 = true;
            }
            sIsNewMcsPkg = z10;
        }
    }

    public boolean isSupportPushByClient(Context context) {
        return isSupportPushInner(context);
    }

    @Override // com.heytap.mcssdk.b
    public void openNotificationSettings() {
        openNotificationSettings(null);
    }

    @Override // com.heytap.mcssdk.b
    public void pausePush() {
        pausePush(null);
    }

    @Override // com.heytap.mcssdk.b
    public void register(Context context, String str, String str2, d7.a aVar) {
        register(context, str, str2, null, aVar);
    }

    @Override // com.heytap.mcssdk.b
    public void requestNotificationAdvance(Activity activity, d7.d dVar, int i7) {
        if (activity == null) {
            if (dVar != null) {
                dVar.a();
                return;
            }
            return;
        }
        if (checkCommandLimit(MessageConstant.CommandId.COMMAND_NOTIFICATION_ADVANCE)) {
            if (dVar != null) {
                dVar.a();
                return;
            }
            return;
        }
        if (!checkTop(activity)) {
            if (dVar != null) {
                dVar.a();
                return;
            }
            return;
        }
        if (activity.checkPermission("android.permission.POST_NOTIFICATIONS", Process.myPid(), Process.myUid()) == 0) {
            if (dVar != null) {
                dVar.a();
                return;
            }
            return;
        }
        if (!this.mPermissionCallback.a(dVar)) {
            if (dVar != null) {
                dVar.a();
                return;
            }
            return;
        }
        Intent intent = new Intent();
        intent.setAction(ACTION_NOTIFICATION_ADVANCE);
        intent.setPackage(getMcsPackageName(activity));
        Bundle bundle = new Bundle();
        bundle.putBinder(KEY_CALLBACK, this.mPermissionCallback);
        intent.putExtras(bundle);
        intent.putExtra(com.heytap.mcssdk.constant.b.E, getUserId(this.mContext));
        try {
            activity.startActivityForResult(intent, i7);
        } catch (ActivityNotFoundException unused) {
            if (dVar != null) {
                dVar.a();
            }
        }
    }

    @Override // com.heytap.mcssdk.b
    public void requestNotificationPermission() {
        int i7 = Build.VERSION.SDK_INT;
        com.heytap.mcssdk.utils.d.b(TAG, "requestNotificationPermission() will return due to Android T device , current device Android SDK version code is :" + i7);
    }

    @Override // com.heytap.mcssdk.b
    public void resumePush() {
        resumePush(null);
    }

    public void setAppKeySecret(String str, String str2) {
        this.mAuthCode = str;
        this.mVerifyCode = str2;
    }

    @Override // com.heytap.mcssdk.b
    public void setNotificationType(int i7) {
        setNotificationType(i7, null);
    }

    public void setPushCallback(d7.a aVar) {
        this.mICallBackResultService = aVar;
    }

    @Override // com.heytap.mcssdk.b
    public void setPushTime(List<Integer> list, int i7, int i10, int i11, int i12) {
        setPushTime(list, i7, i10, i11, i12, null);
    }

    @Override // com.heytap.mcssdk.b
    public void setRegisterID(String str) {
        this.mRegisterID = str;
    }

    @Override // com.heytap.mcssdk.b
    public void unRegister() {
        unRegister(null);
    }

    private void startMcsService(int i7, JSONObject jSONObject) {
        startMcsService(i7, "", jSONObject);
    }

    @Override // com.heytap.mcssdk.b
    public void clearNotificationType(JSONObject jSONObject) {
        if (checkAll()) {
            startMcsService(MessageConstant.CommandId.COMMAND_CLEAR_NOTIFICATION_TYPE, jSONObject);
        } else {
            com.heytap.mcssdk.utils.d.e(com.heytap.mcssdk.utils.d.f5090a, "please call the register first!");
        }
    }

    @Override // com.heytap.mcssdk.b
    public void clearNotifications(JSONObject jSONObject) {
        if (checkContext()) {
            startMcsService(MessageConstant.CommandId.COMMAND_CLEAR_PKG_NOTIFICATION, jSONObject);
        } else {
            com.heytap.mcssdk.utils.d.e(com.heytap.mcssdk.utils.d.f5090a, "please call the register first!");
        }
    }

    @Override // com.heytap.mcssdk.b
    public void getNotificationStatus(JSONObject jSONObject) {
        if (checkAll()) {
            startMcsService(MessageConstant.CommandId.COMMAND_GET_NOTIFICATION_STATUS, jSONObject);
        } else if (getPushCallback() != null) {
            ((h8.a) getPushCallback()).getClass();
            g0.a("PushCallBack", "onGetNotificationStatus: responseCode=-2, status=0");
        }
    }

    @Override // com.heytap.mcssdk.b
    public void getRegister(JSONObject jSONObject) {
        if (checkContext()) {
            startMcsService(MessageConstant.CommandId.COMMAND_REGISTER, jSONObject);
        } else if (getPushCallback() != null) {
            ((h8.a) getPushCallback()).b(-2, null, null, null);
        }
    }

    @Override // com.heytap.mcssdk.b
    public void openNotificationSettings(JSONObject jSONObject) {
        if (checkAll()) {
            startMcsService(MessageConstant.CommandId.COMMAND_SET_NOTIFICATION_SETTINGS, jSONObject);
        } else {
            com.heytap.mcssdk.utils.d.e(com.heytap.mcssdk.utils.d.f5090a, "please call the register first!");
        }
    }

    @Override // com.heytap.mcssdk.b
    public void pausePush(JSONObject jSONObject) {
        if (checkAll()) {
            startMcsService(MessageConstant.CommandId.COMMAND_PAUSE_PUSH, jSONObject);
        } else {
            com.heytap.mcssdk.utils.d.e(com.heytap.mcssdk.utils.d.f5090a, "please call the register first!");
        }
    }

    @Override // com.heytap.mcssdk.b
    public void register(Context context, String str, String str2, JSONObject jSONObject, d7.a aVar) {
        if (context == null) {
            if (aVar != null) {
                ((h8.a) aVar).b(-2, null, null, null);
                return;
            }
            return;
        }
        if (this.mContext == null) {
            this.mContext = context.getApplicationContext();
        }
        if (!Utils.isSupportPushByClient(this.mContext)) {
            if (aVar != null) {
                ((h8.a) aVar).b(-2, null, null, null);
                return;
            }
            return;
        }
        if (this.needStaticRegister) {
            com.heytap.mcssdk.utils.d.b("registerAction:", "Will static push_register event :");
            Context context2 = this.mContext;
            ArrayList arrayList = new ArrayList();
            arrayList.add(new f7.c(context2.getPackageName(), com.heytap.mcssdk.constant.c.a.f5057a));
            StatUtil.statisticMessage(context2, arrayList);
            this.needStaticRegister = false;
        }
        this.mAuthCode = str;
        this.mVerifyCode = str2;
        this.mICallBackResultService = aVar;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.putOpt("appVersionCode", Integer.valueOf(Utils.getVersionCode(context)));
            jSONObject.putOpt("appVersionName", Utils.getVersionName(context));
        } catch (JSONException e10) {
            com.heytap.mcssdk.utils.d.e("register-Exception:" + e10.getMessage());
        }
        startMcsService(MessageConstant.CommandId.COMMAND_REGISTER, jSONObject);
    }

    @Override // com.heytap.mcssdk.b
    public void resumePush(JSONObject jSONObject) {
        if (checkAll()) {
            startMcsService(MessageConstant.CommandId.COMMAND_RESUME_PUSH, jSONObject);
        } else {
            com.heytap.mcssdk.utils.d.e(com.heytap.mcssdk.utils.d.f5090a, "please call the register first!");
        }
    }

    @Override // com.heytap.mcssdk.b
    public void setNotificationType(int i7, JSONObject jSONObject) {
        if (!checkAll()) {
            com.heytap.mcssdk.utils.d.e(com.heytap.mcssdk.utils.d.f5090a, "please call the register first!");
            return;
        }
        startMcsService(MessageConstant.CommandId.COMMAND_SET_NOTIFICATION_TYPE, i7 + "", jSONObject);
    }

    @Override // com.heytap.mcssdk.b
    public void setPushTime(List<Integer> list, int i7, int i10, int i11, int i12, JSONObject jSONObject) {
        if (!checkAll()) {
            if (getPushCallback() != null) {
                ((h8.a) getPushCallback()).getClass();
                g0.a("PushCallBack", "onSetPushTime: responseCode=-2, time=please call the register first!");
                return;
            }
            return;
        }
        if (list == null || list.size() <= 0 || i7 < 0 || i10 < 0 || i11 < i7 || i11 > 23 || i12 < i10 || i12 > 59) {
            throw new IllegalArgumentException("params are not all right,please check params");
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("weekDays", com.heytap.mcssdk.c.b.a(list));
            jSONObject2.put("startHour", i7);
            jSONObject2.put("startMin", i10);
            jSONObject2.put("endHour", i11);
            jSONObject2.put("endMin", i12);
            startMcsService(MessageConstant.CommandId.COMMAND_SET_PUSH_TIME, jSONObject2.toString(), jSONObject);
        } catch (JSONException e10) {
            com.heytap.mcssdk.utils.d.e(com.heytap.mcssdk.utils.d.f5090a, e10.getLocalizedMessage());
        }
    }

    public void unRegister(Context context, String str, String str2, JSONObject jSONObject, d7.a aVar) {
        this.mAuthCode = str;
        this.mVerifyCode = str2;
        this.mContext = context.getApplicationContext();
        this.mICallBackResultService = aVar;
        unRegister(jSONObject);
    }

    @Override // com.heytap.mcssdk.b
    public void unRegister(JSONObject jSONObject) {
        if (checkContext()) {
            startMcsService(MessageConstant.CommandId.COMMAND_UNREGISTER, jSONObject);
        } else if (getPushCallback() != null) {
            String miniProgramPkgFromJSON = getMiniProgramPkgFromJSON(jSONObject);
            ((h8.a) getPushCallback()).c(this.mContext.getPackageName(), -2, miniProgramPkgFromJSON);
        }
    }
}
