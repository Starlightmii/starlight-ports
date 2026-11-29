package q3;

import android.content.Context;
import u3.g;
import u3.h;
import u3.i;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile c f12637e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x3.a f12638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x3.a f12639b;
    public final t3.b c;
    public final g d;

    public f(x3.a aVar, x3.a aVar2, t3.b bVar, g gVar, i iVar) {
        this.f12638a = aVar;
        this.f12639b = aVar2;
        this.c = bVar;
        this.d = gVar;
        iVar.getClass();
        iVar.f13253a.execute(new h(iVar, 0));
    }

    public static f a() {
        c cVar = f12637e;
        if (cVar != null) {
            return (f) cVar.f12633e.get();
        }
        throw new IllegalStateException("Not initialized!");
    }

    public static void b(Context context) {
        if (f12637e == null) {
            synchronized (f.class) {
                try {
                    if (f12637e == null) {
                        cb.b bVar = new cb.b();
                        context.getClass();
                        bVar.f2889a = context;
                        f12637e = bVar.a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
