package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes.dex */
public final class m {
    private volatile /* synthetic */ Object _next = null;
    private volatile /* synthetic */ long _state = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f6776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6777c;
    public final /* synthetic */ AtomicReferenceArray d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final n1.c f6774g = new n1.c(9, "REMOVE_FROZEN");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6772e = AtomicReferenceFieldUpdater.newUpdater(m.class, Object.class, "_next");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f6773f = AtomicLongFieldUpdater.newUpdater(m.class, "_state");

    public m(int i7, boolean z10) {
        this.f6775a = i7;
        this.f6776b = z10;
        int i10 = i7 - 1;
        this.f6777c = i10;
        this.d = new AtomicReferenceArray(i7);
        if (i10 > 1073741823) {
            throw new IllegalStateException("Check failed.");
        }
        if ((i7 & i10) != 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public final int a(Object obj) {
        m mVar;
        while (true) {
            long j = this._state;
            if ((3458764513820540928L & j) != 0) {
                return (2305843009213693952L & j) != 0 ? 2 : 1;
            }
            int i7 = (int) (1073741823 & j);
            int i10 = (int) ((1152921503533105152L & j) >> 30);
            int i11 = this.f6777c;
            if (((i10 + 2) & i11) == (i7 & i11)) {
                return 1;
            }
            if (this.f6776b || this.d.get(i10 & i11) == null) {
                mVar = this;
                if (f6773f.compareAndSet(mVar, j, (((long) ((i10 + 1) & 1073741823)) << 30) | ((-1152921503533105153L) & j))) {
                    mVar.d.set(i10 & i11, obj);
                    m mVarE = mVar;
                    while ((mVarE._state & FileUtils.ONE_EB) != 0) {
                        mVarE = mVarE.e();
                        AtomicReferenceArray atomicReferenceArray = mVarE.d;
                        int i12 = mVarE.f6777c & i10;
                        Object obj2 = atomicReferenceArray.get(i12);
                        if ((obj2 instanceof l) && ((l) obj2).f6771a == i10) {
                            atomicReferenceArray.set(i12, obj);
                        } else {
                            mVarE = null;
                        }
                        if (mVarE == null) {
                            return 0;
                        }
                    }
                    return 0;
                }
            } else {
                int i13 = this.f6775a;
                if (i13 < 1024 || ((i10 - i7) & 1073741823) > (i13 >> 1)) {
                    return 1;
                }
                mVar = this;
            }
            this = mVar;
        }
    }

    public final boolean b() {
        while (true) {
            long j = this._state;
            if ((j & 2305843009213693952L) != 0) {
                return true;
            }
            if ((FileUtils.ONE_EB & j) != 0) {
                return false;
            }
            m mVar = this;
            if (f6773f.compareAndSet(mVar, j, j | 2305843009213693952L)) {
                return true;
            }
            this = mVar;
        }
    }

    public final int c() {
        long j = this._state;
        return 1073741823 & (((int) ((j & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j)));
    }

    public final boolean d() {
        long j = this._state;
        return ((int) (1073741823 & j)) == ((int) ((j & 1152921503533105152L) >> 30));
    }

    public final m e() {
        long j;
        m mVar;
        while (true) {
            j = this._state;
            if ((j & FileUtils.ONE_EB) != 0) {
                mVar = this;
                break;
            }
            long j3 = j | FileUtils.ONE_EB;
            mVar = this;
            if (f6773f.compareAndSet(mVar, j, j3)) {
                j = j3;
                break;
            }
            this = mVar;
        }
        while (true) {
            m mVar2 = (m) mVar._next;
            if (mVar2 != null) {
                return mVar2;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6772e;
            m mVar3 = new m(mVar.f6775a * 2, mVar.f6776b);
            int i7 = (int) (1073741823 & j);
            int i10 = (int) ((1152921503533105152L & j) >> 30);
            while (true) {
                int i11 = mVar.f6777c;
                int i12 = i7 & i11;
                if (i12 != (i11 & i10)) {
                    Object lVar = mVar.d.get(i12);
                    if (lVar == null) {
                        lVar = new l(i7);
                    }
                    mVar3.d.set(mVar3.f6777c & i7, lVar);
                    i7++;
                }
            }
            mVar3._state = (-1152921504606846977L) & j;
            atomicReferenceFieldUpdater.compareAndSet(mVar, null, mVar3);
        }
    }

    public final Object f() {
        m mVarE = this;
        while (true) {
            long j = mVarE._state;
            if ((j & FileUtils.ONE_EB) != 0) {
                return f6774g;
            }
            int i7 = (int) (j & 1073741823);
            int i10 = mVarE.f6777c;
            int i11 = ((int) ((1152921503533105152L & j) >> 30)) & i10;
            int i12 = i10 & i7;
            if (i11 != i12) {
                Object obj = mVarE.d.get(i12);
                if (obj == null) {
                    if (mVarE.f6776b) {
                    }
                } else if (!(obj instanceof l)) {
                    long j3 = (i7 + 1) & 1073741823;
                    if (f6773f.compareAndSet(mVarE, j, (j & (-1073741824)) | j3)) {
                        mVarE.d.set(mVarE.f6777c & i7, null);
                        return obj;
                    }
                    if (mVarE.f6776b) {
                        while (true) {
                            long j4 = mVarE._state;
                            int i13 = (int) (j4 & 1073741823);
                            if ((j4 & FileUtils.ONE_EB) != 0) {
                                mVarE = mVarE.e();
                            } else {
                                m mVar = mVarE;
                                if (f6773f.compareAndSet(mVar, j4, (j4 & (-1073741824)) | j3)) {
                                    mVar.d.set(i13 & mVar.f6777c, null);
                                    mVarE = null;
                                } else {
                                    mVarE = mVar;
                                }
                            }
                            if (mVarE == null) {
                                return obj;
                            }
                        }
                    }
                }
            }
            return null;
        }
    }
}
