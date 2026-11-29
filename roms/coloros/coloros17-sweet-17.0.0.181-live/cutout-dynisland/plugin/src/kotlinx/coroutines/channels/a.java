package kotlinx.coroutines.channels;

import com.oplus.systemui.plugins.r8.AbstractC0171f7;
import com.oplus.systemui.plugins.r8.AbstractC0199g7;
import com.oplus.systemui.plugins.r8.AbstractC0296jl;
import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.r8.AbstractC0474q3;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.B5;
import com.oplus.systemui.plugins.r8.C0226h6;
import com.oplus.systemui.plugins.r8.C0248i0;
import com.oplus.systemui.plugins.r8.C0254i6;
import com.oplus.systemui.plugins.r8.C0281j6;
import com.oplus.systemui.plugins.r8.C0309k6;
import com.oplus.systemui.plugins.r8.C0378mj;
import com.oplus.systemui.plugins.r8.C0446p3;
import com.oplus.systemui.plugins.r8.C5;
import com.oplus.systemui.plugins.r8.Eq;
import com.oplus.systemui.plugins.r8.Fq;
import com.oplus.systemui.plugins.r8.H6;
import com.oplus.systemui.plugins.r8.Hc;
import com.oplus.systemui.plugins.r8.InterfaceC0087c6;
import com.oplus.systemui.plugins.r8.InterfaceC0152eg;
import com.oplus.systemui.plugins.r8.InterfaceC0380ml;
import com.oplus.systemui.plugins.r8.R7;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.Volatile;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.selects.TrySelectDetailedResult;
import kotlinx.coroutines.selects.c;

