package com.oplus.systemui.plugins.r8;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.ff, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0179ff implements Cloneable {
    public /* synthetic */ boolean b;
    public /* synthetic */ long[] c;
    public /* synthetic */ Object[] d;
    public /* synthetic */ int e;

    public C0179ff(int i) {
        if (i == 0) {
            this.c = AbstractC0423o8.F0;
            this.d = AbstractC0423o8.G0;
            return;
        }
        int i2 = i * 8;
        for (int i3 = 4; i3 < 32; i3++) {
            int i4 = (1 << i3) - 12;
            if (i2 <= i4) {
                i2 = i4;
                break;
            }
        }
        int i5 = i2 / 8;
        this.c = new long[i5];
        this.d = new Object[i5];
    }

    public final void a() {
        int i = this.e;
        Object[] objArr = this.d;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.e = 0;
        this.b = false;
    }

    public final Object b(long j) {
        Object obj;
        int iD = AbstractC0423o8.d(this.c, this.e, j);
        if (iD < 0 || (obj = this.d[iD]) == AbstractC0324kl.l) {
            return null;
        }
        return obj;
    }

    public final int c(long j) {
        if (this.b) {
            int i = this.e;
            long[] jArr = this.c;
            Object[] objArr = this.d;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (obj != AbstractC0324kl.l) {
                    if (i3 != i2) {
                        jArr[i2] = jArr[i3];
                        objArr[i2] = obj;
                        objArr[i3] = null;
                    }
                    i2++;
                }
            }
            this.b = false;
            this.e = i2;
        }
        return AbstractC0423o8.d(this.c, this.e, j);
    }

    public final Object clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>");
        C0179ff c0179ff = (C0179ff) objClone;
        c0179ff.c = (long[]) this.c.clone();
        c0179ff.d = (Object[]) this.d.clone();
        return c0179ff;
    }

    public final long d(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.e)) {
            throw new IllegalArgumentException(AbstractC0517rj.h(i, "Expected index to be within 0..size()-1, but was ").toString());
        }
        if (this.b) {
            long[] jArr = this.c;
            Object[] objArr = this.d;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != AbstractC0324kl.l) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.b = false;
            this.e = i3;
        }
        return this.c[i];
    }

    public final void e(long j, Object obj) {
        int iD = AbstractC0423o8.d(this.c, this.e, j);
        if (iD >= 0) {
            this.d[iD] = obj;
            return;
        }
        int i = ~iD;
        int i2 = this.e;
        Object obj2 = AbstractC0324kl.l;
        if (i < i2) {
            Object[] objArr = this.d;
            if (objArr[i] == obj2) {
                this.c[i] = j;
                objArr[i] = obj;
                return;
            }
        }
        if (this.b) {
            long[] jArr = this.c;
            if (i2 >= jArr.length) {
                Object[] objArr2 = this.d;
                int i3 = 0;
                for (int i4 = 0; i4 < i2; i4++) {
                    Object obj3 = objArr2[i4];
                    if (obj3 != obj2) {
                        if (i4 != i3) {
                            jArr[i3] = jArr[i4];
                            objArr2[i3] = obj3;
                            objArr2[i4] = null;
                        }
                        i3++;
                    }
                }
                this.b = false;
                this.e = i3;
                i = ~AbstractC0423o8.d(this.c, i3, j);
            }
        }
        int i5 = this.e;
        if (i5 >= this.c.length) {
            int i6 = (i5 + 1) * 8;
            for (int i7 = 4; i7 < 32; i7++) {
                int i8 = (1 << i7) - 12;
                if (i6 <= i8) {
                    i6 = i8;
                    break;
                }
            }
            int i9 = i6 / 8;
            long[] jArrCopyOf = Arrays.copyOf(this.c, i9);
            Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(this, newSize)");
            this.c = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.d, i9);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.d = objArrCopyOf;
        }
        int i10 = this.e - i;
        if (i10 != 0) {
            long[] destination = this.c;
            int i11 = i + 1;
            Intrinsics.checkNotNullParameter(destination, "<this>");
            Intrinsics.checkNotNullParameter(destination, "destination");
            System.arraycopy(destination, i, destination, i11, i10);
            Object[] objArr3 = this.d;
            AbstractC0423o8.k(objArr3, objArr3, i11, i, this.e);
        }
        this.c[i] = j;
        this.d[i] = obj;
        this.e++;
    }

    public final int f() {
        if (this.b) {
            int i = this.e;
            long[] jArr = this.c;
            Object[] objArr = this.d;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (obj != AbstractC0324kl.l) {
                    if (i3 != i2) {
                        jArr[i2] = jArr[i3];
                        objArr[i2] = obj;
                        objArr[i3] = null;
                    }
                    i2++;
                }
            }
            this.b = false;
            this.e = i2;
        }
        return this.e;
    }

    public final Object g(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.e)) {
            throw new IllegalArgumentException(AbstractC0517rj.h(i, "Expected index to be within 0..size()-1, but was ").toString());
        }
        if (this.b) {
            long[] jArr = this.c;
            Object[] objArr = this.d;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != AbstractC0324kl.l) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.b = false;
            this.e = i3;
        }
        return this.d[i];
    }

    public final String toString() {
        if (f() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.e * 28);
        sb.append('{');
        int i = this.e;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(d(i2));
            sb.append('=');
            Object objG = g(i2);
            if (objG != sb) {
                sb.append(objG);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    public C0179ff() {
        this(10);
    }
}
