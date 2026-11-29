package com.coui.appcompat.animation;

import com.oplus.wrapper.os.SystemProperties;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f3259a;

    static {
        boolean z10 = false;
        try {
            z10 = SystemProperties.getBoolean("debug.sys.animtrace.enable", false);
        } catch (Error | Exception unused) {
        }
        f3259a = z10;
    }
}