/* JADX INFO: loaded from: classes.dex */
public class a implements InterfaceC0087c6 {
    public static final AtomicLongFieldUpdater d = AtomicLongFieldUpdater.newUpdater(a.class, "sendersAndCloseStatus");
    public static final AtomicLongFieldUpdater e = AtomicLongFieldUpdater.newUpdater(a.class, "receivers");
    public static final AtomicLongFieldUpdater f = AtomicLongFieldUpdater.newUpdater(a.class, "bufferEnd");
    public static final AtomicLongFieldUpdater g = AtomicLongFieldUpdater.newUpdater(a.class, "completedExpandBuffersAndPauseFlag");
    public static final AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "sendSegment");
    public static final AtomicReferenceFieldUpdater i = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "receiveSegment");
    public static final AtomicReferenceFieldUpdater j = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "bufferEndSegment");
    public static final AtomicReferenceFieldUpdater k = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "_closeCause");
    public static final AtomicReferenceFieldUpdater l = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "closeHandler");

    @Volatile
    private volatile Object _closeCause;
    public final int b;

    @Volatile
    private volatile long bufferEnd;

    @Volatile
    private volatile Object bufferEndSegment;
    public final Function3 c;

    @Volatile
    private volatile Object closeHandler;

    @Volatile
    private volatile long completedExpandBuffersAndPauseFlag;

    @Volatile
    private volatile Object receiveSegment;

    @Volatile
    private volatile long receivers;

    @Volatile
    private volatile Object sendSegment;

    @Volatile
    private volatile long sendersAndCloseStatus;

    public a(int i2) {
        this.b = i2;
        if (i2 < 0) {
            throw new IllegalArgumentException(com.heytap.log.a.e(i2, "Invalid channel capacity: ", ", should be >=0").toString());
        }
        C0309k6 c0309k6 = AbstractC0474q3.a;
        this.bufferEnd = i2 != 0 ? i2 != Integer.MAX_VALUE ? i2 : LongCompanionObject.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag = f.get(this);
        C0309k6 c0309k7 = new C0309k6(0L, null, this, 3);
        this.sendSegment = c0309k7;
        this.receiveSegment = c0309k7;
        if (y()) {
            c0309k7 = AbstractC0474q3.a;
            Intrinsics.checkNotNull(c0309k7, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment = c0309k7;
        this.c = null;
        this._closeCause = AbstractC0474q3.s;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static Object B(a aVar, ContinuationImpl continuationImpl) {
        BufferedChannel$receiveCatching$1 bufferedChannel$receiveCatching$1;
        C0309k6 c0309k6;
        if (continuationImpl instanceof BufferedChannel$receiveCatching$1) {
            bufferedChannel$receiveCatching$1 = (BufferedChannel$receiveCatching$1) continuationImpl;
            int i2 = bufferedChannel$receiveCatching$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bufferedChannel$receiveCatching$1.label = i2 - Integer.MIN_VALUE;
            } else {
                bufferedChannel$receiveCatching$1 = new BufferedChannel$receiveCatching$1(aVar, continuationImpl);
            }
        } else {
            bufferedChannel$receiveCatching$1 = new BufferedChannel$receiveCatching$1(aVar, continuationImpl);
        }
        BufferedChannel$receiveCatching$1 bufferedChannel$receiveCatching$2 = bufferedChannel$receiveCatching$1;
        Object obj = bufferedChannel$receiveCatching$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = bufferedChannel$receiveCatching$2.label;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            b.b(obj);
            return ((C0281j6) obj).a;
        }
        b.b(obj);
        C0309k6 c0309k7 = (C0309k6) i.get(aVar);
        while (!aVar.w()) {
            long andIncrement = e.getAndIncrement(aVar);
            long j2 = AbstractC0474q3.b;
            long j3 = andIncrement / j2;
            int i4 = (int) (andIncrement % j2);
            if (c0309k7.d != j3) {
                C0309k6 c0309k6Q = aVar.q(j3, c0309k7);
                if (c0309k6Q == null) {
                    continue;
                } else {
                    c0309k6 = c0309k6Q;
                }
            } else {
                c0309k6 = c0309k7;
            }
            a aVar2 = aVar;
            Object objG = aVar2.G(c0309k6, i4, andIncrement, null);
            if (objG == AbstractC0474q3.m) {
                throw new IllegalStateException("unexpected");
            }
            if (objG != AbstractC0474q3.o) {
                if (objG != AbstractC0474q3.n) {
                    c0309k6.a();
                    return objG;
                }
                bufferedChannel$receiveCatching$2.label = 1;
                Object objC = aVar2.C(c0309k6, i4, andIncrement, bufferedChannel$receiveCatching$2);
                return objC == coroutine_suspended ? coroutine_suspended : objC;
            }
            if (andIncrement < aVar2.t()) {
                c0309k6.a();
            }
            aVar = aVar2;
            c0309k7 = c0309k6;
        }
        return new C0226h6(aVar.r());
    }

    public static final C0309k6 a(a aVar, long j2, C0309k6 c0309k6) {
        Object objA;
        a aVar2;
        aVar.getClass();
        C0309k6 c0309k7 = AbstractC0474q3.a;
        BufferedChannelKt$createSegmentFunction$1 bufferedChannelKt$createSegmentFunction$1 = BufferedChannelKt$createSegmentFunction$1.b;
        loop0: while (true) {
            objA = AbstractC0171f7.a(c0309k6, j2, bufferedChannelKt$createSegmentFunction$1);
            if (!Hc.r(objA)) {
                AbstractC0296jl abstractC0296jlN = Hc.n(objA);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
                    AbstractC0296jl abstractC0296jl = (AbstractC0296jl) atomicReferenceFieldUpdater.get(aVar);
                    if (abstractC0296jl.d >= abstractC0296jlN.d) {
                        break loop0;
                    }
                    if (!abstractC0296jlN.i()) {
                        break;
                    }
                    if (atomicReferenceFieldUpdater.compareAndSet(aVar, abstractC0296jl, abstractC0296jlN)) {
                        if (!abstractC0296jl.e()) {
                            break loop0;
                        }
                        abstractC0296jl.d();
                        break loop0;
                    }
                    if (abstractC0296jlN.e()) {
                        abstractC0296jlN.d();
                    }
                }
            } else {
                break;
            }
        }
        boolean zR = Hc.r(objA);
        AtomicLongFieldUpdater atomicLongFieldUpdater = e;
        if (zR) {
            aVar.n();
            if (c0309k6.d * ((long) AbstractC0474q3.b) < atomicLongFieldUpdater.get(aVar)) {
                c0309k6.a();
                return null;
            }
        } else {
            C0309k6 c0309k8 = (C0309k6) Hc.n(objA);
            long j3 = c0309k8.d;
            if (j3 <= j2) {
                return c0309k8;
            }
            long j4 = ((long) AbstractC0474q3.b) * j3;
            while (true) {
                AtomicLongFieldUpdater atomicLongFieldUpdater2 = d;
                long j5 = atomicLongFieldUpdater2.get(aVar);
                long j6 = 1152921504606846975L & j5;
                if (j6 >= j4) {
                    aVar2 = aVar;
                    break;
                }
                aVar2 = aVar;
                if (atomicLongFieldUpdater2.compareAndSet(aVar2, j5, j6 + (((long) ((int) (j5 >> 60))) << 60))) {
                    break;
                }
                aVar = aVar2;
            }
            if (j3 * ((long) AbstractC0474q3.b) < atomicLongFieldUpdater.get(aVar2)) {
                c0309k8.a();
            }
        }
        return null;
    }

    public static final void d(a aVar, Object obj, C5 c5) {
        aVar.getClass();
        c5.resumeWith(b.a(aVar.s()));
    }

    public static final int j(a aVar, C0309k6 c0309k6, int i2, Object obj, long j2, Object obj2, boolean z) {
        aVar.getClass();
        c0309k6.m(i2, obj);
        if (z) {
            return aVar.H(c0309k6, i2, obj, j2, obj2, z);
        }
        Object objK = c0309k6.k(i2);
        if (objK == null) {
            if (aVar.k(j2)) {
                if (c0309k6.j(i2, null, AbstractC0474q3.d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (c0309k6.j(i2, null, obj2)) {
                    return 2;
                }
            }
        } else if (objK instanceof Eq) {
            c0309k6.m(i2, null);
            if (aVar.E(objK, obj)) {
                c0309k6.n(i2, AbstractC0474q3.i);
                return 0;
            }
            C0248i0 c0248i0 = AbstractC0474q3.k;
            if (c0309k6.g.getAndSet((i2 * 2) + 1, c0248i0) == c0248i0) {
                return 5;
            }
            c0309k6.l(i2, true);
            return 5;
        }
        return aVar.H(c0309k6, i2, obj, j2, obj2, z);
    }

    public static void u(a aVar) {
        aVar.getClass();
        AtomicLongFieldUpdater atomicLongFieldUpdater = g;
        if ((atomicLongFieldUpdater.addAndGet(aVar, 1L) & 4611686018427387904L) != 0) {
            while ((atomicLongFieldUpdater.get(aVar) & 4611686018427387904L) != 0) {
            }
        }
    }

    public final Object A(Object obj, Continuation continuation) {
        C5 c5 = new C5(1, IntrinsicsKt.intercepted(continuation));
        c5.o();
        c5.resumeWith(b.a(s()));
        Object objN = c5.n();
        if (objN == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objN == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objN : Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object C(C0309k6 c0309k6, int i2, long j2, ContinuationImpl continuationImpl) {
        BufferedChannel$receiveCatchingOnNoWaiterSuspend$1 bufferedChannel$receiveCatchingOnNoWaiterSuspend$1;
        C0281j6 c0281j6;
        int i3;
        C0309k6 c0309k7;
        if (continuationImpl instanceof BufferedChannel$receiveCatchingOnNoWaiterSuspend$1) {
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1 = (BufferedChannel$receiveCatchingOnNoWaiterSuspend$1) continuationImpl;
            int i4 = bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.label = i4 - Integer.MIN_VALUE;
            } else {
                bufferedChannel$receiveCatchingOnNoWaiterSuspend$1 = new BufferedChannel$receiveCatchingOnNoWaiterSuspend$1(this, continuationImpl);
            }
        } else {
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1 = new BufferedChannel$receiveCatchingOnNoWaiterSuspend$1(this, continuationImpl);
        }
        Object objN = bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.label;
        if (i5 == 0) {
            b.b(objN);
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.L$0 = this;
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.L$1 = c0309k6;
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.I$0 = i2;
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.J$0 = j2;
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.label = 1;
            C5 c5T = AbstractC0324kl.t(IntrinsicsKt.intercepted(bufferedChannel$receiveCatchingOnNoWaiterSuspend$1));
            try {
                Intrinsics.checkNotNull(c5T, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuationImpl<kotlinx.coroutines.channels.ChannelResult<E of kotlinx.coroutines.channels.BufferedChannel.receiveCatchingOnNoWaiterSuspend_GKJJFZk$lambda$35>>");
                C0378mj c0378mj = new C0378mj(c5T);
                Object objG = G(c0309k6, i2, j2, c0378mj);
                if (objG != AbstractC0474q3.m) {
                    if (objG == AbstractC0474q3.o) {
                        if (j2 < t()) {
                            c0309k6.a();
                        }
                        C0309k6 c0309k8 = (C0309k6) i.get(this);
                        while (true) {
                            if (w()) {
                                c5T.resumeWith(new C0281j6(new C0226h6(r())));
                                break;
                            }
                            long andIncrement = e.getAndIncrement(this);
                            long j3 = AbstractC0474q3.b;
                            long j4 = andIncrement / j3;
                            int i6 = (int) (andIncrement % j3);
                            if (c0309k8.d != j4) {
                                C0309k6 c0309k6Q = q(j4, c0309k8);
                                if (c0309k6Q != null) {
                                    c0309k7 = c0309k6Q;
                                }
                            } else {
                                c0309k7 = c0309k8;
                            }
                            Object objG2 = G(c0309k7, i6, andIncrement, c0378mj);
                            C0309k6 c0309k9 = c0309k7;
                            if (objG2 == AbstractC0474q3.m) {
                                c0378mj.a(c0309k9, i6);
                                break;
                            }
                            if (objG2 == AbstractC0474q3.o) {
                                if (andIncrement < t()) {
                                    c0309k9.a();
                                }
                                c0309k8 = c0309k9;
                            } else {
                                if (objG2 == AbstractC0474q3.n) {
                                    throw new IllegalStateException("unexpected");
                                }
                                c0309k9.a();
                                c0281j6 = new C0281j6(objG2);
                                i3 = c5T.d;
                            }
                        }
                    } else {
                        c0309k6.a();
                        c0281j6 = new C0281j6(objG);
                        i3 = c5T.d;
                    }
                    c5T.v(c0281j6, i3, null);
                    break;
                }
                c0378mj.a(c0309k6, i2);
                objN = c5T.n();
                if (objN == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(bufferedChannel$receiveCatchingOnNoWaiterSuspend$1);
                }
                if (objN == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (Throwable th) {
                c5T.u();
                throw th;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            b.b(objN);
        }
        return ((C0281j6) objN).a;
    }

    public final void D(Eq eq, boolean z) {
        Throwable thS;
        if (eq instanceof B5) {
            Continuation continuation = (Continuation) eq;
            if (z) {
                thS = r();
                if (thS == null) {
                    thS = new ClosedReceiveChannelException("Channel was closed");
                }
            } else {
                thS = s();
            }
            continuation.resumeWith(b.a(thS));
            return;
        }
        if (eq instanceof C0378mj) {
            ((C0378mj) eq).b.resumeWith(new C0281j6(new C0226h6(r())));
            return;
        }
        if (!(eq instanceof C0446p3)) {
            if (eq instanceof InterfaceC0380ml) {
                ((kotlinx.coroutines.selects.b) ((InterfaceC0380ml) eq)).g(this, AbstractC0474q3.l);
                return;
            } else {
                throw new IllegalStateException(("Unexpected waiter: " + eq).toString());
            }
        }
        C0446p3 c0446p3 = (C0446p3) eq;
        C5 c5 = c0446p3.c;
        Intrinsics.checkNotNull(c5);
        c0446p3.c = null;
        c0446p3.b = AbstractC0474q3.l;
        Throwable thR = c0446p3.d.r();
        if (thR == null) {
            c5.resumeWith(Boolean.FALSE);
        } else {
            c5.resumeWith(b.a(thR));
        }
    }

    public final boolean E(Object obj, Object obj2) {
        if (obj instanceof InterfaceC0380ml) {
            return ((kotlinx.coroutines.selects.b) ((InterfaceC0380ml) obj)).g(this, obj2) == 0;
        }
        if (obj instanceof C0378mj) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveCatching<E of kotlinx.coroutines.channels.BufferedChannel>");
            return AbstractC0474q3.a(((C0378mj) obj).b, new C0281j6(obj2), null);
        }
        if (!(obj instanceof C0446p3)) {
            if (obj instanceof B5) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
                return AbstractC0474q3.a((B5) obj, obj2, null);
            }
            throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
        C0446p3 c0446p3 = (C0446p3) obj;
        C5 c5 = c0446p3.c;
        Intrinsics.checkNotNull(c5);
        c0446p3.c = null;
        c0446p3.b = obj2;
        Boolean bool = Boolean.TRUE;
        c0446p3.d.getClass();
        return AbstractC0474q3.a(c5, bool, null);
    }

    public final boolean F(Object obj, C0309k6 c0309k6, int i2) {
        TrySelectDetailedResult trySelectDetailedResult;
        if (obj instanceof B5) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return AbstractC0474q3.a((B5) obj, Unit.a, null);
        }
        if (!(obj instanceof InterfaceC0380ml)) {
            throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
        int iG = ((kotlinx.coroutines.selects.b) obj).g(this, Unit.a);
        Function3 function3 = c.a;
        TrySelectDetailedResult trySelectDetailedResult2 = TrySelectDetailedResult.b;
        TrySelectDetailedResult trySelectDetailedResult3 = TrySelectDetailedResult.c;
        if (iG == 0) {
            trySelectDetailedResult = trySelectDetailedResult2;
        } else if (iG == 1) {
            trySelectDetailedResult = trySelectDetailedResult3;
        } else if (iG == 2) {
            trySelectDetailedResult = TrySelectDetailedResult.d;
        } else {
            if (iG != 3) {
                throw new IllegalStateException(("Unexpected internal result: " + iG).toString());
            }
            trySelectDetailedResult = TrySelectDetailedResult.e;
        }
        if (trySelectDetailedResult == trySelectDetailedResult3) {
            c0309k6.m(i2, null);
        }
        return trySelectDetailedResult == trySelectDetailedResult2;
    }

    public final Object G(C0309k6 c0309k6, int i2, long j2, Object obj) {
        Object objK = c0309k6.k(i2);
        AtomicReferenceArray atomicReferenceArray = c0309k6.g;
        AtomicLongFieldUpdater atomicLongFieldUpdater = d;
        if (objK == null) {
            if (j2 >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return AbstractC0474q3.n;
                }
                if (c0309k6.j(i2, objK, obj)) {
                    p();
                    return AbstractC0474q3.m;
                }
            }
        } else if (objK == AbstractC0474q3.d && c0309k6.j(i2, objK, AbstractC0474q3.i)) {
            p();
            Object obj2 = atomicReferenceArray.get(i2 * 2);
            c0309k6.m(i2, null);
            return obj2;
        }
        while (true) {
            Object objK2 = c0309k6.k(i2);
            if (objK2 == null || objK2 == AbstractC0474q3.e) {
                if (j2 < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                    if (c0309k6.j(i2, objK2, AbstractC0474q3.h)) {
                        p();
                        return AbstractC0474q3.o;
                    }
                } else {
                    if (obj == null) {
                        return AbstractC0474q3.n;
                    }
                    if (c0309k6.j(i2, objK2, obj)) {
                        p();
                        return AbstractC0474q3.m;
                    }
                }
            } else {
                if (objK2 != AbstractC0474q3.d) {
                    C0248i0 c0248i0 = AbstractC0474q3.j;
                    if (objK2 != c0248i0 && objK2 != AbstractC0474q3.h) {
                        if (objK2 == AbstractC0474q3.l) {
                            p();
                            return AbstractC0474q3.o;
                        }
                        if (objK2 != AbstractC0474q3.g && c0309k6.j(i2, objK2, AbstractC0474q3.f)) {
                            boolean z = objK2 instanceof Fq;
                            if (z) {
                                objK2 = ((Fq) objK2).a;
                            }
                            if (F(objK2, c0309k6, i2)) {
                                c0309k6.n(i2, AbstractC0474q3.i);
                                p();
                                Object obj3 = atomicReferenceArray.get(i2 * 2);
                                c0309k6.m(i2, null);
                                return obj3;
                            }
                            c0309k6.n(i2, c0248i0);
                            c0309k6.h();
                            if (z) {
                                p();
                            }
                            return AbstractC0474q3.o;
                        }
                    }
                    return AbstractC0474q3.o;
                }
                if (c0309k6.j(i2, objK2, AbstractC0474q3.i)) {
                    p();
                    Object obj4 = atomicReferenceArray.get(i2 * 2);
                    c0309k6.m(i2, null);
                    return obj4;
                }
            }
        }
    }

    public final int H(C0309k6 c0309k6, int i2, Object obj, long j2, Object obj2, boolean z) {
        while (true) {
            Object objK = c0309k6.k(i2);
            if (objK == null) {
                if (!k(j2) || z) {
                    if (z) {
                        if (c0309k6.j(i2, null, AbstractC0474q3.j)) {
                            c0309k6.h();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (c0309k6.j(i2, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (c0309k6.j(i2, null, AbstractC0474q3.d)) {
                    break;
                }
            } else {
                if (objK != AbstractC0474q3.e) {
                    C0248i0 c0248i0 = AbstractC0474q3.k;
                    if (objK == c0248i0) {
                        c0309k6.m(i2, null);
                        return 5;
                    }
                    if (objK == AbstractC0474q3.h) {
                        c0309k6.m(i2, null);
                        return 5;
                    }
                    if (objK == AbstractC0474q3.l) {
                        c0309k6.m(i2, null);
                        n();
                        return 4;
                    }
                    c0309k6.m(i2, null);
                    if (objK instanceof Fq) {
                        objK = ((Fq) objK).a;
                    }
                    if (E(objK, obj)) {
                        c0309k6.n(i2, AbstractC0474q3.i);
                        return 0;
                    }
                    if (c0309k6.g.getAndSet((i2 * 2) + 1, c0248i0) != c0248i0) {
                        c0309k6.l(i2, true);
                    }
                    return 5;
                }
                if (c0309k6.j(i2, objK, AbstractC0474q3.d)) {
                    break;
                }
            }
        }
        return 1;
    }

    public final void I(long j2) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        a aVar = this;
        if (aVar.y()) {
            return;
        }
        while (true) {
            atomicLongFieldUpdater = f;
            if (atomicLongFieldUpdater.get(aVar) > j2) {
                break;
            } else {
                aVar = this;
            }
        }
        int i2 = AbstractC0474q3.c;
        int i3 = 0;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = g;
            if (i3 < i2) {
                long j3 = atomicLongFieldUpdater.get(aVar);
                if (j3 == (4611686018427387903L & atomicLongFieldUpdater2.get(aVar)) && j3 == atomicLongFieldUpdater.get(aVar)) {
                    return;
                } else {
                    i3++;
                }
            } else {
                while (true) {
                    long j4 = atomicLongFieldUpdater2.get(aVar);
                    if (atomicLongFieldUpdater2.compareAndSet(aVar, j4, (j4 & 4611686018427387903L) + 4611686018427387904L)) {
                        break;
                    } else {
                        aVar = this;
                    }
                }
                while (true) {
                    long j5 = atomicLongFieldUpdater.get(aVar);
                    long j6 = atomicLongFieldUpdater2.get(aVar);
                    long j7 = j6 & 4611686018427387903L;
                    boolean z = (j6 & 4611686018427387904L) != 0;
                    if (j5 == j7 && j5 == atomicLongFieldUpdater.get(aVar)) {
                        break;
                    }
                    if (!z) {
                        atomicLongFieldUpdater2.compareAndSet(this, j6, 4611686018427387904L + j7);
                    }
                    aVar = this;
                }
                while (true) {
                    long j8 = atomicLongFieldUpdater2.get(aVar);
                    if (atomicLongFieldUpdater2.compareAndSet(aVar, j8, j8 & 4611686018427387903L)) {
                        return;
                    } else {
                        aVar = this;
                    }
                }
            }
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0406nj
    public final void b(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        l(cancellationException, true);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0408nl
    public final boolean c(Throwable th) {
        return l(th, false);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0406nj
    public final R7 e() {
        BufferedChannel$onReceiveCatching$1 bufferedChannel$onReceiveCatching$1 = BufferedChannel$onReceiveCatching$1.b;
        Intrinsics.checkNotNull(bufferedChannel$onReceiveCatching$1, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'select')] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = 'param')] kotlin.Any?, kotlin.Unit>{ kotlinx.coroutines.selects.SelectKt.RegistrationFunction }");
        Function3 function3 = (Function3) TypeIntrinsics.beforeCheckcastToFunctionOfArity(bufferedChannel$onReceiveCatching$1, 3);
        BufferedChannel$onReceiveCatching$2 bufferedChannel$onReceiveCatching$2 = BufferedChannel$onReceiveCatching$2.b;
        Intrinsics.checkNotNull(bufferedChannel$onReceiveCatching$2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'param')] kotlin.Any?, @[ParameterName(name = 'clauseResult')] kotlin.Any?, kotlin.Any?>{ kotlinx.coroutines.selects.SelectKt.ProcessResultFunction }");
        return new R7(this, function3, (Function3) TypeIntrinsics.beforeCheckcastToFunctionOfArity(bufferedChannel$onReceiveCatching$2, 3), this.c);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0406nj
    public final Object f() {
        C0309k6 c0309k6;
        AtomicLongFieldUpdater atomicLongFieldUpdater = e;
        long j2 = atomicLongFieldUpdater.get(this);
        long j3 = d.get(this);
        if (v(j3, true)) {
            return new C0226h6(r());
        }
        long j4 = j3 & 1152921504606846975L;
        C0254i6 c0254i6 = C0281j6.b;
        if (j2 >= j4) {
            return c0254i6;
        }
        Object obj = AbstractC0474q3.k;
        C0309k6 c0309k7 = (C0309k6) i.get(this);
        while (!this.w()) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j5 = AbstractC0474q3.b;
            long j6 = andIncrement / j5;
            int i2 = (int) (andIncrement % j5);
            if (c0309k7.d != j6) {
                C0309k6 c0309k6Q = this.q(j6, c0309k7);
                if (c0309k6Q == null) {
                    continue;
                } else {
                    c0309k6 = c0309k6Q;
                }
            } else {
                c0309k6 = c0309k7;
            }
            a aVar = this;
            Object objG = aVar.G(c0309k6, i2, andIncrement, obj);
            c0309k7 = c0309k6;
            if (objG == AbstractC0474q3.m) {
                Eq eq = obj instanceof Eq ? (Eq) obj : null;
                if (eq != null) {
                    eq.a(c0309k7, i2);
                }
                aVar.I(andIncrement);
                c0309k7.h();
                return c0254i6;
            }
            if (objG != AbstractC0474q3.o) {
                if (objG == AbstractC0474q3.n) {
                    throw new IllegalStateException("unexpected");
                }
                c0309k7.a();
                return objG;
            }
            if (andIncrement < aVar.t()) {
                c0309k7.a();
            }
            this = aVar;
        }
        return new C0226h6(this.r());
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0066  */
    /* JADX WARN: Code duplicated, block: B:24:0x0069  */
    /* JADX WARN: Code duplicated, block: B:26:0x006c  */
    /* JADX WARN: Code duplicated, block: B:28:0x006f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0072  */
    /* JADX WARN: Code duplicated, block: B:33:0x0076  */
    /* JADX WARN: Code duplicated, block: B:37:0x0086  */
    /* JADX WARN: Code duplicated, block: B:43:0x009d  */
    /* JADX WARN: Code duplicated, block: B:45:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x00bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x009b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x007c A[SYNTHETIC] */
    @Override // com.oplus.systemui.plugins.r8.InterfaceC0408nl
    public Object g(Object obj) {
        int iJ;
        Eq eq;
        AtomicLongFieldUpdater atomicLongFieldUpdater = d;
        long j2 = atomicLongFieldUpdater.get(this);
        boolean z = false;
        long j3 = 1152921504606846975L;
        boolean z2 = v(j2, false) ? false : !k(j2 & 1152921504606846975L);
        C0254i6 c0254i6 = C0281j6.b;
        if (z2) {
            return c0254i6;
        }
        InterfaceC0152eg interfaceC0152eg = AbstractC0474q3.j;
        C0309k6 c0309k6 = (C0309k6) h.get(this);
        while (true) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j4 = andIncrement & j3;
            boolean zV = v(andIncrement, z);
            int i2 = AbstractC0474q3.b;
            long j5 = i2;
            long j6 = j4 / j5;
            int i3 = (int) (j4 % j5);
            if (c0309k6.d == j6) {
                iJ = j(this, c0309k6, i3, obj, j4, interfaceC0152eg, zV);
                if (iJ != 0) {
                    c0309k6.a();
                    return Unit.a;
                }
                if (iJ != 1) {
                    return Unit.a;
                }
                if (iJ != 2) {
                    if (zV) {
                        c0309k6.h();
                        return new C0226h6(s());
                    }
                    if (interfaceC0152eg instanceof Eq) {
                        eq = (Eq) interfaceC0152eg;
                    } else {
                        eq = null;
                    }
                    if (eq != null) {
                        eq.a(c0309k6, i3 + i2);
                    }
                    c0309k6.h();
                    return c0254i6;
                }
                if (iJ != 3) {
                    throw new IllegalStateException("unexpected");
                }
                if (iJ != 4) {
                    if (j4 < e.get(this)) {
                        c0309k6.a();
                    }
                    return new C0226h6(s());
                }
                if (iJ == 5) {
                    c0309k6.a();
                }
                z = false;
            } else {
                C0309k6 c0309k6A = a(this, j6, c0309k6);
                if (c0309k6A != null) {
                    c0309k6 = c0309k6A;
                    iJ = j(this, c0309k6, i3, obj, j4, interfaceC0152eg, zV);
                    if (iJ != 0) {
                        c0309k6.a();
                        return Unit.a;
                    }
                    if (iJ != 1) {
                        return Unit.a;
                    }
                    if (iJ != 2) {
                        if (zV) {
                            c0309k6.h();
                            return new C0226h6(s());
                        }
                        if (interfaceC0152eg instanceof Eq) {
                            eq = (Eq) interfaceC0152eg;
                        } else {
                            eq = null;
                        }
                        if (eq != null) {
                            eq.a(c0309k6, i3 + i2);
                        }
                        c0309k6.h();
                        return c0254i6;
                    }
                    if (iJ != 3) {
                        throw new IllegalStateException("unexpected");
                    }
                    if (iJ != 4) {
                        if (j4 < e.get(this)) {
                            c0309k6.a();
                        }
                        return new C0226h6(s());
                    }
                    if (iJ == 5) {
                        c0309k6.a();
                    }
                    z = false;
                } else {
                    if (zV) {
                        return new C0226h6(s());
                    }
                    z = false;
                }
            }
            j3 = 1152921504606846975L;
        }
    }

    /* JADX WARN: Code duplicated, block: B:86:0x015d  */
    /* JADX WARN: Code duplicated, block: B:90:0x0167  */
    /* JADX WARN: Code duplicated, block: B:93:0x016f A[RETURN] */
    @Override // com.oplus.systemui.plugins.r8.InterfaceC0408nl
    public Object h(Object obj, Continuation continuation) {
        Unit unit;
        Object objN;
        Object obj2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
        C0309k6 c0309k6 = (C0309k6) atomicReferenceFieldUpdater.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = d;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j2 = andIncrement & 1152921504606846975L;
            boolean zV = v(andIncrement, false);
            int i2 = AbstractC0474q3.b;
            long j3 = i2;
            long j4 = j2 / j3;
            int i3 = (int) (j2 % j3);
            if (c0309k6.d != j4) {
                C0309k6 c0309k6A = a(this, j4, c0309k6);
                if (c0309k6A != null) {
                    c0309k6 = c0309k6A;
                } else if (zV) {
                    Object objA = A(obj, continuation);
                    if (objA != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        break;
                    }
                    return objA;
                }
            }
            int iJ = j(this, c0309k6, i3, obj, j2, null, zV);
            if (iJ == 0) {
                c0309k6.a();
                break;
            }
            if (iJ != 1) {
                if (iJ == 2) {
                    if (!zV) {
                        break;
                    }
                    c0309k6.h();
                    Object objA2 = A(obj, continuation);
                    if (objA2 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        break;
                    }
                    return objA2;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater2 = e;
                if (iJ == 3) {
                    C5 c5T = AbstractC0324kl.t(IntrinsicsKt.intercepted(continuation));
                    try {
                        int iJ2 = j(this, c0309k6, i3, obj, j2, c5T, false);
                        if (iJ2 == 0) {
                            c0309k6.a();
                            unit = Unit.a;
                        } else {
                            if (iJ2 != 1) {
                                if (iJ2 != 2) {
                                    if (iJ2 != 4) {
                                        String str = "unexpected";
                                        if (iJ2 != 5) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        c0309k6.a();
                                        C0309k6 c0309k7 = (C0309k6) atomicReferenceFieldUpdater.get(this);
                                        while (true) {
                                            long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                            long j5 = andIncrement2 & 1152921504606846975L;
                                            boolean zV2 = v(andIncrement2, false);
                                            int i4 = AbstractC0474q3.b;
                                            str = str;
                                            long j6 = i4;
                                            long j7 = j5 / j6;
                                            int i5 = (int) (j5 % j6);
                                            atomicLongFieldUpdater2 = atomicLongFieldUpdater2;
                                            if (c0309k7.d != j7) {
                                                C0309k6 c0309k6A2 = a(this, j7, c0309k7);
                                                if (c0309k6A2 != null) {
                                                    c0309k7 = c0309k6A2;
                                                } else if (zV2) {
                                                    d(this, obj, c5T);
                                                    break;
                                                }
                                            }
                                            obj2 = obj;
                                            int iJ3 = j(this, c0309k7, i5, obj2, j5, c5T, zV2);
                                            if (iJ3 == 0) {
                                                c0309k7.a();
                                                unit = Unit.a;
                                            } else if (iJ3 == 1) {
                                                unit = Unit.a;
                                            } else if (iJ3 == 2) {
                                                if (!zV2) {
                                                    c5T.a(c0309k7, i5 + i4);
                                                    break;
                                                }
                                                c0309k7.h();
                                            } else {
                                                if (iJ3 == 3) {
                                                    throw new IllegalStateException(str);
                                                }
                                                if (iJ3 != 4) {
                                                    if (iJ3 == 5) {
                                                        c0309k7.a();
                                                    }
                                                } else if (j5 < atomicLongFieldUpdater2.get(this)) {
                                                    c0309k7.a();
                                                }
                                            }
                                        }
                                    } else {
                                        obj2 = obj;
                                        if (j2 < atomicLongFieldUpdater2.get(this)) {
                                            c0309k6.a();
                                        }
                                    }
                                    d(this, obj2, c5T);
                                    break;
                                } else {
                                    c5T.a(c0309k6, i3 + i2);
                                }
                                objN = c5T.n();
                                if (objN == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                    DebugProbesKt.probeCoroutineSuspended(continuation);
                                }
                                if (objN != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                    objN = Unit.a;
                                }
                                if (objN == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                    break;
                                }
                                return objN;
                            }
                            unit = Unit.a;
                        }
                        c5T.resumeWith(unit);
                        objN = c5T.n();
                        if (objN == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            DebugProbesKt.probeCoroutineSuspended(continuation);
                        }
                        if (objN != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            objN = Unit.a;
                        }
                        if (objN == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            break;
                        }
                        return objN;
                    } catch (Throwable th) {
                        c5T.u();
                        throw th;
                    }
                }
                if (iJ == 4) {
                    if (j2 < atomicLongFieldUpdater2.get(this)) {
                        c0309k6.a();
                    }
                    Object objA3 = A(obj, continuation);
                    if (objA3 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        break;
                    }
                    return objA3;
                }
                if (iJ == 5) {
                    c0309k6.a();
                }
            } else {
                break;
            }
        }
        return Unit.a;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0406nj
    public final Object i(Continuation continuation) {
        return B(this, (ContinuationImpl) continuation);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0406nj
    public final C0446p3 iterator() {
        return new C0446p3(this);
    }

    public final boolean k(long j2) {
        return j2 < f.get(this) || j2 < e.get(this) + ((long) this.b);
    }

    public final boolean l(Throwable th, boolean z) {
        a aVar;
        long j2;
        long j3;
        long j4;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj;
        long j5;
        AtomicLongFieldUpdater atomicLongFieldUpdater = d;
        if (!z) {
            aVar = this;
            break;
        }
        while (true) {
            long j6 = atomicLongFieldUpdater.get(this);
            if (((int) (j6 >> 60)) != 0) {
                aVar = this;
                break;
            }
            C0309k6 c0309k6 = AbstractC0474q3.a;
            aVar = this;
            if (atomicLongFieldUpdater.compareAndSet(aVar, j6, (j6 & 1152921504606846975L) + (((long) 1) << 60))) {
                break;
            }
            this = aVar;
        }
        boolean zCompareAndSet = k.compareAndSet(aVar, AbstractC0474q3.s, th);
        if (z) {
            do {
                j5 = atomicLongFieldUpdater.get(aVar);
            } while (!atomicLongFieldUpdater.compareAndSet(aVar, j5, (j5 & 1152921504606846975L) + (((long) 3) << 60)));
        } else {
            do {
                j2 = atomicLongFieldUpdater.get(aVar);
                int i2 = (int) (j2 >> 60);
                if (i2 == 0) {
                    j3 = j2 & 1152921504606846975L;
                    j4 = 2;
                } else {
                    if (i2 != 1) {
                        break;
                    }
                    j3 = j2 & 1152921504606846975L;
                    j4 = 3;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(aVar, j2, (j4 << 60) + j3));
        }
        aVar.n();
        if (zCompareAndSet) {
            do {
                atomicReferenceFieldUpdater = l;
                obj = atomicReferenceFieldUpdater.get(aVar);
            } while (!atomicReferenceFieldUpdater.compareAndSet(aVar, obj, obj == null ? AbstractC0474q3.q : AbstractC0474q3.r));
            if (obj != null) {
                ((Function1) obj).invoke(aVar.r());
            }
        }
        return zCompareAndSet;
    }

    public final C0309k6 m(long j2) {
        Object objU;
        long j3;
        Object obj = j.get(this);
        C0309k6 c0309k6 = (C0309k6) h.get(this);
        if (c0309k6.d > ((C0309k6) obj).d) {
            obj = c0309k6;
        }
        C0309k6 c0309k7 = (C0309k6) i.get(this);
        if (c0309k7.d > ((C0309k6) obj).d) {
            obj = c0309k7;
        }
        AbstractC0199g7 abstractC0199g7 = (AbstractC0199g7) obj;
        while (true) {
            abstractC0199g7.getClass();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = AbstractC0199g7.b;
            Object obj2 = atomicReferenceFieldUpdater.get(abstractC0199g7);
            C0248i0 c0248i0 = AbstractC0171f7.a;
            objU = null;
            if (obj2 == c0248i0) {
                break;
            }
            AbstractC0199g7 abstractC0199g8 = (AbstractC0199g7) obj2;
            if (abstractC0199g8 == null) {
                if (atomicReferenceFieldUpdater.compareAndSet(abstractC0199g7, null, c0248i0)) {
                    break;
                }
            } else {
                abstractC0199g7 = abstractC0199g8;
            }
        }
        C0309k6 c0309k8 = (C0309k6) abstractC0199g7;
        if (x()) {
            C0309k6 c0309k9 = c0309k8;
            loop1: while (true) {
                int i2 = AbstractC0474q3.b - 1;
                while (true) {
                    if (-1 < i2) {
                        j3 = (c0309k9.d * ((long) AbstractC0474q3.b)) + ((long) i2);
                        if (j3 >= e.get(this)) {
                            while (true) {
                                Object objK = c0309k9.k(i2);
                                if (objK != null && objK != AbstractC0474q3.e) {
                                    if (objK != AbstractC0474q3.d) {
                                        break;
                                    }
                                    break loop1;
                                }
                                if (c0309k9.j(i2, objK, AbstractC0474q3.l)) {
                                    c0309k9.h();
                                    break;
                                }
                            }
                            i2--;
                        }
                    } else {
                        c0309k9 = (C0309k6) ((AbstractC0199g7) AbstractC0199g7.c.get(c0309k9));
                        if (c0309k9 == null) {
                        }
                    }
                    j3 = -1;
                    break;
                }
            }
            if (j3 != -1) {
                o(j3);
            }
        }
        loop4: for (C0309k6 c0309k10 = c0309k8; c0309k10 != null; c0309k10 = (C0309k6) ((AbstractC0199g7) AbstractC0199g7.c.get(c0309k10))) {
            for (int i3 = AbstractC0474q3.b - 1; -1 < i3; i3--) {
                if ((c0309k10.d * ((long) AbstractC0474q3.b)) + ((long) i3) < j2) {
                    break loop4;
                }
                while (true) {
                    Object objK2 = c0309k10.k(i3);
                    if (objK2 != null && objK2 != AbstractC0474q3.e) {
                        if (!(objK2 instanceof Fq)) {
                            if (!(objK2 instanceof Eq)) {
                                break;
                            }
                            if (c0309k10.j(i3, objK2, AbstractC0474q3.l)) {
                                objU = Hc.u(objU, objK2);
                                c0309k10.l(i3, true);
                                break;
                            }
                        } else {
                            if (c0309k10.j(i3, objK2, AbstractC0474q3.l)) {
                                objU = Hc.u(objU, ((Fq) objK2).a);
                                c0309k10.l(i3, true);
                                break;
                            }
                        }
                    } else {
                        if (c0309k10.j(i3, objK2, AbstractC0474q3.l)) {
                            c0309k10.h();
                            break;
                        }
                    }
                }
            }
        }
        if (objU != null) {
            if (!(objU instanceof ArrayList)) {
                D((Eq) objU, true);
                return c0309k8;
            }
            Intrinsics.checkNotNull(objU, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>{ kotlin.collections.TypeAliasesKt.ArrayList<E of kotlinx.coroutines.internal.InlineList> }");
            ArrayList arrayList = (ArrayList) objU;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                D((Eq) arrayList.get(size), true);
            }
        }
        return c0309k8;
    }

    public final void n() {
        v(d.get(this), false);
    }

    public final void o(long j2) {
        C0309k6 c0309k6 = (C0309k6) i.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = e;
            long j3 = atomicLongFieldUpdater.get(this);
            if (j2 < Math.max(((long) this.b) + j3, f.get(this))) {
                return;
            }
            this = this;
            if (atomicLongFieldUpdater.compareAndSet(this, j3, 1 + j3)) {
                long j4 = AbstractC0474q3.b;
                long j5 = j3 / j4;
                int i2 = (int) (j3 % j4);
                if (c0309k6.d != j5) {
                    C0309k6 c0309k6Q = this.q(j5, c0309k6);
                    if (c0309k6Q != null) {
                        c0309k6 = c0309k6Q;
                    }
                }
                C0309k6 c0309k7 = c0309k6;
                if (this.G(c0309k7, i2, j3, null) != AbstractC0474q3.o || j3 < this.t()) {
                    c0309k7.a();
                }
                c0309k6 = c0309k7;
            }
        }
    }

    public final void p() {
        Object objA;
        if (y()) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = j;
        C0309k6 c0309k6 = (C0309k6) atomicReferenceFieldUpdater.get(this);
        while (true) {
            long andIncrement = f.getAndIncrement(this);
            long j2 = andIncrement / ((long) AbstractC0474q3.b);
            if (t() <= andIncrement) {
                if (c0309k6.d < j2 && c0309k6.b() != null) {
                    z(j2, c0309k6);
                }
                u(this);
                return;
            }
            if (c0309k6.d != j2) {
                BufferedChannelKt$createSegmentFunction$1 bufferedChannelKt$createSegmentFunction$1 = BufferedChannelKt$createSegmentFunction$1.b;
                while (true) {
                    objA = AbstractC0171f7.a(c0309k6, j2, bufferedChannelKt$createSegmentFunction$1);
                    if (!Hc.r(objA)) {
                        AbstractC0296jl abstractC0296jlN = Hc.n(objA);
                        while (true) {
                            AbstractC0296jl abstractC0296jl = (AbstractC0296jl) atomicReferenceFieldUpdater.get(this);
                            if (abstractC0296jl.d >= abstractC0296jlN.d) {
                                break;
                            }
                            if (!abstractC0296jlN.i()) {
                                break;
                            }
                            if (atomicReferenceFieldUpdater.compareAndSet(this, abstractC0296jl, abstractC0296jlN)) {
                                if (!abstractC0296jl.e()) {
                                    break;
                                }
                                abstractC0296jl.d();
                                break;
                            } else if (abstractC0296jlN.e()) {
                                abstractC0296jlN.d();
                            }
                        }
                    } else {
                        break;
                    }
                }
                C0309k6 c0309k7 = null;
                if (Hc.r(objA)) {
                    n();
                    z(j2, c0309k6);
                    u(this);
                } else {
                    C0309k6 c0309k8 = (C0309k6) Hc.n(objA);
                    long j3 = c0309k8.d;
                    if (j3 > j2) {
                        long j4 = AbstractC0474q3.b;
                        if (f.compareAndSet(this, 1 + andIncrement, j3 * j4)) {
                            AtomicLongFieldUpdater atomicLongFieldUpdater = g;
                            if ((atomicLongFieldUpdater.addAndGet(this, (j3 * j4) - andIncrement) & 4611686018427387904L) != 0) {
                                while ((atomicLongFieldUpdater.get(this) & 4611686018427387904L) != 0) {
                                }
                            }
                        } else {
                            u(this);
                        }
                    } else {
                        c0309k7 = c0309k8;
                    }
                }
                if (c0309k7 == null) {
                    continue;
                } else {
                    c0309k6 = c0309k7;
                }
            }
            int i2 = (int) (andIncrement % ((long) AbstractC0474q3.b));
            Object objK = c0309k6.k(i2);
            boolean z = objK instanceof Eq;
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = e;
            if (!z || andIncrement < atomicLongFieldUpdater2.get(this) || !c0309k6.j(i2, objK, AbstractC0474q3.g)) {
                while (true) {
                    Object objK2 = c0309k6.k(i2);
                    if (objK2 instanceof Eq) {
                        if (andIncrement < atomicLongFieldUpdater2.get(this)) {
                            if (c0309k6.j(i2, objK2, new Fq((Eq) objK2))) {
                                u(this);
                                return;
                            }
                        } else if (c0309k6.j(i2, objK2, AbstractC0474q3.g)) {
                            if (!F(objK2, c0309k6, i2)) {
                                c0309k6.n(i2, AbstractC0474q3.j);
                                c0309k6.h();
                                break;
                            } else {
                                c0309k6.n(i2, AbstractC0474q3.d);
                                u(this);
                                return;
                            }
                        }
                    } else {
                        if (objK2 == AbstractC0474q3.j) {
                            break;
                        }
                        if (objK2 == null) {
                            if (c0309k6.j(i2, objK2, AbstractC0474q3.e)) {
                                u(this);
                                return;
                            }
                        } else if (objK2 == AbstractC0474q3.d || objK2 == AbstractC0474q3.h || objK2 == AbstractC0474q3.i || objK2 == AbstractC0474q3.k || objK2 == AbstractC0474q3.l) {
                            u(this);
                            return;
                        } else if (objK2 != AbstractC0474q3.f) {
                            throw new IllegalStateException(("Unexpected cell state: " + objK2).toString());
                        }
                    }
                }
                u(this);
            } else if (F(objK, c0309k6, i2)) {
                c0309k6.n(i2, AbstractC0474q3.d);
                u(this);
                return;
            } else {
                c0309k6.n(i2, AbstractC0474q3.j);
                c0309k6.h();
                u(this);
            }
        }
    }

    public final C0309k6 q(long j2, C0309k6 c0309k6) {
        Object objA;
        a aVar;
        C0309k6 c0309k7 = AbstractC0474q3.a;
        BufferedChannelKt$createSegmentFunction$1 bufferedChannelKt$createSegmentFunction$1 = BufferedChannelKt$createSegmentFunction$1.b;
        loop0: while (true) {
            objA = AbstractC0171f7.a(c0309k6, j2, bufferedChannelKt$createSegmentFunction$1);
            if (!Hc.r(objA)) {
                AbstractC0296jl abstractC0296jlN = Hc.n(objA);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i;
                    AbstractC0296jl abstractC0296jl = (AbstractC0296jl) atomicReferenceFieldUpdater.get(this);
                    if (abstractC0296jl.d >= abstractC0296jlN.d) {
                        break loop0;
                    }
                    if (!abstractC0296jlN.i()) {
                        break;
                    }
                    if (atomicReferenceFieldUpdater.compareAndSet(this, abstractC0296jl, abstractC0296jlN)) {
                        if (!abstractC0296jl.e()) {
                            break loop0;
                        }
                        abstractC0296jl.d();
                        break loop0;
                    }
                    if (abstractC0296jlN.e()) {
                        abstractC0296jlN.d();
                    }
                }
            } else {
                break;
            }
        }
        if (Hc.r(objA)) {
            n();
            if (c0309k6.d * ((long) AbstractC0474q3.b) < t()) {
                c0309k6.a();
                return null;
            }
        } else {
            C0309k6 c0309k8 = (C0309k6) Hc.n(objA);
            boolean zY = y();
            long j3 = c0309k8.d;
            if (!zY && j2 <= f.get(this) / ((long) AbstractC0474q3.b)) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = j;
                    AbstractC0296jl abstractC0296jl2 = (AbstractC0296jl) atomicReferenceFieldUpdater2.get(this);
                    if (abstractC0296jl2.d >= j3 || !c0309k8.i()) {
                        break;
                    }
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, abstractC0296jl2, c0309k8)) {
                        if (!abstractC0296jl2.e()) {
                            break;
                        }
                        abstractC0296jl2.d();
                        break;
                    }
                    if (c0309k8.e()) {
                        c0309k8.d();
                    }
                }
            }
            if (j3 <= j2) {
                return c0309k8;
            }
            long j4 = j3 * ((long) AbstractC0474q3.b);
            while (true) {
                AtomicLongFieldUpdater atomicLongFieldUpdater = e;
                long j5 = atomicLongFieldUpdater.get(this);
                if (j5 >= j4) {
                    aVar = this;
                    break;
                }
                aVar = this;
                if (atomicLongFieldUpdater.compareAndSet(aVar, j5, j4)) {
                    break;
                }
                this = aVar;
            }
            if (j3 * ((long) AbstractC0474q3.b) < aVar.t()) {
                c0309k8.a();
            }
        }
        return null;
    }

    public final Throwable r() {
        return (Throwable) k.get(this);
    }

    public final Throwable s() {
        Throwable thR = r();
        return thR == null ? new ClosedSendChannelException("Channel was closed") : thR;
    }

    public final long t() {
        return d.get(this) & 1152921504606846975L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String string;
        StringBuilder sb = new StringBuilder();
        int i2 = (int) (d.get(this) >> 60);
        if (i2 == 2) {
            sb.append("closed,");
        } else if (i2 == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.b + ',');
        sb.append("data=[");
        int i3 = 0;
        List listS = H6.S(i.get(this), h.get(this), j.get(this));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listS) {
            if (((C0309k6) obj) != AbstractC0474q3.a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j2 = ((C0309k6) next).d;
            do {
                Object next2 = it.next();
                long j3 = ((C0309k6) next2).d;
                if (j2 > j3) {
                    next = next2;
                    j2 = j3;
                }
            } while (it.hasNext());
        }
        C0309k6 c0309k6 = (C0309k6) next;
        long j4 = e.get(this);
        long jT = t();
        loop2: while (true) {
            int i4 = AbstractC0474q3.b;
            for (int i5 = i3; i5 < i4; i5++) {
                long j5 = (c0309k6.d * ((long) AbstractC0474q3.b)) + ((long) i5);
                if (j5 >= jT && j5 >= j4) {
                    break loop2;
                }
                Object objK = c0309k6.k(i5);
                Object obj2 = c0309k6.g.get(i5 * 2);
                if (objK instanceof B5) {
                    string = (j5 >= j4 || j5 < jT) ? (j5 >= jT || j5 < j4) ? "cont" : "send" : "receive";
                } else if (objK instanceof InterfaceC0380ml) {
                    string = (j5 >= j4 || j5 < jT) ? (j5 >= jT || j5 < j4) ? "select" : "onSend" : "onReceive";
                } else if (objK instanceof C0378mj) {
                    string = "receiveCatching";
                } else if (objK instanceof Fq) {
                    string = "EB(" + objK + ')';
                } else if (Intrinsics.areEqual(objK, AbstractC0474q3.f) ? true : Intrinsics.areEqual(objK, AbstractC0474q3.g)) {
                    string = "resuming_sender";
                } else {
                    if (!(objK == null ? true : Intrinsics.areEqual(objK, AbstractC0474q3.e) ? true : Intrinsics.areEqual(objK, AbstractC0474q3.i) ? true : Intrinsics.areEqual(objK, AbstractC0474q3.h) ? true : Intrinsics.areEqual(objK, AbstractC0474q3.k) ? true : Intrinsics.areEqual(objK, AbstractC0474q3.j) ? true : Intrinsics.areEqual(objK, AbstractC0474q3.l))) {
                        string = objK.toString();
                    }
                }
                if (obj2 != null) {
                    sb.append("(" + string + ',' + obj2 + "),");
                } else {
                    sb.append(string + ',');
                }
            }
            c0309k6 = (C0309k6) c0309k6.b();
            if (c0309k6 == null) {
                break;
            }
            i3 = 0;
        }
        if (StringsKt.last(sb) == ',') {
            Intrinsics.checkNotNullExpressionValue(sb.deleteCharAt(sb.length() - 1), "this.deleteCharAt(index)");
        }
        sb.append("]");
        return sb.toString();
    }

    public final boolean v(long j2, boolean z) {
        int i2 = (int) (j2 >> 60);
        if (i2 != 0 && i2 != 1) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = e;
            if (i2 == 2) {
                m(1152921504606846975L & j2);
                if (z) {
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i;
                        C0309k6 c0309k6Q = (C0309k6) atomicReferenceFieldUpdater.get(this);
                        long j3 = atomicLongFieldUpdater.get(this);
                        if (t() <= j3) {
                            break;
                        }
                        long j4 = AbstractC0474q3.b;
                        long j5 = j3 / j4;
                        if (c0309k6Q.d != j5 && (c0309k6Q = q(j5, c0309k6Q)) == null) {
                            if (((C0309k6) atomicReferenceFieldUpdater.get(this)).d < j5) {
                                break;
                            }
                        } else {
                            c0309k6Q.a();
                            int i3 = (int) (j3 % j4);
                            while (true) {
                                Object objK = c0309k6Q.k(i3);
                                if (objK != null && objK != AbstractC0474q3.e) {
                                    if (objK != AbstractC0474q3.d && (objK == AbstractC0474q3.j || objK == AbstractC0474q3.l || objK == AbstractC0474q3.i || objK == AbstractC0474q3.h || (objK != AbstractC0474q3.g && (objK == AbstractC0474q3.f || j3 != atomicLongFieldUpdater.get(this))))) {
                                        break;
                                        break;
                                        break;
                                        break;
                                        break;
                                        break;
                                    }
                                } else if (c0309k6Q.j(i3, objK, AbstractC0474q3.h)) {
                                    p();
                                    break;
                                }
                            }
                            e.compareAndSet(this, j3, j3 + 1);
                        }
                    }
                }
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException(AbstractC0517rj.h(i2, "unexpected close status: ").toString());
                }
                C0309k6 c0309k6M = m(1152921504606846975L & j2);
                Object objU = null;
                loop0: do {
                    for (int i4 = AbstractC0474q3.b - 1; -1 < i4; i4--) {
                        long j6 = (c0309k6M.d * ((long) AbstractC0474q3.b)) + ((long) i4);
                        while (true) {
                            Object objK2 = c0309k6M.k(i4);
                            if (objK2 == AbstractC0474q3.i) {
                                break loop0;
                            }
                            if (objK2 != AbstractC0474q3.d) {
                                if (objK2 != AbstractC0474q3.e && objK2 != null) {
                                    if (!(objK2 instanceof Eq) && !(objK2 instanceof Fq)) {
                                        C0248i0 c0248i0 = AbstractC0474q3.g;
                                        if (objK2 == c0248i0 || objK2 == AbstractC0474q3.f) {
                                            break loop0;
                                        }
                                        if (objK2 != c0248i0) {
                                            break;
                                        }
                                    } else {
                                        if (j6 < atomicLongFieldUpdater.get(this)) {
                                            break loop0;
                                        }
                                        Eq eq = objK2 instanceof Fq ? ((Fq) objK2).a : (Eq) objK2;
                                        if (c0309k6M.j(i4, objK2, AbstractC0474q3.l)) {
                                            objU = Hc.u(objU, eq);
                                            c0309k6M.m(i4, null);
                                            c0309k6M.h();
                                            break;
                                        }
                                    }
                                } else {
                                    if (c0309k6M.j(i4, objK2, AbstractC0474q3.l)) {
                                        c0309k6M.h();
                                        break;
                                    }
                                }
                            } else {
                                if (j6 < atomicLongFieldUpdater.get(this)) {
                                    break loop0;
                                }
                                if (c0309k6M.j(i4, objK2, AbstractC0474q3.l)) {
                                    c0309k6M.m(i4, null);
                                    c0309k6M.h();
                                    break;
                                }
                            }
                        }
                    }
                    c0309k6M = (C0309k6) ((AbstractC0199g7) AbstractC0199g7.c.get(c0309k6M));
                } while (c0309k6M != null);
                if (objU != null) {
                    if (objU instanceof ArrayList) {
                        Intrinsics.checkNotNull(objU, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>{ kotlin.collections.TypeAliasesKt.ArrayList<E of kotlinx.coroutines.internal.InlineList> }");
                        ArrayList arrayList = (ArrayList) objU;
                        for (int size = arrayList.size() - 1; -1 < size; size--) {
                            D((Eq) arrayList.get(size), false);
                        }
                    } else {
                        D((Eq) objU, false);
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean w() {
        return v(d.get(this), true);
    }

    public boolean x() {
        return false;
    }

    public final boolean y() {
        long j2 = f.get(this);
        return j2 == 0 || j2 == LongCompanionObject.MAX_VALUE;
    }

    public final void z(long j2, C0309k6 c0309k6) {
        C0309k6 c0309k7;
        C0309k6 c0309k8;
        while (c0309k6.d < j2 && (c0309k8 = (C0309k6) c0309k6.b()) != null) {
            c0309k6 = c0309k8;
        }
        while (true) {
            if (!c0309k6.c() || (c0309k7 = (C0309k6) c0309k6.b()) == null) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = j;
                    AbstractC0296jl abstractC0296jl = (AbstractC0296jl) atomicReferenceFieldUpdater.get(this);
                    if (abstractC0296jl.d >= c0309k6.d) {
                        return;
                    }
                    if (!c0309k6.i()) {
                        break;
                    }
                    if (atomicReferenceFieldUpdater.compareAndSet(this, abstractC0296jl, c0309k6)) {
                        if (abstractC0296jl.e()) {
                            abstractC0296jl.d();
                            return;
                        }
                        return;
                    } else if (c0309k6.e()) {
                        c0309k6.d();
                    }
                }
            } else {
                c0309k6 = c0309k7;
            }
        }
    }
}
