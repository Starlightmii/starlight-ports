package com.oplus.systemui.plugins.r8;

import kotlin.Unit;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class G8 {
    public static final Object a(long j, ContinuationImpl continuationImpl) {
        if (j <= 0) {
            return Unit.a;
        }
        C5 c5 = new C5(1, IntrinsicsKt.intercepted(continuationImpl));
        c5.o();
        if (j < LongCompanionObject.MAX_VALUE) {
            b(c5.f).p(j, c5);
        }
        Object objN = c5.n();
        if (objN == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuationImpl);
        }
        return objN == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objN : Unit.a;
    }

    public static final F8 b(CoroutineContext coroutineContext) {
        CoroutineContext.Element element = coroutineContext.get(ContinuationInterceptor.Key);
        F8 f8 = element instanceof F8 ? (F8) element : null;
        return f8 == null ? AbstractC0562t8.a : f8;
    }
}
