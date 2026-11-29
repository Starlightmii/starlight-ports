package com.oplus.utrace.utils;

import kotlin.jvm.JvmStatic;

/* JADX INFO: loaded from: classes.dex */
public final class CommonUtils {
    public static final CommonUtils INSTANCE = new CommonUtils();

    private CommonUtils() {
    }

    @JvmStatic
    public static final boolean forcedValue(int i, boolean z) {
        if (i == 1) {
            return true;
        }
        if (i != 2) {
            return z;
        }
        return false;
    }
}
