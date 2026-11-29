package com.oplus.systemui.plugins.r8;

import com.oplus.wrapper.os.SystemProperties;

/* JADX INFO: loaded from: classes.dex */
public final class K3 {
    public static final boolean a;

    static {
        boolean z = false;
        try {
            z = SystemProperties.getBoolean("debug.sys.animtrace.enable", false);
        } catch (Error | Exception unused) {
        }
        a = z;
    }
}
