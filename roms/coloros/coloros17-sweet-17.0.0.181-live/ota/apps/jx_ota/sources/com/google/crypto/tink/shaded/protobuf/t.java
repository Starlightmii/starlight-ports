package com.google.crypto.tink.shaded.protobuf;

import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class t extends g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Logger f6878e = Logger.getLogger(t.class.getName());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final boolean f6879f = x1.f6908f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u f6880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f6881b;
    public final int c;
    public int d;

    public t(byte[] bArr, int i9) {
        if (((bArr.length - i9) | i9) < 0) {
            throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), 0, Integer.valueOf(i9)));
        }
        this.f6881b = bArr;
        this.d = 0;
        this.c = i9;
    }

    public static int a(int i9) {
        return s(i9) + 1;
    }

    public static int b(int i9, ByteString byteString) {
        return c(byteString) + s(i9);
    }

    public static int c(ByteString byteString) {
        int size = byteString.size();
        return u(size) + size;
    }

    public static int d(int i9) {
        return s(i9) + 8;
    }

    public static int e(int i9, int i10) {
        return k(i10) + s(i9);
    }

    public static int f(int i9) {
        return s(i9) + 4;
    }

    public static int g(int i9) {
        return s(i9) + 8;
    }

    public static int h(int i9) {
        return s(i9) + 4;
    }

    public static int i(int i9, w0 w0Var, l1 l1Var) {
        int iS = s(i9) * 2;
        a aVar = (a) w0Var;
        aVar.getClass();
        f0 f0Var = (f0) aVar;
        int iE = f0Var.memoizedSerializedSize;
        if (iE == -1) {
            iE = l1Var.e(aVar);
            f0Var.memoizedSerializedSize = iE;
        }
        return iE + iS;
    }

    public static int j(int i9, int i10) {
        return k(i10) + s(i9);
    }

    public static int k(int i9) {
        if (i9 >= 0) {
            return u(i9);
        }
        return 10;
    }

    public static int l(int i9, long j2) {
        return w(j2) + s(i9);
    }

    public static int m(int i9) {
        return s(i9) + 4;
    }

    public static int n(int i9) {
        return s(i9) + 8;
    }

    public static int o(int i9, int i10) {
        return u((i10 >> 31) ^ (i10 << 1)) + s(i9);
    }

    public static int p(int i9, long j2) {
        return w((j2 >> 63) ^ (j2 << 1)) + s(i9);
    }

    public static int q(int i9, String str) {
        return r(str) + s(i9);
    }

    public static int r(String str) {
        int length;
        try {
            length = z1.c(str);
        } catch (Utf8$UnpairedSurrogateException unused) {
            length = str.getBytes(l0.f6837a).length;
        }
        return u(length) + length;
    }

    public static int s(int i9) {
        return u(i9 << 3);
    }

    public static int t(int i9, int i10) {
        return u(i10) + s(i9);
    }

    public static int u(int i9) {
        if ((i9 & (-128)) == 0) {
            return 1;
        }
        if ((i9 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i9) == 0) {
            return 3;
        }
        return (i9 & (-268435456)) == 0 ? 4 : 5;
    }

    public static int v(int i9, long j2) {
        return w(j2) + s(i9);
    }

    public static int w(long j2) {
        int i9;
        if (((-128) & j2) == 0) {
            return 1;
        }
        if (j2 < 0) {
            return 10;
        }
        if (((-34359738368L) & j2) != 0) {
            j2 >>>= 28;
            i9 = 6;
        } else {
            i9 = 2;
        }
        if (((-2097152) & j2) != 0) {
            i9 += 2;
            j2 >>>= 14;
        }
        return (j2 & (-16384)) != 0 ? i9 + 1 : i9;
    }

    public final void A(int i9) throws CodedOutputStream$OutOfSpaceException {
        try {
            byte[] bArr = this.f6881b;
            int i10 = this.d;
            int i11 = i10 + 1;
            this.d = i11;
            bArr[i10] = (byte) (i9 & 255);
            int i12 = i10 + 2;
            this.d = i12;
            bArr[i11] = (byte) ((i9 >> 8) & 255);
            int i13 = i10 + 3;
            this.d = i13;
            bArr[i12] = (byte) ((i9 >> 16) & 255);
            this.d = i10 + 4;
            bArr[i13] = (byte) ((i9 >> 24) & 255);
        } catch (IndexOutOfBoundsException e3) {
            throw new CodedOutputStream$OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.d), Integer.valueOf(this.c), 1), e3);
        }
    }

    public final void B(int i9, long j2) throws CodedOutputStream$OutOfSpaceException {
        E(i9, 1);
        C(j2);
    }

    public final void C(long j2) throws CodedOutputStream$OutOfSpaceException {
        try {
            byte[] bArr = this.f6881b;
            int i9 = this.d;
            int i10 = i9 + 1;
            this.d = i10;
            bArr[i9] = (byte) (((int) j2) & 255);
            int i11 = i9 + 2;
            this.d = i11;
            bArr[i10] = (byte) (((int) (j2 >> 8)) & 255);
            int i12 = i9 + 3;
            this.d = i12;
            bArr[i11] = (byte) (((int) (j2 >> 16)) & 255);
            int i13 = i9 + 4;
            this.d = i13;
            bArr[i12] = (byte) (((int) (j2 >> 24)) & 255);
            int i14 = i9 + 5;
            this.d = i14;
            bArr[i13] = (byte) (((int) (j2 >> 32)) & 255);
            int i15 = i9 + 6;
            this.d = i15;
            bArr[i14] = (byte) (((int) (j2 >> 40)) & 255);
            int i16 = i9 + 7;
            this.d = i16;
            bArr[i15] = (byte) (((int) (j2 >> 48)) & 255);
            this.d = i9 + 8;
            bArr[i16] = (byte) (((int) (j2 >> 56)) & 255);
        } catch (IndexOutOfBoundsException e3) {
            throw new CodedOutputStream$OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.d), Integer.valueOf(this.c), 1), e3);
        }
    }

    public final void D(int i9) throws CodedOutputStream$OutOfSpaceException {
        if (i9 >= 0) {
            F(i9);
        } else {
            H(i9);
        }
    }

    public final void E(int i9, int i10) throws CodedOutputStream$OutOfSpaceException {
        F((i9 << 3) | i10);
    }

    public final void F(int i9) throws CodedOutputStream$OutOfSpaceException {
        byte[] bArr = this.f6881b;
        boolean z10 = f6879f;
        int i10 = this.c;
        if (z10 && !c.a()) {
            int i11 = this.d;
            if (i10 - i11 >= 5) {
                if ((i9 & (-128)) == 0) {
                    this.d = i11 + 1;
                    x1.n(bArr, i11, (byte) i9);
                    return;
                }
                this.d = i11 + 1;
                x1.n(bArr, i11, (byte) (i9 | 128));
                int i12 = i9 >>> 7;
                if ((i12 & (-128)) == 0) {
                    int i13 = this.d;
                    this.d = i13 + 1;
                    x1.n(bArr, i13, (byte) i12);
                    return;
                }
                int i14 = this.d;
                this.d = i14 + 1;
                x1.n(bArr, i14, (byte) (i12 | 128));
                int i15 = i9 >>> 14;
                if ((i15 & (-128)) == 0) {
                    int i16 = this.d;
                    this.d = i16 + 1;
                    x1.n(bArr, i16, (byte) i15);
                    return;
                }
                int i17 = this.d;
                this.d = i17 + 1;
                x1.n(bArr, i17, (byte) (i15 | 128));
                int i18 = i9 >>> 21;
                if ((i18 & (-128)) == 0) {
                    int i19 = this.d;
                    this.d = i19 + 1;
                    x1.n(bArr, i19, (byte) i18);
                    return;
                } else {
                    int i20 = this.d;
                    this.d = i20 + 1;
                    x1.n(bArr, i20, (byte) (i18 | 128));
                    int i21 = this.d;
                    this.d = i21 + 1;
                    x1.n(bArr, i21, (byte) (i9 >>> 28));
                    return;
                }
            }
        }
        while ((i9 & (-128)) != 0) {
            try {
                int i22 = this.d;
                this.d = i22 + 1;
                bArr[i22] = (byte) ((i9 & 127) | 128);
                i9 >>>= 7;
            } catch (IndexOutOfBoundsException e3) {
                throw new CodedOutputStream$OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.d), Integer.valueOf(i10), 1), e3);
            }
        }
        int i23 = this.d;
        this.d = i23 + 1;
        bArr[i23] = (byte) i9;
    }

    public final void G(int i9, long j2) throws CodedOutputStream$OutOfSpaceException {
        E(i9, 0);
        H(j2);
    }

    public final void H(long j2) throws CodedOutputStream$OutOfSpaceException {
        byte[] bArr = this.f6881b;
        boolean z10 = f6879f;
        int i9 = this.c;
        if (z10 && i9 - this.d >= 10) {
            while ((j2 & (-128)) != 0) {
                int i10 = this.d;
                this.d = i10 + 1;
                x1.n(bArr, i10, (byte) ((((int) j2) & 127) | 128));
                j2 >>>= 7;
            }
            int i11 = this.d;
            this.d = i11 + 1;
            x1.n(bArr, i11, (byte) j2);
            return;
        }
        while ((j2 & (-128)) != 0) {
            try {
                int i12 = this.d;
                this.d = i12 + 1;
                bArr[i12] = (byte) ((((int) j2) & 127) | 128);
                j2 >>>= 7;
            } catch (IndexOutOfBoundsException e3) {
                throw new CodedOutputStream$OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.d), Integer.valueOf(i9), 1), e3);
            }
        }
        int i13 = this.d;
        this.d = i13 + 1;
        bArr[i13] = (byte) j2;
    }

    public final void x(byte b4) throws CodedOutputStream$OutOfSpaceException {
        try {
            byte[] bArr = this.f6881b;
            int i9 = this.d;
            this.d = i9 + 1;
            bArr[i9] = b4;
        } catch (IndexOutOfBoundsException e3) {
            throw new CodedOutputStream$OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.d), Integer.valueOf(this.c), 1), e3);
        }
    }

    public final void y(byte[] bArr, int i9, int i10) {
        try {
            System.arraycopy(bArr, i9, this.f6881b, this.d, i10);
            this.d += i10;
        } catch (IndexOutOfBoundsException e3) {
            throw new CodedOutputStream$OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.d), Integer.valueOf(this.c), Integer.valueOf(i10)), e3);
        }
    }

    public final void z(int i9, int i10) throws CodedOutputStream$OutOfSpaceException {
        E(i9, 5);
        A(i10);
    }
}
