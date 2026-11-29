package xa;

import aa.k;
import aa.l;
import ka.i;
import sa.n;
import ta.m0;
import ta.p;
import ta.u0;
import w9.h;

/* JADX INFO: loaded from: classes.dex */
public final class e extends ca.c implements wa.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final wa.f f10723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f10724b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10725c;
    public k d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public aa.f f10726e;

    public e(wa.f fVar, k kVar) {
        super(b.f10720a, l.f198a);
        this.f10723a = fVar;
        this.f10724b = kVar;
        this.f10725c = ((Number) kVar.j(0, d.f10722a)).intValue();
    }

    public final Object a(aa.f fVar, Object obj) {
        k context = fVar.getContext();
        m0 m0Var = (m0) context.o(p.f9465b);
        if (m0Var != null && !m0Var.b()) {
            throw ((u0) m0Var).p();
        }
        k kVar = this.d;
        if (kVar != context) {
            if (kVar instanceof a) {
                throw new IllegalStateException(sa.f.y("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((a) kVar).f10718a + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
            }
            if (((Number) context.j(0, new n(2, this))).intValue() != this.f10725c) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.f10724b + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.d = context;
        }
        this.f10726e = fVar;
        g.f10728a.getClass();
        Object objEmit = this.f10723a.emit(obj, this);
        if (!i.a(objEmit, ba.a.f2642a)) {
            this.f10726e = null;
        }
        return objEmit;
    }

    @Override // wa.f
    public final Object emit(Object obj, aa.f fVar) {
        try {
            Object objA = a(fVar, obj);
            return objA == ba.a.f2642a ? objA : w9.k.f10214a;
        } catch (Throwable th) {
            this.d = new a(fVar.getContext(), th);
            throw th;
        }
    }

    @Override // ca.a, ca.d
    public final ca.d getCallerFrame() {
        aa.f fVar = this.f10726e;
        if (fVar instanceof ca.d) {
            return (ca.d) fVar;
        }
        return null;
    }

    @Override // ca.c, aa.f
    public final k getContext() {
        k kVar = this.d;
        return kVar == null ? l.f198a : kVar;
    }

    @Override // ca.a
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // ca.a
    public final Object invokeSuspend(Object obj) {
        Throwable thA = h.a(obj);
        if (thA != null) {
            this.d = new a(getContext(), thA);
        }
        aa.f fVar = this.f10726e;
        if (fVar != null) {
            fVar.resumeWith(obj);
        }
        return ba.a.f2642a;
    }
}
