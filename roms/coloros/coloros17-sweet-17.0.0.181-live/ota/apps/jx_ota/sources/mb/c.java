package mb;

import android.util.Log;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class f11562a;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("android.os.SystemProperties");
        } catch (ClassNotFoundException e3) {
            String message = e3.getMessage();
            if (message == null) {
                message = "findClassError";
            }
            Log.e("SystemProperty", message);
            cls = null;
        }
        f11562a = cls;
    }

    public static String a(String key) {
        j.g(key, "key");
        Class cls = f11562a;
        if (cls == null) {
            return "";
        }
        try {
            Object objInvoke = cls.getMethod("get", String.class, String.class).invoke(null, key, "");
            j.e(objInvoke, "null cannot be cast to non-null type kotlin.String");
            return (String) objInvoke;
        } catch (Throwable th) {
            String message = th.getMessage();
            if (message == null) {
                message = "getError";
            }
            Log.e("SystemProperty", message);
            return "";
        }
    }
}
