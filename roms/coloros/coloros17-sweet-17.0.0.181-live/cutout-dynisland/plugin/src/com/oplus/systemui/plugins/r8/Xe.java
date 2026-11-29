package com.oplus.systemui.plugins.r8;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.Volatile;

/* JADX INFO: loaded from: classes.dex */
public final class Xe {
    public static final AtomicReferenceFieldUpdater e = AtomicReferenceFieldUpdater.newUpdater(Xe.class, Object.class, "_next");
    public static final AtomicLongFieldUpdater f = AtomicLongFieldUpdater.newUpdater(Xe.class, "_state");
    public static final C0248i0 g = new C0248i0(12, "REMOVE_FROZEN");

    @Volatile
    private volatile Object _next;

    @Volatile
    private volatile long _state;
    public final int a;
    public final boolean b;
    public final int c;
    public final AtomicReferenceArray d;

    public Xe(int i, boolean z) {
        this.a = i;
        this.b = z;
        int i2 = i - 1;
        this.c = i2;
        this.d = new AtomicReferenceArray(i);
        if (i2 > 1073741823) {
            throw new IllegalStateException("Check failed.");
        }
        if ((i & i2) != 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public final int a(Runnable runnable) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f;
            long j = atomicLongFieldUpdater.get(this);
            if ((3458764513820540928L & j) != 0) {
                return (2305843009213693952L & j) != 0 ? 2 : 1;
            }
            int i = (int) (1073741823 & j);
            int i2 = (int) ((1152921503533105152L & j) >> 30);
            int i3 = this.c;
            if (((i2 + 2) & i3) == (i & i3)) {
                return 1;
            }
            AtomicReferenceArray atomicReferenceArray = this.d;
            if (this.b || atomicReferenceArray.get(i2 & i3) == null) {
                Xe xe = this;
                if (atomicLongFieldUpdater.compareAndSet(xe, j, ((-1152921503533105153L) & j) | (((long) ((i2 + 1) & 1073741823)) << 30))) {
                    atomicReferenceArray.set(i2 & i3, runnable);
                    Xe xeC = xe;
                    while ((atomicLongFieldUpdater.get(xeC) & 1152921504606846976L) != 0) {
                        xeC = xeC.c();
                        AtomicReferenceArray atomicReferenceArray2 = xeC.d;
                        int i4 = xeC.c & i2;
                        Object obj = atomicReferenceArray2.get(i4);
                        if ((obj instanceof We) && ((We) obj).a == i2) {
                            atomicReferenceArray2.set(i4, runnable);
                        } else {
                            xeC = null;
                        }
                        if (xeC == null) {
                            return 0;
                        }
                    }
                    return 0;
                }
                this = xe;
            } else {
                int i5 = this.a;
                if (i5 < 1024 || ((i2 - i) & 1073741823) > (i5 >> 1)) {
                    return 1;
                }
            }
        }
    }

    public final boolean b() {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f;
            long j = atomicLongFieldUpdater.get(this);
            if ((j & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j) != 0) {
                return false;
            }
            Xe xe = this;
            if (atomicLongFieldUpdater.compareAndSet(xe, j, 2305843009213693952L | j)) {
                return true;
            }
            this = xe;
        }
    }

    public final Xe c() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j;
        Xe xe;
        while (true) {
            atomicLongFieldUpdater = f;
            j = atomicLongFieldUpdater.get(this);
            if ((j & 1152921504606846976L) != 0) {
                xe = this;
                break;
            }
            long j2 = 1152921504606846976L | j;
            xe = this;
            if (atomicLongFieldUpdater.compareAndSet(xe, j, j2)) {
                j = j2;
                break;
            }
            this = xe;
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e;
            Xe xe2 = (Xe) atomicReferenceFieldUpdater.get(xe);
            if (xe2 != null) {
                return xe2;
            }
            Xe xe3 = new Xe(xe.a * 2, xe.b);
            int i = (int) (1073741823 & j);
            int i2 = (int) ((1152921503533105152L & j) >> 30);
            while (true) {
                int i3 = xe.c;
                int i4 = i & i3;
                if (i4 != (i3 & i2)) {
                    Object we = xe.d.get(i4);
                    if (we == null) {
                        we = new We(i);
                    }
                    xe3.d.set(xe3.c & i, we);
                    i++;
                }
            }
            atomicLongFieldUpdater.set(xe3, (-1152921504606846977L) & j);
            atomicReferenceFieldUpdater.compareAndSet(xe, null, xe3);
        }
    }

    public final Object d() {
        Xe xeC = this;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f;
            long j = atomicLongFieldUpdater.get(xeC);
            if ((j & 1152921504606846976L) != 0) {
                return g;
            }
            int i = (int) (j & 1073741823);
            int i2 = xeC.c;
            int i3 = ((int) ((1152921503533105152L & j) >> 30)) & i2;
            int i4 = i2 & i;
            if (i3 != i4) {
                AtomicReferenceArray atomicReferenceArray = xeC.d;
                Object obj = atomicReferenceArray.get(i4);
                boolean z = xeC.b;
                if (obj == null) {
                    if (z) {
                    }
                } else if (!(obj instanceof We)) {
                    long j2 = (i + 1) & 1073741823;
                    if (atomicLongFieldUpdater.compareAndSet(xeC, j, (j & (-1073741824)) | j2)) {
                        atomicReferenceArray.set(i4, null);
                        return obj;
                    }
                    xeC = this;
                    if (z) {
                        while (true) {
                            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f;
                            long j3 = atomicLongFieldUpdater2.get(xeC);
                            int i5 = (int) (j3 & 1073741823);
                            if ((j3 & 1152921504606846976L) != 0) {
                                xeC = xeC.c();
                            } else {
                                Xe xe = xeC;
                                xeC = xe;
                                if (atomicLongFieldUpdater2.compareAndSet(xe, j3, (j3 & (-1073741824)) | j2)) {
                                    xeC.d.set(xeC.c & i5, null);
                                    xeC = null;
                                } else {
                                    continue;
                                }
                            }
                            if (xeC == null) {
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
