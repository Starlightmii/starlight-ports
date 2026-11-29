package com.platform.usercenter.common.util;

/* JADX INFO: loaded from: classes2.dex */
public class AcOSVersionUtil {
    public static final String DEFAULT_NULL = "";
    public static final int OPLUS_OS_12_1 = 24;

    private AcOSVersionUtil() {
    }

    public static int getOSVersionCode() {
        try {
            Class<?> cls = Class.forName(AcSystemInfoXor8Provider.clazzColorSysBuild());
            return ((Integer) cls.getDeclaredMethod(AcSystemInfoXor8Provider.methodColorSysVersion(), null).invoke(cls, null)).intValue();
        } catch (Exception unused) {
            return 0;
        }
    }
}
