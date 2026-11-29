package com.oplus.systemui.plugins.r8;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.Volatile;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletionHandlerException;

/* JADX INFO: loaded from: classes.dex */
public final class C5 extends Q8 implements B5, CoroutineStackFrame, Eq {
    public static final AtomicIntegerFieldUpdater g = AtomicIntegerFieldUpdater.newUpdater(C5.class, "_decisionAndIndex");
    public static final AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(C5.class, Object.class, "_state");
    public static final AtomicReferenceFieldUpdater i = AtomicReferenceFieldUpdater.newUpdater(C5.class, Object.class, "_parentHandle");

    @Volatile
    private volatile int _decisionAndIndex;

    @Volatile
    private volatile Object _parentHandle;

    @Volatile
    private volatile Object _state;
    public final Continuation e;
    public final CoroutineContext f;

    public C5(int i2, Continuation continuation) {
        super(i2);
        this.e = continuation;
        this.f = continuation.getContext();
        this._decisionAndIndex = 536870911;
        this._state = C0415o0.b;
    }

    public static void t(InterfaceC0098ch interfaceC0098ch, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + interfaceC0098ch + ", already has " + obj).toString());
    }

    public static Object x(InterfaceC0098ch interfaceC0098ch, Object obj, int i2, Function1 function1) {
        if (obj instanceof V6) {
            return obj;
        }
        if (i2 != 1 && i2 != 2) {
            return obj;
        }
        if (function1 != null || (interfaceC0098ch instanceof A5)) {
            return new U6(obj, interfaceC0098ch instanceof A5 ? (A5) interfaceC0098ch : null, function1, (CancellationException) null, 16);
        }
        return obj;
    }

    @Override // com.oplus.systemui.plugins.r8.Eq
    public final void a(C0309k6 c0309k6, int i2) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i3;
        do {
            atomicIntegerFieldUpdater = g;
            i3 = atomicIntegerFieldUpdater.get(this);
            if ((i3 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i3, ((i3 >> 29) << 29) + i2));
        r(c0309k6);
    }

    @Override // com.oplus.systemui.plugins.r8.Q8
    public final void b(Object obj, CancellationException cancellationException) {
        CancellationException cancellationException2;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof InterfaceC0098ch) {
                throw new IllegalStateException("Not completed");
            }
            if (obj2 instanceof V6) {
                return;
            }
            if (obj2 instanceof U6) {
                U6 u6 = (U6) obj2;
                if (u6.e != null) {
                    throw new IllegalStateException("Must be called at most once");
                }
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, U6.a(u6, null, cancellationException, 15))) {
                    A5 a5 = u6.b;
                    if (a5 != null) {
                        h(a5, cancellationException);
                    }
                    Function1 function1 = u6.c;
                    if (function1 != null) {
                        i(function1, cancellationException);
                        return;
                    }
                    return;
                }
                cancellationException2 = cancellationException;
            } else {
                cancellationException2 = cancellationException;
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, new U6(obj2, (A5) null, (Function1) null, cancellationException2, 14))) {
                    return;
                }
            }
            cancellationException = cancellationException2;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.Q8
    public final Continuation c() {
        return this.e;
    }

    @Override // com.oplus.systemui.plugins.r8.Q8
    public final Throwable d(Object obj) {
        Throwable thD = super.d(obj);
        if (thD != null) {
            return thD;
        }
        return null;
    }

    @Override // com.oplus.systemui.plugins.r8.Q8
    public final Object e(Object obj) {
        return obj instanceof U6 ? ((U6) obj).a : obj;
    }

    @Override // com.oplus.systemui.plugins.r8.Q8
    public final Object g() {
        return h.get(this);
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public final CoroutineStackFrame getCallerFrame() {
        Continuation continuation = this.e;
        if (continuation instanceof CoroutineStackFrame) {
            return (CoroutineStackFrame) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public final CoroutineContext getContext() {
        return this.f;
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    public final void h(A5 a5, Throwable th) {
        try {
            a5.b(th);
        } catch (Throwable th2) {
            AbstractC0089c8.a(this.f, new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void i(Function1 function1, Throwable th) {
        try {
            function1.invoke(th);
        } catch (Throwable th2) {
            AbstractC0089c8.a(this.f, new CompletionHandlerException("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void j(AbstractC0296jl abstractC0296jl, Throwable th) {
        CoroutineContext coroutineContext = this.f;
        int i2 = g.get(this) & 536870911;
        if (i2 == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            abstractC0296jl.g(i2, coroutineContext);
        } catch (Throwable th2) {
            AbstractC0089c8.a(coroutineContext, new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void k(Throwable th) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj;
        do {
            atomicReferenceFieldUpdater = h;
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof InterfaceC0098ch)) {
                return;
            }
        } while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, new D5(this, th, (obj instanceof A5) || (obj instanceof AbstractC0296jl))));
        InterfaceC0098ch interfaceC0098ch = (InterfaceC0098ch) obj;
        if (interfaceC0098ch instanceof A5) {
            h((A5) obj, th);
        } else if (interfaceC0098ch instanceof AbstractC0296jl) {
            j((AbstractC0296jl) obj, th);
        }
        if (!s()) {
            l();
        }
        m(this.d);
    }

    public final void l() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i;
        V8 v8 = (V8) atomicReferenceFieldUpdater.get(this);
        if (v8 == null) {
            return;
        }
        v8.dispose();
        atomicReferenceFieldUpdater.set(this, Zg.b);
    }

    public final void m(int i2) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i3;
        do {
            atomicIntegerFieldUpdater = g;
            i3 = atomicIntegerFieldUpdater.get(this);
            int i4 = i3 >> 29;
            if (i4 != 0) {
                if (i4 != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                boolean z = i2 == 4;
                Continuation continuation = this.e;
                if (!z && (continuation instanceof O8)) {
                    boolean z2 = i2 == 1 || i2 == 2;
                    int i5 = this.d;
                    if (z2 == (i5 == 1 || i5 == 2)) {
                        kotlinx.coroutines.c cVar = ((O8) continuation).e;
                        CoroutineContext context = ((O8) continuation).f.getContext();
                        if (cVar.C()) {
                            cVar.A(context, this);
                            return;
                        }
                        U9 u9A = AbstractC0745zn.a();
                        if (u9A.c >= 4294967296L) {
                            u9A.E(this);
                            return;
                        }
                        u9A.F(true);
                        try {
                            AbstractC0324kl.K(this, continuation, true);
                            do {
                            } while (u9A.H());
                        } catch (Throwable th) {
                            try {
                                f(th, null);
                            } finally {
                                u9A.D(true);
                            }
                        }
                        return;
                    }
                }
                AbstractC0324kl.K(this, continuation, z);
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i3, 1073741824 + (536870911 & i3)));
    }

    public final Object n() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i2;
        boolean zS = s();
        do {
            atomicIntegerFieldUpdater = g;
            i2 = atomicIntegerFieldUpdater.get(this);
            int i3 = i2 >> 29;
            if (i3 != 0) {
                if (i3 != 2) {
                    throw new IllegalStateException("Already suspended");
                }
                if (zS) {
                    u();
                }
                Object obj = h.get(this);
                if (obj instanceof V6) {
                    throw ((V6) obj).a;
                }
                int i4 = this.d;
                if (i4 == 1 || i4 == 2) {
                    InterfaceC0066bd interfaceC0066bd = (InterfaceC0066bd) this.f.get(C0038ad.b);
                    if (interfaceC0066bd != null && !interfaceC0066bd.a()) {
                        CancellationException cancellationExceptionU = ((C0261id) interfaceC0066bd).u();
                        b(obj, cancellationExceptionU);
                        throw cancellationExceptionU;
                    }
                }
                return e(obj);
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, 536870912 + (536870911 & i2)));
        if (((V8) i.get(this)) == null) {
            p();
        }
        if (zS) {
            u();
        }
        return IntrinsicsKt.getCOROUTINE_SUSPENDED();
    }

    public final void o() {
        V8 v8P = p();
        if (v8P == null || (h.get(this) instanceof InterfaceC0098ch)) {
            return;
        }
        v8P.dispose();
        i.set(this, Zg.b);
    }

    public final V8 p() {
        InterfaceC0066bd interfaceC0066bd = (InterfaceC0066bd) this.f.get(C0038ad.b);
        if (interfaceC0066bd == null) {
            return null;
        }
        V8 v8A = Zc.a(interfaceC0066bd, new C0449p6(this), 2);
        i.compareAndSet(this, null, v8A);
        return v8A;
    }

    public final void q(Function1 function1) {
        r(function1 instanceof A5 ? (A5) function1 : new C0727z5(2, function1));
    }

    public final void r(InterfaceC0098ch interfaceC0098ch) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof C0415o0)) {
                if (obj instanceof A5 ? true : obj instanceof AbstractC0296jl) {
                    t(interfaceC0098ch, obj);
                    throw null;
                }
                if (obj instanceof V6) {
                    V6 v6 = (V6) obj;
                    v6.getClass();
                    if (!V6.b.compareAndSet(v6, 0, 1)) {
                        t(interfaceC0098ch, obj);
                        throw null;
                    }
                    if (obj instanceof D5) {
                        if (obj == null) {
                            v6 = null;
                        }
                        Throwable th = v6 != null ? v6.a : null;
                        if (interfaceC0098ch instanceof A5) {
                            h((A5) interfaceC0098ch, th);
                            return;
                        } else {
                            Intrinsics.checkNotNull(interfaceC0098ch, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                            j((AbstractC0296jl) interfaceC0098ch, th);
                            return;
                        }
                    }
                    return;
                }
                if (obj instanceof U6) {
                    U6 u6 = (U6) obj;
                    if (u6.b != null) {
                        t(interfaceC0098ch, obj);
                        throw null;
                    }
                    if (interfaceC0098ch instanceof AbstractC0296jl) {
                        return;
                    }
                    Intrinsics.checkNotNull(interfaceC0098ch, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    A5 a5 = (A5) interfaceC0098ch;
                    Throwable th2 = u6.e;
                    if (th2 != null) {
                        h(a5, th2);
                        return;
                    } else if (atomicReferenceFieldUpdater.compareAndSet(this, obj, U6.a(u6, a5, null, 29))) {
                        return;
                    }
                } else {
                    if (interfaceC0098ch instanceof AbstractC0296jl) {
                        return;
                    }
                    Intrinsics.checkNotNull(interfaceC0098ch, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj, new U6(obj, (A5) interfaceC0098ch, (Function1) null, (CancellationException) null, 28))) {
                        return;
                    }
                }
            } else if (atomicReferenceFieldUpdater.compareAndSet(this, obj, interfaceC0098ch)) {
                return;
            }
        }
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        Throwable thA = Result.a(obj);
        if (thA != null) {
            obj = new V6(thA, false);
        }
        v(obj, this.d, null);
    }

    public final boolean s() {
        if (this.d != 2) {
            return false;
        }
        Continuation continuation = this.e;
        Intrinsics.checkNotNull(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        O8 o8 = (O8) continuation;
        o8.getClass();
        return O8.i.get(o8) != null;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("CancellableContinuation(");
        sb.append(AbstractC0423o8.L(this.e));
        sb.append("){");
        Object obj = h.get(this);
        if (obj instanceof InterfaceC0098ch) {
            str = "Active";
        } else {
            str = obj instanceof D5 ? "Cancelled" : "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(AbstractC0423o8.t(this));
        return sb.toString();
    }

    public final void u() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        C0248i0 c0248i0;
        Continuation continuation = this.e;
        Throwable th = null;
        O8 o8 = continuation instanceof O8 ? (O8) continuation : null;
        if (o8 != null) {
            do {
                atomicReferenceFieldUpdater = O8.i;
                Object obj = atomicReferenceFieldUpdater.get(o8);
                c0248i0 = fr.g;
                if (obj != c0248i0) {
                    if (!(obj instanceof Throwable)) {
                        throw new IllegalStateException(("Inconsistent state " + obj).toString());
                    }
                    if (!atomicReferenceFieldUpdater.compareAndSet(o8, obj, null)) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    th = (Throwable) obj;
                    break;
                }
            } while (!atomicReferenceFieldUpdater.compareAndSet(o8, c0248i0, this));
            if (th == null) {
                return;
            }
            l();
            k(th);
        }
    }

    public final void v(Object obj, int i2, Function1 function1) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj2;
        do {
            atomicReferenceFieldUpdater = h;
            obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof InterfaceC0098ch)) {
                if (obj2 instanceof D5) {
                    D5 d5 = (D5) obj2;
                    d5.getClass();
                    if (D5.c.compareAndSet(d5, 0, 1)) {
                        if (function1 != null) {
                            i(function1, d5.a);
                            return;
                        }
                        return;
                    }
                }
                throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
            }
        } while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, x((InterfaceC0098ch) obj2, obj, i2, function1)));
        if (!s()) {
            l();
        }
        m(i2);
    }

    public final void w(kotlinx.coroutines.c cVar, Unit unit) {
        Continuation continuation = this.e;
        O8 o8 = continuation instanceof O8 ? (O8) continuation : null;
        v(unit, (o8 != null ? o8.e : null) == cVar ? 4 : this.d, null);
    }

    public final C0248i0 y(Function1 function1, Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj2;
        C0248i0 c0248i0;
        do {
            atomicReferenceFieldUpdater = h;
            obj2 = atomicReferenceFieldUpdater.get(this);
            boolean z = obj2 instanceof InterfaceC0098ch;
            c0248i0 = AbstractC0324kl.e;
            if (!z) {
                boolean z2 = obj2 instanceof U6;
                return null;
            }
        } while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, x((InterfaceC0098ch) obj2, obj, this.d, function1)));
        if (!s()) {
            l();
        }
        return c0248i0;
    }
}
