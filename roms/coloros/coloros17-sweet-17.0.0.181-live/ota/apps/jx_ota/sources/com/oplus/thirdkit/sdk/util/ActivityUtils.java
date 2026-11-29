package com.oplus.thirdkit.sdk.util;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.allawn.cryptography.security.attestation.AttestationProperties;
import com.heytap.mcssdk.mode.Message;

/* JADX INFO: loaded from: classes2.dex */
public class ActivityUtils {
    private static final String APP_DATA_USAGE_ACTION = "oplus.datausage.settings.OPLUS_APP_DATA_USAGE_ACTIVITY";
    private static final String APP_DATA_USAGE_ACTIVITY = "com.android.settings.datausage.AppDataUsageActivity";
    private static final String APP_DATA_USAGE_PKG = "com.oplus.trafficmonitor";
    private static final String BATTERY_ACTION = "oplus.intent.action.PowerSaveActivity";
    private static final String BATTERY_CLASS_NAME = "com.oplus.powermanager.fuelgaue.PowerSaveActivity";
    private static final String BATTERY_PKG = "com.oplus.battery";
    private static final String BATTERY_USAGE_ACTIVITY = "com.oplus.powermanager.fuelgaue.PowerControlActivity";
    private static final String EXTRA_SHOW_FRAGMENT_ARGUMENTS = ":settings:show_fragment_args";
    private static final String NOTIFICATION_MANAGER_APP_DETAIL = "com.oplus.notificationmanager.app.detail";
    private static final String NOTIFICATION_MANAGER_CLASS_NAME = "com.oplus.notificationmanager.NotificationCenterActivity";
    private static final String NOTIFICATION_MANAGER_PKG = "com.oplus.notificationmanager";
    private static final String SAFE_CENTER_ACTION = "com.oplus.safe.action.APP_HIDE_LIST_ACTIVITY";
    private static final String SAFE_CENTER_PACKAGE_NAME = "com.oplus.safecenter";
    private static final String TAG = "ActivityUtils";

    public static boolean showAppHideActivity(Context context) {
        if (context == null) {
            LogUtil.e(TAG, "showAppHideActivity: context is null");
            return false;
        }
        try {
            Intent intent = new Intent(SAFE_CENTER_ACTION);
            intent.setPackage(SAFE_CENTER_PACKAGE_NAME);
            intent.addFlags(268435456);
            context.startActivity(intent);
            return true;
        } catch (ActivityNotFoundException e3) {
            Log.e(TAG, "showAppHideActivity: startActivity failed, " + e3);
            return false;
        }
    }

    public static boolean showDataUsageActivity(Context context, String str, int i9) {
        if (context == null || TextUtils.isEmpty(str)) {
            LogUtil.e(TAG, "showDataUsageActivity: context or pkg is null");
            return false;
        }
        try {
            Intent intent = new Intent(APP_DATA_USAGE_ACTION);
            Bundle bundle = new Bundle();
            bundle.putString("package", str);
            bundle.putInt("uid", i9);
            intent.setPackage(APP_DATA_USAGE_PKG);
            intent.putExtra(EXTRA_SHOW_FRAGMENT_ARGUMENTS, bundle);
            intent.setClassName(APP_DATA_USAGE_PKG, APP_DATA_USAGE_ACTIVITY);
            intent.addFlags(268435456);
            context.startActivity(intent);
            return true;
        } catch (ActivityNotFoundException e3) {
            Log.e(TAG, "showDataUsageActivity: startActivity failed, " + e3);
            return false;
        }
    }

    public static boolean showDeepSleepActivity(Context context) {
        if (context == null) {
            LogUtil.e(TAG, "showDeepSleepActivity: context is null");
            return false;
        }
        try {
            Intent intent = new Intent(BATTERY_ACTION);
            intent.setPackage(BATTERY_PKG);
            intent.addFlags(268435456);
            context.startActivity(intent);
            return true;
        } catch (ActivityNotFoundException e3) {
            LogUtil.e(TAG, "showDeepSleepActivity: startActivity failed, " + e3);
            return false;
        }
    }

    public static boolean showNotificationCenterAppInfoActivity(Context context, String str, int i9) {
        if (context == null || TextUtils.isEmpty(str)) {
            LogUtil.e(TAG, "showNotificationCenterAppInfoActivity: context or pkg is null");
            return false;
        }
        Intent intent = new Intent();
        try {
            String appNameByPkgNameIncludeMultiApp = Utils.getAppNameByPkgNameIncludeMultiApp(context, str, i9);
            intent.setAction(NOTIFICATION_MANAGER_APP_DETAIL);
            intent.putExtra("small_app", false);
            intent.putExtra("pkg_name", str);
            intent.putExtra("app_name", appNameByPkgNameIncludeMultiApp);
            intent.putExtra("uid", i9);
            intent.addFlags(268435456);
            if (intent.resolveActivity(context.getPackageManager()) != null) {
                context.startActivity(intent);
                return true;
            }
            LogUtil.e(TAG, "showNotificationCenterAppInfoActivity: no activity find for:" + str);
            return false;
        } catch (ActivityNotFoundException unused) {
            LogUtil.e(TAG, "startActivity app Info failed for " + str);
            return false;
        }
    }

    public static boolean showNotificationCenterMainActivity(Context context) {
        if (context == null) {
            LogUtil.e(TAG, "showNotificationCenterMainActivity: context is null");
            return false;
        }
        try {
            Intent intent = new Intent();
            intent.setPackage(NOTIFICATION_MANAGER_PKG);
            intent.setClassName(NOTIFICATION_MANAGER_PKG, NOTIFICATION_MANAGER_CLASS_NAME);
            intent.addFlags(268435456);
            context.startActivity(intent);
            return true;
        } catch (ActivityNotFoundException e3) {
            LogUtil.e(TAG, "showNotificationCenterMainActivity: startActivity failed, " + e3);
            return false;
        }
    }

    public static boolean startPowerUse(Context context, String str, String str2) {
        if (context == null || TextUtils.isEmpty(str)) {
            LogUtil.e(TAG, "startPowerUse: context or pkg is null");
            return false;
        }
        try {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName(BATTERY_PKG, BATTERY_USAGE_ACTIVITY));
            intent.putExtra(Message.TITLE, str2);
            intent.putExtra("pkgName", str);
            intent.putExtra("callingSource", -1);
            intent.putExtra("drainType", AttestationProperties.APP);
            intent.setFlags(268435456);
            context.startActivity(intent);
            return true;
        } catch (ActivityNotFoundException e3) {
            Log.e(TAG, "startPowerUse: startActivity failed, " + e3);
            return false;
        }
    }
}
