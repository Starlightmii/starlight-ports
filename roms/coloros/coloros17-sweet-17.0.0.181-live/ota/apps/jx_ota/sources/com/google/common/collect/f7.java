package com.google.common.collect;

import com.allawn.cryptography.util.cbor.CborTagType;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class f7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient Object[] f6347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient int[] f6348b;
    public transient int c;
    public transient int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient int[] f6349e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public transient long[] f6350f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public transient float f6351g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public transient int f6352h;

    public f7(int i9, int i10) {
        g(i9);
    }

    public void a() {
        this.d++;
        Arrays.fill(this.f6347a, 0, this.c, (Object) null);
        Arrays.fill(this.f6348b, 0, this.c, 0);
        Arrays.fill(this.f6349e, -1);
        Arrays.fill(this.f6350f, -1L);
        this.c = 0;
    }

    public final void b(int i9) {
        if (i9 > this.f6350f.length) {
            o(i9);
        }
        if (i9 >= this.f6352h) {
            p(Math.max(2, Integer.highestOneBit(i9 - 1) << 1));
        }
    }

    public int c() {
        return this.c == 0 ? -1 : 0;
    }

    public final int d(Object obj) {
        int iF = f(obj);
        if (iF == -1) {
            return 0;
        }
        return this.f6348b[iF];
    }

    public final int e(int i9) {
        com.google.common.base.y.k(i9, this.c);
        return this.f6348b[i9];
    }

    public final int f(Object obj) {
        int iC0 = u6.c0(obj);
        int[] iArr = this.f6349e;
        int i9 = iArr[(iArr.length - 1) & iC0];
        while (i9 != -1) {
            long j2 = this.f6350f[i9];
            if (((int) (j2 >>> 32)) == iC0 && Objects.equals(obj, this.f6347a[i9])) {
                return i9;
            }
            i9 = (int) j2;
        }
        return -1;
    }

    public void g(int i9) {
        com.google.common.base.y.f("Initial capacity must be non-negative", i9 >= 0);
        int iT = u6.t(i9, 1.0f);
        int[] iArr = new int[iT];
        Arrays.fill(iArr, -1);
        this.f6349e = iArr;
        this.f6351g = 1.0f;
        this.f6347a = new Object[i9];
        this.f6348b = new int[i9];
        long[] jArr = new long[i9];
        Arrays.fill(jArr, -1L);
        this.f6350f = jArr;
        this.f6352h = Math.max(1, (int) (iT * 1.0f));
    }

    public void h(int i9, Object obj, int i10, int i11) {
        this.f6350f[i9] = (((long) i11) << 32) | 4294967295L;
        this.f6347a[i9] = obj;
        this.f6348b[i9] = i10;
    }

    public void i(int i9) {
        int i10 = this.c - 1;
        if (i9 >= i10) {
            this.f6347a[i9] = null;
            this.f6348b[i9] = 0;
            this.f6350f[i9] = -1;
            return;
        }
        Object[] objArr = this.f6347a;
        objArr[i9] = objArr[i10];
        int[] iArr = this.f6348b;
        iArr[i9] = iArr[i10];
        objArr[i10] = null;
        iArr[i10] = 0;
        long[] jArr = this.f6350f;
        long j2 = jArr[i10];
        jArr[i9] = j2;
        jArr[i10] = -1;
        int[] iArr2 = this.f6349e;
        int length = ((int) (j2 >>> 32)) & (iArr2.length - 1);
        int i11 = iArr2[length];
        if (i11 == i10) {
            iArr2[length] = i9;
            return;
        }
        while (true) {
            long[] jArr2 = this.f6350f;
            long j3 = jArr2[i11];
            int i12 = (int) j3;
            if (i12 == i10) {
                jArr2[i11] = (((long) i9) & 4294967295L) | (j3 & (-4294967296L));
                return;
            }
            i11 = i12;
        }
    }

    public int j(int i9) {
        int i10 = i9 + 1;
        if (i10 < this.c) {
            return i10;
        }
        return -1;
    }

    public int k(int i9, int i10) {
        return i9 - 1;
    }

    public final int l(int i9, Object obj) {
        u6.q(i9, "count");
        long[] jArr = this.f6350f;
        Object[] objArr = this.f6347a;
        int[] iArr = this.f6348b;
        int iC0 = u6.c0(obj);
        int[] iArr2 = this.f6349e;
        int length = (iArr2.length - 1) & iC0;
        int i10 = this.c;
        int i11 = iArr2[length];
        if (i11 == -1) {
            iArr2[length] = i10;
        } else {
            while (true) {
                long j2 = jArr[i11];
                if (((int) (j2 >>> 32)) == iC0 && Objects.equals(obj, objArr[i11])) {
                    int i12 = iArr[i11];
                    iArr[i11] = i9;
                    return i12;
                }
                int i13 = (int) j2;
                if (i13 == -1) {
                    jArr[i11] = ((-4294967296L) & j2) | (4294967295L & ((long) i10));
                    break;
                }
                i11 = i13;
            }
        }
        int i14 = CborTagType.MAX_VALUE;
        if (i10 == Integer.MAX_VALUE) {
            throw new IllegalStateException("Cannot contain more than Integer.MAX_VALUE elements!");
        }
        int i15 = i10 + 1;
        int length2 = this.f6350f.length;
        if (i15 > length2) {
            int iMax = Math.max(1, length2 >>> 1) + length2;
            if (iMax >= 0) {
                i14 = iMax;
            }
            if (i14 != length2) {
                o(i14);
            }
        }
        h(i10, obj, i9, iC0);
        this.c = i15;
        if (i10 >= this.f6352h) {
            p(this.f6349e.length * 2);
        }
        this.d++;
        return 0;
    }

    public final int m(Object obj, int i9) {
        int[] iArr = this.f6349e;
        int length = (iArr.length - 1) & i9;
        int i10 = iArr[length];
        if (i10 == -1) {
            return 0;
        }
        int i11 = -1;
        while (true) {
            if (((int) (this.f6350f[i10] >>> 32)) == i9 && Objects.equals(obj, this.f6347a[i10])) {
                int i12 = this.f6348b[i10];
                if (i11 == -1) {
                    this.f6349e[length] = (int) this.f6350f[i10];
                } else {
                    long[] jArr = this.f6350f;
                    jArr[i11] = (jArr[i11] & (-4294967296L)) | (4294967295L & ((long) ((int) jArr[i10])));
                }
                i(i10);
                this.c--;
                this.d++;
                return i12;
            }
            int i13 = (int) this.f6350f[i10];
            if (i13 == -1) {
                return 0;
            }
            i11 = i10;
            i10 = i13;
        }
    }

    public final int n(int i9) {
        return m(this.f6347a[i9], (int) (this.f6350f[i9] >>> 32));
    }

    public void o(int i9) {
        this.f6347a = Arrays.copyOf(this.f6347a, i9);
        this.f6348b = Arrays.copyOf(this.f6348b, i9);
        long[] jArr = this.f6350f;
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, i9);
        if (i9 > length) {
            Arrays.fill(jArrCopyOf, length, i9, -1L);
        }
        this.f6350f = jArrCopyOf;
    }

    public final void p(int i9) {
        if (this.f6349e.length >= 1073741824) {
            this.f6352h = CborTagType.MAX_VALUE;
            return;
        }
        int i10 = ((int) (i9 * this.f6351g)) + 1;
        int[] iArr = new int[i9];
        Arrays.fill(iArr, -1);
        long[] jArr = this.f6350f;
        int i11 = i9 - 1;
        for (int i12 = 0; i12 < this.c; i12++) {
            int i13 = (int) (jArr[i12] >>> 32);
            int i14 = i13 & i11;
            int i15 = iArr[i14];
            iArr[i14] = i12;
            jArr[i12] = (((long) i13) << 32) | (((long) i15) & 4294967295L);
        }
        this.f6352h = i10;
        this.f6349e = iArr;
    }
}
