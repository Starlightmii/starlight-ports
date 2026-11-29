package com.oplus.systemui.plugins.r8;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.Volatile;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public class An {
    public static final AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(An.class, "_size");

    @Volatile
    private volatile int _size;
    public X9[] a;

    public final void a(X9 x9) {
        x9.c((Y9) this);
        X9[] x9Arr = this.a;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = b;
        if (x9Arr == null) {
            x9Arr = new X9[4];
            this.a = x9Arr;
        } else if (atomicIntegerFieldUpdater.get(this) >= x9Arr.length) {
            Object[] objArrCopyOf = Arrays.copyOf(x9Arr, atomicIntegerFieldUpdater.get(this) * 2);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            x9Arr = (X9[]) objArrCopyOf;
            this.a = x9Arr;
        }
        int i = atomicIntegerFieldUpdater.get(this);
        atomicIntegerFieldUpdater.set(this, i + 1);
        x9Arr[i] = x9;
        x9.c = i;
        c(i);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0045  */
    /* JADX WARN: Code duplicated, block: B:14:0x0052  */
    /* JADX WARN: Code duplicated, block: B:17:0x0063  */
    /* JADX WARN: Code duplicated, block: B:21:0x0075 A[LOOP:0: B:9:0x003a->B:21:0x0075, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x007a A[EDGE_INSN: B:24:0x007a->B:22:0x007a BREAK  A[LOOP:0: B:9:0x003a->B:21:0x0075], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x007a A[EDGE_INSN: B:25:0x007a->B:22:0x007a BREAK  A[LOOP:0: B:9:0x003a->B:21:0x0075], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:? A[SYNTHETIC] */
    public final X9 b(int i) {
        int i2;
        int i3;
        Object[] objArr;
        int i4;
        Comparable comparable;
        Comparable comparable2;
        Comparable comparable3;
        Object obj;
        Object[] objArr2 = this.a;
        Intrinsics.checkNotNull(objArr2);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = b;
        atomicIntegerFieldUpdater.set(this, atomicIntegerFieldUpdater.get(this) - 1);
        if (i < atomicIntegerFieldUpdater.get(this)) {
            d(i, atomicIntegerFieldUpdater.get(this));
            int i5 = (i - 1) / 2;
            if (i > 0) {
                X9 x9 = objArr2[i];
                Intrinsics.checkNotNull(x9);
                Object obj2 = objArr2[i5];
                Intrinsics.checkNotNull(obj2);
                if (x9.compareTo(obj2) < 0) {
                    d(i, i5);
                    c(i5);
                } else {
                    while (true) {
                        i2 = i * 2;
                        i3 = i2 + 1;
                        if (i3 >= atomicIntegerFieldUpdater.get(this)) {
                            break;
                        }
                        objArr = this.a;
                        Intrinsics.checkNotNull(objArr);
                        i4 = i2 + 2;
                        if (i4 < atomicIntegerFieldUpdater.get(this)) {
                            comparable3 = objArr[i4];
                            Intrinsics.checkNotNull(comparable3);
                            obj = objArr[i3];
                            Intrinsics.checkNotNull(obj);
                            if (comparable3.compareTo(obj) >= 0) {
                                i4 = i3;
                            }
                        } else {
                            i4 = i3;
                        }
                        comparable = objArr[i];
                        Intrinsics.checkNotNull(comparable);
                        comparable2 = objArr[i4];
                        Intrinsics.checkNotNull(comparable2);
                        if (comparable.compareTo(comparable2) <= 0) {
                            break;
                        }
                        d(i, i4);
                        i = i4;
                    }
                }
            } else {
                while (true) {
                    i2 = i * 2;
                    i3 = i2 + 1;
                    if (i3 >= atomicIntegerFieldUpdater.get(this)) {
                        break;
                        break;
                    }
                    objArr = this.a;
                    Intrinsics.checkNotNull(objArr);
                    i4 = i2 + 2;
                    if (i4 < atomicIntegerFieldUpdater.get(this)) {
                        comparable3 = objArr[i4];
                        Intrinsics.checkNotNull(comparable3);
                        obj = objArr[i3];
                        Intrinsics.checkNotNull(obj);
                        if (comparable3.compareTo(obj) >= 0) {
                            i4 = i3;
                        }
                    } else {
                        i4 = i3;
                    }
                    comparable = objArr[i];
                    Intrinsics.checkNotNull(comparable);
                    comparable2 = objArr[i4];
                    Intrinsics.checkNotNull(comparable2);
                    if (comparable.compareTo(comparable2) <= 0) {
                        break;
                        break;
                    }
                    d(i, i4);
                    i = i4;
                }
            }
        }
        X9 x10 = objArr2[atomicIntegerFieldUpdater.get(this)];
        Intrinsics.checkNotNull(x10);
        x10.c(null);
        x10.c = -1;
        objArr2[atomicIntegerFieldUpdater.get(this)] = null;
        return x10;
    }

    public final void c(int i) {
        while (i > 0) {
            X9[] x9Arr = this.a;
            Intrinsics.checkNotNull(x9Arr);
            int i2 = (i - 1) / 2;
            X9 x9 = x9Arr[i2];
            Intrinsics.checkNotNull(x9);
            X9 x10 = x9Arr[i];
            Intrinsics.checkNotNull(x10);
            if (x9.compareTo(x10) <= 0) {
                return;
            }
            d(i, i2);
            i = i2;
        }
    }

    public final void d(int i, int i2) {
        X9[] x9Arr = this.a;
        Intrinsics.checkNotNull(x9Arr);
        X9 x9 = x9Arr[i2];
        Intrinsics.checkNotNull(x9);
        X9 x10 = x9Arr[i];
        Intrinsics.checkNotNull(x10);
        x9Arr[i] = x9;
        x9Arr[i2] = x10;
        x9.c = i;
        x10.c = i2;
    }
}
