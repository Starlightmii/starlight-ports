package com.platform.usercenter.tools.datastructure;

/* JADX INFO: loaded from: classes2.dex */
public final class PrototypeUtil {
    private PrototypeUtil() {
    }

    public static boolean getBoolean(String str) {
        return getInt(str) != 0;
    }

    public static double getDouble(String str) {
        if (str == null) {
            return 0.0d;
        }
        try {
            return Double.parseDouble(str.trim());
        } catch (NumberFormatException unused) {
            return 0.0d;
        }
    }

    public static float getFloat(String str) {
        if (str == null) {
            return 0.0f;
        }
        try {
            return Float.parseFloat(str.trim());
        } catch (NumberFormatException unused) {
            return 0.0f;
        }
    }

    public static int getInt(int i9, String str, int i10) {
        if (str == null) {
            return i10;
        }
        try {
            return (int) Long.parseLong(str.trim(), i9);
        } catch (NumberFormatException unused) {
            return i10;
        }
    }

    public static long getLong(String str) {
        if (str == null) {
            return 0L;
        }
        try {
            return Long.parseLong(str.trim());
        } catch (NumberFormatException unused) {
            return 0L;
        }
    }

    public static float value(float f3) {
        if (f3 <= 0.0f) {
            return 0.0f;
        }
        return f3;
    }

    public static int getInt(int i9, String str) {
        return getInt(i9, str, 0);
    }

    public static int value(boolean z10) {
        return z10 ? 1 : 0;
    }

    public static int getInt(String str, int i9) {
        return getInt(10, str, i9);
    }

    public static long value(long j2) {
        if (j2 <= 0) {
            return 0L;
        }
        return j2;
    }

    public static int getInt(String str) {
        return getInt(10, str);
    }
}
