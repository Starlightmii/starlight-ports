package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public final class k {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f11172e = AtomicReferenceFieldUpdater.newUpdater(k.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f11173f = AtomicLongFieldUpdater.newUpdater(k.class, "_state$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.google.gson.internal.b f11174g = new com.google.gson.internal.b("REMOVE_FROZEN", 2);
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f11176b;
    public final int c;
    public final /* synthetic */ AtomicReferenceArray d;

    public k(int i9, boolean z10) {
        this.f11175a = i9;
        this.f11176b = z10;
        int i10 = i9 - 1;
        this.c = i10;
        this.d = new AtomicReferenceArray(i9);
        if (i10 > 1073741823) {
            throw new IllegalStateException("Check failed.");
        }
        if ((i9 & i10) != 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public final int a(Runnable runnable) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f11173f;
            long j2 = atomicLongFieldUpdater.get(this);
            if ((3458764513820540928L & j2) != 0) {
                return (2305843009213693952L & j2) != 0 ? 2 : 1;
            }
            int i9 = (int) (1073741823 & j2);
            int i10 = (int) ((1152921503533105152L & j2) >> 30);
            int i11 = this.c;
            if (((i10 + 2) & i11) == (i9 & i11)) {
                return 1;
            }
            AtomicReferenceArray atomicReferenceArray = this.d;
            if (!this.f11176b && atomicReferenceArray.get(i10 & i11) != null) {
                int i12 = this.f11175a;
                if (i12 < 1024 || ((i10 - i9) & 1073741823) > (i12 >> 1)) {
                    return 1;
                }
            } else if (atomicLongFieldUpdater.compareAndSet(this, j2, ((-1152921503533105153L) & j2) | (((long) ((i10 + 1) & 1073741823)) << 30))) {
                atomicReferenceArray.set(i10 & i11, runnable);
                while ((atomicLongFieldUpdater.get(this) & 1152921504606846976L) != 0) {
                    this = this.c();
                    AtomicReferenceArray atomicReferenceArray2 = this.d;
                    int i13 = this.c & i10;
                    Object obj = atomicReferenceArray2.get(i13);
                    if ((obj instanceof j) && ((j) obj).f11171a == i10) {
                        atomicReferenceArray2.set(i13, runnable);
                    } else {
                        this = null;
                    }
                    if (this == null) {
                        return 0;
                    }
                }
                return 0;
            }
        }
    }

    public final boolean b() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j2;
        do {
            atomicLongFieldUpdater = f11173f;
            j2 = atomicLongFieldUpdater.get(this);
            if ((j2 & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j2) != 0) {
                return false;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j2, 2305843009213693952L | j2));
        return true;
    }

    public final k c() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j2;
        while (true) {
            atomicLongFieldUpdater = f11173f;
            j2 = atomicLongFieldUpdater.get(this);
            if ((j2 & 1152921504606846976L) != 0) {
                break;
            }
            long j3 = j2 | 1152921504606846976L;
            if (atomicLongFieldUpdater.compareAndSet(this, j2, j3)) {
                j2 = j3;
                break;
            }
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f11172e;
            k kVar = (k) atomicReferenceFieldUpdater.get(this);
            if (kVar != null) {
                return kVar;
            }
            k kVar2 = new k(this.f11175a * 2, this.f11176b);
            int i9 = (int) (1073741823 & j2);
            int i10 = (int) ((1152921503533105152L & j2) >> 30);
            while (true) {
                int i11 = this.c;
                int i12 = i9 & i11;
                if (i12 != (i11 & i10)) {
                    Object jVar = this.d.get(i12);
                    if (jVar == null) {
                        jVar = new j(i9);
                    }
                    kVar2.d.set(kVar2.c & i9, jVar);
                    i9++;
                }
            }
            atomicLongFieldUpdater.set(kVar2, (-1152921504606846977L) & j2);
            atomicReferenceFieldUpdater.compareAndSet(this, null, kVar2);
        }
    }

    public final Object d() {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f11173f;
            long j2 = atomicLongFieldUpdater.get(this);
            if ((j2 & 1152921504606846976L) != 0) {
                return f11174g;
            }
            int i9 = (int) (j2 & 1073741823);
            int i10 = this.c;
            int i11 = i9 & i10;
            if ((((int) ((1152921503533105152L & j2) >> 30)) & i10) == i11) {
                return null;
            }
            AtomicReferenceArray atomicReferenceArray = this.d;
            Object obj = atomicReferenceArray.get(i11);
            boolean z10 = this.f11176b;
            if (obj == null) {
                if (z10) {
                    return null;
                }
            } else {
                if (obj instanceof j) {
                    return null;
                }
                long j3 = (i9 + 1) & 1073741823;
                if (atomicLongFieldUpdater.compareAndSet(this, j2, (j2 & (-1073741824)) | j3)) {
                    atomicReferenceArray.set(i11, null);
                    return obj;
                }
                if (z10) {
                    k kVarC = this;
                    while (true) {
                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f11173f;
                        long j4 = atomicLongFieldUpdater2.get(kVarC);
                        int i12 = (int) (j4 & 1073741823);
                        if ((j4 & 1152921504606846976L) != 0) {
                            kVarC = kVarC.c();
                        } else {
                            if (atomicLongFieldUpdater2.compareAndSet(kVarC, j4, (j4 & (-1073741824)) | j3)) {
                                kVarC.d.set(kVarC.c & i12, null);
                                kVarC = null;
                            } else {
                                continue;
                            }
                        }
                        if (kVarC == null) {
                            return obj;
                        }
                    }
                }
            }
        }
    }
}
