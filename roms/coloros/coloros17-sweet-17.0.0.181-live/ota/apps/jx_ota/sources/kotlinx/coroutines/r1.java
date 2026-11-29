package kotlinx.coroutines;

import kotlin.Pair;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes2.dex */
public final class r1 extends kotlinx.coroutines.internal.p {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ThreadLocal f11209e;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public r1(kotlin.coroutines.i iVar, SuspendLambda suspendLambda) {
        s1 s1Var = s1.f11211a;
        super(suspendLambda, iVar.get(s1Var) == null ? iVar.plus(s1Var) : iVar);
        this.f11209e = new ThreadLocal();
        if (suspendLambda.getContext().get(kotlin.coroutines.d.f10886a) instanceof u) {
            return;
        }
        Object objN = kotlinx.coroutines.internal.a.n(iVar, null);
        kotlinx.coroutines.internal.a.i(iVar, objN);
        f0(iVar, objN);
    }

    public final boolean e0() {
        boolean z10 = this.threadLocalIsSet && this.f11209e.get() == null;
        this.f11209e.remove();
        return !z10;
    }

    public final void f0(kotlin.coroutines.i iVar, Object obj) {
        this.threadLocalIsSet = true;
        this.f11209e.set(new Pair(iVar, obj));
    }

    @Override // kotlinx.coroutines.internal.p, kotlinx.coroutines.c1
    public final void z(Object obj) {
        if (this.threadLocalIsSet) {
            Pair pair = (Pair) this.f11209e.get();
            if (pair != null) {
                kotlinx.coroutines.internal.a.i((kotlin.coroutines.i) pair.component1(), pair.component2());
            }
            this.f11209e.remove();
        }
        Object objR = a0.r(obj);
        kotlin.coroutines.c cVar = this.d;
        kotlin.coroutines.i context = cVar.getContext();
        Object objN = kotlinx.coroutines.internal.a.n(context, null);
        r1 r1VarW = objN != kotlinx.coroutines.internal.a.d ? a0.w(cVar, context, objN) : null;
        try {
            this.d.resumeWith(objR);
        } finally {
            if (r1VarW == null || r1VarW.e0()) {
                kotlinx.coroutines.internal.a.i(context, objN);
            }
        }
    }
}
