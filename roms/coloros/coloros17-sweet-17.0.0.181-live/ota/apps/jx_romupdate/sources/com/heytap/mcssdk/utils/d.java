package com.heytap.mcssdk.utils;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class d {
    public static final String a = "mcssdk---";
    private static String b = "MCS";
    private static boolean c = false;
    private static boolean d = false;
    private static boolean e = true;
    private static boolean f = true;
    private static boolean g = true;
    private static String h = "-->";
    private static boolean i = true;

    public static void a(String str) {
        if (c && i) {
            Log.v(a, b + h + str);
        }
    }

    public static void b(String str) {
        if (e && i) {
            Log.d(a, b + h + str);
        }
    }

    public static void c(String str) {
        if (d && i) {
            Log.i(a, b + h + str);
        }
    }

    public static void d(String str) {
        if (f && i) {
            Log.w(a, b + h + str);
        }
    }

    public static void e(String str) {
        if (g && i) {
            Log.e(a, b + h + str);
        }
    }

    public static void f(boolean z) {
        i = z;
        boolean z2 = z;
        c = z2;
        e = z2;
        d = z2;
        f = z2;
        g = z2;
    }

    public static void g(String str) {
        h = str;
    }

    public static String h() {
        return h;
    }

    public static boolean g() {
        return i;
    }

    public static void f(String str) {
        b = str;
    }

    public static boolean f() {
        return g;
    }

    public static void a(Exception exc) {
        if (!g || exc == null) {
            return;
        }
        Log.e(a, exc.getMessage());
    }

    public static void b(String str, String str2) {
        if (e && i) {
            Log.d(str, b + h + str2);
        }
    }

    public static void c(String str, String str2) {
        if (d && i) {
            Log.i(str, b + h + str2);
        }
    }

    public static void d(String str, String str2) {
        if (f && i) {
            Log.w(str, b + h + str2);
        }
    }

    public static void e(String str, String str2) {
        if (g && i) {
            Log.e(str, b + h + str2);
        }
    }

    public static String a() {
        return b;
    }

    public static void b(boolean z) {
        e = z;
    }

    public static void c(boolean z) {
        d = z;
    }

    public static void d(boolean z) {
        f = z;
    }

    public static void e(boolean z) {
        g = z;
    }

    public static void a(String str, String str2) {
        if (c && i) {
            Log.v(str, b + h + str2);
        }
    }

    public static boolean b() {
        return c;
    }

    public static boolean c() {
        return e;
    }

    public static boolean d() {
        return d;
    }

    public static boolean e() {
        return f;
    }

    public static void a(String str, Throwable th) {
        if (g) {
            Log.e(str, th.toString());
        }
    }

    public static void a(boolean z) {
        c = z;
    }
}
