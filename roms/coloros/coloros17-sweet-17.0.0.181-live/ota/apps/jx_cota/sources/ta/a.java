package ta;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends u0 implements aa.f, r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final aa.k f9426b;

    public a(aa.k kVar, boolean z10) {
        super(z10);
        x((m0) kVar.o(p.f9465b));
        this.f9426b = kVar.D(this);
    }

    @Override // ta.u0
    public final void C(Object obj) {
        if (obj instanceof j) {
            Throwable th = ((j) obj).f9452a;
        }
    }

    @Override // ta.r
    public final aa.k c() {
        return this.f9426b;
    }

    @Override // aa.f
    public final aa.k getContext() {
        return this.f9426b;
    }

    @Override // ta.u0
    public final String h() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // aa.f
    public final void resumeWith(Object obj) {
        Throwable thA = w9.h.a(obj);
        if (thA != null) {
            obj = new j(thA, false);
        }
        Object objZ = z(obj);
        if (objZ == t.d) {
            return;
        }
        d(objZ);
    }

    @Override // ta.u0
    public final void w(a1.c cVar) throws IllegalAccessException, InvocationTargetException {
        t.g(this.f9426b, cVar);
    }
}
