package com.oplus.systemui.plugins.r8;

import android.util.Log;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.u4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0586u4 {
    public static final boolean a;
    public static final boolean b;
    public static final boolean c;
    public static final boolean d;
    public static final int e;

    static {
        Log.isLoggable("COUI", 2);
        a = Log.isLoggable("COUI", 3);
        b = Log.isLoggable("COUI", 4);
        c = Log.isLoggable("COUI", 5);
        d = Log.isLoggable("COUI", 6);
        Log.isLoggable("COUI", 7);
        e = 4;
    }

    public static void a(String str, String str2) {
        if (e <= 3 || Log.isLoggable(str, 3) || a) {
            Log.d(str, str2);
        }
    }

    public static void b(String str, boolean z) {
        if (z) {
            Log.d("COUIPageIndicator", str);
        }
    }

    public static void c(String str, String str2) {
        if (e <= 6 || Log.isLoggable(str, 6) || d) {
            Log.e(str, str2);
        }
    }

    public static void d(String str, String str2) {
        if (e <= 4 || Log.isLoggable(str, 4) || b) {
            Log.i(str, str2);
        }
    }
}
