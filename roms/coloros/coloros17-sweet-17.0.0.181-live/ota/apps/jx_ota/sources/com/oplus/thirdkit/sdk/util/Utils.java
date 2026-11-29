package com.oplus.thirdkit.sdk.util;

import android.app.usage.UsageStats;
import android.app.usage.UsageStatsManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.UserHandle;
import android.text.TextUtils;
import com.oplus.multiapp.OplusMultiAppManager;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import y.a;

/* JADX INFO: loaded from: classes2.dex */
public class Utils {
    private static final String TAG = "Utils";

    public static String getAppNameByPkgName(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            LogUtil.w(TAG, "getAppNameByPkgName: param error");
            return "";
        }
        PackageManager packageManager = context.getPackageManager();
        try {
            return packageManager.getApplicationInfo(str, 0).loadLabel(packageManager).toString();
        } catch (Exception unused) {
            return "";
        }
    }

    public static String getAppNameByPkgNameIncludeMultiApp(Context context, String str, int i9) {
        if (context != null && !TextUtils.isEmpty(str)) {
            return UserHandle.getUserId(i9) == 999 ? OplusMultiAppManager.getInstance().getMultiAppAlias(str) : getAppNameByPkgName(context, str);
        }
        LogUtil.w(TAG, "getAppNameByPkgNameIncludeMultiApp: param error");
        return "";
    }

    public static ArrayList<String> getAppSortByUsage(Context context) {
        ArrayList<String> arrayList = new ArrayList<>();
        if (context == null) {
            return arrayList;
        }
        UsageStatsManager usageStatsManager = (UsageStatsManager) context.getSystemService("usagestats");
        Calendar calendar = Calendar.getInstance();
        long timeInMillis = calendar.getTimeInMillis();
        calendar.add(5, -1);
        List<UsageStats> listQueryUsageStats = usageStatsManager.queryUsageStats(2, calendar.getTimeInMillis(), timeInMillis);
        listQueryUsageStats.sort(new a(2));
        for (UsageStats usageStats : listQueryUsageStats) {
            arrayList.add(usageStats.getPackageName());
            LogUtil.d(TAG, usageStats.getPackageName() + " launch count = " + usageStats.getAppLaunchCount());
        }
        return arrayList;
    }

    public static List<ApplicationInfo> getInstalledMultiApp(Context context, List<String> list) {
        ArrayList arrayList = new ArrayList();
        if (context == null || list == null || list.isEmpty()) {
            LogUtil.w(TAG, "getInstalledMultiApp: param error");
            return arrayList;
        }
        List<String> multiAppList = OplusMultiAppManager.getInstance().getMultiAppList(0);
        if (multiAppList != null && !multiAppList.isEmpty()) {
            for (String str : multiAppList) {
                if (list.contains(str)) {
                    try {
                        ApplicationInfo applicationInfoAsUser = context.getPackageManager().getApplicationInfoAsUser(str, 0, 999);
                        if (applicationInfoAsUser != null) {
                            arrayList.add(applicationInfoAsUser);
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$getAppSortByUsage$0(UsageStats usageStats, UsageStats usageStats2) {
        int appLaunchCount = usageStats2.getAppLaunchCount() - usageStats.getAppLaunchCount();
        long lastTimeUsed = usageStats2.getLastTimeUsed() - usageStats.getLastTimeUsed();
        if (appLaunchCount > 0) {
            return 1;
        }
        if (appLaunchCount != 0 || lastTimeUsed <= 0) {
            return (appLaunchCount == 0 && lastTimeUsed == 0) ? 0 : -1;
        }
        return 1;
    }
}
