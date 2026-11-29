package v8;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class f13408a;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("android.os.SystemProperties");
        } catch (ClassNotFoundException e3) {
            d.i("SystemProperty", e3.getMessage() != null ? e3.getMessage() : "findClassError");
            cls = null;
        }
        f13408a = cls;
    }

    public static String a(String str) {
        Class cls = f13408a;
        if (cls == null) {
            return null;
        }
        try {
            return (String) cls.getMethod("get", String.class).invoke(null, str);
        } catch (Throwable th) {
            Log.e("SystemProperty", th.getMessage() != null ? th.getMessage() : "getError");
            return null;
        }
    }

    public static String b(String str) {
        Class cls = f13408a;
        if (cls == null) {
            return "";
        }
        try {
            return (String) cls.getMethod("get", String.class, String.class).invoke(null, str, "");
        } catch (Throwable th) {
            Log.e("SystemProperty", th.getMessage() != null ? th.getMessage() : "getError");
            return "";
        }
    }

    public static boolean c(String str) {
        Class cls = f13408a;
        if (cls == null) {
            return false;
        }
        try {
            return ((Boolean) cls.getMethod("getBoolean", String.class, Boolean.TYPE).invoke(null, str, Boolean.FALSE)).booleanValue();
        } catch (Throwable th) {
            d.i("SystemProperty", th.getMessage() != null ? th.getMessage() : "getBooleanError");
            return false;
        }
    }
}
