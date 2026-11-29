package com.oplus.systemui.plugins.r8;

import android.os.Trace;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.ao, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0049ao {
    public static void a(String str, int i) {
        Trace.beginAsyncSection(str, i);
    }

    public static void b(String str, int i) {
        Trace.endAsyncSection(str, i);
    }

    public static boolean c() {
        return Trace.isEnabled();
    }

    public static void d(String str, long j) {
        Trace.setCounter(str, j);
    }
}
