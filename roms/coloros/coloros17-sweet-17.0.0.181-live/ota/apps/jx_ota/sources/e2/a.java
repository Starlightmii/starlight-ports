package e2;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f8629a = Log.isLoggable("COUI", 2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f8630b = Log.isLoggable("COUI", 3);
    public static final boolean c = Log.isLoggable("COUI", 4);
    public static final boolean d = Log.isLoggable("COUI", 5);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f8631e = Log.isLoggable("COUI", 6);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f8632f;

    static {
        Log.isLoggable("COUI", 7);
        f8632f = 4;
    }

    public static void a(String str, String str2) {
        if (f8632f <= 3 || Log.isLoggable(str, 3) || f8630b) {
            Log.d(str, str2);
        }
    }

    public static void b(String str, String str2, boolean z10) {
        if (z10) {
            Log.d(str, str2);
        }
    }

    public static void c(String str, String str2) {
        if (f8632f <= 6 || Log.isLoggable(str, 6) || f8631e) {
            Log.e(str, str2);
        }
    }

    public static void d(String str, String str2) {
        if (f8632f <= 4 || Log.isLoggable(str, 4) || c) {
            Log.i(str, str2);
        }
    }

    public static void e(String str) {
        if (f8632f <= 2 || Log.isLoggable("COUICompProgressIndicator", 2) || f8629a) {
            Log.v("COUICompProgressIndicator", str);
        }
    }

    public static void f(String str, String str2) {
        if (f8632f <= 5 || Log.isLoggable(str, 5) || d) {
            Log.w(str, str2);
        }
    }
}
