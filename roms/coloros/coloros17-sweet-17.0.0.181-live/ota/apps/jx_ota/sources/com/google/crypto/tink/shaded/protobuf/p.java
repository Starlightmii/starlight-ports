package com.google.crypto.tink.shaded.protobuf;

import com.allawn.cryptography.util.cbor.CborTagType;
import java.nio.charset.Charset;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class p extends r {
    public final k1 c;
    public final byte[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6856e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6857f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f6858g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6859h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6860i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f6861j = CborTagType.MAX_VALUE;

    public p(k1 k1Var) {
        Charset charset = l0.f6837a;
        this.c = k1Var;
        this.d = new byte[4096];
        this.f6856e = 0;
        this.f6858g = 0;
        this.f6860i = 0;
    }

    public final byte[] A(int i9) throws InvalidProtocolBufferException {
        byte[] bArrB = B(i9);
        if (bArrB != null) {
            return bArrB;
        }
        int i10 = this.f6858g;
        int i11 = this.f6856e;
        int length = i11 - i10;
        this.f6860i += i11;
        this.f6858g = 0;
        this.f6856e = 0;
        ArrayList<byte[]> arrayListC = C(i9 - length);
        byte[] bArr = new byte[i9];
        System.arraycopy(this.d, i10, bArr, 0, length);
        for (byte[] bArr2 : arrayListC) {
            System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
            length += bArr2.length;
        }
        return bArr;
    }

    public final byte[] B(int i9) throws InvalidProtocolBufferException {
        if (i9 == 0) {
            return l0.f6838b;
        }
        if (i9 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        int i10 = this.f6860i;
        int i11 = this.f6858g;
        int i12 = i10 + i11 + i9;
        if (i12 - CborTagType.MAX_VALUE > 0) {
            throw InvalidProtocolBufferException.sizeLimitExceeded();
        }
        int i13 = this.f6861j;
        if (i12 > i13) {
            K((i13 - i10) - i11);
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        int i14 = this.f6856e - i11;
        int i15 = i9 - i14;
        k1 k1Var = this.c;
        if (i15 >= 4096 && i15 > k1Var.available()) {
            return null;
        }
        byte[] bArr = new byte[i9];
        System.arraycopy(this.d, this.f6858g, bArr, 0, i14);
        this.f6860i += this.f6856e;
        this.f6858g = 0;
        this.f6856e = 0;
        while (i14 < i9) {
            int i16 = k1Var.read(bArr, i14, i9 - i14);
            if (i16 == -1) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f6860i += i16;
            i14 += i16;
        }
        return bArr;
    }

    public final ArrayList C(int i9) throws InvalidProtocolBufferException {
        ArrayList arrayList = new ArrayList();
        while (i9 > 0) {
            int iMin = Math.min(i9, 4096);
            byte[] bArr = new byte[iMin];
            int i10 = 0;
            while (i10 < iMin) {
                int i11 = this.c.read(bArr, i10, iMin - i10);
                if (i11 == -1) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                this.f6860i += i11;
                i10 += i11;
            }
            i9 -= iMin;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    public final int D() throws InvalidProtocolBufferException {
        int i9 = this.f6858g;
        if (this.f6856e - i9 < 4) {
            J(4);
            i9 = this.f6858g;
        }
        this.f6858g = i9 + 4;
        byte[] bArr = this.d;
        return ((bArr[i9 + 3] & 255) << 24) | (bArr[i9] & 255) | ((bArr[i9 + 1] & 255) << 8) | ((bArr[i9 + 2] & 255) << 16);
    }

    public final long E() throws InvalidProtocolBufferException {
        int i9 = this.f6858g;
        if (this.f6856e - i9 < 8) {
            J(8);
            i9 = this.f6858g;
        }
        this.f6858g = i9 + 8;
        byte[] bArr = this.d;
        return ((((long) bArr[i9 + 1]) & 255) << 8) | (((long) bArr[i9]) & 255) | ((((long) bArr[i9 + 2]) & 255) << 16) | ((((long) bArr[i9 + 3]) & 255) << 24) | ((((long) bArr[i9 + 4]) & 255) << 32) | ((((long) bArr[i9 + 5]) & 255) << 40) | ((((long) bArr[i9 + 6]) & 255) << 48) | ((((long) bArr[i9 + 7]) & 255) << 56);
    }

    public final int F() {
        int i9;
        int i10 = this.f6858g;
        int i11 = this.f6856e;
        if (i11 != i10) {
            int i12 = i10 + 1;
            byte[] bArr = this.d;
            byte b4 = bArr[i10];
            if (b4 >= 0) {
                this.f6858g = i12;
                return b4;
            }
            if (i11 - i12 >= 9) {
                int i13 = i10 + 2;
                int i14 = (bArr[i12] << 7) ^ b4;
                if (i14 < 0) {
                    i9 = i14 ^ (-128);
                } else {
                    int i15 = i10 + 3;
                    int i16 = (bArr[i13] << 14) ^ i14;
                    if (i16 >= 0) {
                        i9 = i16 ^ 16256;
                    } else {
                        int i17 = i10 + 4;
                        int i18 = i16 ^ (bArr[i15] << 21);
                        if (i18 < 0) {
                            i9 = (-2080896) ^ i18;
                        } else {
                            i15 = i10 + 5;
                            byte b6 = bArr[i17];
                            int i19 = (i18 ^ (b6 << 28)) ^ 266354560;
                            if (b6 < 0) {
                                i17 = i10 + 6;
                                if (bArr[i15] < 0) {
                                    i15 = i10 + 7;
                                    if (bArr[i17] < 0) {
                                        i17 = i10 + 8;
                                        if (bArr[i15] < 0) {
                                            i15 = i10 + 9;
                                            if (bArr[i17] < 0) {
                                                int i20 = i10 + 10;
                                                if (bArr[i15] >= 0) {
                                                    i13 = i20;
                                                    i9 = i19;
                                                }
                                            }
                                        }
                                    }
                                }
                                i9 = i19;
                            }
                            i9 = i19;
                        }
                        i13 = i17;
                    }
                    i13 = i15;
                }
                this.f6858g = i13;
                return i9;
            }
        }
        return (int) H();
    }

    public final long G() {
        long j2;
        long j3;
        long j4;
        long j10;
        int i9 = this.f6858g;
        int i10 = this.f6856e;
        if (i10 != i9) {
            int i11 = i9 + 1;
            byte[] bArr = this.d;
            byte b4 = bArr[i9];
            if (b4 >= 0) {
                this.f6858g = i11;
                return b4;
            }
            if (i10 - i11 >= 9) {
                int i12 = i9 + 2;
                int i13 = (bArr[i11] << 7) ^ b4;
                if (i13 < 0) {
                    j2 = i13 ^ (-128);
                } else {
                    int i14 = i9 + 3;
                    int i15 = (bArr[i12] << 14) ^ i13;
                    if (i15 >= 0) {
                        j2 = i15 ^ 16256;
                        i12 = i14;
                    } else {
                        int i16 = i9 + 4;
                        int i17 = i15 ^ (bArr[i14] << 21);
                        if (i17 < 0) {
                            j10 = (-2080896) ^ i17;
                        } else {
                            long j11 = i17;
                            i12 = i9 + 5;
                            long j12 = j11 ^ (((long) bArr[i16]) << 28);
                            if (j12 >= 0) {
                                j4 = 266354560;
                            } else {
                                i16 = i9 + 6;
                                long j13 = j12 ^ (((long) bArr[i12]) << 35);
                                if (j13 < 0) {
                                    j3 = -34093383808L;
                                } else {
                                    i12 = i9 + 7;
                                    j12 = j13 ^ (((long) bArr[i16]) << 42);
                                    if (j12 >= 0) {
                                        j4 = 4363953127296L;
                                    } else {
                                        i16 = i9 + 8;
                                        j13 = j12 ^ (((long) bArr[i12]) << 49);
                                        if (j13 < 0) {
                                            j3 = -558586000294016L;
                                        } else {
                                            i12 = i9 + 9;
                                            long j14 = (j13 ^ (((long) bArr[i16]) << 56)) ^ 71499008037633920L;
                                            if (j14 < 0) {
                                                int i18 = i9 + 10;
                                                if (bArr[i12] >= 0) {
                                                    i12 = i18;
                                                }
                                            }
                                            j2 = j14;
                                        }
                                    }
                                }
                                j10 = j3 ^ j13;
                            }
                            j2 = j4 ^ j12;
                        }
                        i12 = i16;
                        j2 = j10;
                    }
                }
                this.f6858g = i12;
                return j2;
            }
        }
        return H();
    }

    public final long H() throws InvalidProtocolBufferException {
        long j2 = 0;
        for (int i9 = 0; i9 < 64; i9 += 7) {
            if (this.f6858g == this.f6856e) {
                J(1);
            }
            int i10 = this.f6858g;
            this.f6858g = i10 + 1;
            byte b4 = this.d[i10];
            j2 |= ((long) (b4 & 127)) << i9;
            if ((b4 & 128) == 0) {
                return j2;
            }
        }
        throw InvalidProtocolBufferException.malformedVarint();
    }

    public final void I() {
        int i9 = this.f6856e + this.f6857f;
        this.f6856e = i9;
        int i10 = this.f6860i + i9;
        int i11 = this.f6861j;
        if (i10 <= i11) {
            this.f6857f = 0;
            return;
        }
        int i12 = i10 - i11;
        this.f6857f = i12;
        this.f6856e = i9 - i12;
    }

    public final void J(int i9) throws InvalidProtocolBufferException {
        if (L(i9)) {
            return;
        }
        if (i9 <= (CborTagType.MAX_VALUE - this.f6860i) - this.f6858g) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        throw InvalidProtocolBufferException.sizeLimitExceeded();
    }

    public final void K(int i9) throws InvalidProtocolBufferException {
        int i10 = this.f6856e;
        int i11 = this.f6858g;
        int i12 = i10 - i11;
        if (i9 <= i12 && i9 >= 0) {
            this.f6858g = i11 + i9;
            return;
        }
        k1 k1Var = this.c;
        if (i9 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        int i13 = this.f6860i;
        int i14 = i13 + i11;
        int i15 = i14 + i9;
        int i16 = this.f6861j;
        if (i15 > i16) {
            K((i16 - i13) - i11);
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        this.f6860i = i14;
        this.f6856e = 0;
        this.f6858g = 0;
        while (i12 < i9) {
            long j2 = i9 - i12;
            try {
                long jSkip = k1Var.skip(j2);
                if (jSkip < 0 || jSkip > j2) {
                    throw new IllegalStateException(k1.class + "#skip returned invalid result: " + jSkip + "\nThe InputStream implementation is buggy.");
                }
                if (jSkip == 0) {
                    break;
                } else {
                    i12 += (int) jSkip;
                }
            } finally {
                this.f6860i += i12;
                I();
            }
        }
        if (i12 >= i9) {
            return;
        }
        int i17 = this.f6856e;
        int i18 = i17 - this.f6858g;
        this.f6858g = i17;
        J(1);
        while (true) {
            int i19 = i9 - i18;
            int i20 = this.f6856e;
            if (i19 <= i20) {
                this.f6858g = i19;
                return;
            } else {
                i18 += i20;
                this.f6858g = i20;
                J(1);
            }
        }
    }

    public final boolean L(int i9) {
        int i10 = this.f6858g;
        int i11 = i10 + i9;
        int i12 = this.f6856e;
        if (i11 <= i12) {
            throw new IllegalStateException(androidx.view.e.h(i9, "refillBuffer() called when ", " bytes were already available in buffer"));
        }
        int i13 = this.f6860i;
        if (i9 > (CborTagType.MAX_VALUE - i13) - i10 || i13 + i10 + i9 > this.f6861j) {
            return false;
        }
        byte[] bArr = this.d;
        if (i10 > 0) {
            if (i12 > i10) {
                System.arraycopy(bArr, i10, bArr, 0, i12 - i10);
            }
            this.f6860i += i10;
            this.f6856e -= i10;
            this.f6858g = 0;
        }
        int i14 = this.f6856e;
        int i15 = this.c.read(bArr, i14, Math.min(bArr.length - i14, (CborTagType.MAX_VALUE - this.f6860i) - i14));
        if (i15 == 0 || i15 < -1 || i15 > bArr.length) {
            throw new IllegalStateException(k1.class + "#read(byte[]) returned invalid result: " + i15 + "\nThe InputStream implementation is buggy.");
        }
        if (i15 <= 0) {
            return false;
        }
        this.f6856e += i15;
        I();
        if (this.f6856e >= i9) {
            return true;
        }
        return L(i9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final void a(int i9) throws InvalidProtocolBufferException {
        if (this.f6859h != i9) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final int d() {
        return this.f6860i + this.f6858g;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final boolean e() {
        return this.f6858g == this.f6856e && !L(1);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final void g(int i9) {
        this.f6861j = i9;
        I();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final int h(int i9) throws InvalidProtocolBufferException {
        if (i9 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        int i10 = this.f6860i + this.f6858g + i9;
        int i11 = this.f6861j;
        if (i10 > i11) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        this.f6861j = i10;
        I();
        return i11;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final boolean i() {
        return G() != 0;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final ByteString j() throws InvalidProtocolBufferException {
        int iF = F();
        int i9 = this.f6856e;
        int i10 = this.f6858g;
        int i11 = i9 - i10;
        byte[] bArr = this.d;
        if (iF <= i11 && iF > 0) {
            ByteString byteStringCopyFrom = ByteString.copyFrom(bArr, i10, iF);
            this.f6858g += iF;
            return byteStringCopyFrom;
        }
        if (iF == 0) {
            return ByteString.EMPTY;
        }
        byte[] bArrB = B(iF);
        if (bArrB != null) {
            return ByteString.copyFrom(bArrB);
        }
        int i12 = this.f6858g;
        int i13 = this.f6856e;
        int length = i13 - i12;
        this.f6860i += i13;
        this.f6858g = 0;
        this.f6856e = 0;
        ArrayList<byte[]> arrayListC = C(iF - length);
        byte[] bArr2 = new byte[iF];
        System.arraycopy(bArr, i12, bArr2, 0, length);
        for (byte[] bArr3 : arrayListC) {
            System.arraycopy(bArr3, 0, bArr2, length, bArr3.length);
            length += bArr3.length;
        }
        return ByteString.wrap(bArr2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final double k() {
        return Double.longBitsToDouble(E());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final int l() {
        return F();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final int m() {
        return D();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final long n() {
        return E();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final float o() {
        return Float.intBitsToFloat(D());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final int p() {
        return F();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final long q() {
        return G();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final int r() {
        return D();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final long s() {
        return E();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final int t() {
        return r.b(F());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final long u() {
        return r.c(G());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final String v() throws InvalidProtocolBufferException {
        int iF = F();
        byte[] bArr = this.d;
        if (iF > 0) {
            int i9 = this.f6856e;
            int i10 = this.f6858g;
            if (iF <= i9 - i10) {
                String str = new String(bArr, i10, iF, l0.f6837a);
                this.f6858g += iF;
                return str;
            }
        }
        if (iF == 0) {
            return "";
        }
        if (iF > this.f6856e) {
            return new String(A(iF), l0.f6837a);
        }
        J(iF);
        String str2 = new String(bArr, this.f6858g, iF, l0.f6837a);
        this.f6858g += iF;
        return str2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final String w() throws InvalidProtocolBufferException {
        int iF = F();
        int i9 = this.f6858g;
        int i10 = this.f6856e;
        int i11 = i10 - i9;
        byte[] bArrA = this.d;
        if (iF <= i11 && iF > 0) {
            this.f6858g = i9 + iF;
        } else {
            if (iF == 0) {
                return "";
            }
            i9 = 0;
            if (iF <= i10) {
                J(iF);
                this.f6858g = iF;
            } else {
                bArrA = A(iF);
            }
        }
        return z1.f6917a.K(i9, bArrA, iF);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final int x() throws InvalidProtocolBufferException {
        if (e()) {
            this.f6859h = 0;
            return 0;
        }
        int iF = F();
        this.f6859h = iF;
        if ((iF >>> 3) != 0) {
            return iF;
        }
        throw InvalidProtocolBufferException.invalidTag();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final int y() {
        return F();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final long z() {
        return G();
    }
}
