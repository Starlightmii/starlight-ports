package com.google.crypto.tink.shaded.protobuf;

import com.allawn.cryptography.util.cbor.CborTagType;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class o extends r {
    public final byte[] c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6847e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6848f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f6849g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6850h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6851i = CborTagType.MAX_VALUE;

    public o(byte[] bArr, int i9, int i10, boolean z10) {
        this.c = bArr;
        this.d = i10 + i9;
        this.f6848f = i9;
        this.f6849g = i9;
    }

    public final int A() throws InvalidProtocolBufferException {
        int i9 = this.f6848f;
        if (this.d - i9 < 4) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        this.f6848f = i9 + 4;
        byte[] bArr = this.c;
        return ((bArr[i9 + 3] & 255) << 24) | (bArr[i9] & 255) | ((bArr[i9 + 1] & 255) << 8) | ((bArr[i9 + 2] & 255) << 16);
    }

    public final long B() throws InvalidProtocolBufferException {
        int i9 = this.f6848f;
        if (this.d - i9 < 8) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        this.f6848f = i9 + 8;
        byte[] bArr = this.c;
        return ((((long) bArr[i9 + 1]) & 255) << 8) | (((long) bArr[i9]) & 255) | ((((long) bArr[i9 + 2]) & 255) << 16) | ((((long) bArr[i9 + 3]) & 255) << 24) | ((((long) bArr[i9 + 4]) & 255) << 32) | ((((long) bArr[i9 + 5]) & 255) << 40) | ((((long) bArr[i9 + 6]) & 255) << 48) | ((((long) bArr[i9 + 7]) & 255) << 56);
    }

    public final int C() {
        int i9;
        int i10 = this.f6848f;
        int i11 = this.d;
        if (i11 != i10) {
            int i12 = i10 + 1;
            byte[] bArr = this.c;
            byte b4 = bArr[i10];
            if (b4 >= 0) {
                this.f6848f = i12;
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
                this.f6848f = i13;
                return i9;
            }
        }
        return (int) E();
    }

    public final long D() {
        long j2;
        long j3;
        long j4;
        long j10;
        int i9 = this.f6848f;
        int i10 = this.d;
        if (i10 != i9) {
            int i11 = i9 + 1;
            byte[] bArr = this.c;
            byte b4 = bArr[i9];
            if (b4 >= 0) {
                this.f6848f = i11;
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
                this.f6848f = i12;
                return j2;
            }
        }
        return E();
    }

    public final long E() throws InvalidProtocolBufferException {
        long j2 = 0;
        for (int i9 = 0; i9 < 64; i9 += 7) {
            int i10 = this.f6848f;
            if (i10 == this.d) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f6848f = i10 + 1;
            byte b4 = this.c[i10];
            j2 |= ((long) (b4 & 127)) << i9;
            if ((b4 & 128) == 0) {
                return j2;
            }
        }
        throw InvalidProtocolBufferException.malformedVarint();
    }

    public final void F() {
        int i9 = this.d + this.f6847e;
        this.d = i9;
        int i10 = i9 - this.f6849g;
        int i11 = this.f6851i;
        if (i10 <= i11) {
            this.f6847e = 0;
            return;
        }
        int i12 = i10 - i11;
        this.f6847e = i12;
        this.d = i9 - i12;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final void a(int i9) throws InvalidProtocolBufferException {
        if (this.f6850h != i9) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final int d() {
        return this.f6848f - this.f6849g;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final boolean e() {
        return this.f6848f == this.d;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final void g(int i9) {
        this.f6851i = i9;
        F();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final int h(int i9) throws InvalidProtocolBufferException {
        if (i9 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        int iD = d() + i9;
        int i10 = this.f6851i;
        if (iD > i10) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        this.f6851i = iD;
        F();
        return i10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final boolean i() {
        return D() != 0;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0031 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0033  */
    /* JADX WARN: Code duplicated, block: B:20:0x003a  */
    /* JADX WARN: Code duplicated, block: B:22:0x003f  */
    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final ByteString j() throws InvalidProtocolBufferException {
        byte[] bArrCopyOfRange;
        int iC = C();
        byte[] bArr = this.c;
        if (iC > 0) {
            int i9 = this.d;
            int i10 = this.f6848f;
            if (iC <= i9 - i10) {
                ByteString byteStringCopyFrom = ByteString.copyFrom(bArr, i10, iC);
                this.f6848f += iC;
                return byteStringCopyFrom;
            }
        }
        if (iC == 0) {
            return ByteString.EMPTY;
        }
        if (iC > 0) {
            int i11 = this.d;
            int i12 = this.f6848f;
            if (iC <= i11 - i12) {
                int i13 = iC + i12;
                this.f6848f = i13;
                bArrCopyOfRange = Arrays.copyOfRange(bArr, i12, i13);
            } else {
                if (iC <= 0) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                if (iC == 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                }
                bArrCopyOfRange = l0.f6838b;
            }
        } else {
            if (iC <= 0) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (iC == 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            bArrCopyOfRange = l0.f6838b;
        }
        return ByteString.wrap(bArrCopyOfRange);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final double k() {
        return Double.longBitsToDouble(B());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final int l() {
        return C();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final int m() {
        return A();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final long n() {
        return B();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final float o() {
        return Float.intBitsToFloat(A());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final int p() {
        return C();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final long q() {
        return D();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final int r() {
        return A();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final long s() {
        return B();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final int t() {
        return r.b(C());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final long u() {
        return r.c(D());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final String v() throws InvalidProtocolBufferException {
        int iC = C();
        if (iC > 0) {
            int i9 = this.d;
            int i10 = this.f6848f;
            if (iC <= i9 - i10) {
                String str = new String(this.c, i10, iC, l0.f6837a);
                this.f6848f += iC;
                return str;
            }
        }
        if (iC == 0) {
            return "";
        }
        if (iC < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final String w() throws InvalidProtocolBufferException {
        int iC = C();
        if (iC > 0) {
            int i9 = this.d;
            int i10 = this.f6848f;
            if (iC <= i9 - i10) {
                String strK = z1.f6917a.K(i10, this.c, iC);
                this.f6848f += iC;
                return strK;
            }
        }
        if (iC == 0) {
            return "";
        }
        if (iC <= 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final int x() throws InvalidProtocolBufferException {
        if (e()) {
            this.f6850h = 0;
            return 0;
        }
        int iC = C();
        this.f6850h = iC;
        if ((iC >>> 3) != 0) {
            return iC;
        }
        throw InvalidProtocolBufferException.invalidTag();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final int y() {
        return C();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final long z() {
        return D();
    }
}
