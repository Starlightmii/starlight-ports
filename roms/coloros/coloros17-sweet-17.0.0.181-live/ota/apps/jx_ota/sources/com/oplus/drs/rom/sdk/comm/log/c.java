package com.oplus.drs.rom.sdk.comm.log;

import android.util.Log;
import java.util.Locale;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile boolean f7716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile boolean f7717b;
    public static volatile a c;

    public static void a(TrackLogger$Level trackLogger$Level, String str, String format, Object[] objArr) {
        if (c == null) {
            return;
        }
        try {
            int i9 = b.f7715a[trackLogger$Level.ordinal()];
            if (i9 == 1) {
                j.g(format, "format");
                return;
            }
            if (i9 == 2) {
                j.g(format, "format");
                return;
            }
            if (i9 == 3) {
                j.g(format, "format");
            } else if (i9 == 4) {
                j.g(format, "format");
            } else {
                if (i9 != 5) {
                    return;
                }
                j.g(format, "format");
            }
        } catch (Throwable unused) {
        }
    }

    public static void b(String str, String str2, Object... objArr) {
        if (f7716a) {
            a(TrackLogger$Level.D, str, str2, objArr);
            Log.d(str, d(str2, objArr), null);
        }
    }

    public static void c(String str, String str2, Throwable th, Object... objArr) {
        a(TrackLogger$Level.E, str, str2, objArr);
        Log.e(str, d(str2, objArr), th);
    }

    public static String d(String str, Object[] objArr) {
        if (str == null) {
            return "";
        }
        if (objArr.length == 0) {
            return str;
        }
        try {
            return String.format(Locale.US, str, objArr);
        } catch (Throwable unused) {
            return str;
        }
    }

    public static void e(String str, String str2, Object... objArr) {
        a(TrackLogger$Level.I, str, str2, objArr);
        Log.i(str, d(str2, objArr), null);
    }

    public static void f(String str, String str2, Object... objArr) {
        if (f7716a) {
            a(TrackLogger$Level.V, str, str2, objArr);
            Log.v(str, d(str2, objArr), null);
        }
    }

    public static void g(String str, String str2, Throwable th, Object... objArr) {
        a(TrackLogger$Level.W, str, str2, objArr);
        Log.w(str, d(str2, objArr), th);
    }
}
