package com.oplus.systemui.plugins.r8;

import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutinesInternalError;

/* JADX INFO: loaded from: classes.dex */
public abstract class Q8 extends AbstractRunnableC0410nn {
    public int d;

    public Q8(int i) {
        super(0L, AbstractC0466pn.g);
        this.d = i;
    }

    public abstract void b(Object obj, CancellationException cancellationException);

    public abstract Continuation c();

    public Throwable d(Object obj) {
        V6 v6 = obj instanceof V6 ? (V6) obj : null;
        if (v6 != null) {
            return v6.a;
        }
        return null;
    }

    public Object e(Object obj) {
        return obj;
    }

    public final void f(Throwable th, Throwable th2) throws IllegalAccessException, InvocationTargetException {
        if (th == null && th2 == null) {
            return;
        }
        if (th != null && th2 != null) {
            AbstractC0324kl.f(th, th2);
        }
        if (th == null) {
            th = th2;
        }
        Intrinsics.checkNotNull(th);
        AbstractC0089c8.a(c().getContext(), new CoroutinesInternalError("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object g();

    /* JADX WARN: Code duplicated, block: B:22:0x004c  */
    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, InvocationTargetException {
        Object objA;
        InterfaceC0066bd interfaceC0066bd;
        Object objA2;
        Gb gb = this.c;
        try {
            Continuation continuationC = c();
            Intrinsics.checkNotNull(continuationC, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            O8 o8 = (O8) continuationC;
            Continuation continuation = o8.f;
            Object obj = o8.h;
            CoroutineContext context = continuation.getContext();
            Object objC = kotlinx.coroutines.internal.b.c(context, obj);
            Vo voC = objC != kotlinx.coroutines.internal.b.a ? kotlinx.coroutines.b.c(continuation, context, objC) : null;
            try {
                CoroutineContext context2 = continuation.getContext();
                Object objG = g();
                Throwable thD = d(objG);
                if (thD == null) {
                    int i = this.d;
                    boolean z = true;
                    if (i != 1 && i != 2) {
                        z = false;
                    }
                    if (z) {
                        interfaceC0066bd = (InterfaceC0066bd) context2.get(C0038ad.b);
                    } else {
                        interfaceC0066bd = null;
                    }
                } else {
                    interfaceC0066bd = null;
                }
                if (interfaceC0066bd != null && !interfaceC0066bd.a()) {
                    CancellationException cancellationExceptionU = ((C0261id) interfaceC0066bd).u();
                    b(objG, cancellationExceptionU);
                    continuation.resumeWith(kotlin.b.a(cancellationExceptionU));
                } else if (thD != null) {
                    continuation.resumeWith(kotlin.b.a(thD));
                } else {
                    continuation.resumeWith(e(objG));
                }
                Unit unit = Unit.a;
                if (voC == null || voC.S()) {
                    kotlinx.coroutines.internal.b.a(context, objC);
                }
                try {
                    gb.getClass();
                    objA2 = Unit.a;
                } catch (Throwable th) {
                    objA2 = kotlin.b.a(th);
                }
                f(null, Result.a(objA2));
            } catch (Throwable th2) {
                if (voC == null || voC.S()) {
                    kotlinx.coroutines.internal.b.a(context, objC);
                }
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                gb.getClass();
                objA = Unit.a;
            } catch (Throwable th4) {
                objA = kotlin.b.a(th4);
            }
            f(th3, Result.a(objA));
        }
    }
}
