package com.oplus.systemui.plugins.r8;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.p6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0449p6 extends AbstractC0094cd {
    public final C5 f;

    public C0449p6(C5 c5) {
        this.f = c5;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        j((Throwable) obj);
        return Unit.a;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0149ed
    public final void j(Throwable th) {
        C0261id c0261idI = i();
        C5 c5 = this.f;
        c5.getClass();
        CancellationException cancellationExceptionU = c0261idI.u();
        if (c5.s()) {
            Continuation continuation = c5.e;
            Intrinsics.checkNotNull(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            O8 o8 = (O8) continuation;
            o8.getClass();
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = O8.i;
                Object obj = atomicReferenceFieldUpdater.get(o8);
                C0248i0 c0248i0 = fr.g;
                if (Intrinsics.areEqual(obj, c0248i0)) {
                    if (atomicReferenceFieldUpdater.compareAndSet(o8, c0248i0, cancellationExceptionU)) {
                        return;
                    }
                } else {
                    if (obj instanceof Throwable) {
                        return;
                    }
                    if (atomicReferenceFieldUpdater.compareAndSet(o8, obj, null)) {
                        break;
                    }
                }
            }
        }
        c5.k(cancellationExceptionU);
        if (c5.s()) {
            return;
        }
        c5.l();
    }
}
