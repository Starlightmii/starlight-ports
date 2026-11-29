package fc;

import android.content.Context;
import com.google.android.managementapi.oemsystemupdate.OemSystemUpdateClient;
import n8.h;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f8913a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile OemSystemUpdateClient f8914b;

    public static OemSystemUpdateClient a() {
        OemSystemUpdateClient oemSystemUpdateClient;
        synchronized (f8913a) {
            oemSystemUpdateClient = f8914b;
        }
        return oemSystemUpdateClient;
    }

    public static boolean b(Context context) {
        if (context != null && h.I()) {
            return c.a(context);
        }
        return false;
    }
}
