package com.oplus.systemui.plugins.r8;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.im, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0269im implements Cloneable {
    public /* synthetic */ int[] b;
    public /* synthetic */ Object[] c;
    public /* synthetic */ int d;

    public C0269im() {
        int i;
        int i2 = 4;
        while (true) {
            i = 40;
            if (i2 >= 32) {
                break;
            }
            int i3 = (1 << i2) - 12;
            if (40 <= i3) {
                i = i3;
                break;
            }
            i2++;
        }
        int i4 = i / 4;
        this.b = new int[i4];
        this.c = new Object[i4];
    }

    public final void a(int i, Object obj) {
        int i2 = this.d;
        if (i2 != 0 && i <= this.b[i2 - 1]) {
            c(i, obj);
            return;
        }
        if (i2 >= this.b.length) {
            int i3 = (i2 + 1) * 4;
            for (int i4 = 4; i4 < 32; i4++) {
                int i5 = (1 << i4) - 12;
                if (i3 <= i5) {
                    i3 = i5;
                    break;
                }
            }
            int i6 = i3 / 4;
            int[] iArrCopyOf = Arrays.copyOf(this.b, i6);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.b = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.c, i6);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.c = objArrCopyOf;
        }
        this.b[i2] = i;
        this.c[i2] = obj;
        this.d = i2 + 1;
    }

    public final Object b(int i) {
        Object obj;
        Intrinsics.checkNotNullParameter(this, "<this>");
        int iC = AbstractC0423o8.c(this.d, i, this.b);
        if (iC < 0 || (obj = this.c[iC]) == fr.t) {
            return null;
        }
        return obj;
    }

    public final void c(int i, Object obj) {
        int iC = AbstractC0423o8.c(this.d, i, this.b);
        if (iC >= 0) {
            this.c[iC] = obj;
            return;
        }
        int i2 = ~iC;
        int i3 = this.d;
        if (i2 < i3) {
            Object[] objArr = this.c;
            if (objArr[i2] == fr.t) {
                this.b[i2] = i;
                objArr[i2] = obj;
                return;
            }
        }
        if (i3 >= this.b.length) {
            int i4 = (i3 + 1) * 4;
            for (int i5 = 4; i5 < 32; i5++) {
                int i6 = (1 << i5) - 12;
                if (i4 <= i6) {
                    i4 = i6;
                    break;
                }
            }
            int i7 = i4 / 4;
            int[] iArrCopyOf = Arrays.copyOf(this.b, i7);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.b = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.c, i7);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.c = objArrCopyOf;
        }
        int i8 = this.d;
        if (i8 - i2 != 0) {
            int[] iArr = this.b;
            int i9 = i2 + 1;
            AbstractC0423o8.j(i9, i2, iArr, iArr, i8);
            Object[] objArr2 = this.c;
            AbstractC0423o8.k(objArr2, objArr2, i9, i2, this.d);
        }
        this.b[i2] = i;
        this.c[i2] = obj;
        this.d++;
    }

    public final Object clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        C0269im c0269im = (C0269im) objClone;
        c0269im.b = (int[]) this.b.clone();
        c0269im.c = (Object[]) this.c.clone();
        return c0269im;
    }

    public final String toString() {
        int i = this.d;
        if (i <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i * 28);
        sb.append('{');
        int i2 = this.d;
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            sb.append(this.b[i3]);
            sb.append('=');
            Object obj = this.c[i3];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "buffer.toString()");
        return string;
    }
}
