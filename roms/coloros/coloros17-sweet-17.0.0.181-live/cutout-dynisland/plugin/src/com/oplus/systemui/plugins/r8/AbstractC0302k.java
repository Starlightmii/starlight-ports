package com.oplus.systemui.plugins.r8;

import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.CompletionHandlerException;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0302k extends C0261id implements Continuation, InterfaceC0172f8 {
    public final CoroutineContext d;

    public AbstractC0302k(CoroutineContext coroutineContext, boolean z) {
        super(z);
        C((InterfaceC0066bd) coroutineContext.get(C0038ad.b));
        this.d = coroutineContext.plus(this);
    }

    @Override // com.oplus.systemui.plugins.r8.C0261id
    public final void B(CompletionHandlerException completionHandlerException) {
        AbstractC0089c8.a(this.d, completionHandlerException);
    }

    @Override // com.oplus.systemui.plugins.r8.C0261id
    public final void J(Object obj) {
        if (!(obj instanceof V6)) {
            Q(obj);
        } else {
            V6 v6 = (V6) obj;
            P(v6.a, V6.b.get(v6) != 0);
        }
    }

    public void P(Throwable th, boolean z) {
    }

    public void Q(Object obj) {
    }

    public final void R(CoroutineStart coroutineStart, AbstractC0302k abstractC0302k, Function2 function2) {
        int iOrdinal = coroutineStart.ordinal();
        if (iOrdinal == 0) {
            fr.N(function2, abstractC0302k, this);
            return;
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                ContinuationKt.startCoroutine(function2, abstractC0302k, this);
                return;
            }
            if (iOrdinal != 3) {
                throw new NoWhenBranchMatchedException();
            }
            Continuation continuationProbeCoroutineCreated = DebugProbesKt.probeCoroutineCreated(this);
            try {
                CoroutineContext coroutineContext = this.d;
                Object objC = kotlinx.coroutines.internal.b.c(coroutineContext, null);
                try {
                    Object objInvoke = ((Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2)).invoke(abstractC0302k, continuationProbeCoroutineCreated);
                    kotlinx.coroutines.internal.b.a(coroutineContext, objC);
                    if (objInvoke != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        continuationProbeCoroutineCreated.resumeWith(objInvoke);
                    }
                } catch (Throwable th) {
                    kotlinx.coroutines.internal.b.a(coroutineContext, objC);
                    throw th;
                }
            } catch (Throwable th2) {
                continuationProbeCoroutineCreated.resumeWith(kotlin.b.a(th2));
            }
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0172f8
    public final CoroutineContext d() {
        return this.d;
    }

    @Override // kotlin.coroutines.Continuation
    public final CoroutineContext getContext() {
        return this.d;
    }

    @Override // com.oplus.systemui.plugins.r8.C0261id
    public final String p() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        Throwable thA = Result.a(obj);
        if (thA != null) {
            obj = new V6(thA, false);
        }
        Object objF = F(obj);
        if (objF == fr.j) {
            return;
        }
        l(objF);
    }
}
