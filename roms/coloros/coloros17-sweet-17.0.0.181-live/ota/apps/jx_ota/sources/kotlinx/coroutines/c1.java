package kotlinx.coroutines;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes2.dex */
public class c1 implements w0, j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f11004a = AtomicReferenceFieldUpdater.newUpdater(c1.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f11005b = AtomicReferenceFieldUpdater.newUpdater(c1.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    public c1(boolean z10) {
        this._state$volatile = z10 ? a0.f10993j : a0.f10992i;
    }

    public static m T(kotlinx.coroutines.internal.h hVar) {
        while (hVar.h()) {
            kotlinx.coroutines.internal.h hVarE = hVar.e();
            if (hVarE == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = kotlinx.coroutines.internal.h.f11169b;
                Object obj = atomicReferenceFieldUpdater.get(hVar);
                while (true) {
                    hVar = (kotlinx.coroutines.internal.h) obj;
                    if (!hVar.h()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(hVar);
                }
            } else {
                hVar = hVarE;
            }
        }
        while (true) {
            hVar = hVar.g();
            if (!hVar.h()) {
                if (hVar instanceof m) {
                    return (m) hVar;
                }
                if (hVar instanceof f1) {
                    return null;
                }
            }
        }
    }

    public static String Z(Object obj) {
        if (!(obj instanceof a1)) {
            if (obj instanceof t0) {
                return ((t0) obj).a() ? "Active" : "New";
            }
            return obj instanceof q ? "Cancelled" : "Completed";
        }
        a1 a1Var = (a1) obj;
        if (a1Var.e()) {
            return "Cancelling";
        }
        return a1.f10994b.get(a1Var) != 0 ? "Completing" : "Active";
    }

    public final boolean A(Object obj) throws IllegalAccessException, InvocationTargetException {
        com.google.gson.internal.b bVar;
        Object objA0 = a0.d;
        if (K()) {
            do {
                Object obj2 = f11004a.get(this);
                if (obj2 instanceof t0) {
                    if (obj2 instanceof a1) {
                        a1 a1Var = (a1) obj2;
                        a1Var.getClass();
                        if (a1.f10994b.get(a1Var) != 0) {
                        }
                    }
                    objA0 = a0(obj2, new q(G(obj), false));
                }
                objA0 = a0.d;
                break;
            } while (objA0 == a0.f10989f);
            if (objA0 == a0.f10988e) {
                return true;
            }
        }
        if (objA0 == a0.d) {
            Throwable thG = null;
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f11004a;
                Object obj3 = atomicReferenceFieldUpdater.get(this);
                if (obj3 instanceof a1) {
                    synchronized (obj3) {
                        try {
                            a1 a1Var2 = (a1) obj3;
                            a1Var2.getClass();
                            if (a1.d.get(a1Var2) == a0.f10991h) {
                                bVar = a0.f10990g;
                            } else {
                                boolean zE = ((a1) obj3).e();
                                if (thG == null) {
                                    thG = G(obj);
                                }
                                ((a1) obj3).b(thG);
                                Throwable thD = zE ? null : ((a1) obj3).d();
                                if (thD != null) {
                                    U(((a1) obj3).f10995a, thD);
                                }
                                bVar = a0.d;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } else if (obj3 instanceof t0) {
                    if (thG == null) {
                        thG = G(obj);
                    }
                    t0 t0Var = (t0) obj3;
                    if (t0Var.a()) {
                        f1 f1VarL = L(t0Var);
                        if (f1VarL != null && atomicReferenceFieldUpdater.compareAndSet(this, t0Var, new a1(f1VarL, thG))) {
                            U(f1VarL, thG);
                            bVar = a0.d;
                        }
                    } else {
                        Object objA1 = a0(obj3, new q(thG, false));
                        if (objA1 == a0.d) {
                            throw new IllegalStateException(("Cannot happen in " + obj3).toString());
                        }
                        if (objA1 != a0.f10989f) {
                            objA0 = objA1;
                            break;
                        }
                    }
                } else {
                    bVar = a0.f10990g;
                }
                objA0 = bVar;
                break;
            }
        }
        if (objA0 != a0.d && objA0 != a0.f10988e) {
            if (objA0 == a0.f10990g) {
                return false;
            }
            y(objA0);
        }
        return true;
    }

    public void B(CancellationException cancellationException) throws IllegalAccessException, InvocationTargetException {
        A(cancellationException);
    }

    public final boolean C(Throwable th) {
        if (Q()) {
            return true;
        }
        boolean z10 = th instanceof CancellationException;
        l lVar = (l) f11005b.get(this);
        if (lVar == null || lVar == h1.f11142a) {
            return z10;
        }
        return lVar.b(th) || z10;
    }

    public String D() {
        return "Job was cancelled";
    }

    public boolean E(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return A(th) && J();
    }

    public final void F(t0 t0Var, Object obj) throws IllegalAccessException, InvocationTargetException {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f11005b;
        l lVar = (l) atomicReferenceFieldUpdater.get(this);
        if (lVar != null) {
            lVar.dispose();
            atomicReferenceFieldUpdater.set(this, h1.f11142a);
        }
        CompletionHandlerException completionHandlerException = null;
        q qVar = obj instanceof q ? (q) obj : null;
        Throwable th = qVar != null ? qVar.f11206a : null;
        if (t0Var instanceof y0) {
            try {
                ((y0) t0Var).k(th);
                return;
            } catch (Throwable th2) {
                N(new CompletionHandlerException("Exception in completion handler " + t0Var + " for " + this, th2));
                return;
            }
        }
        f1 f1VarC = t0Var.c();
        if (f1VarC != null) {
            f1VarC.d(new kotlinx.coroutines.internal.g(1), 1);
            Object obj2 = kotlinx.coroutines.internal.h.f11168a.get(f1VarC);
            kotlin.jvm.internal.j.e(obj2, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
            for (kotlinx.coroutines.internal.h hVarG = (kotlinx.coroutines.internal.h) obj2; !hVarG.equals(f1VarC); hVarG = hVarG.g()) {
                if (hVarG instanceof y0) {
                    try {
                        ((y0) hVarG).k(th);
                    } catch (Throwable th3) {
                        if (completionHandlerException != null) {
                            hg.c.a(completionHandlerException, th3);
                        } else {
                            completionHandlerException = new CompletionHandlerException("Exception in completion handler " + hVarG + " for " + this, th3);
                        }
                    }
                }
            }
            if (completionHandlerException != null) {
                N(completionHandlerException);
            }
        }
    }

    public final Throwable G(Object obj) {
        Throwable thD;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        c1 c1Var = (c1) ((j1) obj);
        Object obj2 = f11004a.get(c1Var);
        if (obj2 instanceof a1) {
            thD = ((a1) obj2).d();
        } else if (obj2 instanceof q) {
            thD = ((q) obj2).f11206a;
        } else {
            if (obj2 instanceof t0) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + obj2).toString());
            }
            thD = null;
        }
        CancellationException jobCancellationException = thD instanceof CancellationException ? (CancellationException) thD : null;
        if (jobCancellationException == null) {
            jobCancellationException = new JobCancellationException("Parent job is ".concat(Z(obj2)), thD, c1Var);
        }
        return jobCancellationException;
    }

    public final Object H(a1 a1Var, Object obj) throws IllegalAccessException, InvocationTargetException {
        Throwable thI;
        q qVar = obj instanceof q ? (q) obj : null;
        Throwable th = qVar != null ? qVar.f11206a : null;
        synchronized (a1Var) {
            a1Var.e();
            ArrayList<Throwable> arrayListF = a1Var.f(th);
            thI = I(a1Var, arrayListF);
            if (thI != null && arrayListF.size() > 1) {
                Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayListF.size()));
                for (Throwable th2 : arrayListF) {
                    if (th2 != thI && th2 != thI && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                        hg.c.a(thI, th2);
                    }
                }
            }
        }
        if (thI != null && thI != th) {
            obj = new q(thI, false);
        }
        if (thI != null && (C(thI) || M(thI))) {
            kotlin.jvm.internal.j.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            q.f11205b.compareAndSet((q) obj, 0, 1);
        }
        V(obj);
        f11004a.compareAndSet(this, a1Var, obj instanceof t0 ? new u0((t0) obj) : obj);
        F(a1Var, obj);
        return obj;
    }

    public final Throwable I(a1 a1Var, ArrayList arrayList) {
        Object next;
        Object obj = null;
        if (arrayList.isEmpty()) {
            if (a1Var.e()) {
                return new JobCancellationException(D(), null, this);
            }
            return null;
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((Throwable) next) instanceof CancellationException);
        Throwable th = (Throwable) next;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof TimeoutCancellationException) {
            for (Object obj2 : arrayList) {
                Throwable th3 = (Throwable) obj2;
                if (th3 != th2 && (th3 instanceof TimeoutCancellationException)) {
                    obj = obj2;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    public boolean J() {
        return true;
    }

    public boolean K() {
        return false;
    }

    public final f1 L(t0 t0Var) {
        f1 f1VarC = t0Var.c();
        if (f1VarC != null) {
            return f1VarC;
        }
        if (t0Var instanceof j0) {
            return new f1();
        }
        if (t0Var instanceof y0) {
            X((y0) t0Var);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + t0Var).toString());
    }

    public boolean M(Throwable th) {
        return false;
    }

    public void N(CompletionHandlerException completionHandlerException) {
        throw completionHandlerException;
    }

    public final void O(w0 w0Var) {
        h1 h1Var = h1.f11142a;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f11005b;
        if (w0Var == null) {
            atomicReferenceFieldUpdater.set(this, h1Var);
            return;
        }
        w0Var.start();
        l lVarT = w0Var.t(this);
        atomicReferenceFieldUpdater.set(this, lVarT);
        if (s()) {
            lVarT.dispose();
            atomicReferenceFieldUpdater.set(this, h1Var);
        }
    }

    public final h0 P(boolean z10, y0 y0Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        h1 h1Var;
        boolean z11;
        boolean zD;
        y0Var.d = this;
        while (true) {
            atomicReferenceFieldUpdater = f11004a;
            Object obj = atomicReferenceFieldUpdater.get(this);
            boolean z12 = obj instanceof j0;
            h1Var = h1.f11142a;
            z11 = true;
            if (!z12) {
                if (!(obj instanceof t0)) {
                    z11 = false;
                    break;
                }
                t0 t0Var = (t0) obj;
                f1 f1VarC = t0Var.c();
                if (f1VarC == null) {
                    kotlin.jvm.internal.j.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    X((y0) obj);
                } else {
                    if (y0Var.j()) {
                        a1 a1Var = t0Var instanceof a1 ? (a1) t0Var : null;
                        Throwable thD = a1Var != null ? a1Var.d() : null;
                        if (thD != null) {
                            if (z10) {
                                y0Var.k(thD);
                            }
                            return h1Var;
                        }
                        zD = f1VarC.d(y0Var, 5);
                    } else {
                        zD = f1VarC.d(y0Var, 1);
                    }
                    if (zD) {
                        break;
                    }
                }
            } else {
                j0 j0Var = (j0) obj;
                if (!j0Var.f11186a) {
                    f1 f1Var = new f1();
                    Object s0Var = f1Var;
                    if (!j0Var.f11186a) {
                        s0Var = new s0(f1Var);
                    }
                    atomicReferenceFieldUpdater.compareAndSet(this, j0Var, s0Var);
                } else if (atomicReferenceFieldUpdater.compareAndSet(this, obj, y0Var)) {
                    break;
                }
            }
        }
        if (z11) {
            return y0Var;
        }
        if (z10) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            q qVar = obj2 instanceof q ? (q) obj2 : null;
            y0Var.k(qVar != null ? qVar.f11206a : null);
        }
        return h1Var;
    }

    public boolean Q() {
        return this instanceof c;
    }

    public final Object R(Object obj) throws IllegalAccessException, InvocationTargetException {
        Object objA0;
        do {
            objA0 = a0(f11004a.get(this), obj);
            if (objA0 == a0.d) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                q qVar = obj instanceof q ? (q) obj : null;
                throw new IllegalStateException(str, qVar != null ? qVar.f11206a : null);
            }
        } while (objA0 == a0.f10989f);
        return objA0;
    }

    public String S() {
        return getClass().getSimpleName();
    }

    public final void U(f1 f1Var, Throwable th) throws IllegalAccessException, InvocationTargetException {
        f1Var.d(new kotlinx.coroutines.internal.g(4), 4);
        Object obj = kotlinx.coroutines.internal.h.f11168a.get(f1Var);
        kotlin.jvm.internal.j.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        CompletionHandlerException completionHandlerException = null;
        for (kotlinx.coroutines.internal.h hVarG = (kotlinx.coroutines.internal.h) obj; !hVarG.equals(f1Var); hVarG = hVarG.g()) {
            if ((hVarG instanceof y0) && ((y0) hVarG).j()) {
                try {
                    ((y0) hVarG).k(th);
                } catch (Throwable th2) {
                    if (completionHandlerException != null) {
                        hg.c.a(completionHandlerException, th2);
                    } else {
                        completionHandlerException = new CompletionHandlerException("Exception in completion handler " + hVarG + " for " + this, th2);
                    }
                }
            }
        }
        if (completionHandlerException != null) {
            N(completionHandlerException);
        }
        C(th);
    }

    public void V(Object obj) {
    }

    public void W() {
    }

    public final void X(y0 y0Var) {
        f1 f1Var = new f1();
        y0Var.getClass();
        kotlinx.coroutines.internal.h.f11169b.set(f1Var, y0Var);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = kotlinx.coroutines.internal.h.f11168a;
        atomicReferenceFieldUpdater.set(f1Var, y0Var);
        while (atomicReferenceFieldUpdater.get(y0Var) == y0Var) {
            if (atomicReferenceFieldUpdater.compareAndSet(y0Var, y0Var, f1Var)) {
                f1Var.f(y0Var);
                break;
            }
        }
        f11004a.compareAndSet(this, y0Var, y0Var.g());
    }

    public final int Y(Object obj) {
        boolean z10 = obj instanceof j0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f11004a;
        if (z10) {
            if (((j0) obj).f11186a) {
                return 0;
            }
            if (!atomicReferenceFieldUpdater.compareAndSet(this, obj, a0.f10993j)) {
                return -1;
            }
            W();
            return 1;
        }
        if (!(obj instanceof s0)) {
            return 0;
        }
        if (!atomicReferenceFieldUpdater.compareAndSet(this, obj, ((s0) obj).f11210a)) {
            return -1;
        }
        W();
        return 1;
    }

    @Override // kotlinx.coroutines.w0
    public boolean a() {
        Object obj = f11004a.get(this);
        return (obj instanceof t0) && ((t0) obj).a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v3 */
    public final Object a0(Object obj, Object obj2) throws IllegalAccessException, InvocationTargetException {
        if (!(obj instanceof t0)) {
            return a0.d;
        }
        if (((obj instanceof j0) || (obj instanceof y0)) && !(obj instanceof m) && !(obj2 instanceof q)) {
            t0 t0Var = (t0) obj;
            if (!f11004a.compareAndSet(this, t0Var, obj2 instanceof t0 ? new u0((t0) obj2) : obj2)) {
                return a0.f10989f;
            }
            V(obj2);
            F(t0Var, obj2);
            return obj2;
        }
        t0 t0Var2 = (t0) obj;
        f1 f1VarL = L(t0Var2);
        if (f1VarL == null) {
            return a0.f10989f;
        }
        a1 a1Var = t0Var2 instanceof a1 ? (a1) t0Var2 : null;
        if (a1Var == null) {
            a1Var = new a1(f1VarL, null);
        }
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        synchronized (a1Var) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = a1.f10994b;
            if (atomicIntegerFieldUpdater.get(a1Var) != 0) {
                return a0.d;
            }
            atomicIntegerFieldUpdater.set(a1Var, 1);
            if (a1Var != t0Var2 && !f11004a.compareAndSet(this, t0Var2, a1Var)) {
                return a0.f10989f;
            }
            boolean zE = a1Var.e();
            q qVar = obj2 instanceof q ? (q) obj2 : null;
            if (qVar != null) {
                a1Var.b(qVar.f11206a);
            }
            ?? D = zE ? 0 : a1Var.d();
            ref$ObjectRef.element = D;
            if (D != 0) {
                U(f1VarL, D);
            }
            m mVarT = T(f1VarL);
            if (mVarT != null && b0(a1Var, mVarT, obj2)) {
                return a0.f10988e;
            }
            f1VarL.d(new kotlinx.coroutines.internal.g(2), 2);
            m mVarT2 = T(f1VarL);
            return (mVarT2 == null || !b0(a1Var, mVarT2, obj2)) ? H(a1Var, obj2) : a0.f10988e;
        }
    }

    @Override // kotlinx.coroutines.w0
    public void b(CancellationException cancellationException) throws IllegalAccessException, InvocationTargetException {
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(D(), null, this);
        }
        B(cancellationException);
    }

    public final boolean b0(a1 a1Var, m mVar, Object obj) {
        while (mVar.f11189e.P(false, new z0(this, a1Var, mVar, obj)) == h1.f11142a) {
            mVar = T(mVar);
            if (mVar == null) {
                return false;
            }
        }
        return true;
    }

    @Override // kotlinx.coroutines.w0
    public final h0 c(boolean z10, boolean z11, sf.b bVar) {
        return P(z11, z10 ? new v0(bVar) : new i0(bVar, 1));
    }

    @Override // kotlin.coroutines.i
    public final Object fold(Object obj, sf.c operation) {
        kotlin.jvm.internal.j.g(operation, "operation");
        return operation.invoke(obj, this);
    }

    @Override // kotlin.coroutines.i
    public final kotlin.coroutines.g get(kotlin.coroutines.h hVar) {
        return kotlin.coroutines.f.a(this, hVar);
    }

    @Override // kotlin.coroutines.g
    public final kotlin.coroutines.h getKey() {
        return v.f11258b;
    }

    @Override // kotlinx.coroutines.w0
    public final Object i(kotlin.coroutines.c cVar) {
        boolean z10;
        while (true) {
            Object obj = f11004a.get(this);
            if (!(obj instanceof t0)) {
                z10 = false;
                break;
            }
            if (Y(obj) >= 0) {
                z10 = true;
                break;
            }
        }
        kotlin.n nVar = kotlin.n.f10928a;
        if (!z10) {
            a0.g(cVar.getContext());
            return nVar;
        }
        i iVar = new i(1, v6.a.A(cVar));
        iVar.v();
        iVar.y(new e(a0.n(this, new k(iVar, 1)), 1));
        Object objU = iVar.u();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (objU != coroutineSingletons) {
            objU = nVar;
        }
        return objU == coroutineSingletons ? objU : nVar;
    }

    @Override // kotlinx.coroutines.w0
    public final boolean isCancelled() {
        Object obj = f11004a.get(this);
        return (obj instanceof q) || ((obj instanceof a1) && ((a1) obj).e());
    }

    @Override // kotlin.coroutines.i
    public final kotlin.coroutines.i minusKey(kotlin.coroutines.h hVar) {
        return kotlin.coroutines.f.b(this, hVar);
    }

    @Override // kotlin.coroutines.i
    public final kotlin.coroutines.i plus(kotlin.coroutines.i iVar) {
        return kotlin.coroutines.f.c(iVar, this);
    }

    @Override // kotlinx.coroutines.w0
    public final CancellationException q() {
        CancellationException cancellationException;
        Object obj = f11004a.get(this);
        if (!(obj instanceof a1)) {
            if (obj instanceof t0) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (!(obj instanceof q)) {
                return new JobCancellationException(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            Throwable th = ((q) obj).f11206a;
            cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
            return cancellationException == null ? new JobCancellationException(D(), th, this) : cancellationException;
        }
        Throwable thD = ((a1) obj).d();
        if (thD == null) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        String strConcat = getClass().getSimpleName().concat(" is cancelling");
        cancellationException = thD instanceof CancellationException ? (CancellationException) thD : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        if (strConcat == null) {
            strConcat = D();
        }
        return new JobCancellationException(strConcat, thD, this);
    }

    @Override // kotlinx.coroutines.w0
    public final boolean s() {
        return !(f11004a.get(this) instanceof t0);
    }

    @Override // kotlinx.coroutines.w0
    public final boolean start() {
        int iY;
        do {
            iY = Y(f11004a.get(this));
            if (iY == 0) {
                return false;
            }
        } while (iY != 1);
        return true;
    }

    @Override // kotlinx.coroutines.w0
    public final l t(c1 c1Var) {
        m mVar = new m(c1Var);
        mVar.d = this;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f11004a;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof j0) {
                j0 j0Var = (j0) obj;
                if (!j0Var.f11186a) {
                    f1 f1Var = new f1();
                    Object s0Var = f1Var;
                    if (!j0Var.f11186a) {
                        s0Var = new s0(f1Var);
                    }
                    atomicReferenceFieldUpdater.compareAndSet(this, j0Var, s0Var);
                } else if (atomicReferenceFieldUpdater.compareAndSet(this, obj, mVar)) {
                    break;
                }
            } else {
                boolean z10 = obj instanceof t0;
                h1 h1Var = h1.f11142a;
                Throwable thD = null;
                if (!z10) {
                    Object obj2 = atomicReferenceFieldUpdater.get(this);
                    q qVar = obj2 instanceof q ? (q) obj2 : null;
                    mVar.k(qVar != null ? qVar.f11206a : null);
                    return h1Var;
                }
                f1 f1VarC = ((t0) obj).c();
                if (f1VarC != null) {
                    if (f1VarC.d(mVar, 7)) {
                        break;
                    }
                    boolean zD = f1VarC.d(mVar, 3);
                    Object obj3 = atomicReferenceFieldUpdater.get(this);
                    if (obj3 instanceof a1) {
                        thD = ((a1) obj3).d();
                    } else {
                        q qVar2 = obj3 instanceof q ? (q) obj3 : null;
                        if (qVar2 != null) {
                            thD = qVar2.f11206a;
                        }
                    }
                    mVar.k(thD);
                    if (zD) {
                        break;
                    }
                    return h1Var;
                }
                kotlin.jvm.internal.j.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                X((y0) obj);
            }
        }
        return mVar;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(S() + '{' + Z(f11004a.get(this)) + '}');
        sb2.append('@');
        sb2.append(a0.j(this));
        return sb2.toString();
    }

    public void y(Object obj) {
    }

    public void z(Object obj) {
        y(obj);
    }
}
