package ne;

import android.util.Log;
import androidx.view.e;
import com.platform.account.net.log.CloudLogLevel;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static CloudLogLevel f11913a = CloudLogLevel.LEVEL_NONE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f11914b = false;

    public static void a(String str, String str2) {
        if (d(CloudLogLevel.LEVEL_ERROR)) {
            Log.e(b(str), str2);
        }
    }

    public static String b(String str) {
        return e.D("CloudNetRequestLog.", str);
    }

    public static void c(String str, String str2) {
        if (d(CloudLogLevel.LEVEL_INFO)) {
            Log.i(b(str), str2);
        }
    }

    public static boolean d(CloudLogLevel cloudLogLevel) {
        if (f11914b) {
            return cloudLogLevel.logLevel >= CloudLogLevel.LEVEL_INFO.logLevel;
        }
        CloudLogLevel cloudLogLevel2 = f11913a;
        return cloudLogLevel2 != null && cloudLogLevel.logLevel >= cloudLogLevel2.logLevel;
    }

    public static void e(String str, String str2) {
        if (d(CloudLogLevel.LEVEL_WARNING)) {
            Log.w(b(str), str2);
        }
    }
}
