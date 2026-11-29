package com.platform.usercenter.tools.osdk;

import com.oplus.os.OplusBuild;
import com.platform.usercenter.tools.log.UCLogUtil;

/* JADX INFO: loaded from: classes2.dex */
public class CompatUtils {
    public static final int OSDK_SUB_API_VERSION = 1;

    public static boolean check(int i9, int i10) {
        try {
            int i11 = OplusBuild.VERSION.SDK_VERSION;
            if (i11 > i9) {
                return true;
            }
            return i11 == i9 && OplusBuild.VERSION.SDK_SUB_VERSION >= i10;
        } catch (Throwable th) {
            UCLogUtil.e(th.getMessage());
        }
        return false;
    }
}
