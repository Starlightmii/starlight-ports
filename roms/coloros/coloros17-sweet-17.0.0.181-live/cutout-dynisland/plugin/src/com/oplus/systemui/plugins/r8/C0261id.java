package com.oplus.systemui.plugins.r8;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.Volatile;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CompletionHandlerException;
import kotlinx.coroutines.JobCancellationException;
import kotlinx.coroutines.TimeoutCancellationException;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.id, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0261id implements InterfaceC0066bd, InterfaceC0043ai {
    public static final AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(C0261id.class, Object.class, "_state");
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(C0261id.class, Object.class, "_parentHandle");

    @Volatile
    private volatile Object _parentHandle;

    @Volatile
    private volatile Object _state;

    public C0261id(boolean z) {
        this._state = z ? fr.o : fr.n;
    }

    public static C0504r6 H(kotlinx.coroutines.internal.a aVar) {
        while (aVar.h()) {
            kotlinx.coroutines.internal.a aVarD = aVar.d();
            if (aVarD == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = kotlinx.coroutines.internal.a.c;
                Object obj = atomicReferenceFieldUpdater.get(aVar);
                while (true) {
                    aVar = (kotlinx.coroutines.internal.a) obj;
                    if (!aVar.h()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(aVar);
                }
            } else {
                aVar = aVarD;
            }
        }
        while (true) {
            aVar = aVar.g();
            if (!aVar.h()) {
                if (aVar instanceof C0504r6) {
                    return (C0504r6) aVar;
                }
                if (aVar instanceof Yg) {
                    return null;
                }
            }
        }
    }

    public static String N(Object obj) {
        if (!(obj instanceof C0205gd)) {
            if (obj instanceof Cc) {
                return ((Cc) obj).a() ? "Active" : "New";
            }
            return obj instanceof V6 ? "Cancelled" : "Completed";
        }
        C0205gd c0205gd = (C0205gd) obj;
        if (c0205gd.e()) {
            return "Cancelling";
        }
        return c0205gd.f() ? "Completing" : "Active";
    }

    public boolean A(Throwable th) {
        return false;
    }

    public void B(CompletionHandlerException completionHandlerException) {
        throw completionHandlerException;
    }

    public final void C(InterfaceC0066bd interfaceC0066bd) {
        int iM;
        Zg zg = Zg.b;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
        if (interfaceC0066bd == null) {
            atomicReferenceFieldUpdater.set(this, zg);
            return;
        }
        C0261id c0261id = (C0261id) interfaceC0066bd;
        do {
            iM = c0261id.M(c0261id.z());
            if (iM == 0) {
                break;
            }
        } while (iM != 1);
        V8 v8A = Zc.a(c0261id, new C0504r6(this), 2);
        Intrinsics.checkNotNull(v8A, "null cannot be cast to non-null type kotlinx.coroutines.ChildHandle");
        InterfaceC0477q6 interfaceC0477q6 = (InterfaceC0477q6) v8A;
        atomicReferenceFieldUpdater.set(this, interfaceC0477q6);
        if (z() instanceof Cc) {
            return;
        }
        interfaceC0477q6.dispose();
        atomicReferenceFieldUpdater.set(this, zg);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0028 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:89:0x00b8 A[EDGE_INSN: B:89:0x00b8->B:69:0x00b8 BREAK  A[LOOP:0: B:18:0x0028->B:99:0x0028], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x00aa A[SYNTHETIC] */
    public final V8 D(boolean z, boolean z2, Function1 function1) {
        AbstractC0149ed w8;
        Throwable thD;
        if (z) {
            w8 = function1 instanceof AbstractC0094cd ? (AbstractC0094cd) function1 : null;
            if (w8 == null) {
                w8 = new Vc(function1);
            }
        } else {
            w8 = function1 instanceof AbstractC0149ed ? (AbstractC0149ed) function1 : null;
            if (w8 == null) {
                w8 = new W8(1, function1);
            }
        }
        w8.e = this;
        while (true) {
            Object objZ = z();
            if (objZ instanceof N9) {
                N9 n9 = (N9) objZ;
                if (!n9.b) {
                    Yg yg = new Yg();
                    Object bc = yg;
                    if (!n9.b) {
                        bc = new Bc(yg);
                    }
                    b.compareAndSet(this, n9, bc);
                } else if (b.compareAndSet(this, objZ, w8)) {
                    break;
                }
            } else {
                if (!(objZ instanceof Cc)) {
                    if (z2) {
                        V6 v6 = objZ instanceof V6 ? (V6) objZ : null;
                        function1.invoke(v6 != null ? v6.a : null);
                    }
                    return Zg.b;
                }
                Yg ygC = ((Cc) objZ).c();
                if (ygC == null) {
                    Intrinsics.checkNotNull(objZ, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    L((AbstractC0149ed) objZ);
                } else {
                    V8 v8 = Zg.b;
                    if (z && (objZ instanceof C0205gd)) {
                        synchronized (objZ) {
                            try {
                                thD = ((C0205gd) objZ).d();
                                if (thD == null || ((function1 instanceof C0504r6) && !((C0205gd) objZ).f())) {
                                    if (j((Cc) objZ, ygC, w8)) {
                                        if (thD == null) {
                                            return w8;
                                        }
                                        v8 = w8;
                                    }
                                }
                                Unit unit = Unit.a;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (thD != null) {
                            if (z2) {
                                function1.invoke(thD);
                            }
                            return v8;
                        }
                        if (j((Cc) objZ, ygC, w8)) {
                            break;
                            break;
                        }
                    } else {
                        thD = null;
                        if (thD != null) {
                            if (z2) {
                                function1.invoke(thD);
                            }
                            return v8;
                        }
                        if (j((Cc) objZ, ygC, w8)) {
                            break;
                        }
                    }
                }
            }
        }
        return w8;
    }

    public boolean E() {
        return this instanceof C0278j3;
    }

    public final Object F(Object obj) throws IllegalAccessException, InvocationTargetException {
        Object objO;
        do {
            objO = O(z(), obj);
            if (objO == fr.i) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                V6 v6 = obj instanceof V6 ? (V6) obj : null;
                throw new IllegalStateException(str, v6 != null ? v6.a : null);
            }
        } while (objO == fr.k);
        return objO;
    }

    public String G() {
        return getClass().getSimpleName();
    }

    public final void I(Yg yg, Throwable th) throws IllegalAccessException, InvocationTargetException {
        Object objF = yg.f();
        Intrinsics.checkNotNull(objF, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        CompletionHandlerException completionHandlerException = null;
        for (kotlinx.coroutines.internal.a aVarG = (kotlinx.coroutines.internal.a) objF; !Intrinsics.areEqual(aVarG, yg); aVarG = aVarG.g()) {
            if (aVarG instanceof AbstractC0094cd) {
                AbstractC0149ed abstractC0149ed = (AbstractC0149ed) aVarG;
                try {
                    abstractC0149ed.j(th);
                } catch (Throwable th2) {
                    if (completionHandlerException != null) {
                        AbstractC0324kl.f(completionHandlerException, th2);
                    } else {
                        completionHandlerException = new CompletionHandlerException("Exception in completion handler " + abstractC0149ed + " for " + this, th2);
                        Unit unit = Unit.a;
                    }
                }
            }
        }
        if (completionHandlerException != null) {
            B(completionHandlerException);
        }
        o(th);
    }

    public void J(Object obj) {
    }

    public void K() {
    }

    public final void L(AbstractC0149ed abstractC0149ed) {
        Yg yg = new Yg();
        abstractC0149ed.getClass();
        kotlinx.coroutines.internal.a.c.lazySet(yg, abstractC0149ed);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = kotlinx.coroutines.internal.a.b;
        atomicReferenceFieldUpdater.lazySet(yg, abstractC0149ed);
        while (abstractC0149ed.f() == abstractC0149ed) {
            if (atomicReferenceFieldUpdater.compareAndSet(abstractC0149ed, abstractC0149ed, yg)) {
                yg.e(abstractC0149ed);
                break;
            }
        }
        b.compareAndSet(this, abstractC0149ed, abstractC0149ed.g());
    }

    public final int M(Object obj) {
        boolean z = obj instanceof N9;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
        if (z) {
            if (((N9) obj).b) {
                return 0;
            }
            if (!atomicReferenceFieldUpdater.compareAndSet(this, obj, fr.o)) {
                return -1;
            }
            K();
            return 1;
        }
        if (!(obj instanceof Bc)) {
            return 0;
        }
        if (!atomicReferenceFieldUpdater.compareAndSet(this, obj, ((Bc) obj).b)) {
            return -1;
        }
        K();
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [T, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r6v9 */
    public final Object O(Object obj, Object obj2) throws IllegalAccessException, InvocationTargetException {
        if (!(obj instanceof Cc)) {
            return fr.i;
        }
        if (((obj instanceof N9) || (obj instanceof AbstractC0149ed)) && !(obj instanceof C0504r6) && !(obj2 instanceof V6)) {
            Cc cc = (Cc) obj;
            if (!b.compareAndSet(this, cc, obj2 instanceof Cc ? new Dc((Cc) obj2) : obj2)) {
                return fr.k;
            }
            J(obj2);
            r(cc, obj2);
            return obj2;
        }
        Cc cc2 = (Cc) obj;
        Yg ygY = y(cc2);
        if (ygY == null) {
            return fr.k;
        }
        C0504r6 c0504r6H = null;
        C0205gd c0205gd = cc2 instanceof C0205gd ? (C0205gd) cc2 : null;
        if (c0205gd == null) {
            c0205gd = new C0205gd(ygY, null);
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        synchronized (c0205gd) {
            if (c0205gd.f()) {
                return fr.i;
            }
            C0205gd.c.set(c0205gd, 1);
            if (c0205gd != cc2 && !b.compareAndSet(this, cc2, c0205gd)) {
                return fr.k;
            }
            boolean zE = c0205gd.e();
            V6 v6 = obj2 instanceof V6 ? (V6) obj2 : null;
            if (v6 != null) {
                c0205gd.b(v6.a);
            }
            ?? D = !zE ? c0205gd.d() : 0;
            objectRef.element = D;
            Unit unit = Unit.a;
            if (D != 0) {
                I(ygY, D);
            }
            C0504r6 c0504r6 = cc2 instanceof C0504r6 ? (C0504r6) cc2 : null;
            if (c0504r6 == null) {
                Yg ygC = cc2.c();
                if (ygC != null) {
                    c0504r6H = H(ygC);
                }
            } else {
                c0504r6H = c0504r6;
            }
            if (c0504r6H != null) {
                while (Zc.a(c0504r6H.f, new C0177fd(this, c0205gd, c0504r6H, obj2), 1) == Zg.b) {
                    c0504r6H = H(c0504r6H);
                    if (c0504r6H == null) {
                    }
                }
                return fr.j;
            }
            return t(c0205gd, obj2);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0066bd
    public boolean a() {
        Object objZ = z();
        return (objZ instanceof Cc) && ((Cc) objZ).a();
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0066bd, com.oplus.systemui.plugins.r8.InterfaceC0406nj
    public void b(CancellationException cancellationException) throws IllegalAccessException, InvocationTargetException {
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(p(), null, this);
        }
        n(cancellationException);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final Object fold(Object obj, Function2 function2) {
        return CoroutineContext.Element.DefaultImpls.fold(this, obj, function2);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final CoroutineContext.Element get(CoroutineContext.Key key) {
        return CoroutineContext.Element.DefaultImpls.get(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    public final CoroutineContext.Key getKey() {
        return C0038ad.b;
    }

    public final boolean j(Cc cc, Yg yg, AbstractC0149ed abstractC0149ed) {
        char c2;
        C0233hd c0233hd = new C0233hd(abstractC0149ed, this, cc);
        do {
            kotlinx.coroutines.internal.a aVarD = yg.d();
            if (aVarD == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = kotlinx.coroutines.internal.a.c;
                Object obj = atomicReferenceFieldUpdater.get(yg);
                while (true) {
                    aVarD = (kotlinx.coroutines.internal.a) obj;
                    if (!aVarD.h()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(aVarD);
                }
            }
            kotlinx.coroutines.internal.a.c.lazySet(abstractC0149ed, aVarD);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = kotlinx.coroutines.internal.a.b;
            atomicReferenceFieldUpdater2.lazySet(abstractC0149ed, yg);
            c0233hd.c = yg;
            if (atomicReferenceFieldUpdater2.compareAndSet(aVarD, yg, c0233hd)) {
                c2 = c0233hd.a(aVarD) == null ? (char) 1 : (char) 2;
            } else {
                c2 = 0;
            }
            if (c2 == 1) {
                return true;
            }
        } while (c2 != 2);
        return false;
    }

    public void k(Object obj) {
    }

    public void l(Object obj) {
        k(obj);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003a A[PHI: r0
      0x003a: PHI (r0v1 java.lang.Object) = (r0v0 java.lang.Object), (r0v10 java.lang.Object) binds: [B:3:0x0008, B:16:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x003e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0059  */
    /* JADX WARN: Code duplicated, block: B:27:0x005b  */
    /* JADX WARN: Code duplicated, block: B:29:0x005e A[Catch: all -> 0x0076, TRY_LEAVE, TryCatch #0 {all -> 0x0076, blocks: (B:24:0x0049, B:29:0x005e, B:32:0x0064, B:40:0x007e, B:36:0x0071, B:39:0x0078), top: B:81:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0064 A[Catch: all -> 0x0076, TRY_ENTER, TryCatch #0 {all -> 0x0076, blocks: (B:24:0x0049, B:29:0x005e, B:32:0x0064, B:40:0x007e, B:36:0x0071, B:39:0x0078), top: B:81:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0071 A[Catch: all -> 0x0076, TryCatch #0 {all -> 0x0076, blocks: (B:24:0x0049, B:29:0x005e, B:32:0x0064, B:40:0x007e, B:36:0x0071, B:39:0x0078), top: B:81:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0087  */
    /* JADX WARN: Code duplicated, block: B:45:0x008b  */
    /* JADX WARN: Code duplicated, block: B:49:0x0097  */
    /* JADX WARN: Code duplicated, block: B:51:0x009b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x009d  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:78:0x0102 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:79:0x0103  */
    /* JADX WARN: Code duplicated, block: B:81:0x0049 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x00f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x00c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x0048 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x00b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x00bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x00d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x00aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x00d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x0040 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x0040 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x0040 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:20:0x003e, please report this as an issue */
    public final boolean m(Object obj) throws IllegalAccessException, InvocationTargetException {
        Throwable thS;
        Object objZ;
        C0205gd c0205gd;
        boolean z;
        Throwable thD;
        C0248i0 c0248i0;
        Cc cc;
        Yg ygY;
        Object objO;
        Object objO2 = fr.i;
        if (x()) {
            do {
                Object objZ2 = z();
                if (!(objZ2 instanceof Cc) || ((objZ2 instanceof C0205gd) && ((C0205gd) objZ2).f())) {
                    objO2 = fr.i;
                    break;
                }
                objO2 = O(objZ2, new V6(s(obj), false));
            } while (objO2 == fr.k);
            if (objO2 != fr.j) {
                if (objO2 == fr.i) {
                    thS = null;
                    while (true) {
                        objZ = z();
                        if (objZ instanceof C0205gd) {
                            synchronized (objZ) {
                                try {
                                    c0205gd = (C0205gd) objZ;
                                    c0205gd.getClass();
                                    if (C0205gd.e.get(c0205gd) == fr.m) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        c0248i0 = fr.l;
                                    } else {
                                        boolean zE = ((C0205gd) objZ).e();
                                        if (obj == null || !zE) {
                                            if (thS == null) {
                                                thS = s(obj);
                                            }
                                            ((C0205gd) objZ).b(thS);
                                        }
                                        thD = zE ? null : ((C0205gd) objZ).d();
                                        if (thD != null) {
                                            I(((C0205gd) objZ).b, thD);
                                        }
                                        c0248i0 = fr.i;
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        } else if (objZ instanceof Cc) {
                            if (thS == null) {
                                thS = s(obj);
                            }
                            cc = (Cc) objZ;
                            if (cc.a()) {
                                ygY = y(cc);
                                if (ygY == null) {
                                    continue;
                                } else {
                                    if (!b.compareAndSet(this, cc, new C0205gd(ygY, thS))) {
                                        I(ygY, thS);
                                        c0248i0 = fr.i;
                                    }
                                }
                            } else {
                                objO = O(objZ, new V6(thS, false));
                                if (objO != fr.i) {
                                    throw new IllegalStateException(("Cannot happen in " + objZ).toString());
                                }
                                if (objO != fr.k) {
                                    objO2 = objO;
                                    break;
                                }
                            }
                        } else {
                            c0248i0 = fr.l;
                        }
                        objO2 = c0248i0;
                        break;
                    }
                }
                if (objO2 != fr.i && objO2 != fr.j) {
                    if (objO2 == fr.l) {
                        return false;
                    }
                    k(objO2);
                    return true;
                }
            }
        } else {
            if (objO2 == fr.i) {
                thS = null;
                while (true) {
                    objZ = z();
                    if (objZ instanceof C0205gd) {
                        synchronized (objZ) {
                            c0205gd = (C0205gd) objZ;
                            c0205gd.getClass();
                            if (C0205gd.e.get(c0205gd) == fr.m) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                c0248i0 = fr.l;
                            } else {
                                boolean zE2 = ((C0205gd) objZ).e();
                                if (obj == null) {
                                    if (thS == null) {
                                        thS = s(obj);
                                    }
                                    ((C0205gd) objZ).b(thS);
                                } else {
                                    if (thS == null) {
                                        thS = s(obj);
                                    }
                                    ((C0205gd) objZ).b(thS);
                                }
                                if (zE2) {
                                }
                                if (thD != null) {
                                    I(((C0205gd) objZ).b, thD);
                                }
                                c0248i0 = fr.i;
                            }
                        }
                    } else if (objZ instanceof Cc) {
                        if (thS == null) {
                            thS = s(obj);
                        }
                        cc = (Cc) objZ;
                        if (cc.a()) {
                            ygY = y(cc);
                            if (ygY == null) {
                                continue;
                            } else {
                                if (!b.compareAndSet(this, cc, new C0205gd(ygY, thS))) {
                                    I(ygY, thS);
                                    c0248i0 = fr.i;
                                }
                            }
                        } else {
                            objO = O(objZ, new V6(thS, false));
                            if (objO != fr.i) {
                                throw new IllegalStateException(("Cannot happen in " + objZ).toString());
                            }
                            if (objO != fr.k) {
                                objO2 = objO;
                                break;
                            }
                        }
                    } else {
                        c0248i0 = fr.l;
                    }
                    objO2 = c0248i0;
                    break;
                }
            }
            if (objO2 != fr.i) {
                if (objO2 == fr.l) {
                    return false;
                }
                k(objO2);
                return true;
            }
        }
        return true;
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final CoroutineContext minusKey(CoroutineContext.Key key) {
        return CoroutineContext.Element.DefaultImpls.minusKey(this, key);
    }

    public void n(CancellationException cancellationException) throws IllegalAccessException, InvocationTargetException {
        m(cancellationException);
    }

    public final boolean o(Throwable th) {
        if (E()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        InterfaceC0477q6 interfaceC0477q6 = (InterfaceC0477q6) c.get(this);
        if (interfaceC0477q6 == null || interfaceC0477q6 == Zg.b) {
            return z;
        }
        return interfaceC0477q6.b(th) || z;
    }

    public String p() {
        return "Job was cancelled";
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext plus(CoroutineContext coroutineContext) {
        return CoroutineContext.Element.DefaultImpls.plus(this, coroutineContext);
    }

    public boolean q(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return m(th) && w();
    }

    public final void r(Cc cc, Object obj) throws IllegalAccessException, InvocationTargetException {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
        InterfaceC0477q6 interfaceC0477q6 = (InterfaceC0477q6) atomicReferenceFieldUpdater.get(this);
        if (interfaceC0477q6 != null) {
            interfaceC0477q6.dispose();
            atomicReferenceFieldUpdater.set(this, Zg.b);
        }
        CompletionHandlerException completionHandlerException = null;
        V6 v6 = obj instanceof V6 ? (V6) obj : null;
        Throwable th = v6 != null ? v6.a : null;
        if (cc instanceof AbstractC0149ed) {
            try {
                ((AbstractC0149ed) cc).j(th);
                return;
            } catch (Throwable th2) {
                B(new CompletionHandlerException("Exception in completion handler " + cc + " for " + this, th2));
                return;
            }
        }
        Yg ygC = cc.c();
        if (ygC != null) {
            Object objF = ygC.f();
            Intrinsics.checkNotNull(objF, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
            for (kotlinx.coroutines.internal.a aVarG = (kotlinx.coroutines.internal.a) objF; !Intrinsics.areEqual(aVarG, ygC); aVarG = aVarG.g()) {
                if (aVarG instanceof AbstractC0149ed) {
                    AbstractC0149ed abstractC0149ed = (AbstractC0149ed) aVarG;
                    try {
                        abstractC0149ed.j(th);
                    } catch (Throwable th3) {
                        if (completionHandlerException != null) {
                            AbstractC0324kl.f(completionHandlerException, th3);
                        } else {
                            completionHandlerException = new CompletionHandlerException("Exception in completion handler " + abstractC0149ed + " for " + this, th3);
                            Unit unit = Unit.a;
                        }
                    }
                }
            }
            if (completionHandlerException != null) {
                B(completionHandlerException);
            }
        }
    }

    public final Throwable s(Object obj) {
        Throwable thD;
        if (obj == null ? true : obj instanceof Throwable) {
            Throwable th = (Throwable) obj;
            return th == null ? new JobCancellationException(p(), null, this) : th;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
        C0261id c0261id = (C0261id) ((InterfaceC0043ai) obj);
        Object objZ = c0261id.z();
        if (objZ instanceof C0205gd) {
            thD = ((C0205gd) objZ).d();
        } else if (objZ instanceof V6) {
            thD = ((V6) objZ).a;
        } else {
            if (objZ instanceof Cc) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + objZ).toString());
            }
            thD = null;
        }
        CancellationException cancellationException = thD instanceof CancellationException ? (CancellationException) thD : null;
        return cancellationException == null ? new JobCancellationException("Parent job is ".concat(N(objZ)), thD, c0261id) : cancellationException;
    }

    public final Object t(C0205gd c0205gd, Object obj) throws IllegalAccessException, InvocationTargetException {
        Throwable thV;
        V6 v6 = obj instanceof V6 ? (V6) obj : null;
        Throwable th = v6 != null ? v6.a : null;
        synchronized (c0205gd) {
            c0205gd.e();
            ArrayList arrayListG = c0205gd.g(th);
            thV = v(c0205gd, arrayListG);
            if (thV != null && arrayListG.size() > 1) {
                Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayListG.size()));
                int size = arrayListG.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayListG.get(i);
                    i++;
                    Throwable th2 = (Throwable) obj2;
                    if (th2 != thV && th2 != thV && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                        AbstractC0324kl.f(thV, th2);
                    }
                }
            }
        }
        if (thV != null && thV != th) {
            obj = new V6(thV, false);
        }
        if (thV != null && (o(thV) || A(thV))) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            V6 v7 = (V6) obj;
            v7.getClass();
            V6.b.compareAndSet(v7, 0, 1);
        }
        J(obj);
        b.compareAndSet(this, c0205gd, obj instanceof Cc ? new Dc((Cc) obj) : obj);
        r(c0205gd, obj);
        return obj;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(G() + '{' + N(z()) + '}');
        sb.append('@');
        sb.append(AbstractC0423o8.t(this));
        return sb.toString();
    }

    public final CancellationException u() {
        CancellationException jobCancellationException;
        Object objZ = z();
        if (!(objZ instanceof C0205gd)) {
            if (objZ instanceof Cc) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (!(objZ instanceof V6)) {
                return new JobCancellationException(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            Throwable th = ((V6) objZ).a;
            jobCancellationException = th instanceof CancellationException ? (CancellationException) th : null;
            return jobCancellationException == null ? new JobCancellationException(p(), th, this) : jobCancellationException;
        }
        Throwable thD = ((C0205gd) objZ).d();
        if (thD == null) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        String strConcat = getClass().getSimpleName().concat(" is cancelling");
        jobCancellationException = thD instanceof CancellationException ? (CancellationException) thD : null;
        if (jobCancellationException == null) {
            if (strConcat == null) {
                strConcat = p();
            }
            jobCancellationException = new JobCancellationException(strConcat, thD, this);
        }
        return jobCancellationException;
    }

    public final Throwable v(C0205gd c0205gd, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (c0205gd.e()) {
                return new JobCancellationException(p(), null, this);
            }
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        do {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i2);
            i2++;
        } while (((Throwable) obj) instanceof CancellationException);
        Throwable th = (Throwable) obj;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof TimeoutCancellationException) {
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof TimeoutCancellationException)) {
                    obj2 = obj3;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj2;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    public boolean w() {
        return true;
    }

    public boolean x() {
        return false;
    }

    public final Yg y(Cc cc) {
        Yg ygC = cc.c();
        if (ygC != null) {
            return ygC;
        }
        if (cc instanceof N9) {
            return new Yg();
        }
        if (cc instanceof AbstractC0149ed) {
            L((AbstractC0149ed) cc);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + cc).toString());
    }

    public final Object z() {
        while (true) {
            Object obj = b.get(this);
            if (!(obj instanceof AbstractC0655wh)) {
                return obj;
            }
            ((AbstractC0655wh) obj).a(this);
        }
    }
}
