package com.oplus.thirdkit.sdk.diagnosis.switches;

import android.app.ActivityManager;
import android.app.usage.UsageStats;
import android.app.usage.UsageStatsManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.UserInfo;
import android.net.Uri;
import android.os.UserHandle;
import android.os.UserManager;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import com.oplus.multiapp.OplusMultiAppManager;
import com.oplus.thirdkit.sdk.R;
import com.oplus.thirdkit.sdk.diagnosis.switches.item.NotificationEnableDiagnosis;
import com.oplus.thirdkit.sdk.util.Constants;
import com.oplus.thirdkit.sdk.util.LogUtil;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import y.a;

/* JADX INFO: loaded from: classes2.dex */
public class DiagnosisUtil {
    private static final String CLASS_SDK_VERSION = "com.oplus.os.OplusBuild$VERSION";
    private static final String FIELD_SDK_VERSION = "SDK_VERSION";
    private static final int OSDK_VERSION_CODE_16_1 = 38;
    private static final String TAG = "DiagnosisUtil";
    private static final List<String> mIgnorePackList = new ArrayList(Arrays.asList("com.coloros.", "com.oplus.", "com.heytap.", "com.oppo.", "com.nearme.", "com.oneplus.", "com.google.android.apps."));

    private static String arrToString(Object[] objArr) {
        StringBuilder sb2 = new StringBuilder();
        if (objArr == null || objArr.length == 0) {
            sb2.append("empty array");
        } else {
            for (Object obj : objArr) {
                sb2.append("" + obj + ",");
            }
        }
        return sb2.toString();
    }

    public static List<ResolveInfo> getAllLauncherApps(Context context, PackageManager packageManager) {
        Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
        intent.addCategory("android.intent.category.LAUNCHER");
        ArrayList arrayList = new ArrayList();
        UserManager userManager = (UserManager) context.getSystemService(UserManager.class);
        if (userManager != null) {
            Iterator it = userManager.getProfiles(UserHandle.myUserId()).iterator();
            while (it.hasNext()) {
                arrayList.addAll(packageManager.queryIntentActivitiesAsUser(intent, 0, ((UserInfo) it.next()).id));
            }
        } else {
            LogUtil.i(TAG, "Get UserManager failed.");
        }
        return arrayList;
    }

    public static int getAppTargetSdkVersion(Context context, String str) {
        ApplicationInfo applicationInfo;
        try {
            PackageInfo packageInfo = getPackageInfo(context, str);
            if (packageInfo != null && (applicationInfo = packageInfo.applicationInfo) != null) {
                return applicationInfo.targetSdkVersion;
            }
        } catch (Exception unused) {
            LogUtil.i(TAG, "getAppTargetSdkVersion error");
        }
        return 0;
    }

    public static List<String> getAppsSortByUsage(Context context) {
        ArrayList arrayList = new ArrayList();
        UsageStatsManager usageStatsManager = (UsageStatsManager) context.getSystemService("usagestats");
        Calendar calendar = Calendar.getInstance();
        long timeInMillis = calendar.getTimeInMillis();
        calendar.add(5, -1);
        List<UsageStats> listQueryUsageStats = usageStatsManager.queryUsageStats(2, calendar.getTimeInMillis(), timeInMillis);
        Collections.sort(listQueryUsageStats, new a(1));
        for (UsageStats usageStats : listQueryUsageStats) {
            PackageInfo packageInfo = getPackageInfo(context, usageStats.getPackageName());
            if (packageInfo != null && !isSystemApp(packageInfo.applicationInfo)) {
                arrayList.add(usageStats.getPackageName());
                LogUtil.d(TAG, usageStats.mPackageName + " launch count = " + usageStats.getAppLaunchCount());
            }
        }
        return arrayList;
    }

    public static int getIntFormSettingsProvider(Context context, String str, int i9, int i10) {
        if (i10 == 0) {
            return Settings.System.getIntForUser(context.getContentResolver(), str, i9, -2);
        }
        if (i10 != 1) {
            return i10 != 2 ? i9 : Settings.Global.getInt(context.getContentResolver(), str, i9);
        }
        return Settings.Secure.getIntForUser(context.getContentResolver(), str, i9, -2);
    }

    public static PackageInfo getPackageInfo(Context context, String str) {
        if (!TextUtils.isEmpty(str) && context != null) {
            try {
                return context.getPackageManager().getPackageInfo(str, 4096);
            } catch (PackageManager.NameNotFoundException e3) {
                Log.e(TAG, "getPackageInfo has error = " + e3.getMessage());
            }
        }
        return null;
    }

    public static int getUid(Context context, String str) {
        try {
            return context.getPackageManager().getApplicationInfoAsUser(str, 0, UserHandle.myUserId()).uid;
        } catch (Exception unused) {
            return Constants.ALWAYS_ASK_ACCESS_16_1;
        }
    }

    private static boolean isMultiAppUserId(int i9) {
        return i9 == 999;
    }

    public static boolean isNumeric(String str) {
        return Pattern.compile("[0-9]*").matcher(str).matches();
    }

    public static boolean isSdkCritical() {
        try {
            int iIntValue = ((Integer) Class.forName(CLASS_SDK_VERSION).getDeclaredField(FIELD_SDK_VERSION).get(null)).intValue();
            Log.d(TAG, "curSdk:" + iIntValue);
            return iIntValue >= 38;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e3) {
            Log.e(TAG, "get sdk error:" + e3.getMessage());
            return false;
        }
    }

