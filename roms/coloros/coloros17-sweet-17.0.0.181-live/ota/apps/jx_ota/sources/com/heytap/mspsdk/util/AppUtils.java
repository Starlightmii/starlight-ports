package com.heytap.mspsdk.util;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.heytap.mspsdk.constants.Constants;
import com.heytap.mspsdk.log.MspLog;

/* JADX INFO: loaded from: classes.dex */
public class AppUtils {
    private static final String TAG = "AppUtils";

    public static ApplicationInfo getMcsAppInfo(Context context) {
        try {
            return context.getPackageManager().getApplicationInfo(Constants.MCS_APP_PACK_NAME, 128);
        } catch (PackageManager.NameNotFoundException e3) {
            e3.printStackTrace();
            return null;
        }
    }

    public static ApplicationInfo getMspAppInfo(Context context) {
        try {
            return context.getPackageManager().getApplicationInfo("com.heytap.htms", 128);
        } catch (PackageManager.NameNotFoundException e3) {
            e3.printStackTrace();
            return null;
        }
    }

    public static PackageInfo getMspAppPkgInfo(Context context) {
        try {
            return context.getPackageManager().getPackageInfo("com.heytap.htms", 0);
        } catch (PackageManager.NameNotFoundException e3) {
            e3.printStackTrace();
            return null;
        }
    }

    public static String getMspAppVerName(Context context) {
        return getVersionName(context, "com.heytap.htms");
    }

    @Deprecated
    public static PackageInfo getMspCorePkgInfo(Context context) {
        return getMspAppPkgInfo(context);
    }

    public static String getMspCoreVerName(Context context) {
        PackageInfo mspAppPkgInfo = getMspAppPkgInfo(context);
        return mspAppPkgInfo != null ? mspAppPkgInfo.versionName : getMspAppVerName(context);
    }

    public static String getVersionName(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 0).versionName;
        } catch (Exception e3) {
            MspLog.e(TAG, "getAppVersionByPackageName: " + e3.getMessage());
            return "";
        }
    }
}
