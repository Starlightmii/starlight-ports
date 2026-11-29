package ic;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile f f9938f;

    public f(Context context) {
        super(context, "SP_TYPE_ENTERPRISE_PREF", 0);
    }

    public static f v() {
        return f9938f;
    }

    public static void w(Context context) {
        if (f9938f == null) {
            synchronized (f.class) {
                try {
                    if (f9938f == null) {
                        f9938f = new f(context, "SP_TYPE_PREF", 0);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
