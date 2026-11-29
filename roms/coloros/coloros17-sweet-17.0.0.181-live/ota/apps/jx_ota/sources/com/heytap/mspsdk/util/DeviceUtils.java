package com.heytap.mspsdk.util;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import com.heytap.mspsdk.constants.BrandConstant;
import com.heytap.mspsdk.constants.Constants;
import com.heytap.mspsdk.constants.RegionConstant;
import com.heytap.mspsdk.log.MspLog;
import com.heytap.mspsdk.util.md5.Md5Util;
import com.heytap.nearx.tangramconfig.AreaHostServiceKt;
import java.io.IOException;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class DeviceUtils {
    private static final String TAG = "DeviceUtils";

    public static String getAndroidVersion() {
        return Build.VERSION.RELEASE;
    }

    public static String getBrand() {
        return Build.BRAND;
    }

    public static String getColorOsVersion() {
        String property = getProperty(String.valueOf(Base64.decode(Constants.ROM_OS_VERSION, 0)), "");
        return TextUtils.isEmpty(property) ? getProperty("ro.build.version.oplusrom", "") : property;
    }

    public static String getModel() {
        return Build.MODEL;
    }

    public static String getProperty(String str, String str2) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, str2);
        } catch (Exception e3) {
            MspLog.e(TAG, "getProperty: " + e3.getMessage());
            return str2;
        }
    }

    public static String getRegion() {
        int i9 = 0;
        while (true) {
            String[] strArr = RegionConstant.REGION_ARRAY;
            if (i9 >= strArr.length) {
                return SystemPropertyReflect.get("ro.boot.regionmark", "");
            }
            String strHexToString = StringUtils.hexToString(strArr[i9]);
            if (!TextUtils.isEmpty(strHexToString)) {
                String str = SystemPropertyReflect.get(strHexToString, "");
                if (!TextUtils.isEmpty(str)) {
                    MspLog.d(TAG, "==== getRegion:" + strHexToString + " from " + str);
                    return str;
                }
            }
            i9++;
        }
    }

    public static String getUuid() {
        return UUID.randomUUID().toString().replace("-", "");
    }

    public static boolean isNotColorOs() {
        return TextUtils.isEmpty(getColorOsVersion());
    }

    public static boolean isOverSeaSystem() {
        String region = getRegion();
        return ("CN".equalsIgnoreCase(region) || AreaHostServiceKt.OC.equalsIgnoreCase(region)) ? false : true;
    }

    public static boolean isOwnBrand() {
        try {
            String strMd5Digest = Md5Util.md5Digest(Build.BRAND.toUpperCase());
            return TextUtils.equals(BrandConstant.OWN_BRAND, strMd5Digest) || TextUtils.equals(BrandConstant.RM_BRAND, strMd5Digest) || TextUtils.equals("5836b6c1f251363d1ebc8e1c2e1fb9b9", strMd5Digest);
        } catch (IOException e3) {
            MspLog.e("Md5Util", "isOwnBrand: " + e3.getMessage());
            return false;
        }
    }

    public static boolean isSupport(Context context, String str) {
        MspLog.d(TAG, "isSupport:" + str);
        try {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("Argument packageName must not null!");
            }
            return context.getPackageManager().getPackageInfo(str, 0) != null;
        } catch (Exception e3) {
            MspLog.d(TAG, "isSupport error:" + e3.getMessage());
            return false;
        }
    }
}
