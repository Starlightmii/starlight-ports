package com.oplus.systemui.plugins.r8;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes2.dex */
public final class Vo extends C0602uk {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public Vo(CoroutineContext coroutineContext, ContinuationImpl continuationImpl) {
        Wo wo = Wo.b;
        super(continuationImpl, coroutineContext.get(wo) == null ? coroutineContext.plus(wo) : coroutineContext);
        this.f = new ThreadLocal();
        if (continuationImpl.getContext().get(ContinuationInterceptor.Key) instanceof kotlinx.coroutines.c) {
            return;
        }
        Object objC = kotlinx.coroutines.internal.b.c(coroutineContext, null);
        kotlinx.coroutines.internal.b.a(coroutineContext, objC);
        T(coroutineContext, objC);
    }

    public final boolean S() {
        boolean z = this.threadLocalIsSet && this.f.get() == null;
        this.f.remove();
        return !z;
    }

    public final void T(CoroutineContext coroutineContext, Object obj) {
        this.threadLocalIsSet = true;
        this.f.set(new Pair(coroutineContext, obj));
    }

    @Override // com.oplus.systemui.plugins.r8.C0602uk, com.oplus.systemui.plugins.r8.C0261id
    public final void l(Object obj) {
        if (this.threadLocalIsSet) {
            Pair pair = (Pair) this.f.get();
            if (pair != null) {
                kotlinx.coroutines.internal.b.a((CoroutineContext) pair.a(), pair.b());
            }
            this.f.remove();
        }
        Object objH = AbstractC0324kl.H(obj);
        Continuation continuation = this.e;
        CoroutineContext context = continuation.getContext();
        Object objC = kotlinx.coroutines.internal.b.c(context, null);
        Vo voC = objC != kotlinx.coroutines.internal.b.a ? kotlinx.coroutines.b.c(continuation, context, objC) : null;
        try {
            this.e.resumeWith(objH);
            Unit unit = Unit.a;
        } finally {
            if (voC == null || voC.S()) {
                kotlinx.coroutines.internal.b.a(context, objC);
            }
        }
    }
}
