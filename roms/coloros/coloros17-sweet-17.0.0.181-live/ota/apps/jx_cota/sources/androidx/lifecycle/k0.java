package androidx.lifecycle;

import ta.f1;
import ta.g1;

/* JADX INFO: loaded from: classes.dex */
public final class k0 extends ca.i implements ja.p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f1712c;
    public final /* synthetic */ o d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ja.p f1713e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(o oVar, ja.p pVar, aa.f fVar) {
        super(fVar);
        this.d = oVar;
        this.f1713e = pVar;
    }

    @Override // ca.a
    public final aa.f create(Object obj, aa.f fVar) {
        k0 k0Var = new k0(this.d, this.f1713e, fVar);
        k0Var.f1712c = obj;
        return k0Var;
    }

    @Override // ja.p
    public final Object invoke(Object obj, Object obj2) {
        return ((k0) create((ta.r) obj, (aa.f) obj2)).invokeSuspend(w9.k.f10214a);
    }

    @Override // ca.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objI;
        ba.a aVar = ba.a.f2642a;
        int i7 = this.f1711b;
        if (i7 == 0) {
            ra.i.n(obj);
            ta.r rVar = (ta.r) this.f1712c;
            kotlinx.coroutines.scheduling.d dVar = ta.a0.f9427a;
            ua.c cVar = kotlinx.coroutines.internal.n.f6778a.f9688e;
            j0 j0Var = new j0(this.d, rVar, this.f1713e, null);
            this.f1711b = 1;
            aa.k context = getContext();
            aa.k kVarD = !((Boolean) cVar.j(Boolean.FALSE, ta.l.f9455c)).booleanValue() ? context.D(cVar) : ta.t.d(context, cVar, false);
            ta.m0 m0Var = (ta.m0) kVarD.o(ta.p.f9465b);
            if (m0Var != null && !m0Var.b()) {
                throw ((ta.u0) m0Var).p();
            }
            if (kVarD == context) {
                kotlinx.coroutines.internal.r rVar2 = new kotlinx.coroutines.internal.r(kVarD, this);
                objI = com.bumptech.glide.c.u(rVar2, rVar2, j0Var);
            } else {
                aa.g gVar = aa.g.f197a;
                if (ka.i.a(kVarD.o(gVar), context.o(gVar))) {
                    g1 g1Var = g1.f9443a;
                    f1 f1Var = new f1(kVarD.o(g1Var) == null ? kVarD.D(g1Var) : kVarD, this);
                    f1Var.d = new ThreadLocal();
                    if (!(getContext().o(gVar) instanceof ta.o)) {
                        Object objF = kotlinx.coroutines.internal.a.f(kVarD, null);
                        kotlinx.coroutines.internal.a.a(kVarD, objF);
                        f1Var.d.set(new w9.f(kVarD, objF));
                    }
                    Object objF2 = kotlinx.coroutines.internal.a.f(kVarD, null);
                    try {
                        Object objU = com.bumptech.glide.c.u(f1Var, f1Var, j0Var);
                        kotlinx.coroutines.internal.a.a(kVarD, objF2);
                        objI = objU;
                    } catch (Throwable th) {
                        kotlinx.coroutines.internal.a.a(kVarD, objF2);
                        throw th;
                    }
                } else {
                    ta.y yVar = new ta.y(kVarD, this);
                    androidx.appcompat.app.b.o(j0Var, yVar, yVar);
                    objI = yVar.I();
                }
            }
            if (objI == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ra.i.n(obj);
        }
        return w9.k.f10214a;
    }
}
