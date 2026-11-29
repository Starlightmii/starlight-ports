package r8;

import android.util.Log;
import com.oplus.wrapper.os.SystemProperties;

/* JADX INFO: loaded from: classes.dex */
public abstract class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f8555a;

    static {
        try {
            f8555a = SystemProperties.getBoolean("persist.sys.assert.panic", false);
        } catch (Exception e10) {
            d("CotaApplication", e10.getMessage());
        }
    }

    public static void a(String str, String str2) {
        if (f8555a) {
            Log.d("CotaApplication", str + ":" + str2);
        }
    }

    public static void b(String str, String str2) {
        if (f8555a) {
            Log.e("CotaApplication", str + ":" + str2);
        }
    }

    public static void c(String str, String str2) {
        if (f8555a) {
            Log.i("CotaApplication", str + ":" + str2);
        }
    }

    public static void d(String str, String str2) {
        if (f8555a) {
            Log.w("CotaApplication", str + ":" + str2);
        }
    }
}
