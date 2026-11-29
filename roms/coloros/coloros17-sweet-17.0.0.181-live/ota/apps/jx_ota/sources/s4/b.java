package s4;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f12974b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public w9.a f12975a;

    static {
        b bVar = new b();
        bVar.f12975a = null;
        f12974b = bVar;
    }

    public static w9.a a(Context context) {
        w9.a aVar;
        b bVar = f12974b;
        synchronized (bVar) {
            try {
                if (bVar.f12975a == null) {
                    if (context.getApplicationContext() != null) {
                        context = context.getApplicationContext();
                    }
                    bVar.f12975a = new w9.a(context);
                }
                aVar = bVar.f12975a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }
}
