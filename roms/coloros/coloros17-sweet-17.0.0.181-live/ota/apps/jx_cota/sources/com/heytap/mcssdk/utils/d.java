package com.heytap.mcssdk.utils;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f5090a = "mcssdk---";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f5091b = "MCS";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f5092c = false;
    private static boolean d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f5093e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f5094f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static boolean f5095g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static String f5096h = "-->";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static boolean f5097i = true;

    public static String a() {
        return f5091b;
    }

    public static void b(String str) {
        if (f5093e && f5097i) {
            Log.d(f5090a, f5091b + f5096h + str);
        }
    }

    public static void c(String str) {
        if (d && f5097i) {
            Log.i(f5090a, f5091b + f5096h + str);
        }
    }

    public static void d(String str) {
        if (f5094f && f5097i) {
            Log.w(f5090a, f5091b + f5096h + str);
        }
    }

    public static void e(String str) {
        if (f5095g && f5097i) {
            Log.e(f5090a, f5091b + f5096h + str);
        }
    }

    public static void f(String str) {
        f5091b = str;
    }

    public static void g(String str) {
        f5096h = str;
    }

    public static String h() {
        return f5096h;
    }

    public static void a(Exception exc) {
        if (!f5095g || exc == null) {
            return;
        }
        Log.e(f5090a, exc.getMessage());
    }

    public static void b(String str, String str2) {
        if (f5093e && f5097i) {
            Log.d(str, f5091b + f5096h + str2);
        }
    }

    public static void c(String str, String str2) {
        if (d && f5097i) {
            Log.i(str, f5091b + f5096h + str2);
        }
    }

    public static void d(String str, String str2) {
        if (f5094f && f5097i) {
            Log.w(str, f5091b + f5096h + str2);
        }
    }

    public static void e(String str, String str2) {
        if (f5095g && f5097i) {
            Log.e(str, f5091b + f5096h + str2);
        }
    }

    public static void f(boolean z10) {
        f5097i = z10;
        boolean z11 = z10;
        f5092c = z11;
        f5093e = z11;
        d = z11;
        f5094f = z11;
        f5095g = z11;
    }

    public static boolean g() {
        return f5097i;
    }

    public static void a(String str) {
        if (f5092c && f5097i) {
            Log.v(f5090a, f5091b + f5096h + str);
        }
    }

    public static void b(boolean z10) {
        f5093e = z10;
    }

    public static void c(boolean z10) {
        d = z10;
    }

    public static void d(boolean z10) {
        f5094f = z10;
    }

    public static void e(boolean z10) {
        f5095g = z10;
    }

    public static boolean f() {
        return f5095g;
    }

    public static void a(String str, String str2) {
        if (f5092c && f5097i) {
            Log.v(str, f5091b + f5096h + str2);
        }
    }

    public static boolean b() {
        return f5092c;
    }

    public static boolean c() {
        return f5093e;
    }

    public static boolean d() {
        return d;
    }

    public static boolean e() {
        return f5094f;
    }

    public static void a(String str, Throwable th) {
        if (f5095g) {
            Log.e(str, th.toString());
        }
    }

    public static void a(boolean z10) {
        f5092c = z10;
    }
}
