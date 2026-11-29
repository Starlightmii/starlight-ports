package com.google.crypto.tink.shaded.protobuf;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class o1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final o1 f6852f = new o1(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f6854b;
    public Object[] c;
    public int d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f6855e;

    public o1(int i9, int[] iArr, Object[] objArr, boolean z10) {
        this.f6853a = i9;
        this.f6854b = iArr;
        this.c = objArr;
        this.f6855e = z10;
    }

    public static o1 b() {
        return new o1(0, new int[8], new Object[8], true);
    }

    public final int a() {
        int iV;
        int i9 = this.d;
        if (i9 != -1) {
            return i9;
        }
        int iA = 0;
        for (int i10 = 0; i10 < this.f6853a; i10++) {
            int i11 = this.f6854b[i10];
            int i12 = i11 >>> 3;
            int i13 = i11 & 7;
            if (i13 == 0) {
                iV = t.v(i12, ((Long) this.c[i10]).longValue());
            } else if (i13 == 1) {
                ((Long) this.c[i10]).getClass();
                iV = t.g(i12);
            } else if (i13 != 2) {
                if (i13 == 3) {
                    iA = ((o1) this.c[i10]).a() + (t.s(i12) * 2) + iA;
                } else {
                    if (i13 != 5) {
                        throw new IllegalStateException(InvalidProtocolBufferException.invalidWireType());
                    }
                    ((Integer) this.c[i10]).getClass();
                    iV = t.f(i12);
                }
            } else {
                iV = t.b(i12, (ByteString) this.c[i10]);
            }
            iA = iV + iA;
        }
        this.d = iA;
        return iA;
    }

    public final void c(int i9, Object obj) {
        if (!this.f6855e) {
            throw new UnsupportedOperationException();
        }
        int i10 = this.f6853a;
        int[] iArr = this.f6854b;
        if (i10 == iArr.length) {
            int i11 = i10 + (i10 < 4 ? 8 : i10 >> 1);
            this.f6854b = Arrays.copyOf(iArr, i11);
            this.c = Arrays.copyOf(this.c, i11);
        }
        int[] iArr2 = this.f6854b;
        int i12 = this.f6853a;
        iArr2[i12] = i9;
        this.c[i12] = obj;
        this.f6853a = i12 + 1;
    }

    public final void d(u uVar) throws CodedOutputStream$OutOfSpaceException {
        if (this.f6853a == 0) {
            return;
        }
        uVar.getClass();
        for (int i9 = 0; i9 < this.f6853a; i9++) {
            int i10 = this.f6854b[i9];
            Object obj = this.c[i9];
            int i11 = i10 >>> 3;
            int i12 = i10 & 7;
            if (i12 == 0) {
                uVar.k(i11, ((Long) obj).longValue());
            } else if (i12 == 1) {
                uVar.g(i11, ((Long) obj).longValue());
            } else if (i12 == 2) {
                uVar.c(i11, (ByteString) obj);
            } else if (i12 == 3) {
                t tVar = (t) uVar.f6883a;
                tVar.E(i11, 3);
                ((o1) obj).d(uVar);
                tVar.E(i11, 4);
            } else {
                if (i12 != 5) {
                    throw new RuntimeException(InvalidProtocolBufferException.invalidWireType());
                }
                uVar.f(i11, ((Integer) obj).intValue());
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof o1)) {
            return false;
        }
        o1 o1Var = (o1) obj;
        int i9 = this.f6853a;
        if (i9 == o1Var.f6853a) {
            int[] iArr = this.f6854b;
            int[] iArr2 = o1Var.f6854b;
            for (int i10 = 0; i10 < i9; i10++) {
                if (iArr[i10] == iArr2[i10]) {
                }
            }
            Object[] objArr = this.c;
            Object[] objArr2 = o1Var.c;
            int i11 = this.f6853a;
            for (int i12 = 0; i12 < i11; i12++) {
                if (objArr[i12].equals(objArr2[i12])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i9 = this.f6853a;
        int i10 = (527 + i9) * 31;
        int[] iArr = this.f6854b;
        int iHashCode = 17;
        int i11 = 17;
        for (int i12 = 0; i12 < i9; i12++) {
            i11 = (i11 * 31) + iArr[i12];
        }
        int i13 = (i10 + i11) * 31;
        Object[] objArr = this.c;
        int i14 = this.f6853a;
        for (int i15 = 0; i15 < i14; i15++) {
            iHashCode = (iHashCode * 31) + objArr[i15].hashCode();
        }
        return i13 + iHashCode;
    }
}
