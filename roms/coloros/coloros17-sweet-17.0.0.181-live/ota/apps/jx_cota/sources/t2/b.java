package t2;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f9363a;

    static {
        f9363a = c("persist.sys.assert.panic") || c("persist.sys.assert.enable");
    }

    public static void a(String str, String str2) {
        if (f9363a) {
            Log.d("crypto-android-sdk", str + ":" + str2);
        }
    }

    public static void b(String str, String str2) {
        if (f9363a) {
            Log.e("crypto-android-sdk", str + ":" + str2);
        }
    }

    public static boolean c(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            Object objInvoke = cls.getMethod("getBoolean", String.class, Boolean.TYPE).invoke(cls, str, Boolean.FALSE);
            if (objInvoke != null) {
                return ((Boolean) objInvoke).booleanValue();
            }
            return false;
        } catch (Exception e10) {
            e10.printStackTrace();
            return false;
        }
    }

    public static void d(String str, String str2) {
        if (f9363a) {
            Log.w("crypto-android-sdk", str + ":" + str2);
        }
    }
}
