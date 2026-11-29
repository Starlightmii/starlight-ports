package com.heytap.mspsdk.util;

import com.heytap.mspsdk.log.MspLog;
import com.oplus.os.OplusBuild;

/* JADX INFO: loaded from: classes.dex */
public class ColorOSVersionUtils {
    private static final String TAG = "ColorOSVersionUtils";
    private static volatile int sCurRomVersion = -1;

    public static int getOplusOSVERSION() {
        if (sCurRomVersion != -1) {
            return sCurRomVersion;
        }
        sCurRomVersion = OplusBuild.getOplusOSVERSION();
        MspLog.e(TAG, "oplus ver:" + sCurRomVersion);
        return sCurRomVersion;
    }

    public static boolean isOS15() {
        try {
            return getOplusOSVERSION() >= 34;
        } catch (Throwable unused) {
            return false;
        }
    }
}
