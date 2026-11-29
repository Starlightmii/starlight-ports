package com.heytap.mspsdk.core;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.text.TextUtils;
import com.heytap.mspsdk.util.AppUtils;
import com.heytap.mspsdk.util.ColorOSVersionUtils;
import com.heytap.mspsdk.util.DeviceUtils;

/* JADX INFO: loaded from: classes.dex */
public class MspCoreState {
    private static final String MCS_META_VERSION_CODE = "mspCoreCode";
    private static final String MCS_META_VERSION_NAME = "mspCoreName";
    public static final String MSP_RELATIVE_CONNECT_AUHORITY = "com.heytap.msp.v2.dectect.provider";
    private final String packageName;
    private final int versionCode;
    private final String versionName;

    public MspCoreState(String str, String str2, int i9) {
        this.packageName = str;
        this.versionName = str2;
        this.versionCode = i9;
    }

    private static MspCoreState empty() {
        return new MspCoreState("", "", 0);
    }

    private static boolean isMcsServer() {
        return DeviceUtils.isOwnBrand() && DeviceUtils.isOverSeaSystem() && (DeviceUtils.isNotColorOs() || !ColorOSVersionUtils.isOS15());
    }

    public static Bundle metaData(Context context) {
        if (isMcsServer()) {
            ApplicationInfo mcsAppInfo = AppUtils.getMcsAppInfo(context);
            if (mcsAppInfo != null) {
                return mcsAppInfo.metaData;
            }
            return null;
        }
        ApplicationInfo mspAppInfo = AppUtils.getMspAppInfo(context);
        if (mspAppInfo != null) {
            return mspAppInfo.metaData;
        }
        return null;
    }

    public static boolean needRelativeConnectCheck() {
        if (DeviceUtils.isOwnBrand()) {
            return (DeviceUtils.isOverSeaSystem() || ColorOSVersionUtils.isOS15()) ? false : true;
        }
        return true;
    }

    public static MspCoreState of(Context context) {
        if (!isMcsServer()) {
            PackageInfo mspAppPkgInfo = AppUtils.getMspAppPkgInfo(context);
            return mspAppPkgInfo != null ? new MspCoreState(mspAppPkgInfo.packageName, mspAppPkgInfo.versionName, mspAppPkgInfo.versionCode) : empty();
        }
        ApplicationInfo mcsAppInfo = AppUtils.getMcsAppInfo(context);
        if (mcsAppInfo == null) {
            return empty();
        }
        String string = mcsAppInfo.metaData.getString(MCS_META_VERSION_NAME);
        if (string == null) {
            string = "";
        }
        return new MspCoreState(mcsAppInfo.packageName, string, mcsAppInfo.metaData.getInt(MCS_META_VERSION_CODE));
    }

    public boolean enableRelativeCheck(Context context) {
        return context.getPackageManager().resolveContentProvider(MSP_RELATIVE_CONNECT_AUHORITY, 0) != null;
    }

    public boolean isInstalled() {
        return !TextUtils.isEmpty(this.packageName);
    }

    public boolean isMspAPK() {
        return isInstalled() ? "com.heytap.htms".equals(this.packageName) : !isMcsServer();
    }

    public boolean isMspCoreAbove2Dot0() {
        return this.versionCode >= 2000000;
    }

    public String packageName() {
        return this.packageName;
    }

    public int versionCode() {
        return this.versionCode;
    }

    public String versionName() {
        return this.versionName;
    }
}
