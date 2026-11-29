package w4;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f10031a = Log.isLoggable("COUI", 2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f10032b = Log.isLoggable("COUI", 3);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f10033c = Log.isLoggable("COUI", 4);
    public static final boolean d = Log.isLoggable("COUI", 5);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f10034e = Log.isLoggable("COUI", 6);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f10035f;

    static {
        Log.isLoggable("COUI", 7);
        f10035f = 4;
    }

    public static void a(String str, String str2) {
        if (f10035f <= 3 || Log.isLoggable(str, 3) || f10032b) {
            Log.d(str, str2);
        }
    }

    public static void b(String str, String str2) {
        if (f10035f <= 6 || Log.isLoggable(str, 6) || f10034e) {
            Log.e(str, str2);
        }
    }

    public static void c(String str, String str2) {
        if (f10035f <= 4 || Log.isLoggable(str, 4) || f10033c) {
            Log.i(str, str2);
        }
    }

    public static void d(String str, String str2) {
        if (f10035f <= 2 || Log.isLoggable(str, 2) || f10031a) {
            Log.v(str, str2);
        }
    }

    public static void e(String str, String str2) {
        if (f10035f <= 5 || Log.isLoggable(str, 5) || d) {
            Log.w(str, str2);
        }
    }
}
