package com.oplus.systemui.plugins.r8;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ClosedReceiveChannelException;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.p3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0446p3 implements Eq {
    public Object b = AbstractC0474q3.p;
    public C5 c;
    public final /* synthetic */ kotlinx.coroutines.channels.a d;

    public C0446p3(kotlinx.coroutines.channels.a aVar) {
        this.d = aVar;
    }

    @Override // com.oplus.systemui.plugins.r8.Eq
    public final void a(C0309k6 c0309k6, int i) {
        C5 c5 = this.c;
        if (c5 != null) {
            c5.a(c0309k6, i);
        }
    }

    public final Object b(ContinuationImpl continuationImpl) throws Throwable {
        C0309k6 c0309k6Q;
        Boolean boolBoxBoolean;
        int i;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = kotlinx.coroutines.channels.a.i;
        kotlinx.coroutines.channels.a aVar = this.d;
        C0309k6 c0309k6 = (C0309k6) atomicReferenceFieldUpdater.get(aVar);
        while (!aVar.w()) {
            long andIncrement = kotlinx.coroutines.channels.a.e.getAndIncrement(aVar);
            long j = AbstractC0474q3.b;
            long j2 = andIncrement / j;
            int i2 = (int) (andIncrement % j);
            if (c0309k6.d != j2) {
                c0309k6Q = aVar.q(j2, c0309k6);
                if (c0309k6Q == null) {
                    continue;
                }
            } else {
                c0309k6Q = c0309k6;
            }
            Object objG = aVar.G(c0309k6Q, i2, andIncrement, null);
            C0248i0 c0248i0 = AbstractC0474q3.m;
            if (objG == c0248i0) {
                throw new IllegalStateException("unreachable");
            }
            C0248i0 c0248i1 = AbstractC0474q3.o;
            if (objG != c0248i1) {
                if (objG != AbstractC0474q3.n) {
                    c0309k6Q.a();
                    this.b = objG;
                    return Boxing.boxBoolean(true);
                }
                kotlinx.coroutines.channels.a aVar2 = this.d;
                C5 c5T = AbstractC0324kl.t(IntrinsicsKt.intercepted(continuationImpl));
                try {
                    this.c = c5T;
                    Object objG2 = aVar2.G(c0309k6Q, i2, andIncrement, this);
                    if (objG2 != c0248i0) {
                        if (objG2 == c0248i1) {
                            if (andIncrement < aVar2.t()) {
                                c0309k6Q.a();
                            }
                            C0309k6 c0309k7 = (C0309k6) kotlinx.coroutines.channels.a.i.get(aVar2);
                            while (true) {
                                if (aVar2.w()) {
                                    C5 c5 = this.c;
                                    Intrinsics.checkNotNull(c5);
                                    this.c = null;
                                    this.b = AbstractC0474q3.l;
                                    Throwable thR = aVar.r();
                                    if (thR != null) {
                                        c5.resumeWith(kotlin.b.a(thR));
                                        break;
                                    }
                                    c5.resumeWith(Boolean.FALSE);
                                    break;
                                }
                                long andIncrement2 = kotlinx.coroutines.channels.a.e.getAndIncrement(aVar2);
                                long j3 = AbstractC0474q3.b;
                                long j4 = andIncrement2 / j3;
                                int i3 = (int) (andIncrement2 % j3);
                                if (c0309k7.d != j4) {
                                    C0309k6 c0309k6Q2 = aVar2.q(j4, c0309k7);
                                    if (c0309k6Q2 != null) {
                                        c0309k7 = c0309k6Q2;
                                    }
                                }
                                Object objG3 = aVar2.G(c0309k7, i3, andIncrement2, this);
                                if (objG3 == AbstractC0474q3.m) {
                                    a(c0309k7, i3);
                                    break;
                                }
                                if (objG3 == AbstractC0474q3.o) {
                                    if (andIncrement2 < aVar2.t()) {
                                        c0309k7.a();
                                    }
                                } else {
                                    if (objG3 == AbstractC0474q3.n) {
                                        throw new IllegalStateException("unexpected");
                                    }
                                    c0309k7.a();
                                    this.b = objG3;
                                    this.c = null;
                                    boolBoxBoolean = Boxing.boxBoolean(true);
                                    i = c5T.d;
                                }
                            }
                        } else {
                            c0309k6Q.a();
                            this.b = objG2;
                            this.c = null;
                            boolBoxBoolean = Boxing.boxBoolean(true);
                            i = c5T.d;
                        }
                        c5T.v(boolBoxBoolean, i, null);
                        break;
                    }
                    a(c0309k6Q, i2);
                    Object objN = c5T.n();
                    if (objN == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(continuationImpl);
                    }
                    return objN;
                } catch (Throwable th) {
                    c5T.u();
                    throw th;
                }
            }
            if (andIncrement < aVar.t()) {
                c0309k6Q.a();
            }
            c0309k6 = c0309k6Q;
        }
        this.b = AbstractC0474q3.l;
        Throwable thR2 = aVar.r();
        if (thR2 == null) {
            return Boxing.boxBoolean(false);
        }
        int i4 = Am.a;
        throw thR2;
    }

    public final Object c() throws Throwable {
        Object obj = this.b;
        C0248i0 c0248i0 = AbstractC0474q3.p;
        if (obj == c0248i0) {
            throw new IllegalStateException("`hasNext()` has not been invoked");
        }
        this.b = c0248i0;
        if (obj != AbstractC0474q3.l) {
            return obj;
        }
        Throwable thR = this.d.r();
        if (thR == null) {
            thR = new ClosedReceiveChannelException("Channel was closed");
        }
        int i = Am.a;
        throw thR;
    }
}
