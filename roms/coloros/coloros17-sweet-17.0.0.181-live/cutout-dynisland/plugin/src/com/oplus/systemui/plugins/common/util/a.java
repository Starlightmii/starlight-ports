package com.oplus.systemui.plugins.common.util;

import com.oplus.wrapper.os.SystemProperties;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final int a = SystemProperties.getInt("debug.systemui.anim_level", -1);
    public static final int b = SystemProperties.getInt("persist.sys.oplus.anim_level", -1);
    public static volatile int c = -1;
    public static final boolean d = SystemProperties.getBoolean("persist.sys.oplus.systemui.dynamic_blur", false);

    public static final boolean a() {
        int i = a;
        if (i != -1) {
            return i == 1;
        }
        int i2 = b;
        if (i2 != -1) {
            return i2 == 1;
        }
        return c == 3;
    }

    public static final boolean b() {
        int i = a;
        if (i != -1) {
            return i <= 2;
        }
        int i2 = b;
        if (i2 != -1) {
            return i2 <= 2;
        }
        return c >= 2;
    }
}
