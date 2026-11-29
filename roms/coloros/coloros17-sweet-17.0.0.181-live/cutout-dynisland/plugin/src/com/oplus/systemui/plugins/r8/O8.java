package com.oplus.systemui.plugins.r8;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.Volatile;

/* JADX INFO: loaded from: classes.dex */
public final class O8 extends Q8 implements CoroutineStackFrame, Continuation {
    public static final AtomicReferenceFieldUpdater i = AtomicReferenceFieldUpdater.newUpdater(O8.class, Object.class, "_reusableCancellableContinuation");

    @Volatile
    private volatile Object _reusableCancellableContinuation;
    public final kotlinx.coroutines.c e;
    public final Continuation f;
    public Object g;
    public final Object h;

    public O8(kotlinx.coroutines.c cVar, Continuation continuation) {
        super(-1);
        this.e = cVar;
        this.f = continuation;
        this.g = fr.f;
        this.h = kotlinx.coroutines.internal.b.b(continuation.getContext());
    }

    @Override // com.oplus.systemui.plugins.r8.Q8
    public final void b(Object obj, CancellationException cancellationException) {
        if (obj instanceof W6) {
            ((W6) obj).getClass();
            throw null;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.Q8
    public final Continuation c() {
        return this;
    }

    @Override // com.oplus.systemui.plugins.r8.Q8
    public final Object g() {
        Object obj = this.g;
        this.g = fr.f;
        return obj;
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public final CoroutineStackFrame getCallerFrame() {
        Continuation continuation = this.f;
        if (continuation instanceof CoroutineStackFrame) {
            return (CoroutineStackFrame) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public final CoroutineContext getContext() {
        return this.f.getContext();
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        Continuation continuation = this.f;
        CoroutineContext context = continuation.getContext();
        Throwable thA = Result.a(obj);
        Object v6 = thA == null ? obj : new V6(thA, false);
        kotlinx.coroutines.c cVar = this.e;
        if (cVar.C()) {
            this.g = v6;
            this.d = 0;
            cVar.A(context, this);
            return;
        }
        U9 u9A = AbstractC0745zn.a();
        if (u9A.c >= 4294967296L) {
            this.g = v6;
            this.d = 0;
            u9A.E(this);
            return;
        }
        u9A.F(true);
        try {
            CoroutineContext context2 = continuation.getContext();
            Object objC = kotlinx.coroutines.internal.b.c(context2, this.h);
            try {
                continuation.resumeWith(obj);
                Unit unit = Unit.a;
                kotlinx.coroutines.internal.b.a(context2, objC);
                while (u9A.H()) {
                }
            } catch (Throwable th) {
                kotlinx.coroutines.internal.b.a(context2, objC);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                f(th2, null);
            } finally {
                u9A.D(true);
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.e + ", " + AbstractC0423o8.L(this.f) + ']';
    }
}
