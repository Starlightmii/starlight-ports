package ta;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public class u0 implements m0, y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f9484a = AtomicReferenceFieldUpdater.newUpdater(u0.class, Object.class, "_state");
    private volatile /* synthetic */ Object _parentHandle;
    private volatile /* synthetic */ Object _state;

    public u0(boolean z10) {
        this._state = z10 ? t.f9480i : t.f9479h;
        this._parentHandle = null;
    }

    public static h A(kotlinx.coroutines.internal.j jVar) {
        while (jVar.l()) {
            jVar = jVar.j();
        }
        while (true) {
            jVar = jVar.i();
            if (!jVar.l()) {
                if (jVar instanceof h) {
                    return (h) jVar;
                }
                if (jVar instanceof v0) {
                    return null;
                }
            }
        }
    }

    public static String G(Object obj) {
        if (!(obj instanceof s0)) {
            if (obj instanceof j0) {
                return ((j0) obj).b() ? "Active" : "New";
            }
            return obj instanceof j ? "Cancelled" : "Completed";
        }
        s0 s0Var = (s0) obj;
        if (s0Var.e()) {
            return "Cancelling";
        }
        return s0Var.f() ? "Completing" : "Active";
    }

    public final void B(v0 v0Var, Throwable th) throws IllegalAccessException, InvocationTargetException {
        a1.c cVar = null;
        for (kotlinx.coroutines.internal.j jVarI = (kotlinx.coroutines.internal.j) v0Var.h(); !ka.i.a(jVarI, v0Var); jVarI = jVarI.i()) {
            if (jVarI instanceof o0) {
                q0 q0Var = (q0) jVarI;
                try {
                    q0Var.p(th);
                } catch (Throwable th2) {
                    if (cVar != null) {
                        x1.d.a(cVar, th2);
                    } else {
                        cVar = new a1.c("Exception in completion handler " + q0Var + " for " + this, th2);
                    }
                }
            }
        }
        if (cVar != null) {
            w(cVar);
        }
        g(th);
    }

    public void C(Object obj) {
    }

    @Override // aa.k
    public final aa.k D(aa.k kVar) {
        return x1.d.y(this, kVar);
    }

    public void E() {
    }

    public final void F(q0 q0Var) {
        v0 v0Var = new v0();
        q0Var.getClass();
        kotlinx.coroutines.internal.j.f6768b.lazySet(v0Var, q0Var);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = kotlinx.coroutines.internal.j.f6767a;
        atomicReferenceFieldUpdater.lazySet(v0Var, q0Var);
        while (q0Var.h() == q0Var) {
            if (atomicReferenceFieldUpdater.compareAndSet(q0Var, q0Var, v0Var)) {
                v0Var.g(q0Var);
                break;
            }
        }
        f9484a.compareAndSet(this, q0Var, q0Var.i());
    }

    public final Object H(Object obj, Object obj2) throws IllegalAccessException, InvocationTargetException {
        if (!(obj instanceof j0)) {
            return t.f9475c;
        }
        if (((obj instanceof c0) || (obj instanceof q0)) && !(obj instanceof h) && !(obj2 instanceof j)) {
            j0 j0Var = (j0) obj;
            if (!f9484a.compareAndSet(this, j0Var, obj2 instanceof j0 ? new k0((j0) obj2) : obj2)) {
                return t.f9476e;
            }
            C(obj2);
            k(j0Var, obj2);
            return obj2;
        }
        j0 j0Var2 = (j0) obj;
        v0 v0VarS = s(j0Var2);
        if (v0VarS == null) {
            return t.f9476e;
        }
        h hVarA = null;
        s0 s0Var = j0Var2 instanceof s0 ? (s0) j0Var2 : null;
        if (s0Var == null) {
            s0Var = new s0(v0VarS, null);
        }
        synchronized (s0Var) {
            if (s0Var.f()) {
                return t.f9475c;
            }
            s0Var.i();
            if (s0Var != j0Var2 && !f9484a.compareAndSet(this, j0Var2, s0Var)) {
                return t.f9476e;
            }
            boolean zE = s0Var.e();
            j jVar = obj2 instanceof j ? (j) obj2 : null;
            if (jVar != null) {
                s0Var.a(jVar.f9452a);
            }
            Throwable thC = s0Var.c();
            if (zE) {
                thC = null;
            }
            if (thC != null) {
                B(v0VarS, thC);
            }
            h hVar = j0Var2 instanceof h ? (h) j0Var2 : null;
            if (hVar == null) {
                v0 v0VarD = j0Var2.d();
                if (v0VarD != null) {
                    hVarA = A(v0VarD);
                }
            } else {
                hVarA = hVar;
            }
            if (hVarA != null) {
                while (t.h(hVarA.f9444e, new r0(this, s0Var, hVarA, obj2), 1) == w0.f9486a) {
                    hVarA = A(hVarA);
                    if (hVarA == null) {
                    }
                }
                return t.d;
            }
            return m(s0Var, obj2);
        }
    }

    public void a(Object obj) {
    }

    @Override // ta.m0
    public boolean b() {
        Object objU = u();
        return (objU instanceof j0) && ((j0) objU).b();
    }

    public void d(Object obj) {
        a(obj);
    }

    public final void e(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new n0(h(), null, this);
        }
        f(cancellationException);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003a A[PHI: r0
      0x003a: PHI (r0v1 java.lang.Object) = (r0v0 java.lang.Object), (r0v10 java.lang.Object) binds: [B:3:0x0008, B:16:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x003e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0052 A[Catch: all -> 0x0066, TRY_LEAVE, TryCatch #0 {all -> 0x0066, blocks: (B:24:0x0049, B:26:0x0052, B:29:0x0058, B:31:0x0061, B:34:0x0068), top: B:75:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0058 A[Catch: all -> 0x0066, TRY_ENTER, TryCatch #0 {all -> 0x0066, blocks: (B:24:0x0049, B:26:0x0052, B:29:0x0058, B:31:0x0061, B:34:0x0068), top: B:75:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0061 A[Catch: all -> 0x0066, TryCatch #0 {all -> 0x0066, blocks: (B:24:0x0049, B:26:0x0052, B:29:0x0058, B:31:0x0061, B:34:0x0068), top: B:75:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0077  */
    /* JADX WARN: Code duplicated, block: B:39:0x007b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0087  */
    /* JADX WARN: Code duplicated, block: B:45:0x008b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x008d  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:72:0x00f2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:73:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:75:0x0049 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x00b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x0048 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x00e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x00af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x009a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x00c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x00c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x0040 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x0040 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x0040 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:20:0x003e, please report this as an issue */
    public final boolean f(Object obj) {
        Throwable thL;
        Object objU;
        Throwable thC;
        n1.c cVar;
        j0 j0Var;
        v0 v0VarS;
        Object objH;
        Object objH2 = t.f9475c;
        if (r()) {
            do {
                Object objU2 = u();
                if (!(objU2 instanceof j0) || ((objU2 instanceof s0) && ((s0) objU2).f())) {
                    objH2 = t.f9475c;
                    break;
                }
                objH2 = H(objU2, new j(l(obj), false));
            } while (objH2 == t.f9476e);
            if (objH2 != t.d) {
                if (objH2 == t.f9475c) {
                    thL = null;
                    while (true) {
                        objU = u();
                        if (objU instanceof s0) {
                            synchronized (objU) {
                                try {
                                    if (((s0) objU).g()) {
                                        cVar = t.f9477f;
                                    } else {
                                        boolean zE = ((s0) objU).e();
                                        if (thL == null) {
                                            thL = l(obj);
                                        }
                                        ((s0) objU).a(thL);
                                        thC = zE ? null : ((s0) objU).c();
                                        if (thC != null) {
                                            B(((s0) objU).f9472a, thC);
                                        }
                                        cVar = t.f9475c;
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        } else if (objU instanceof j0) {
                            if (thL == null) {
                                thL = l(obj);
                            }
                            j0Var = (j0) objU;
                            if (j0Var.b()) {
                                v0VarS = s(j0Var);
                                if (v0VarS == null) {
                                    continue;
                                } else {
                                    if (!f9484a.compareAndSet(this, j0Var, new s0(v0VarS, thL))) {
                                        B(v0VarS, thL);
                                        cVar = t.f9475c;
                                    }
                                }
                            } else {
                                objH = H(objU, new j(thL, false));
                                if (objH != t.f9475c) {
                                    throw new IllegalStateException(("Cannot happen in " + objU).toString());
                                }
                                if (objH != t.f9476e) {
                                    objH2 = objH;
                                    break;
                                }
                            }
                        } else {
                            cVar = t.f9477f;
                        }
                        objH2 = cVar;
                        break;
                    }
                }
                if (objH2 != t.f9475c && objH2 != t.d) {
                    if (objH2 == t.f9477f) {
                        return false;
                    }
                    a(objH2);
                    return true;
                }
            }
        } else {
            if (objH2 == t.f9475c) {
                thL = null;
                while (true) {
                    objU = u();
                    if (objU instanceof s0) {
                        synchronized (objU) {
                            if (((s0) objU).g()) {
                                cVar = t.f9477f;
                            } else {
                                boolean zE2 = ((s0) objU).e();
                                if (thL == null) {
                                    thL = l(obj);
                                }
                                ((s0) objU).a(thL);
                                if (zE2) {
                                }
                                if (thC != null) {
                                    B(((s0) objU).f9472a, thC);
                                }
                                cVar = t.f9475c;
                            }
                        }
                    } else if (objU instanceof j0) {
                        if (thL == null) {
                            thL = l(obj);
                        }
                        j0Var = (j0) objU;
                        if (j0Var.b()) {
                            v0VarS = s(j0Var);
                            if (v0VarS == null) {
                                continue;
                            } else {
                                if (!f9484a.compareAndSet(this, j0Var, new s0(v0VarS, thL))) {
                                    B(v0VarS, thL);
                                    cVar = t.f9475c;
                                }
                            }
                        } else {
                            objH = H(objU, new j(thL, false));
                            if (objH != t.f9475c) {
                                throw new IllegalStateException(("Cannot happen in " + objU).toString());
                            }
                            if (objH != t.f9476e) {
                                objH2 = objH;
                                break;
                            }
                        }
                    } else {
                        cVar = t.f9477f;
                    }
                    objH2 = cVar;
                    break;
                }
            }
            if (objH2 != t.f9475c) {
                if (objH2 == t.f9477f) {
                    return false;
                }
                a(objH2);
                return true;
            }
        }
        return true;
    }

    public final boolean g(Throwable th) {
        if (y()) {
            return true;
        }
        boolean z10 = th instanceof CancellationException;
        g gVar = (g) this._parentHandle;
        if (gVar == null || gVar == w0.f9486a) {
            return z10;
        }
        return gVar.c(th) || z10;
    }

    @Override // aa.i
    public final aa.j getKey() {
        return p.f9465b;
    }

    public String h() {
        return "Job was cancelled";
    }

    public boolean i(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return f(th) && q();
    }

    @Override // aa.k
    public final Object j(Object obj, ja.p pVar) {
        return pVar.invoke(obj, this);
    }

    public final void k(j0 j0Var, Object obj) throws IllegalAccessException, InvocationTargetException {
        g gVar = (g) this._parentHandle;
        if (gVar != null) {
            gVar.a();
            this._parentHandle = w0.f9486a;
        }
        a1.c cVar = null;
        j jVar = obj instanceof j ? (j) obj : null;
        Throwable th = jVar != null ? jVar.f9452a : null;
        if (j0Var instanceof q0) {
            try {
                ((q0) j0Var).p(th);
                return;
            } catch (Throwable th2) {
                w(new a1.c("Exception in completion handler " + j0Var + " for " + this, th2));
                return;
            }
        }
        v0 v0VarD = j0Var.d();
        if (v0VarD != null) {
            for (kotlinx.coroutines.internal.j jVarI = (kotlinx.coroutines.internal.j) v0VarD.h(); !ka.i.a(jVarI, v0VarD); jVarI = jVarI.i()) {
                if (jVarI instanceof q0) {
                    q0 q0Var = (q0) jVarI;
                    try {
                        q0Var.p(th);
                    } catch (Throwable th3) {
                        if (cVar != null) {
                            x1.d.a(cVar, th3);
                        } else {
                            cVar = new a1.c("Exception in completion handler " + q0Var + " for " + this, th3);
                        }
                    }
                }
            }
            if (cVar != null) {
                w(cVar);
            }
        }
    }

    public final Throwable l(Object obj) {
        Throwable thC;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        u0 u0Var = (u0) ((y0) obj);
        Object objU = u0Var.u();
        if (objU instanceof s0) {
            thC = ((s0) objU).c();
        } else if (objU instanceof j) {
            thC = ((j) objU).f9452a;
        } else {
            if (objU instanceof j0) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + objU).toString());
            }
            thC = null;
        }
        CancellationException cancellationException = thC instanceof CancellationException ? (CancellationException) thC : null;
        return cancellationException == null ? new n0("Parent job is ".concat(G(objU)), thC, u0Var) : cancellationException;
    }

    public final Object m(s0 s0Var, Object obj) throws IllegalAccessException, InvocationTargetException {
        Object obj2 = null;
        Throwable n0Var = null;
        j jVar = obj instanceof j ? (j) obj : null;
        Throwable th = jVar != null ? jVar.f9452a : null;
        synchronized (s0Var) {
            s0Var.e();
            ArrayList arrayListH = s0Var.h(th);
            if (!arrayListH.isEmpty()) {
                int size = arrayListH.size();
                int i7 = 0;
                while (i7 < size) {
                    Object obj3 = arrayListH.get(i7);
                    i7++;
                    if (!(((Throwable) obj3) instanceof CancellationException)) {
                        obj2 = obj3;
                        break;
                    }
                }
                n0Var = (Throwable) obj2;
                if (n0Var == null) {
                    n0Var = (Throwable) arrayListH.get(0);
                }
            } else if (s0Var.e()) {
                n0Var = new n0(h(), null, this);
            }
            if (n0Var != null && arrayListH.size() > 1) {
                Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayListH.size()));
                int size2 = arrayListH.size();
                int i10 = 0;
                while (i10 < size2) {
                    Object obj4 = arrayListH.get(i10);
                    i10++;
                    Throwable th2 = (Throwable) obj4;
                    if (th2 != n0Var && th2 != n0Var && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                        x1.d.a(n0Var, th2);
                    }
                }
            }
        }
        if (n0Var != null && n0Var != th) {
            obj = new j(n0Var, false);
        }
        if (n0Var != null && (g(n0Var) || v(n0Var))) {
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            }
            j.f9451b.compareAndSet((j) obj, 0, 1);
        }
        C(obj);
        f9484a.compareAndSet(this, s0Var, obj instanceof j0 ? new k0((j0) obj) : obj);
        k(s0Var, obj);
        return obj;
    }

    @Override // aa.k
    public final aa.k n(aa.j jVar) {
        return x1.d.w(this, jVar);
    }

    @Override // aa.k
    public final aa.i o(aa.j jVar) {
        ka.i.e(jVar, "key");
        if (ka.i.a(p.f9465b, jVar)) {
            return this;
        }
        return null;
    }

    public final CancellationException p() {
        CancellationException n0Var;
        Object objU = u();
        if (!(objU instanceof s0)) {
            if (objU instanceof j0) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (!(objU instanceof j)) {
                return new n0(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            Throwable th = ((j) objU).f9452a;
            n0Var = th instanceof CancellationException ? (CancellationException) th : null;
            return n0Var == null ? new n0(h(), th, this) : n0Var;
        }
        Throwable thC = ((s0) objU).c();
        if (thC == null) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        String strConcat = getClass().getSimpleName().concat(" is cancelling");
        n0Var = thC instanceof CancellationException ? (CancellationException) thC : null;
        if (n0Var == null) {
            if (strConcat == null) {
                strConcat = h();
            }
            n0Var = new n0(strConcat, thC, this);
        }
        return n0Var;
    }

    public boolean q() {
        return true;
    }

    public boolean r() {
        return false;
    }

    public final v0 s(j0 j0Var) {
        v0 v0VarD = j0Var.d();
        if (v0VarD != null) {
            return v0VarD;
        }
        if (j0Var instanceof c0) {
            return new v0();
        }
        if (j0Var instanceof q0) {
            F((q0) j0Var);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + j0Var).toString());
    }

    public final g t() {
        return (g) this._parentHandle;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName() + '{' + G(u()) + '}');
        sb.append('@');
        sb.append(t.e(this));
        return sb.toString();
    }

    public final Object u() {
        while (true) {
            Object obj = this._state;
            if (!(obj instanceof kotlinx.coroutines.internal.o)) {
                return obj;
            }
            ((kotlinx.coroutines.internal.o) obj).a(this);
        }
    }

    public boolean v(Throwable th) {
        return false;
    }

    public void w(a1.c cVar) {
        throw cVar;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0026  */
    public final void x(m0 m0Var) {
        byte b10;
        w0 w0Var = w0.f9486a;
        if (m0Var == null) {
            this._parentHandle = w0Var;
            return;
        }
        u0 u0Var = (u0) m0Var;
        do {
            Object objU = u0Var.u();
            boolean z10 = objU instanceof c0;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f9484a;
            b10 = 0;
            if (z10) {
                if (!((c0) objU).f9431a) {
                    if (atomicReferenceFieldUpdater.compareAndSet(u0Var, objU, t.f9480i)) {
                        u0Var.getClass();
                        b10 = 1;
                    } else {
                        b10 = -1;
                    }
                }
            } else if (objU instanceof i0) {
                if (atomicReferenceFieldUpdater.compareAndSet(u0Var, objU, ((i0) objU).f9450a)) {
                    u0Var.getClass();
                    b10 = 1;
                } else {
                    b10 = -1;
                }
            }
            if (b10 == 0) {
                break;
            }
        } while (b10 != 1);
        g gVar = (g) t.h(u0Var, new h(this), 2);
        this._parentHandle = gVar;
        if (u() instanceof j0) {
            return;
        }
        gVar.a();
        this._parentHandle = w0Var;
    }

    public boolean y() {
        return false;
    }

    public final Object z(Object obj) throws IllegalAccessException, InvocationTargetException {
        Object objH;
        do {
            objH = H(u(), obj);
            if (objH == t.f9475c) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                j jVar = obj instanceof j ? (j) obj : null;
                throw new IllegalStateException(str, jVar != null ? jVar.f9452a : null);
            }
        } while (objH == t.f9476e);
        return objH;
    }
}
