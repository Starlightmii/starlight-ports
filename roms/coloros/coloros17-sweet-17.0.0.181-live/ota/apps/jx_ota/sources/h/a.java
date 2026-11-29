package h;

import u4.d;

/* JADX INFO: loaded from: classes.dex */
public final class a extends d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static volatile a f9357j;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public b f9358i;

    public static a f0() {
        if (f9357j != null) {
            return f9357j;
        }
        synchronized (a.class) {
            try {
                if (f9357j == null) {
                    a aVar = new a();
                    aVar.f9358i = new b();
                    f9357j = aVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f9357j;
    }
}
