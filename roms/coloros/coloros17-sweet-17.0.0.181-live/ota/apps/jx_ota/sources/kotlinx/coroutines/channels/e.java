package kotlinx.coroutines.channels;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.internal.UndeliveredElementException;
import kotlinx.coroutines.selects.TrySelectDetailedResult;
import kotlinx.coroutines.t1;

/* JADX INFO: loaded from: classes2.dex */
public class e implements h {
    public static final /* synthetic */ AtomicLongFieldUpdater d = AtomicLongFieldUpdater.newUpdater(e.class, "sendersAndCloseStatus$volatile");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f11017e = AtomicLongFieldUpdater.newUpdater(e.class, "receivers$volatile");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f11018f = AtomicLongFieldUpdater.newUpdater(e.class, "bufferEnd$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f11019g = AtomicLongFieldUpdater.newUpdater(e.class, "completedExpandBuffersAndPauseFlag$volatile");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f11020h = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "sendSegment$volatile");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f11021i = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "receiveSegment$volatile");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f11022j = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "bufferEndSegment$volatile");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f11023p = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "_closeCause$volatile");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f11024r = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "closeHandler$volatile");
    private volatile /* synthetic */ Object _closeCause$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final sf.b f11026b;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    public final kotlinx.coroutines.h c;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    public e(int i9, sf.b bVar) {
        this.f11025a = i9;
        this.f11026b = bVar;
        if (i9 < 0) {
            throw new IllegalArgumentException(androidx.view.e.h(i9, "Invalid channel capacity: ", ", should be >=0").toString());
        }
        m mVar = f.f11027a;
        this.bufferEnd$volatile = i9 != 0 ? i9 != Integer.MAX_VALUE ? i9 : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = f11018f.get(this);
        m mVar2 = new m(0L, null, this, 3);
        this.sendSegment$volatile = mVar2;
        this.receiveSegment$volatile = mVar2;
        if (E()) {
            mVar2 = f.f11027a;
            kotlin.jvm.internal.j.e(mVar2, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment$volatile = mVar2;
        this.c = bVar != null ? new kotlinx.coroutines.h(this, 1) : null;
        this._closeCause$volatile = f.f11043s;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static Object H(e eVar, ContinuationImpl continuationImpl) {
        BufferedChannel$receiveCatching$1 bufferedChannel$receiveCatching$1;
        Object objI;
        if (continuationImpl instanceof BufferedChannel$receiveCatching$1) {
            bufferedChannel$receiveCatching$1 = (BufferedChannel$receiveCatching$1) continuationImpl;
            int i9 = bufferedChannel$receiveCatching$1.label;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                bufferedChannel$receiveCatching$1.label = i9 - Integer.MIN_VALUE;
            } else {
                bufferedChannel$receiveCatching$1 = new BufferedChannel$receiveCatching$1(eVar, continuationImpl);
            }
        } else {
            bufferedChannel$receiveCatching$1 = new BufferedChannel$receiveCatching$1(eVar, continuationImpl);
        }
        BufferedChannel$receiveCatching$1 bufferedChannel$receiveCatching$2 = bufferedChannel$receiveCatching$1;
        Object obj = bufferedChannel$receiveCatching$2.result;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = bufferedChannel$receiveCatching$2.label;
        if (i10 == 0) {
            kotlin.d.b(obj);
            m mVar = (m) f11021i.get(eVar);
            while (!eVar.B()) {
                long andIncrement = f11017e.getAndIncrement(eVar);
                long j2 = f.f11028b;
                long j3 = andIncrement / j2;
                int i11 = (int) (andIncrement % j2);
                if (mVar.c != j3) {
                    m mVarQ = eVar.q(j3, mVar);
                    if (mVarQ == null) {
                        continue;
                    } else {
                        mVar = mVarQ;
                    }
                }
                Object objN = eVar.N(mVar, i11, andIncrement, null);
                if (objN == f.f11037m) {
                    throw new IllegalStateException("unexpected");
                }
                if (objN == f.f11039o) {
                    if (andIncrement < eVar.y()) {
                        mVar.a();
                    }
                } else {
                    if (objN != f.f11038n) {
                        mVar.a();
                        return objN;
                    }
                    bufferedChannel$receiveCatching$2.label = 1;
                    objI = eVar.I(mVar, i11, andIncrement, bufferedChannel$receiveCatching$2);
                    if (objI == obj2) {
                        return obj2;
                    }
                }
            }
            return new j(eVar.s());
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.d.b(obj);
        objI = ((l) obj).f11049a;
        return objI;
    }

    public static final m a(e eVar, long j2, m mVar) {
        Object objD;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j3;
        long j4;
        eVar.getClass();
        m mVar2 = f.f11027a;
        BufferedChannelKt$createSegmentFunction$1 bufferedChannelKt$createSegmentFunction$1 = BufferedChannelKt$createSegmentFunction$1.INSTANCE;
        loop0: while (true) {
            objD = kotlinx.coroutines.internal.a.d(mVar, j2, bufferedChannelKt$createSegmentFunction$1);
            if (!kotlinx.coroutines.internal.a.g(objD)) {
                kotlinx.coroutines.internal.q qVarE = kotlinx.coroutines.internal.a.e(objD);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f11020h;
                    kotlinx.coroutines.internal.q qVar = (kotlinx.coroutines.internal.q) atomicReferenceFieldUpdater.get(eVar);
                    if (qVar.c >= qVarE.c) {
                        break loop0;
                    }
                    if (!qVarE.j()) {
                        break;
                    }
                    if (atomicReferenceFieldUpdater.compareAndSet(eVar, qVar, qVarE)) {
                        if (!qVar.f()) {
                            break loop0;
                        }
                        qVar.e();
                        break loop0;
                    }
                    if (qVarE.f()) {
                        qVarE.e();
                    }
                }
            } else {
                break;
            }
        }
        boolean zG = kotlinx.coroutines.internal.a.g(objD);
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f11017e;
        if (zG) {
            eVar.C();
            if (mVar.c * ((long) f.f11028b) >= atomicLongFieldUpdater2.get(eVar)) {
                return null;
            }
            mVar.a();
            return null;
        }
        m mVar3 = (m) kotlinx.coroutines.internal.a.e(objD);
        long j10 = mVar3.c;
        if (j10 <= j2) {
            return mVar3;
        }
        long j11 = ((long) f.f11028b) * j10;
        do {
            atomicLongFieldUpdater = d;
            j3 = atomicLongFieldUpdater.get(eVar);
            j4 = 1152921504606846975L & j3;
            if (j4 >= j11) {
                break;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(eVar, j3, j4 + (((long) ((int) (j3 >> 60))) << 60)));
        if (j10 * ((long) f.f11028b) >= atomicLongFieldUpdater2.get(eVar)) {
            return null;
        }
        mVar3.a();
        return null;
    }

    public static final void c(e eVar, Object obj, kotlinx.coroutines.i iVar) throws IllegalAccessException, InvocationTargetException {
        sf.b bVar = eVar.f11026b;
        if (bVar != null) {
            kotlinx.coroutines.internal.a.a(bVar, obj, iVar.f11146e);
        }
        iVar.resumeWith(Result.m48constructorimpl(kotlin.d.a(eVar.x())));
    }

    public static final void d(e eVar, t1 t1Var, m mVar, int i9) {
        eVar.getClass();
        t1Var.b(mVar, i9 + f.f11028b);
    }

    public static final void g(e eVar, kotlinx.coroutines.selects.f fVar) {
        eVar.getClass();
        m mVar = (m) f11021i.get(eVar);
        while (!eVar.B()) {
            long andIncrement = f11017e.getAndIncrement(eVar);
            long j2 = f.f11028b;
            long j3 = andIncrement / j2;
            int i9 = (int) (andIncrement % j2);
            if (mVar.c != j3) {
                m mVarQ = eVar.q(j3, mVar);
                if (mVarQ == null) {
                    continue;
                } else {
                    mVar = mVarQ;
                }
            }
            Object objN = eVar.N(mVar, i9, andIncrement, fVar);
            if (objN == f.f11037m) {
                t1 t1Var = fVar instanceof t1 ? (t1) fVar : null;
                if (t1Var != null) {
                    t1Var.b(mVar, i9);
                    return;
                }
                return;
            }
            if (objN != f.f11039o) {
                if (objN == f.f11038n) {
                    throw new IllegalStateException("unexpected");
                }
                mVar.a();
                fVar.e(objN);
                return;
            }
            if (andIncrement < eVar.y()) {
                mVar.a();
            }
        }
        fVar.e(f.f11036l);
    }

    public static final int h(e eVar, m mVar, int i9, Object obj, long j2, Object obj2, boolean z10) {
        eVar.getClass();
        mVar.n(i9, obj);
        if (z10) {
            return eVar.O(mVar, i9, obj, j2, obj2, z10);
        }
        Object objL = mVar.l(i9);
        if (objL == null) {
            if (eVar.i(j2)) {
                if (mVar.k(i9, null, f.d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (mVar.k(i9, null, obj2)) {
                    return 2;
                }
            }
        } else if (objL instanceof t1) {
            mVar.n(i9, null);
            if (eVar.L(objL, obj)) {
                mVar.o(i9, f.f11033i);
                return 0;
            }
            com.google.gson.internal.b bVar = f.f11035k;
            if (mVar.f11051f.getAndSet((i9 * 2) + 1, bVar) != bVar) {
                mVar.m(i9, true);
            }
            return 5;
        }
        return eVar.O(mVar, i9, obj, j2, obj2, z10);
    }

    public static void z(e eVar) {
        eVar.getClass();
        AtomicLongFieldUpdater atomicLongFieldUpdater = f11019g;
        if ((atomicLongFieldUpdater.addAndGet(eVar, 1L) & 4611686018427387904L) != 0) {
            while ((atomicLongFieldUpdater.get(eVar) & 4611686018427387904L) != 0) {
            }
        }
    }

    public final boolean A(long j2, boolean z10) throws IllegalAccessException, InvocationTargetException {
        int i9 = (int) (j2 >> 60);
        if (i9 == 0 || i9 == 1) {
            return false;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f11017e;
        if (i9 == 2) {
            l(j2 & 1152921504606846975L);
            if (z10) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f11021i;
                    m mVarQ = (m) atomicReferenceFieldUpdater.get(this);
                    long j3 = atomicLongFieldUpdater.get(this);
                    if (y() <= j3) {
                        break;
                    }
                    long j4 = f.f11028b;
                    long j10 = j3 / j4;
                    if (mVarQ.c != j10 && (mVarQ = q(j10, mVarQ)) == null) {
                        if (((m) atomicReferenceFieldUpdater.get(this)).c < j10) {
                            break;
                        }
                    } else {
                        mVarQ.a();
                        int i10 = (int) (j3 % j4);
                        while (true) {
                            Object objL = mVarQ.l(i10);
                            if (objL != null && objL != f.f11029e) {
                                if (objL != f.d) {
                                    if (objL != f.f11034j && objL != f.f11036l && objL != f.f11033i && objL != f.f11032h) {
                                        if (objL != f.f11031g) {
                                            if (objL == f.f11030f || j3 != atomicLongFieldUpdater.get(this)) {
                                                break;
                                                break;
                                            }
                                            return false;
                                        }
                                        return false;
                                    }
                                    break;
                                    break;
                                    break;
                                    break;
                                }
                                return false;
                            }
                            if (mVarQ.k(i10, objL, f.f11032h)) {
                                p();
                                break;
                            }
                        }
                        f11017e.compareAndSet(this, j3, j3 + 1);
                    }
                }
            }
        } else {
            if (i9 != 3) {
                throw new IllegalStateException(androidx.view.e.f(i9, "unexpected close status: ").toString());
            }
            m mVarL = l(j2 & 1152921504606846975L);
            UndeliveredElementException undeliveredElementExceptionB = null;
            Object objH = null;
            loop0: do {
                for (int i11 = f.f11028b - 1; -1 < i11; i11--) {
                    long j11 = (mVarL.c * ((long) f.f11028b)) + ((long) i11);
                    while (true) {
                        Object objL2 = mVarL.l(i11);
                        if (objL2 == f.f11033i) {
                            break loop0;
                        }
                        com.google.gson.internal.b bVar = f.d;
                        AtomicReferenceArray atomicReferenceArray = mVarL.f11051f;
                        sf.b bVar2 = this.f11026b;
                        if (objL2 != bVar) {
                            if (objL2 != f.f11029e && objL2 != null) {
                                if (!(objL2 instanceof t1) && !(objL2 instanceof x)) {
                                    com.google.gson.internal.b bVar3 = f.f11031g;
                                    if (objL2 == bVar3 || objL2 == f.f11030f) {
                                        break loop0;
                                    }
                                    if (objL2 != bVar3) {
                                        break;
                                    }
                                } else {
                                    if (j11 < atomicLongFieldUpdater.get(this)) {
                                        break loop0;
                                    }
                                    t1 t1Var = objL2 instanceof x ? ((x) objL2).f11057a : (t1) objL2;
                                    if (mVarL.k(i11, objL2, f.f11036l)) {
                                        if (bVar2 != null) {
                                            undeliveredElementExceptionB = kotlinx.coroutines.internal.a.b(bVar2, atomicReferenceArray.get(i11 * 2), undeliveredElementExceptionB);
                                        }
                                        objH = kotlinx.coroutines.internal.a.h(objH, t1Var);
                                        mVarL.n(i11, null);
                                        mVarL.i();
                                        break;
                                    }
                                }
                            } else if (mVarL.k(i11, objL2, f.f11036l)) {
                                mVarL.i();
                                break;
                            }
                        } else {
                            if (j11 < atomicLongFieldUpdater.get(this)) {
                                break loop0;
                            }
                            if (mVarL.k(i11, objL2, f.f11036l)) {
                                if (bVar2 != null) {
                                    undeliveredElementExceptionB = kotlinx.coroutines.internal.a.b(bVar2, atomicReferenceArray.get(i11 * 2), undeliveredElementExceptionB);
                                }
                                mVarL.n(i11, null);
                                mVarL.i();
                                break;
                            }
                        }
                    }
                }
                mVarL = (m) ((kotlinx.coroutines.internal.b) kotlinx.coroutines.internal.b.f11156b.get(mVarL));
            } while (mVarL != null);
            if (objH != null) {
                if (objH instanceof ArrayList) {
                    ArrayList arrayList = (ArrayList) objH;
                    for (int size = arrayList.size() - 1; -1 < size; size--) {
                        K((t1) arrayList.get(size), false);
                    }
                } else {
                    K((t1) objH, false);
                }
            }
            if (undeliveredElementExceptionB != null) {
                throw undeliveredElementExceptionB;
            }
        }
        return true;
    }

    public final boolean B() {
        return A(d.get(this), true);
    }

    public boolean C() {
        return A(d.get(this), false);
    }

    public boolean D() {
        return false;
    }

    public final boolean E() {
        long j2 = f11018f.get(this);
        return j2 == 0 || j2 == Long.MAX_VALUE;
    }

    public final void F(long j2, m mVar) {
        m mVar2;
        m mVar3;
        while (mVar.c < j2 && (mVar3 = (m) mVar.b()) != null) {
            mVar = mVar3;
        }
        while (true) {
            if (!mVar.c() || (mVar2 = (m) mVar.b()) == null) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f11022j;
                    kotlinx.coroutines.internal.q qVar = (kotlinx.coroutines.internal.q) atomicReferenceFieldUpdater.get(this);
                    if (qVar.c >= mVar.c) {
                        return;
                    }
                    if (!mVar.j()) {
                        break;
                    }
                    if (atomicReferenceFieldUpdater.compareAndSet(this, qVar, mVar)) {
                        if (qVar.f()) {
                            qVar.e();
                            return;
                        }
                        return;
                    } else if (mVar.f()) {
                        mVar.e();
                    }
                }
            } else {
                mVar = mVar2;
            }
        }
    }

    public final Object G(Object obj, kotlin.coroutines.c cVar) throws IllegalAccessException, InvocationTargetException {
        UndeliveredElementException undeliveredElementExceptionB;
        kotlinx.coroutines.i iVar = new kotlinx.coroutines.i(1, v6.a.A(cVar));
        iVar.v();
        sf.b bVar = this.f11026b;
        if (bVar == null || (undeliveredElementExceptionB = kotlinx.coroutines.internal.a.b(bVar, obj, null)) == null) {
            iVar.resumeWith(Result.m48constructorimpl(kotlin.d.a(x())));
        } else {
            hg.c.a(undeliveredElementExceptionB, x());
            iVar.resumeWith(Result.m48constructorimpl(kotlin.d.a(undeliveredElementExceptionB)));
        }
        Object objU = iVar.u();
        return objU == CoroutineSingletons.COROUTINE_SUSPENDED ? objU : kotlin.n.f10928a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object I(m mVar, int i9, long j2, ContinuationImpl continuationImpl) {
        BufferedChannel$receiveCatchingOnNoWaiterSuspend$1 bufferedChannel$receiveCatchingOnNoWaiterSuspend$1;
        l lVar;
        if (continuationImpl instanceof BufferedChannel$receiveCatchingOnNoWaiterSuspend$1) {
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1 = (BufferedChannel$receiveCatchingOnNoWaiterSuspend$1) continuationImpl;
            int i10 = bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.label = i10 - Integer.MIN_VALUE;
            } else {
                bufferedChannel$receiveCatchingOnNoWaiterSuspend$1 = new BufferedChannel$receiveCatchingOnNoWaiterSuspend$1(this, continuationImpl);
            }
        } else {
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1 = new BufferedChannel$receiveCatchingOnNoWaiterSuspend$1(this, continuationImpl);
        }
        Object objU = bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.label;
        if (i11 == 0) {
            kotlin.d.b(objU);
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.L$0 = this;
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.L$1 = mVar;
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.I$0 = i9;
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.J$0 = j2;
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.label = 1;
            kotlinx.coroutines.i iVarL = a0.l(v6.a.A(bufferedChannel$receiveCatchingOnNoWaiterSuspend$1));
            try {
                t tVar = new t(iVarL);
                Object objN = N(mVar, i9, j2, tVar);
                if (objN != f.f11037m) {
                    Object obj = f.f11039o;
                    BufferedChannel$bindCancellationFunResult$1 bufferedChannel$bindCancellationFunResult$1 = null;
                    sf.b bVar = this.f11026b;
                    if (objN == obj) {
                        if (j2 < y()) {
                            mVar.a();
                        }
                        m mVar2 = (m) f11021i.get(this);
                        while (true) {
                            if (B()) {
                                iVarL.resumeWith(Result.m48constructorimpl(new l(new j(s()))));
                                break;
                            }
                            long andIncrement = f11017e.getAndIncrement(this);
                            long j3 = f.f11028b;
                            long j4 = andIncrement / j3;
                            int i12 = (int) (andIncrement % j3);
                            if (mVar2.c != j4) {
                                m mVarQ = q(j4, mVar2);
                                if (mVarQ != null) {
                                    mVar2 = mVarQ;
                                }
                            }
                            Object objN2 = N(mVar2, i12, andIncrement, tVar);
                            if (objN2 == f.f11037m) {
                                tVar.b(mVar2, i12);
                                break;
                            }
                            if (objN2 == f.f11039o) {
                                if (andIncrement < y()) {
                                    mVar2.a();
                                }
                            } else {
                                if (objN2 == f.f11038n) {
                                    throw new IllegalStateException("unexpected");
                                }
                                mVar2.a();
                                lVar = new l(objN2);
                                if (bVar != null) {
                                    bufferedChannel$bindCancellationFunResult$1 = new BufferedChannel$bindCancellationFunResult$1(this);
                                }
                            }
                        }
                    } else {
                        mVar.a();
                        lVar = new l(objN);
                        if (bVar != null) {
                            bufferedChannel$bindCancellationFunResult$1 = new BufferedChannel$bindCancellationFunResult$1(this);
                        }
                    }
                    iVarL.l(lVar, bufferedChannel$bindCancellationFunResult$1);
                    break;
                }
                tVar.b(mVar, i9);
                objU = iVarL.u();
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (objU == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } catch (Throwable th) {
                iVarL.B();
                throw th;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.d.b(objU);
        }
        return ((l) objU).f11049a;
    }

    public void J(kotlinx.coroutines.selects.f fVar, Object obj) throws IllegalAccessException, InvocationTargetException {
        m mVar;
        m mVar2 = (m) f11020h.get(this);
        while (true) {
            long andIncrement = d.getAndIncrement(this);
            long j2 = andIncrement & 1152921504606846975L;
            boolean zA = A(andIncrement, false);
            long j3 = f.f11028b;
            long j4 = j2 / j3;
            int i9 = (int) (j2 % j3);
            long j10 = mVar2.c;
            sf.b bVar = this.f11026b;
            if (j10 != j4) {
                m mVarA = a(this, j4, mVar2);
                if (mVarA != null) {
                    mVar = mVarA;
                } else if (zA) {
                    if (bVar == null) {
                        break;
                    }
                    kotlinx.coroutines.internal.a.a(bVar, obj, fVar.getContext());
                    break;
                }
            } else {
                mVar = mVar2;
            }
            m mVar3 = mVar;
            int iH = h(this, mVar, i9, obj, j2, fVar, zA);
            kotlin.n nVar = kotlin.n.f10928a;
            if (iH == 0) {
                mVar3.a();
            } else if (iH != 1) {
                if (iH == 2) {
                    if (zA) {
                        mVar3.i();
                        if (bVar == null) {
                            break;
                        }
                        kotlinx.coroutines.internal.a.a(bVar, obj, fVar.getContext());
                        break;
                    }
                    t1 t1Var = fVar instanceof t1 ? (t1) fVar : null;
                    if (t1Var != null) {
                        d(this, t1Var, mVar3, i9);
                        return;
                    }
                    return;
                }
                if (iH == 3) {
                    throw new IllegalStateException("unexpected");
                }
                if (iH == 4) {
                    if (j2 < f11017e.get(this)) {
                        mVar3.a();
                    }
                    if (bVar == null) {
                        break;
                    }
                    kotlinx.coroutines.internal.a.a(bVar, obj, fVar.getContext());
                    break;
                }
                if (iH == 5) {
                    mVar3.a();
                }
                mVar2 = mVar3;
            }
            fVar.e(nVar);
            return;
        }
        fVar.e(f.f11036l);
    }

    public final void K(t1 t1Var, boolean z10) {
        if (t1Var instanceof kotlinx.coroutines.g) {
            ((kotlin.coroutines.c) t1Var).resumeWith(Result.m48constructorimpl(kotlin.d.a(z10 ? t() : x())));
            return;
        }
        if (t1Var instanceof t) {
            ((t) t1Var).f11056a.resumeWith(Result.m48constructorimpl(new l(new j(s()))));
            return;
        }
        if (!(t1Var instanceof d)) {
            if (t1Var instanceof kotlinx.coroutines.selects.f) {
                ((kotlinx.coroutines.selects.f) t1Var).c(this, f.f11036l);
                return;
            } else {
                throw new IllegalStateException(("Unexpected waiter: " + t1Var).toString());
            }
        }
        d dVar = (d) t1Var;
        kotlinx.coroutines.i iVar = dVar.f11016b;
        kotlin.jvm.internal.j.d(iVar);
        dVar.f11016b = null;
        dVar.f11015a = f.f11036l;
        Throwable thS = dVar.c.s();
        if (thS == null) {
            iVar.resumeWith(Result.m48constructorimpl(Boolean.FALSE));
        } else {
            iVar.resumeWith(Result.m48constructorimpl(kotlin.d.a(thS)));
        }
    }

    public final boolean L(Object obj, Object obj2) {
        if (obj instanceof kotlinx.coroutines.selects.f) {
            return ((kotlinx.coroutines.selects.f) obj).c(this, obj2);
        }
        boolean z10 = obj instanceof t;
        sf.b bVar = this.f11026b;
        if (z10) {
            kotlin.jvm.internal.j.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveCatching<E of kotlinx.coroutines.channels.BufferedChannel>");
            return f.a(((t) obj).f11056a, new l(obj2), bVar != null ? new BufferedChannel$bindCancellationFunResult$1(this) : null);
        }
        if (!(obj instanceof d)) {
            if (obj instanceof kotlinx.coroutines.g) {
                kotlin.jvm.internal.j.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
                return f.a((kotlinx.coroutines.g) obj, obj2, bVar != null ? new BufferedChannel$bindCancellationFun$2(this) : null);
            }
            throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
        }
        kotlin.jvm.internal.j.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
        d dVar = (d) obj;
        kotlinx.coroutines.i iVar = dVar.f11016b;
        kotlin.jvm.internal.j.d(iVar);
        dVar.f11016b = null;
        dVar.f11015a = obj2;
        Boolean bool = Boolean.TRUE;
        sf.b bVar2 = dVar.c.f11026b;
        return f.a(iVar, bool, bVar2 != null ? new b(0, bVar2, obj2) : null);
    }

    public final boolean M(Object obj, m mVar, int i9) {
        TrySelectDetailedResult trySelectDetailedResult;
        boolean z10 = obj instanceof kotlinx.coroutines.g;
        kotlin.n nVar = kotlin.n.f10928a;
        if (z10) {
            kotlin.jvm.internal.j.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return f.a((kotlinx.coroutines.g) obj, nVar, null);
        }
        if (!(obj instanceof kotlinx.coroutines.selects.f)) {
            throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
        }
        kotlin.jvm.internal.j.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
        int iL = ((kotlinx.coroutines.selects.e) obj).l(this, nVar);
        if (iL == 0) {
            trySelectDetailedResult = TrySelectDetailedResult.SUCCESSFUL;
        } else if (iL == 1) {
            trySelectDetailedResult = TrySelectDetailedResult.REREGISTER;
        } else if (iL == 2) {
            trySelectDetailedResult = TrySelectDetailedResult.CANCELLED;
        } else {
            if (iL != 3) {
                throw new IllegalStateException(("Unexpected internal result: " + iL).toString());
            }
            trySelectDetailedResult = TrySelectDetailedResult.ALREADY_SELECTED;
        }
        if (trySelectDetailedResult == TrySelectDetailedResult.REREGISTER) {
            mVar.n(i9, null);
        }
        return trySelectDetailedResult == TrySelectDetailedResult.SUCCESSFUL;
    }

    public final Object N(m mVar, int i9, long j2, Object obj) {
        Object objL = mVar.l(i9);
        AtomicReferenceArray atomicReferenceArray = mVar.f11051f;
        AtomicLongFieldUpdater atomicLongFieldUpdater = d;
        if (objL == null) {
            if (j2 >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return f.f11038n;
                }
                if (mVar.k(i9, objL, obj)) {
                    p();
                    return f.f11037m;
                }
            }
        } else if (objL == f.d && mVar.k(i9, objL, f.f11033i)) {
            p();
            Object obj2 = atomicReferenceArray.get(i9 * 2);
            mVar.n(i9, null);
            return obj2;
        }
        while (true) {
            Object objL2 = mVar.l(i9);
            if (objL2 == null || objL2 == f.f11029e) {
                if (j2 < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                    if (mVar.k(i9, objL2, f.f11032h)) {
                        p();
                        return f.f11039o;
                    }
                } else {
                    if (obj == null) {
                        return f.f11038n;
                    }
                    if (mVar.k(i9, objL2, obj)) {
                        p();
                        return f.f11037m;
                    }
                }
            } else {
                if (objL2 != f.d) {
                    com.google.gson.internal.b bVar = f.f11034j;
                    if (objL2 != bVar && objL2 != f.f11032h) {
                        if (objL2 == f.f11036l) {
                            p();
                            return f.f11039o;
                        }
                        if (objL2 != f.f11031g && mVar.k(i9, objL2, f.f11030f)) {
                            boolean z10 = objL2 instanceof x;
                            if (z10) {
                                objL2 = ((x) objL2).f11057a;
                            }
                            if (M(objL2, mVar, i9)) {
                                mVar.o(i9, f.f11033i);
                                p();
                                Object obj3 = atomicReferenceArray.get(i9 * 2);
                                mVar.n(i9, null);
                                return obj3;
                            }
                            mVar.o(i9, bVar);
                            mVar.i();
                            if (z10) {
                                p();
                            }
                            return f.f11039o;
                        }
                    }
                    return f.f11039o;
                }
                if (mVar.k(i9, objL2, f.f11033i)) {
                    p();
                    Object obj4 = atomicReferenceArray.get(i9 * 2);
                    mVar.n(i9, null);
                    return obj4;
                }
            }
        }
    }

    public final int O(m mVar, int i9, Object obj, long j2, Object obj2, boolean z10) {
        while (true) {
            Object objL = mVar.l(i9);
            if (objL == null) {
                if (!i(j2) || z10) {
                    if (z10) {
                        if (mVar.k(i9, null, f.f11034j)) {
                            mVar.i();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (mVar.k(i9, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (mVar.k(i9, null, f.d)) {
                    return 1;
                }
            } else {
                if (objL != f.f11029e) {
                    com.google.gson.internal.b bVar = f.f11035k;
                    if (objL == bVar) {
                        mVar.n(i9, null);
                        return 5;
                    }
                    if (objL == f.f11032h) {
                        mVar.n(i9, null);
                        return 5;
                    }
                    if (objL == f.f11036l) {
                        mVar.n(i9, null);
                        C();
                        return 4;
                    }
                    mVar.n(i9, null);
                    if (objL instanceof x) {
                        objL = ((x) objL).f11057a;
                    }
                    if (L(objL, obj)) {
                        mVar.o(i9, f.f11033i);
                        return 0;
                    }
                    if (mVar.f11051f.getAndSet((i9 * 2) + 1, bVar) == bVar) {
                        return 5;
                    }
                    mVar.m(i9, true);
                    return 5;
                }
                if (mVar.k(i9, objL, f.d)) {
                    return 1;
                }
            }
        }
    }

    public final void P(long j2) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j3;
        long j4;
        if (E()) {
            return;
        }
        do {
            atomicLongFieldUpdater = f11018f;
        } while (atomicLongFieldUpdater.get(this) <= j2);
        int i9 = f.c;
        int i10 = 0;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f11019g;
            if (i10 >= i9) {
                do {
                    j3 = atomicLongFieldUpdater2.get(this);
                } while (!atomicLongFieldUpdater2.compareAndSet(this, j3, 4611686018427387904L + (j3 & 4611686018427387903L)));
                while (true) {
                    long j10 = atomicLongFieldUpdater.get(this);
                    long j11 = atomicLongFieldUpdater2.get(this);
                    long j12 = j11 & 4611686018427387903L;
                    boolean z10 = (j11 & 4611686018427387904L) != 0;
                    if (j10 == j12 && j10 == atomicLongFieldUpdater.get(this)) {
                        break;
                    } else if (!z10) {
                        atomicLongFieldUpdater2.compareAndSet(this, j11, j12 + 4611686018427387904L);
                    }
                }
                do {
                    j4 = atomicLongFieldUpdater2.get(this);
                } while (!atomicLongFieldUpdater2.compareAndSet(this, j4, j4 & 4611686018427387903L));
                return;
            }
            long j13 = atomicLongFieldUpdater.get(this);
            if (j13 == (atomicLongFieldUpdater2.get(this) & 4611686018427387903L) && j13 == atomicLongFieldUpdater.get(this)) {
                return;
            } else {
                i10++;
            }
        }
    }

    @Override // kotlinx.coroutines.channels.u
    public final void b(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        k(cancellationException, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.channels.u
    public final Object e(kotlin.coroutines.c cVar) throws Throwable {
        m mVar;
        kotlinx.coroutines.i iVar;
        kotlinx.coroutines.i iVar2;
        m mVar2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f11021i;
        m mVar3 = (m) atomicReferenceFieldUpdater.get(this);
        while (!B()) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f11017e;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j2 = f.f11028b;
            long j3 = andIncrement / j2;
            int i9 = (int) (andIncrement % j2);
            if (mVar3.c != j3) {
                m mVarQ = q(j3, mVar3);
                if (mVarQ == null) {
                    continue;
                } else {
                    mVar = mVarQ;
                }
            } else {
                mVar = mVar3;
            }
            Object objN = N(mVar, i9, andIncrement, null);
            com.google.gson.internal.b bVar = f.f11037m;
            if (objN == bVar) {
                throw new IllegalStateException("unexpected");
            }
            Object obj = f.f11039o;
            if (objN == obj) {
                if (andIncrement < y()) {
                    mVar.a();
                }
                mVar3 = mVar;
            } else {
                if (objN != f.f11038n) {
                    mVar.a();
                    return objN;
                }
                kotlinx.coroutines.i iVarL = a0.l(v6.a.A(cVar));
                try {
                    Object objN2 = N(mVar, i9, andIncrement, iVarL);
                    try {
                        if (objN2 != bVar) {
                            iVar2 = iVarL;
                            BufferedChannel$bindCancellationFun$2 bufferedChannel$bindCancellationFun$2 = null;
                            sf.b bVar2 = this.f11026b;
                            if (objN2 == obj) {
                                if (andIncrement < y()) {
                                    mVar.a();
                                }
                                m mVar4 = (m) atomicReferenceFieldUpdater.get(this);
                                while (true) {
                                    if (B()) {
                                        iVar2.resumeWith(Result.m48constructorimpl(kotlin.d.a(t())));
                                        break;
                                    }
                                    long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                    long j4 = f.f11028b;
                                    long j10 = andIncrement2 / j4;
                                    int i10 = (int) (andIncrement2 % j4);
                                    if (mVar4.c != j10) {
                                        m mVarQ2 = q(j10, mVar4);
                                        if (mVarQ2 != null) {
                                            mVar2 = mVarQ2;
                                        }
                                    } else {
                                        mVar2 = mVar4;
                                    }
                                    sf.b bVar3 = bVar2;
                                    objN2 = N(mVar2, i10, andIncrement2, iVar2);
                                    if (objN2 == f.f11037m) {
                                        iVar2.b(mVar2, i10);
                                        break;
                                    }
                                    if (objN2 == f.f11039o) {
                                        if (andIncrement2 < y()) {
                                            mVar2.a();
                                        }
                                        mVar4 = mVar2;
                                        bVar2 = bVar3;
                                    } else {
                                        if (objN2 == f.f11038n) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        mVar2.a();
                                        if (bVar3 != null) {
                                            bufferedChannel$bindCancellationFun$2 = new BufferedChannel$bindCancellationFun$2(this);
                                        }
                                    }
                                }
                            } else {
                                mVar.a();
                                if (bVar2 != null) {
                                    bufferedChannel$bindCancellationFun$2 = new BufferedChannel$bindCancellationFun$2(this);
                                }
                            }
                            iVar2.l(objN2, bufferedChannel$bindCancellationFun$2);
                            break;
                        }
                        iVar2 = iVarL;
                        iVar2.b(mVar, i9);
                        Object objU = iVar2.u();
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        return objU;
                    } catch (Throwable th) {
                        th = th;
                        iVar = bVar;
                        iVar.B();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    iVar = iVarL;
                }
            }
        }
        Throwable thT = t();
        int i11 = kotlinx.coroutines.internal.r.f11180a;
        throw thT;
    }

    @Override // kotlinx.coroutines.channels.v
    public final boolean f(Throwable th) {
        return k(th, false);
    }

    public final boolean i(long j2) {
        return j2 < f11018f.get(this) || j2 < f11017e.get(this) + ((long) this.f11025a);
    }

    @Override // kotlinx.coroutines.channels.u
    public final d iterator() {
        return new d(this);
    }

    @Override // kotlinx.coroutines.channels.u
    public final cb.a j() {
        BufferedChannel$onReceive$1 bufferedChannel$onReceive$1 = BufferedChannel$onReceive$1.INSTANCE;
        kotlin.jvm.internal.j.e(bufferedChannel$onReceive$1, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        kotlin.jvm.internal.n.a(3, bufferedChannel$onReceive$1);
        BufferedChannel$onReceive$2 bufferedChannel$onReceive$2 = BufferedChannel$onReceive$2.INSTANCE;
        kotlin.jvm.internal.j.e(bufferedChannel$onReceive$2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"param\")] kotlin.Any?, @[ParameterName(name = \"clauseResult\")] kotlin.Any?, kotlin.Any?>");
        kotlin.jvm.internal.n.a(3, bufferedChannel$onReceive$2);
        return new cb.a(this, bufferedChannel$onReceive$1, bufferedChannel$onReceive$2, this.c);
    }

    public final boolean k(Throwable th, boolean z10) {
        long j2;
        long j3;
        long j4;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj;
        long j10;
        long j11;
        AtomicLongFieldUpdater atomicLongFieldUpdater = d;
        if (z10) {
            do {
                j11 = atomicLongFieldUpdater.get(this);
                if (((int) (j11 >> 60)) != 0) {
                    break;
                }
                m mVar = f.f11027a;
            } while (!atomicLongFieldUpdater.compareAndSet(this, j11, (((long) 1) << 60) + (j11 & 1152921504606846975L)));
        }
        boolean zCompareAndSet = f11023p.compareAndSet(this, f.f11043s, th);
        if (z10) {
            do {
                j10 = atomicLongFieldUpdater.get(this);
            } while (!atomicLongFieldUpdater.compareAndSet(this, j10, (((long) 3) << 60) + (j10 & 1152921504606846975L)));
        } else {
            do {
                j2 = atomicLongFieldUpdater.get(this);
                int i9 = (int) (j2 >> 60);
                if (i9 == 0) {
                    j3 = j2 & 1152921504606846975L;
                    j4 = 2;
                } else {
                    if (i9 != 1) {
                        break;
                    }
                    j3 = j2 & 1152921504606846975L;
                    j4 = 3;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(this, j2, (j4 << 60) + j3));
        }
        C();
        if (zCompareAndSet) {
            do {
                atomicReferenceFieldUpdater = f11024r;
                obj = atomicReferenceFieldUpdater.get(this);
            } while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, obj == null ? f.f11041q : f.f11042r));
            if (obj != null) {
                kotlin.jvm.internal.n.a(1, obj);
                ((sf.b) obj).invoke(s());
            }
        }
        return zCompareAndSet;
    }

    public final m l(long j2) {
        Object objH;
        long j3;
        Object obj = f11022j.get(this);
        m mVar = (m) f11020h.get(this);
        if (mVar.c > ((m) obj).c) {
            obj = mVar;
        }
        m mVar2 = (m) f11021i.get(this);
        if (mVar2.c > ((m) obj).c) {
            obj = mVar2;
        }
        kotlinx.coroutines.internal.b bVar = (kotlinx.coroutines.internal.b) obj;
        while (true) {
            bVar.getClass();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = kotlinx.coroutines.internal.b.f11155a;
            Object obj2 = atomicReferenceFieldUpdater.get(bVar);
            com.google.gson.internal.b bVar2 = kotlinx.coroutines.internal.a.f11150a;
            objH = null;
            if (obj2 == bVar2) {
                break;
            }
            kotlinx.coroutines.internal.b bVar3 = (kotlinx.coroutines.internal.b) obj2;
            if (bVar3 == null) {
                if (atomicReferenceFieldUpdater.compareAndSet(bVar, null, bVar2)) {
                    break;
                }
            } else {
                bVar = bVar3;
            }
        }
        m mVar3 = (m) bVar;
        if (D()) {
            m mVar4 = mVar3;
            loop1: while (true) {
                int i9 = f.f11028b - 1;
                while (true) {
                    if (-1 < i9) {
                        j3 = (mVar4.c * ((long) f.f11028b)) + ((long) i9);
                        if (j3 >= f11017e.get(this)) {
                            while (true) {
                                Object objL = mVar4.l(i9);
                                if (objL != null && objL != f.f11029e) {
                                    if (objL != f.d) {
                                        break;
                                    }
                                    break loop1;
                                }
                                if (mVar4.k(i9, objL, f.f11036l)) {
                                    mVar4.i();
                                    break;
                                }
                            }
                            i9--;
                        }
                    } else {
                        mVar4 = (m) ((kotlinx.coroutines.internal.b) kotlinx.coroutines.internal.b.f11156b.get(mVar4));
                        if (mVar4 == null) {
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
        loop4: for (m mVar5 = mVar3; mVar5 != null; mVar5 = (m) ((kotlinx.coroutines.internal.b) kotlinx.coroutines.internal.b.f11156b.get(mVar5))) {
            for (int i10 = f.f11028b - 1; -1 < i10; i10--) {
                if ((mVar5.c * ((long) f.f11028b)) + ((long) i10) < j2) {
                    break loop4;
                }
                while (true) {
                    Object objL2 = mVar5.l(i10);
                    if (objL2 != null && objL2 != f.f11029e) {
                        if (!(objL2 instanceof x)) {
                            if (!(objL2 instanceof t1)) {
                                break;
                            }
                            if (mVar5.k(i10, objL2, f.f11036l)) {
                                objH = kotlinx.coroutines.internal.a.h(objH, objL2);
                                mVar5.m(i10, true);
                                break;
                            }
                        } else {
                            if (mVar5.k(i10, objL2, f.f11036l)) {
                                objH = kotlinx.coroutines.internal.a.h(objH, ((x) objL2).f11057a);
                                mVar5.m(i10, true);
                                break;
                            }
                        }
                    } else {
                        if (mVar5.k(i10, objL2, f.f11036l)) {
                            mVar5.i();
                            break;
                        }
                    }
                }
            }
        }
        if (objH != null) {
            if (objH instanceof ArrayList) {
                ArrayList arrayList = (ArrayList) objH;
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    K((t1) arrayList.get(size), true);
                }
            } else {
                K((t1) objH, true);
            }
        }
        return mVar3;
    }

    @Override // kotlinx.coroutines.channels.u
    public final cb.a m() {
        BufferedChannel$onReceiveCatching$1 bufferedChannel$onReceiveCatching$1 = BufferedChannel$onReceiveCatching$1.INSTANCE;
        kotlin.jvm.internal.j.e(bufferedChannel$onReceiveCatching$1, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        kotlin.jvm.internal.n.a(3, bufferedChannel$onReceiveCatching$1);
        BufferedChannel$onReceiveCatching$2 bufferedChannel$onReceiveCatching$2 = BufferedChannel$onReceiveCatching$2.INSTANCE;
        kotlin.jvm.internal.j.e(bufferedChannel$onReceiveCatching$2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"param\")] kotlin.Any?, @[ParameterName(name = \"clauseResult\")] kotlin.Any?, kotlin.Any?>");
        kotlin.jvm.internal.n.a(3, bufferedChannel$onReceiveCatching$2);
        return new cb.a(this, bufferedChannel$onReceiveCatching$1, bufferedChannel$onReceiveCatching$2, this.c);
    }

    @Override // kotlinx.coroutines.channels.u
    public final Object n(ContinuationImpl continuationImpl) {
        return H(this, continuationImpl);
    }

    public final void o(long j2) {
        UndeliveredElementException undeliveredElementExceptionB;
        m mVar = (m) f11021i.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f11017e;
            long j3 = atomicLongFieldUpdater.get(this);
            if (j2 < Math.max(((long) this.f11025a) + j3, f11018f.get(this))) {
                return;
            }
            if (atomicLongFieldUpdater.compareAndSet(this, j3, j3 + 1)) {
                long j4 = f.f11028b;
                long j10 = j3 / j4;
                int i9 = (int) (j3 % j4);
                if (mVar.c != j10) {
                    m mVarQ = q(j10, mVar);
                    if (mVarQ == null) {
                        continue;
                    } else {
                        mVar = mVarQ;
                    }
                }
                Object objN = N(mVar, i9, j3, null);
                if (objN != f.f11039o) {
                    mVar.a();
                    sf.b bVar = this.f11026b;
                    if (bVar != null && (undeliveredElementExceptionB = kotlinx.coroutines.internal.a.b(bVar, objN, null)) != null) {
                        throw undeliveredElementExceptionB;
                    }
                } else if (j3 < y()) {
                    mVar.a();
                }
            }
        }
    }

    public final void p() {
        Object objD;
        if (E()) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f11022j;
        m mVar = (m) atomicReferenceFieldUpdater.get(this);
        while (true) {
            long andIncrement = f11018f.getAndIncrement(this);
            long j2 = andIncrement / ((long) f.f11028b);
            if (y() <= andIncrement) {
                if (mVar.c < j2 && mVar.b() != null) {
                    F(j2, mVar);
                }
                z(this);
                return;
            }
            if (mVar.c != j2) {
                BufferedChannelKt$createSegmentFunction$1 bufferedChannelKt$createSegmentFunction$1 = BufferedChannelKt$createSegmentFunction$1.INSTANCE;
                while (true) {
                    objD = kotlinx.coroutines.internal.a.d(mVar, j2, bufferedChannelKt$createSegmentFunction$1);
                    if (!kotlinx.coroutines.internal.a.g(objD)) {
                        kotlinx.coroutines.internal.q qVarE = kotlinx.coroutines.internal.a.e(objD);
                        while (true) {
                            kotlinx.coroutines.internal.q qVar = (kotlinx.coroutines.internal.q) atomicReferenceFieldUpdater.get(this);
                            if (qVar.c >= qVarE.c) {
                                break;
                            }
                            if (!qVarE.j()) {
                                break;
                            }
                            if (atomicReferenceFieldUpdater.compareAndSet(this, qVar, qVarE)) {
                                if (!qVar.f()) {
                                    break;
                                }
                                qVar.e();
                                break;
                            } else if (qVarE.f()) {
                                qVarE.e();
                            }
                        }
                    } else {
                        break;
                    }
                }
                m mVar2 = null;
                if (kotlinx.coroutines.internal.a.g(objD)) {
                    C();
                    F(j2, mVar);
                    z(this);
                } else {
                    m mVar3 = (m) kotlinx.coroutines.internal.a.e(objD);
                    long j3 = mVar3.c;
                    if (j3 > j2) {
                        long j4 = j3 * ((long) f.f11028b);
                        if (f11018f.compareAndSet(this, andIncrement + 1, j4)) {
                            AtomicLongFieldUpdater atomicLongFieldUpdater = f11019g;
                            if ((atomicLongFieldUpdater.addAndGet(this, j4 - andIncrement) & 4611686018427387904L) != 0) {
                                while ((atomicLongFieldUpdater.get(this) & 4611686018427387904L) != 0) {
                                }
                            }
                        } else {
                            z(this);
                        }
                    } else {
                        mVar2 = mVar3;
                    }
                }
                if (mVar2 == null) {
                    continue;
                } else {
                    mVar = mVar2;
                }
            }
            int i9 = (int) (andIncrement % ((long) f.f11028b));
            Object objL = mVar.l(i9);
            boolean z10 = objL instanceof t1;
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f11017e;
            if (!z10 || andIncrement < atomicLongFieldUpdater2.get(this) || !mVar.k(i9, objL, f.f11031g)) {
                while (true) {
                    Object objL2 = mVar.l(i9);
                    if (objL2 instanceof t1) {
                        if (andIncrement < atomicLongFieldUpdater2.get(this)) {
                            if (mVar.k(i9, objL2, new x((t1) objL2))) {
                                z(this);
                                return;
                            }
                        } else if (mVar.k(i9, objL2, f.f11031g)) {
                            if (!M(objL2, mVar, i9)) {
                                mVar.o(i9, f.f11034j);
                                mVar.i();
                                break;
                            } else {
                                mVar.o(i9, f.d);
                                z(this);
                                return;
                            }
                        }
                    } else {
                        if (objL2 == f.f11034j) {
                            break;
                        }
                        if (objL2 == null) {
                            if (mVar.k(i9, objL2, f.f11029e)) {
                                z(this);
                                return;
                            }
                        } else if (objL2 == f.d || objL2 == f.f11032h || objL2 == f.f11033i || objL2 == f.f11035k || objL2 == f.f11036l) {
                            z(this);
                            return;
                        } else if (objL2 != f.f11030f) {
                            throw new IllegalStateException(("Unexpected cell state: " + objL2).toString());
                        }
                    }
                }
                z(this);
            } else if (M(objL, mVar, i9)) {
                mVar.o(i9, f.d);
                z(this);
                return;
            } else {
                mVar.o(i9, f.f11034j);
                mVar.i();
                z(this);
            }
        }
    }

    public final m q(long j2, m mVar) {
        Object objD;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j3;
        m mVar2 = f.f11027a;
        BufferedChannelKt$createSegmentFunction$1 bufferedChannelKt$createSegmentFunction$1 = BufferedChannelKt$createSegmentFunction$1.INSTANCE;
        loop0: while (true) {
            objD = kotlinx.coroutines.internal.a.d(mVar, j2, bufferedChannelKt$createSegmentFunction$1);
            if (!kotlinx.coroutines.internal.a.g(objD)) {
                kotlinx.coroutines.internal.q qVarE = kotlinx.coroutines.internal.a.e(objD);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f11021i;
                    kotlinx.coroutines.internal.q qVar = (kotlinx.coroutines.internal.q) atomicReferenceFieldUpdater.get(this);
                    if (qVar.c >= qVarE.c) {
                        break loop0;
                    }
                    if (!qVarE.j()) {
                        break;
                    }
                    if (atomicReferenceFieldUpdater.compareAndSet(this, qVar, qVarE)) {
                        if (!qVar.f()) {
                            break loop0;
                        }
                        qVar.e();
                        break loop0;
                    }
                    if (qVarE.f()) {
                        qVarE.e();
                    }
                }
            } else {
                break;
            }
        }
        if (kotlinx.coroutines.internal.a.g(objD)) {
            C();
            if (mVar.c * ((long) f.f11028b) >= y()) {
                return null;
            }
            mVar.a();
            return null;
        }
        m mVar3 = (m) kotlinx.coroutines.internal.a.e(objD);
        boolean zE = E();
        long j4 = mVar3.c;
        if (!zE && j2 <= f11018f.get(this) / ((long) f.f11028b)) {
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f11022j;
                kotlinx.coroutines.internal.q qVar2 = (kotlinx.coroutines.internal.q) atomicReferenceFieldUpdater2.get(this);
                if (qVar2.c >= j4 || !mVar3.j()) {
                    break;
                }
                if (atomicReferenceFieldUpdater2.compareAndSet(this, qVar2, mVar3)) {
                    if (!qVar2.f()) {
                        break;
                    }
                    qVar2.e();
                    break;
                }
                if (mVar3.f()) {
                    mVar3.e();
                }
            }
        }
        if (j4 <= j2) {
            return mVar3;
        }
        long j10 = ((long) f.f11028b) * j4;
        do {
            atomicLongFieldUpdater = f11017e;
            j3 = atomicLongFieldUpdater.get(this);
            if (j3 >= j10) {
                break;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j3, j10));
        if (j4 * ((long) f.f11028b) >= y()) {
            return null;
        }
        mVar3.a();
        return null;
    }

    @Override // kotlinx.coroutines.channels.u
    public final Object r() {
        m mVar;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f11017e;
        long j2 = atomicLongFieldUpdater.get(this);
        long j3 = d.get(this);
        if (A(j3, true)) {
            return new j(s());
        }
        long j4 = j3 & 1152921504606846975L;
        Object obj = l.f11048b;
        if (j2 >= j4) {
            return obj;
        }
        Object obj2 = f.f11035k;
        m mVar2 = (m) f11021i.get(this);
        while (!B()) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j10 = f.f11028b;
            long j11 = andIncrement / j10;
            int i9 = (int) (andIncrement % j10);
            if (mVar2.c != j11) {
                m mVarQ = q(j11, mVar2);
                if (mVarQ == null) {
                    continue;
                } else {
                    mVar = mVarQ;
                }
            } else {
                mVar = mVar2;
            }
            Object objN = N(mVar, i9, andIncrement, obj2);
            if (objN == f.f11037m) {
                t1 t1Var = obj2 instanceof t1 ? (t1) obj2 : null;
                if (t1Var != null) {
                    t1Var.b(mVar, i9);
                }
                P(andIncrement);
                mVar.i();
            } else if (objN == f.f11039o) {
                if (andIncrement < y()) {
                    mVar.a();
                }
                mVar2 = mVar;
            } else {
                if (objN == f.f11038n) {
                    throw new IllegalStateException("unexpected");
                }
                mVar.a();
                obj = objN;
            }
            return obj;
        }
        return new j(s());
    }

    public final Throwable s() {
        return (Throwable) f11023p.get(this);
    }

    public final Throwable t() {
        Throwable thS = s();
        return thS == null ? new ClosedReceiveChannelException("Channel was closed") : thS;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String string;
        StringBuilder sb2 = new StringBuilder();
        int i9 = (int) (d.get(this) >> 60);
        if (i9 == 2) {
            sb2.append("closed,");
        } else if (i9 == 3) {
            sb2.append("cancelled,");
        }
        sb2.append("capacity=" + this.f11025a + ',');
        sb2.append("data=[");
        int i10 = 0;
        List listS0 = kotlin.collections.o.s0(f11021i.get(this), f11020h.get(this), f11022j.get(this));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listS0) {
            if (((m) obj) != f.f11027a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j2 = ((m) next).c;
            do {
                Object next2 = it.next();
                long j3 = ((m) next2).c;
                if (j2 > j3) {
                    next = next2;
                    j2 = j3;
                }
            } while (it.hasNext());
        }
        m mVar = (m) next;
        long j4 = f11017e.get(this);
        long jY = y();
        loop2: while (true) {
            int i11 = f.f11028b;
            for (int i12 = i10; i12 < i11; i12++) {
                long j10 = (mVar.c * ((long) f.f11028b)) + ((long) i12);
                if (j10 >= jY && j10 >= j4) {
                    break loop2;
                }
                Object objL = mVar.l(i12);
                Object obj2 = mVar.f11051f.get(i12 * 2);
                if (objL instanceof kotlinx.coroutines.g) {
                    string = (j10 >= j4 || j10 < jY) ? (j10 >= jY || j10 < j4) ? "cont" : "send" : "receive";
                } else if (objL instanceof kotlinx.coroutines.selects.f) {
                    string = (j10 >= j4 || j10 < jY) ? (j10 >= jY || j10 < j4) ? "select" : "onSend" : "onReceive";
                } else if (objL instanceof t) {
                    string = "receiveCatching";
                } else if (objL instanceof x) {
                    string = "EB(" + objL + ')';
                } else if (kotlin.jvm.internal.j.b(objL, f.f11030f) || kotlin.jvm.internal.j.b(objL, f.f11031g)) {
                    string = "resuming_sender";
                } else {
                    if (objL != null && !objL.equals(f.f11029e) && !objL.equals(f.f11033i) && !objL.equals(f.f11032h) && !objL.equals(f.f11035k) && !objL.equals(f.f11034j) && !objL.equals(f.f11036l)) {
                        string = objL.toString();
                    }
                }
                if (obj2 != null) {
                    sb2.append("(" + string + ',' + obj2 + "),");
                } else {
                    sb2.append(string + ',');
                }
            }
            mVar = (m) mVar.b();
            if (mVar == null) {
                break;
            }
            i10 = 0;
        }
        if (sb2.length() == 0) {
            throw new NoSuchElementException("Char sequence is empty.");
        }
        if (sb2.charAt(kotlin.text.o.b0(sb2)) == ',') {
            kotlin.jvm.internal.j.f(sb2.deleteCharAt(sb2.length() - 1), "deleteCharAt(...)");
        }
        sb2.append("]");
        return sb2.toString();
    }

    @Override // kotlinx.coroutines.channels.v
    public Object u(Object obj) throws IllegalAccessException, InvocationTargetException {
        m mVar;
        AtomicLongFieldUpdater atomicLongFieldUpdater = d;
        long j2 = atomicLongFieldUpdater.get(this);
        boolean z10 = false;
        boolean z11 = A(j2, false) ? false : !i(j2 & 1152921504606846975L);
        k kVar = l.f11048b;
        if (z11) {
            return kVar;
        }
        Object obj2 = f.f11034j;
        m mVar2 = (m) f11020h.get(this);
        while (true) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j3 = andIncrement & 1152921504606846975L;
            boolean zA = A(andIncrement, z10);
            int i9 = f.f11028b;
            long j4 = j3 / ((long) i9);
            int i10 = (int) (j3 % ((long) i9));
            if (mVar2.c != j4) {
                m mVarA = a(this, j4, mVar2);
                if (mVarA != null) {
                    mVar = mVarA;
                } else if (zA) {
                    return new j(x());
                }
            } else {
                mVar = mVar2;
            }
            m mVar3 = mVar;
            int iH = h(this, mVar, i10, obj, j3, obj2, zA);
            kotlin.n nVar = kotlin.n.f10928a;
            if (iH == 0) {
                mVar3.a();
            } else if (iH != 1) {
                if (iH == 2) {
                    if (zA) {
                        mVar3.i();
                        return new j(x());
                    }
                    t1 t1Var = obj2 instanceof t1 ? (t1) obj2 : null;
                    if (t1Var != null) {
                        d(this, t1Var, mVar3, i10);
                    }
                    mVar3.i();
                    return kVar;
                }
                if (iH == 3) {
                    throw new IllegalStateException("unexpected");
                }
                if (iH == 4) {
                    if (j3 < f11017e.get(this)) {
                        mVar3.a();
                    }
                    return new j(x());
                }
                if (iH == 5) {
                    mVar3.a();
                }
                mVar2 = mVar3;
                z10 = false;
            }
            return nVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01af  */
    /* JADX WARN: Code duplicated, block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.channels.v
    public Object v(Object obj, kotlin.coroutines.c cVar) throws Throwable {
        m mVar;
        Object objG;
        kotlinx.coroutines.i iVar;
        kotlinx.coroutines.i iVar2;
        Object objM48constructorimpl;
        CoroutineSingletons coroutineSingletons;
        m mVar2;
        m mVar3;
        kotlinx.coroutines.i iVar3;
        kotlinx.coroutines.i iVar4;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f11020h;
        m mVar4 = (m) atomicReferenceFieldUpdater.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = d;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j2 = andIncrement & 1152921504606846975L;
            boolean zA = A(andIncrement, false);
            long j3 = f.f11028b;
            long j4 = j2 / j3;
            int i9 = (int) (j2 % j3);
            long j10 = mVar4.c;
            kotlin.n nVar = kotlin.n.f10928a;
            if (j10 != j4) {
                m mVarA = a(this, j4, mVar4);
                if (mVarA != null) {
                    mVar = mVarA;
                } else if (zA) {
                    objG = G(obj, cVar);
                    if (objG == CoroutineSingletons.COROUTINE_SUSPENDED) {
                        break;
                    }
                    return nVar;
                }
            } else {
                mVar = mVar4;
            }
            m mVar5 = mVar;
            int iH = h(this, mVar, i9, obj, j2, null, zA);
            if (iH == 0) {
                mVar5.a();
                return nVar;
            }
            if (iH == 1) {
                return nVar;
            }
            if (iH == 2) {
                if (!zA) {
                    return nVar;
                }
                mVar5.i();
                objG = G(obj, cVar);
                if (objG == CoroutineSingletons.COROUTINE_SUSPENDED) {
                    break;
                }
                return nVar;
            }
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f11017e;
            if (iH == 3) {
                kotlinx.coroutines.i iVarL = a0.l(v6.a.A(cVar));
                try {
                    int iH2 = h(this, mVar5, i9, obj, j2, iVarL, false);
                    try {
                        if (iH2 == 0) {
                            iVar2 = iVarL;
                            mVar5.a();
                            objM48constructorimpl = Result.m48constructorimpl(nVar);
                        } else {
                            if (iH2 != 1) {
                                if (iH2 != 2) {
                                    if (iH2 != 4) {
                                        if (iH2 != 5) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        mVar5.a();
                                        m mVar6 = (m) atomicReferenceFieldUpdater.get(this);
                                        while (true) {
                                            long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                            long j11 = andIncrement2 & 1152921504606846975L;
                                            boolean zA2 = A(andIncrement2, false);
                                            long j12 = f.f11028b;
                                            long j13 = j11 / j12;
                                            int i10 = (int) (j11 % j12);
                                            try {
                                                if (mVar6.c != j13) {
                                                    try {
                                                        m mVarA2 = a(this, j13, mVar6);
                                                        if (mVarA2 != null) {
                                                            mVar2 = mVarA2;
                                                        } else if (zA2) {
                                                            iVar4 = iVarL;
                                                            try {
                                                                c(this, obj, iVar4);
                                                                iVar2 = iVar4;
                                                                break;
                                                            } catch (Throwable th) {
                                                                th = th;
                                                                iVar = iVar4;
                                                                iVar.B();
                                                                throw th;
                                                            }
                                                        }
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        iVar4 = iVarL;
                                                    }
                                                } else {
                                                    mVar2 = mVar6;
                                                }
                                                int iH3 = h(this, mVar2, i10, obj, j11, iVarL, zA2);
                                                if (iH3 == 0) {
                                                    iVar2 = iVar3;
                                                    mVar3.a();
                                                    objM48constructorimpl = Result.m48constructorimpl(nVar);
                                                } else if (iH3 == 1) {
                                                    iVar2 = iVar3;
                                                    objM48constructorimpl = Result.m48constructorimpl(nVar);
                                                } else if (iH3 == 2) {
                                                    iVar2 = iVar3;
                                                    if (!zA2) {
                                                        d(this, iVar2, mVar3, i10);
                                                        break;
                                                    }
                                                    mVar3.i();
                                                } else {
                                                    if (iH3 == 3) {
                                                        throw new IllegalStateException("unexpected");
                                                    }
                                                    if (iH3 != 4) {
                                                        if (iH3 == 5) {
                                                            mVar3.a();
                                                        }
                                                        mVar6 = mVar3;
                                                        iVarL = iVar3;
                                                    } else {
                                                        if (j11 < atomicLongFieldUpdater2.get(this)) {
                                                            mVar3.a();
                                                        }
                                                        iVar2 = iVar3;
                                                    }
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                iVar = iVar3;
                                            }
                                            mVar3 = mVar2;
                                            iVar3 = iVarL;
                                        }
                                        iVar.B();
                                        throw th;
                                    }
                                    iVar2 = iVarL;
                                    if (j2 < atomicLongFieldUpdater2.get(this)) {
                                        mVar5.a();
                                    }
                                    c(this, obj, iVar2);
                                    break;
                                } else {
                                    iVar2 = iVarL;
                                    d(this, iVar2, mVar5, i9);
                                }
                                objG = iVar2.u();
                                coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                if (objG != coroutineSingletons) {
                                    objG = nVar;
                                }
                                if (objG != coroutineSingletons) {
                                    break;
                                }
                                return nVar;
                            }
                            iVar2 = iVarL;
                            objM48constructorimpl = Result.m48constructorimpl(nVar);
                        }
                        iVar2.resumeWith(objM48constructorimpl);
                        objG = iVar2.u();
                        coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        if (objG != coroutineSingletons) {
                            objG = nVar;
                        }
                        if (objG != coroutineSingletons) {
                            break;
                        }
                        return nVar;
                    } catch (Throwable th4) {
                        th = th4;
                        iVar = iH2;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    iVar = iVarL;
                }
            } else {
                if (iH == 4) {
                    if (j2 < atomicLongFieldUpdater2.get(this)) {
                        mVar5.a();
                    }
                    objG = G(obj, cVar);
                    if (objG == CoroutineSingletons.COROUTINE_SUSPENDED) {
                        break;
                    }
                    return nVar;
                }
                if (iH == 5) {
                    mVar5.a();
                }
                mVar4 = mVar5;
            }
        }
        return objG;
    }

    @Override // kotlinx.coroutines.channels.v
    public final void w(sf.b bVar) {
        com.google.gson.internal.b bVar2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f11024r;
        if (atomicReferenceFieldUpdater.compareAndSet(this, null, bVar)) {
            return;
        }
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            bVar2 = f.f11041q;
            if (obj != bVar2) {
                if (obj == f.f11042r) {
                    throw new IllegalStateException("Another handler was already registered and successfully invoked");
                }
                throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
            }
        } while (!atomicReferenceFieldUpdater.compareAndSet(this, bVar2, f.f11042r));
        bVar.invoke(s());
    }

    public final Throwable x() {
        Throwable thS = s();
        return thS == null ? new ClosedSendChannelException("Channel was closed") : thS;
    }

    public final long y() {
        return d.get(this) & 1152921504606846975L;
    }
}
