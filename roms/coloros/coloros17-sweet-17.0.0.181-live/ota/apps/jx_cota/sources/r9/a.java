package r9;

import android.os.SystemProperties;
import android.util.Log;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f8699a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicBoolean f8700b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile a f8701c;

    public static void a(String str, String str2, Object... objArr) {
        if (f8699a) {
            if (str2 == null) {
                str2 = "";
            } else if (objArr.length > 0) {
                str2 = String.format(str2, objArr);
            }
            Log.d(str, str2);
        }
    }

    public static void b(String str, String str2, Object... objArr) {
        if (f8699a) {
            if (str2 == null) {
                str2 = "";
            } else if (objArr.length > 0) {
                str2 = String.format(str2, objArr);
            }
            Log.e(str, str2);
        }
    }

    public static boolean c() {
        return SystemProperties.getBoolean("persist.sys.assert.panic", false);
    }
}
