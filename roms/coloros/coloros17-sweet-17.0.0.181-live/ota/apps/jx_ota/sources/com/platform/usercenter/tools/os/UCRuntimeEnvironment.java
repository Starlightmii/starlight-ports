package com.platform.usercenter.tools.os;

import android.content.Context;
import com.platform.usercenter.basic.provider.UCCommonXor8Provider;
import com.platform.usercenter.basic.provider.UCSystemInfoXor8Provider;
import com.platform.usercenter.tools.device.UCDeviceInfoUtil;

/* JADX INFO: loaded from: classes2.dex */
public class UCRuntimeEnvironment {
    public static boolean isOrange = false;
    public static boolean isRed = false;
    private static boolean mHasInit = false;
    public static int mRomVersionCode = 0;
    public static String regionMark = "CN";
    public static boolean sIsExp;

    public static String getXBusinessSystem() {
        if (isOrange) {
            return UCCommonXor8Provider.getBrandOrangeUppercase();
        }
        return isRed ? UCCommonXor8Provider.getBrandRed() : UCCommonXor8Provider.getBrandGreenUppercase();
    }

    public static void init(Context context) {
        boolean z10;
        boolean z11;
        if (mHasInit) {
            return;
        }
        boolean z12 = true;
        mHasInit = true;
        mRomVersionCode = UCOSVersionUtil.getOSVersionCode();
        isOrange = UCDeviceInfoUtil.isOrange();
        isRed = UCDeviceInfoUtil.isRed(context);
        regionMark = UCDeviceInfoUtil.getRegionMark();
        boolean zIsRedExpOS = isRedExpOS();
        int i9 = mRomVersionCode;
        if (i9 > 18) {
            z11 = !"CN".equalsIgnoreCase(regionMark);
            z10 = false;
        } else {
            z10 = i9 <= 9 ? "US".equalsIgnoreCase(SystemPropertyUtils.get(UCSystemInfoXor8Provider.expPropertySystemNameXor8(), "")) || zIsRedExpOS : context.getPackageManager().hasSystemFeature(UCSystemInfoXor8Provider.getExpSystemFeatureNameXor8()) || zIsRedExpOS;
            z11 = false;
        }
        if (!zIsRedExpOS && !z10 && !z11) {
            z12 = false;
        }
        sIsExp = z12;
    }

    private static boolean isRedExpOS() {
        return "OverSeas".equalsIgnoreCase(SystemPropertyUtils.get("persist.sys.oem.region", ""));
    }
}
