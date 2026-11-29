package com.oplus.systemui.plugins.r8;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.g8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0200g8 {
    public static final W7 a(CoroutineContext coroutineContext) {
        if (coroutineContext.get(C0038ad.b) == null) {
            coroutineContext = coroutineContext.plus(new C0122dd());
        }
        return new W7(coroutineContext);
    }

    public static final W7 b() {
        Um um = new Um();
        R8 r8 = R8.a;
        return new W7(CoroutineContext.Element.DefaultImpls.plus(um, Nf.a));
    }

    public static void c(InterfaceC0172f8 interfaceC0172f8) {
        InterfaceC0066bd interfaceC0066bd = (InterfaceC0066bd) interfaceC0172f8.d().get(C0038ad.b);
        if (interfaceC0066bd != null) {
            interfaceC0066bd.b(null);
        } else {
            throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + interfaceC0172f8).toString());
        }
    }

    public static final Object d(Function2 function2, Continuation continuation) throws Throwable {
        C0602uk c0602uk = new C0602uk(continuation, continuation.getContext());
        Object objA = Hc.A(c0602uk, c0602uk, function2);
        if (objA == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objA;
    }
}
