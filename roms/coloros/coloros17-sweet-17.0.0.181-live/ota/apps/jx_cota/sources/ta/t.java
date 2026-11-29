package ta;

import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public abstract class t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n1.c f9475c;
    public static final n1.c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final n1.c f9476e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final n1.c f9477f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final n1.c f9478g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n1.c f9473a = new n1.c(9, "RESUME_TOKEN");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n1.c f9474b = new n1.c(9, "CLOSED_EMPTY");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final c0 f9479h = new c0(false);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final c0 f9480i = new c0(true);

    static {
        int i7 = 9;
        f9475c = new n1.c(i7, "COMPLETING_ALREADY");
        d = new n1.c(i7, "COMPLETING_WAITING_CHILDREN");
        f9476e = new n1.c(i7, "COMPLETING_RETRY");
        f9477f = new n1.c(i7, "TOO_LATE_TO_CANCEL");
        f9478g = new n1.c(i7, "SEALED");
    }

    public static final void a(aa.k kVar, CancellationException cancellationException) {
        m0 m0Var = (m0) kVar.o(p.f9465b);
        if (m0Var != null) {
            ((u0) m0Var).e(cancellationException);
        }
    }

    public static final aa.k d(aa.k kVar, aa.k kVar2, boolean z10) {
        Boolean bool = Boolean.FALSE;
        l lVar = l.f9455c;
        boolean zBooleanValue = ((Boolean) kVar.j(bool, lVar)).booleanValue();
        boolean zBooleanValue2 = ((Boolean) kVar2.j(bool, lVar)).booleanValue();
        if (!zBooleanValue && !zBooleanValue2) {
            return kVar.D(kVar2);
        }
        aa.l lVar2 = aa.l.f198a;
        aa.k kVar3 = (aa.k) kVar.j(lVar2, new l(2, 2));
        Object objJ = kVar2;
        if (zBooleanValue2) {
            objJ = kVar2.j(lVar2, l.f9454b);
        }
        return kVar3.D((aa.k) objJ);
    }

    public static final String e(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final d f(aa.f fVar) {
        if (!(fVar instanceof kotlinx.coroutines.internal.e)) {
            return new d(fVar, 1);
        }
        d dVarG = ((kotlinx.coroutines.internal.e) fVar).g();
        if (dVarG != null) {
            if (!dVarG.r()) {
                dVarG = null;
            }
            if (dVarG != null) {
                return dVarG;
            }
        }
        return new d(fVar, 2);
    }

    public static final void g(aa.k kVar, Throwable th) throws IllegalAccessException, InvocationTargetException {
        try {
            if (((ua.b) kVar.o(p.f9464a)) != null) {
                return;
            }
            q.a(kVar, th);
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                x1.d.a(runtimeException, th);
                th = runtimeException;
            }
            q.a(kVar, th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:118:0x00dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x010f A[EDGE_INSN: B:119:0x010f->B:94:0x010f BREAK  A[LOOP:0: B:20:0x002c->B:125:0x002c, LOOP_LABEL: LOOP:0: B:20:0x002c->B:125:0x002c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x00de  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:87:0x0101  */
    /* JADX WARN: Code duplicated, block: B:89:0x0107  */
    /* JADX WARN: Code duplicated, block: B:90:0x0109  */
    /* JADX WARN: Code duplicated, block: B:92:0x010c A[ADDED_TO_REGION] */
    public static b0 h(m0 m0Var, q0 q0Var, int i7) {
        q0 l0Var;
        Throwable thC;
        t0 t0Var;
        kotlinx.coroutines.internal.j jVarJ;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        char c5;
        char c10;
        boolean z10;
        boolean z11 = (i7 & 1) == 0;
        boolean z12 = (i7 & 2) != 0;
        u0 u0Var = (u0) m0Var;
        u0Var.getClass();
        if (z11) {
            l0Var = q0Var instanceof o0 ? (o0) q0Var : null;
            if (l0Var == null) {
                l0Var = new l0(q0Var);
            }
        } else {
            l0Var = q0Var;
        }
        l0Var.d = u0Var;
        loop0: while (true) {
            Object objU = u0Var.u();
            if (objU instanceof c0) {
                c0 c0Var = (c0) objU;
                if (!c0Var.f9431a) {
                    v0 v0Var = new v0();
                    Object i0Var = v0Var;
                    if (!c0Var.f9431a) {
                        i0Var = new i0(v0Var);
                    }
                    u0.f9484a.compareAndSet(u0Var, c0Var, i0Var);
                } else if (u0.f9484a.compareAndSet(u0Var, objU, l0Var)) {
                    break;
                }
            } else {
                if (!(objU instanceof j0)) {
                    if (z12) {
                        j jVar = objU instanceof j ? (j) objU : null;
                        q0Var.invoke(jVar != null ? jVar.f9452a : null);
                    }
                    return w0.f9486a;
                }
                v0 v0VarD = ((j0) objU).d();
                if (v0VarD != null) {
                    b0 b0Var = w0.f9486a;
                    if (!z11 || !(objU instanceof s0)) {
                        thC = null;
                        if (thC != null) {
                            t0Var = new t0(l0Var, u0Var, (j0) objU);
                            do {
                                jVarJ = v0VarD.j();
                                kotlinx.coroutines.internal.j.f6768b.lazySet(l0Var, jVarJ);
                                atomicReferenceFieldUpdater = kotlinx.coroutines.internal.j.f6767a;
                                atomicReferenceFieldUpdater.lazySet(l0Var, v0VarD);
                                t0Var.f6765c = v0VarD;
                                if (!atomicReferenceFieldUpdater.compareAndSet(jVarJ, v0VarD, t0Var)) {
                                    c5 = 0;
                                } else if (t0Var.a(jVarJ) == null) {
                                    c5 = 1;
                                } else {
                                    c5 = 2;
                                }
                                if (c5 != 1) {
                                    break loop0;
                                }
                            } while (c5 != 2);
                        } else {
                            if (z12) {
                                q0Var.invoke(thC);
                            }
                            return b0Var;
                        }
                    } else {
                        synchronized (objU) {
                            try {
                                thC = ((s0) objU).c();
                                if (thC == null || ((q0Var instanceof h) && !((s0) objU).f())) {
                                    t0 t0Var2 = new t0(l0Var, u0Var, (j0) objU);
                                    while (true) {
                                        kotlinx.coroutines.internal.j jVarJ2 = v0VarD.j();
                                        kotlinx.coroutines.internal.j.f6768b.lazySet(l0Var, jVarJ2);
                                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = kotlinx.coroutines.internal.j.f6767a;
                                        atomicReferenceFieldUpdater2.lazySet(l0Var, v0VarD);
                                        t0Var2.f6765c = v0VarD;
                                        if (atomicReferenceFieldUpdater2.compareAndSet(jVarJ2, v0VarD, t0Var2)) {
                                            c10 = t0Var2.a(jVarJ2) == null ? (char) 1 : (char) 2;
                                        } else {
                                            c10 = 0;
                                        }
                                        if (c10 == 1) {
                                            z10 = true;
                                            break;
                                        }
                                        if (c10 == 2) {
                                            z10 = false;
                                            break;
                                        }
                                    }
                                    if (z10) {
                                        if (thC == null) {
                                            return l0Var;
                                        }
                                        b0Var = l0Var;
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (thC != null) {
                            t0Var = new t0(l0Var, u0Var, (j0) objU);
                            do {
                                jVarJ = v0VarD.j();
                                kotlinx.coroutines.internal.j.f6768b.lazySet(l0Var, jVarJ);
                                atomicReferenceFieldUpdater = kotlinx.coroutines.internal.j.f6767a;
                                atomicReferenceFieldUpdater.lazySet(l0Var, v0VarD);
                                t0Var.f6765c = v0VarD;
                                if (!atomicReferenceFieldUpdater.compareAndSet(jVarJ, v0VarD, t0Var)) {
                                    c5 = 0;
                                } else if (t0Var.a(jVarJ) == null) {
                                    c5 = 1;
                                } else {
                                    c5 = 2;
                                }
                                if (c5 != 1) {
                                    break loop0;
                                    break loop0;
                                }
                            } while (c5 != 2);
                        } else {
                            if (z12) {
                                q0Var.invoke(thC);
                            }
                            return b0Var;
                        }
                    }
                } else {
                    if (objU == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    }
                    u0Var.F((q0) objU);
                }
            }
        }
        return l0Var;
    }

    public static a1 i(r rVar, ua.c cVar, ja.p pVar, int i7) {
        aa.k kVar = cVar;
        if ((i7 & 1) != 0) {
            kVar = aa.l.f198a;
        }
        aa.k kVarD = d(rVar.c(), kVar, true);
        kotlinx.coroutines.scheduling.d dVar = a0.f9427a;
        if (kVarD != dVar && kVarD.o(aa.g.f197a) == null) {
            kVarD = kVarD.D(dVar);
        }
        a1 a1Var = new a1(kVarD, true);
        int iC = n.f.c(1);
        if (iC == 0) {
            androidx.appcompat.app.b.o(pVar, a1Var, a1Var);
            return a1Var;
        }
        if (iC != 1) {
            if (iC == 2) {
                x1.j.i(x1.j.c(a1Var, a1Var, pVar)).resumeWith(w9.k.f10214a);
            } else {
                if (iC != 3) {
                    throw new a1.c();
                }
                try {
                    aa.k kVar2 = a1Var.f9426b;
                    Object objF = kotlinx.coroutines.internal.a.f(kVar2, null);
                    try {
                        ka.r.b(2, pVar);
                        Object objInvoke = pVar.invoke(a1Var, a1Var);
                        kotlinx.coroutines.internal.a.a(kVar2, objF);
                        if (objInvoke != ba.a.f2642a) {
                            a1Var.resumeWith(objInvoke);
                            return a1Var;
                        }
                    } catch (Throwable th) {
                        kotlinx.coroutines.internal.a.a(kVar2, objF);
                        throw th;
                    }
                } catch (Throwable th2) {
                    a1Var.resumeWith(ra.i.a(th2));
                }
            }
        }
        return a1Var;
    }

    public static final Object j(Object obj) {
        return obj instanceof j ? ra.i.a(((j) obj).f9452a) : obj;
    }

    public static final void k(d dVar, aa.f fVar, boolean z10) {
        Object objF = dVar.f();
        Throwable thC = dVar.c(objF);
        Object objA = thC != null ? ra.i.a(thC) : dVar.d(objF);
        if (!z10) {
            fVar.resumeWith(objA);
            return;
        }
        kotlinx.coroutines.internal.e eVar = (kotlinx.coroutines.internal.e) fVar;
        ca.c cVar = eVar.f6758e;
        aa.k context = cVar.getContext();
        Object objF2 = kotlinx.coroutines.internal.a.f(context, eVar.f6760g);
        f1 f1VarM = objF2 != kotlinx.coroutines.internal.a.f6753e ? m(cVar, context, objF2) : null;
        try {
            eVar.f6758e.resumeWith(objA);
        } finally {
            if (f1VarM == null || f1VarM.I()) {
                kotlinx.coroutines.internal.a.a(context, objF2);
            }
        }
    }

    public static final String l(aa.f fVar) {
        Object objA;
        if (fVar instanceof kotlinx.coroutines.internal.e) {
            return fVar.toString();
        }
        try {
            objA = fVar + '@' + e(fVar);
        } catch (Throwable th) {
            objA = ra.i.a(th);
        }
        if (w9.h.a(objA) != null) {
            objA = fVar.getClass().getName() + '@' + e(fVar);
        }
        return (String) objA;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [ca.c] */
    /* JADX WARN: Type inference failed for: r2v1, types: [ca.d] */
    /* JADX WARN: Type inference failed for: r2v3, types: [ca.d] */
    public static final f1 m(ca.c cVar, aa.k kVar, Object obj) {
        f1 f1Var = null;
        if (cVar != 0 && kVar.o(g1.f9443a) != null) {
            while (!(cVar instanceof y) && (cVar = cVar.getCallerFrame()) != 0) {
                if (cVar instanceof f1) {
                    f1Var = (f1) cVar;
                    break;
                }
            }
            if (f1Var != null) {
                f1Var.d.set(new w9.f(kVar, obj));
            }
        }
        return f1Var;
    }
}
