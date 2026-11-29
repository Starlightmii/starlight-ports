package com.google.common.cache;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.util.Random;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
abstract class Striped64 extends Number {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Unsafe f6046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f6047b;
    public static final long c;
    volatile transient long base;
    volatile transient int busy;
    volatile transient u0[] cells;
    static final ThreadLocal<int[]> threadHashCode = new ThreadLocal<>();
    static final Random rng = new Random();
    static final int NCPU = Runtime.getRuntime().availableProcessors();

    static {
        try {
            Unsafe unsafeA = a();
            f6046a = unsafeA;
            f6047b = unsafeA.objectFieldOffset(Striped64.class.getDeclaredField("base"));
            c = unsafeA.objectFieldOffset(Striped64.class.getDeclaredField("busy"));
        } catch (Exception e3) {
            throw new Error(e3);
        }
    }

    public static Unsafe a() {
        try {
            try {
                return Unsafe.getUnsafe();
            } catch (PrivilegedActionException e3) {
                throw new RuntimeException("Could not initialize intrinsics", e3.getCause());
            }
        } catch (SecurityException unused) {
            return (Unsafe) AccessController.doPrivileged(new t0());
        }
    }

    public final boolean casBase(long j2, long j3) {
        return f6046a.compareAndSwapLong(this, f6047b, j2, j3);
    }

    public final boolean casBusy() {
        return f6046a.compareAndSwapInt(this, c, 0, 1);
    }

    public abstract long fn(long j2, long j3);

    public final void internalReset(long j2) {
        u0[] u0VarArr = this.cells;
        this.base = j2;
        if (u0VarArr != null) {
            for (u0 u0Var : u0VarArr) {
                if (u0Var != null) {
                    u0Var.value = j2;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0058  */
    public final void retryUpdate(long j2, int[] iArr, boolean z10) {
        int iNextInt;
        int[] iArr2;
        boolean z11;
        int length;
        boolean z12;
        int length2;
        if (iArr == null) {
            iArr2 = new int[1];
            threadHashCode.set(iArr2);
            iNextInt = rng.nextInt();
            if (iNextInt == 0) {
                iNextInt = 1;
            }
            iArr2[0] = iNextInt;
        } else {
            iNextInt = iArr[0];
            iArr2 = iArr;
        }
        boolean z13 = false;
        int i9 = iNextInt;
        boolean z14 = z10;
        while (true) {
            u0[] u0VarArr = this.cells;
            if (u0VarArr != null && (length = u0VarArr.length) > 0) {
                u0 u0Var = u0VarArr[(length - 1) & i9];
                if (u0Var == null) {
                    if (this.busy == 0) {
                        u0 u0Var2 = new u0(j2);
                        if (this.busy == 0 && casBusy()) {
                            try {
                                u0[] u0VarArr2 = this.cells;
                                if (u0VarArr2 == null || (length2 = u0VarArr2.length) <= 0) {
                                    z12 = false;
                                } else {
                                    int i10 = (length2 - 1) & i9;
                                    if (u0VarArr2[i10] == null) {
                                        u0VarArr2[i10] = u0Var2;
                                        z12 = true;
                                    } else {
                                        z12 = false;
                                    }
                                }
                                this.busy = 0;
                                if (z12) {
                                    return;
                                }
                            } catch (Throwable th) {
                                this.busy = 0;
                                throw th;
                            }
                        }
                    }
                    z13 = false;
                    int i11 = i9 ^ (i9 << 13);
                    int i12 = i11 ^ (i11 >>> 17);
                    i9 = i12 ^ (i12 << 5);
                    iArr2[0] = i9;
                } else {
                    if (z14) {
                        long j3 = u0Var.value;
                        if (u0Var.a(j3, fn(j3, j2))) {
                            return;
                        }
                        if (length >= NCPU || this.cells != u0VarArr) {
                            z13 = false;
                        } else if (!z13) {
                            z13 = true;
                        } else if (this.busy == 0 && casBusy()) {
                            try {
                                if (this.cells == u0VarArr) {
                                    u0[] u0VarArr3 = new u0[length << 1];
                                    for (int i13 = 0; i13 < length; i13++) {
                                        u0VarArr3[i13] = u0VarArr[i13];
                                    }
                                    this.cells = u0VarArr3;
                                }
                                this.busy = 0;
                                z13 = false;
                            } catch (Throwable th2) {
                                this.busy = 0;
                                throw th2;
                            }
                        }
                    } else {
                        z14 = true;
                    }
                    int i14 = i9 ^ (i9 << 13);
                    int i15 = i14 ^ (i14 >>> 17);
                    i9 = i15 ^ (i15 << 5);
                    iArr2[0] = i9;
                }
            } else if (this.busy == 0 && this.cells == u0VarArr && casBusy()) {
                try {
                    if (this.cells == u0VarArr) {
                        u0[] u0VarArr4 = new u0[2];
                        u0VarArr4[i9 & 1] = new u0(j2);
                        this.cells = u0VarArr4;
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    this.busy = 0;
                    if (z11) {
                        return;
                    }
                } catch (Throwable th3) {
                    this.busy = 0;
                    throw th3;
                }
            } else {
                long j4 = this.base;
                if (casBase(j4, fn(j4, j2))) {
                    return;
                }
            }
        }
    }
}