    public static boolean isSystemApp(ApplicationInfo applicationInfo) {
        if (applicationInfo == null) {
            LogUtil.i(TAG, "applicationInfo null");
            return true;
        }
        if ((applicationInfo.flags & 1) != 0) {
            LogUtil.d(TAG, applicationInfo.packageName + " isSystemApp: hava system flag");
            return true;
        }
        Iterator<String> it = mIgnorePackList.iterator();
        while (it.hasNext()) {
            if (applicationInfo.packageName.startsWith(it.next())) {
                LogUtil.d(TAG, applicationInfo.packageName + "isSystemApp: is oplus app");
                return true;
            }
        }
        return false;
    }

    private static boolean isWorkAppUserId(int i9) {
        return i9 != ActivityManager.getCurrentUser();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$getAppsSortByUsage$0(UsageStats usageStats, UsageStats usageStats2) {
        return usageStats2.getAppLaunchCount() - usageStats.getAppLaunchCount();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$sortItemListByOrder$1(List list, List list2, NotificationEnableDiagnosis.Item item, NotificationEnableDiagnosis.Item item2) {
        int iIndexOf = list.indexOf(item.packageName);
        int iIndexOf2 = list.indexOf(item2.packageName);
        if (iIndexOf != -1) {
            iIndexOf = list2.size() - iIndexOf;
        }
        if (iIndexOf2 != -1) {
            iIndexOf2 = list2.size() - iIndexOf2;
        }
        return iIndexOf2 - iIndexOf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$sortListByOrderList$2(List list, List list2, String str, String str2) {
        int iIndexOf = list.indexOf(str);
        int iIndexOf2 = list.indexOf(str2);
        if (iIndexOf != -1) {
            iIndexOf = list2.size() - iIndexOf;
        }
        if (iIndexOf2 != -1) {
            iIndexOf2 = list2.size() - iIndexOf2;
        }
        return iIndexOf2 - iIndexOf;
    }

    public static String loadLabel(Context context, String str) {
        PackageInfo packageInfo = getPackageInfo(context, str);
        if (packageInfo == null) {
            return "";
        }
        try {
            return packageInfo.applicationInfo.loadLabel(context.getPackageManager()).toString();
        } catch (RuntimeException unused) {
            LogUtil.i(TAG, "loadLabel error");
            return "";
        }
    }

    public static void putIntToSettingsProvider(Context context, String str, int i9, int i10) {
        if (i10 == 0) {
            Settings.System.putIntForUser(context.getContentResolver(), str, i9, -2);
        } else if (i10 == 1) {
            Settings.Secure.putIntForUser(context.getContentResolver(), str, i9, -2);
        } else {
            if (i10 != 2) {
                return;
            }
            Settings.Global.putInt(context.getContentResolver(), str, i9);
        }
    }

    public static void putStrToSettingsProvider(Context context, String str, String str2, int i9) {
        if (i9 == 0) {
            Settings.System.putStringForUser(context.getContentResolver(), str, str2, -2);
        } else if (i9 == 1) {
            Settings.Secure.putStringForUser(context.getContentResolver(), str, str2, -2);
        } else {
            if (i9 != 2) {
                return;
            }
            Settings.Global.putString(context.getContentResolver(), str, str2);
        }
    }

    public static <R> R reflectCallChannelExt(Object obj, String str, String str2, R r6, Class<?>[] clsArr, Object[] objArr) {
        try {
            Field declaredField = obj.getClass().getDeclaredField(str2);
            declaredField.setAccessible(true);
            Object obj2 = declaredField.get(obj);
            R r10 = (R) obj2.getClass().getMethod(str, clsArr).invoke(obj2, objArr);
            return r10 == null ? r6 : r10;
        } catch (Exception e3) {
            reflectException(e3.getMessage(), obj, str, r6, clsArr, objArr);
            return r6;
        }
    }

    private static <R> void reflectException(String str, Object obj, String str2, R r6, Class<?>[] clsArr, Object[] objArr) {
        Log.d(TAG, "reflectCallException: " + str + "-->object=" + obj + ",method=" + str2 + ",forNullOrExceptionReturn=" + r6 + ",clazz=" + arrToString(clsArr) + ",args=" + arrToString(objArr));
    }

    public static void sortItemListByOrder(List<NotificationEnableDiagnosis.Item> list, List<String> list2) {
        Collections.sort(list, new yd.a(0, list2, list));
    }

    public static void sortListByOrderList(List<String> list, List<String> list2) {
        Collections.sort(list, new yd.a(1, list2, list));
    }

    public static String loadLabel(Context context, ResolveInfo resolveInfo) {
        if (context != null && context.getPackageManager() != null) {
            PackageManager packageManager = context.getPackageManager();
            ApplicationInfo applicationInfo = resolveInfo.activityInfo.applicationInfo;
            String str = applicationInfo.packageName;
            int userId = UserHandle.getUserId(applicationInfo.uid);
            if (isMultiAppUserId(userId)) {
                return OplusMultiAppManager.getInstance().getMultiAppAlias(str);
            }
            if (isWorkAppUserId(userId)) {
                return resolveInfo.activityInfo.applicationInfo.loadLabel(packageManager).toString() + context.getResources().getString(R.string.work_app_postfix);
            }
            return resolveInfo.activityInfo.applicationInfo.loadLabel(packageManager).toString();
        }
        return "";
    }
}
