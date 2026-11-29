package com.google.crypto.tink.shaded.protobuf;

import com.allawn.cryptography.util.cbor.CborTagType;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class q extends r {
    public final ByteBuffer c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f6862e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f6863f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f6864g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6865h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6866i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f6867j = CborTagType.MAX_VALUE;

    public q(ByteBuffer byteBuffer) {
        this.c = byteBuffer;
        long jK = x1.d.k(byteBuffer, x1.f6910h);
        this.d = jK;
        this.f6862e = ((long) byteBuffer.limit()) + jK;
        long jPosition = jK + ((long) byteBuffer.position());
        this.f6863f = jPosition;
        this.f6864g = jPosition;
    }

    public final int A() throws InvalidProtocolBufferException {
        long j2 = this.f6863f;
        if (this.f6862e - j2 < 4) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        this.f6863f = 4 + j2;
        w1 w1Var = x1.d;
        return ((w1Var.e(j2 + 3) & 255) << 24) | (w1Var.e(j2) & 255) | ((w1Var.e(1 + j2) & 255) << 8) | ((w1Var.e(2 + j2) & 255) << 16);
    }

    public final long B() throws InvalidProtocolBufferException {
        long j2 = this.f6863f;
        if (this.f6862e - j2 < 8) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        this.f6863f = 8 + j2;
        w1 w1Var = x1.d;
        return ((((long) w1Var.e(j2 + 7)) & 255) << 56) | (((long) w1Var.e(j2)) & 255) | ((((long) w1Var.e(1 + j2)) & 255) << 8) | ((((long) w1Var.e(2 + j2)) & 255) << 16) | ((((long) w1Var.e(3 + j2)) & 255) << 24) | ((((long) w1Var.e(4 + j2)) & 255) << 32) | ((((long) w1Var.e(5 + j2)) & 255) << 40) | ((((long) w1Var.e(6 + j2)) & 255) << 48);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0099 A[PHI: r6
      0x0099: PHI (r6v7 long) = (r6v6 long), (r6v8 long), (r6v10 long) binds: [B:25:0x006d, B:29:0x0080, B:33:0x0091] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0091, code lost:
    
        if (r4.e(r8) < 0) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int C() {
        /*
            r12 = this;
            long r0 = r12.f6863f
            long r2 = r12.f6862e
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 != 0) goto La
            goto L93
        La:
            r2 = 1
            long r2 = r2 + r0
            com.google.crypto.tink.shaded.protobuf.w1 r4 = com.google.crypto.tink.shaded.protobuf.x1.d
            byte r5 = r4.e(r0)
            if (r5 < 0) goto L18
            r12.f6863f = r2
            return r5
        L18:
            long r6 = r12.f6862e
            long r6 = r6 - r2
            r8 = 9
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 >= 0) goto L23
            goto L93
        L23:
            r6 = 2
            long r6 = r6 + r0
            byte r2 = r4.e(r2)
            int r2 = r2 << 7
            r2 = r2 ^ r5
            if (r2 >= 0) goto L33
            r0 = r2 ^ (-128(0xffffffffffffff80, float:NaN))
            goto La0
        L33:
            r10 = 3
            long r10 = r10 + r0
            byte r3 = r4.e(r6)
            int r3 = r3 << 14
            r2 = r2 ^ r3
            if (r2 < 0) goto L43
            r0 = r2 ^ 16256(0x3f80, float:2.278E-41)
        L41:
            r6 = r10
            goto La0
        L43:
            r5 = 4
            long r6 = r0 + r5
            byte r3 = r4.e(r10)
            int r3 = r3 << 21
            r2 = r2 ^ r3
            if (r2 >= 0) goto L55
            r0 = -2080896(0xffffffffffe03f80, float:NaN)
            r0 = r0 ^ r2
            goto La0
        L55:
            r10 = 5
            long r10 = r10 + r0
            byte r3 = r4.e(r6)
            int r5 = r3 << 28
            r2 = r2 ^ r5
            r5 = 266354560(0xfe03f80, float:2.2112565E-29)
            r2 = r2 ^ r5
            if (r3 >= 0) goto L9e
            r5 = 6
            long r6 = r0 + r5
            byte r3 = r4.e(r10)
            if (r3 >= 0) goto L99
            r10 = 7
            long r10 = r10 + r0
            byte r3 = r4.e(r6)
            if (r3 >= 0) goto L9e
            r5 = 8
            long r6 = r0 + r5
            byte r3 = r4.e(r10)
            if (r3 >= 0) goto L99
            long r8 = r8 + r0
            byte r3 = r4.e(r6)
            if (r3 >= 0) goto L9b
            r5 = 10
            long r6 = r0 + r5
            byte r0 = r4.e(r8)
            if (r0 >= 0) goto L99
        L93:
            long r0 = r12.E()
            int r12 = (int) r0
            return r12
        L99:
            r0 = r2
            goto La0
        L9b:
            r0 = r2
            r6 = r8
            goto La0
        L9e:
            r0 = r2
            goto L41
        La0:
            r12.f6863f = r6
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.q.C():int");
    }

    public final long D() {
        long j2;
        long j3;
        long j4;
        int i9;
        long j10 = this.f6863f;
        if (this.f6862e != j10) {
            long j11 = 1 + j10;
            w1 w1Var = x1.d;
            byte bE = w1Var.e(j10);
            if (bE >= 0) {
                this.f6863f = j11;
                return bE;
            }
            if (this.f6862e - j11 >= 9) {
                long j12 = 2 + j10;
                int iE = (w1Var.e(j11) << 7) ^ bE;
                if (iE >= 0) {
                    long j13 = 3 + j10;
                    int iE2 = iE ^ (w1Var.e(j12) << 14);
                    if (iE2 < 0) {
                        j12 = j10 + 4;
                        int iE3 = iE2 ^ (w1Var.e(j13) << 21);
                        if (iE3 < 0) {
                            i9 = (-2080896) ^ iE3;
                        } else {
                            j13 = 5 + j10;
                            long jE = ((long) iE3) ^ (((long) w1Var.e(j12)) << 28);
                            if (jE >= 0) {
                                j4 = 266354560;
                            } else {
                                long j14 = 6 + j10;
                                long jE2 = jE ^ (((long) w1Var.e(j13)) << 35);
                                if (jE2 < 0) {
                                    j3 = -34093383808L;
                                } else {
                                    j13 = 7 + j10;
                                    jE = jE2 ^ (((long) w1Var.e(j14)) << 42);
                                    if (jE >= 0) {
                                        j4 = 4363953127296L;
                                    } else {
                                        j14 = 8 + j10;
                                        jE2 = jE ^ (((long) w1Var.e(j13)) << 49);
                                        if (jE2 < 0) {
                                            j3 = -558586000294016L;
                                        } else {
                                            long j15 = j10 + 9;
                                            long jE3 = (jE2 ^ (((long) w1Var.e(j14)) << 56)) ^ 71499008037633920L;
                                            if (jE3 < 0) {
                                                long j16 = j10 + 10;
                                                if (w1Var.e(j15) >= 0) {
                                                    j12 = j16;
                                                    j2 = jE3;
                                                }
                                            } else {
                                                j2 = jE3;
                                                j12 = j15;
                                            }
                                        }
                                    }
                                }
                                j2 = j3 ^ jE2;
                                j12 = j14;
                            }
                            j2 = j4 ^ jE;
                        }
                        this.f6863f = j12;
                        return j2;
                    }
                    j2 = iE2 ^ 16256;
                    j12 = j13;
                    this.f6863f = j12;
                    return j2;
                }
                i9 = iE ^ (-128);
                j2 = i9;
                this.f6863f = j12;
                return j2;
            }
        }
        return E();
    }

    public final long E() throws InvalidProtocolBufferException {
        long j2 = 0;
        for (int i9 = 0; i9 < 64; i9 += 7) {
            long j3 = this.f6863f;
            if (j3 == this.f6862e) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f6863f = 1 + j3;
            byte bE = x1.d.e(j3);
            j2 |= ((long) (bE & 127)) << i9;
            if ((bE & 128) == 0) {
                return j2;
            }
        }
        throw InvalidProtocolBufferException.malformedVarint();
    }

    public final void F() {
        long j2 = this.f6862e + ((long) this.f6865h);
        this.f6862e = j2;
        int i9 = (int) (j2 - this.f6864g);
        int i10 = this.f6867j;
        if (i9 <= i10) {
            this.f6865h = 0;
            return;
        }
        int i11 = i9 - i10;
        this.f6865h = i11;
        this.f6862e = j2 - ((long) i11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final void a(int i9) throws InvalidProtocolBufferException {
        if (this.f6866i != i9) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final int d() {
        return (int) (this.f6863f - this.f6864g);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final boolean e() {
        return this.f6863f == this.f6862e;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final void g(int i9) {
        this.f6867j = i9;
        F();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final int h(int i9) throws InvalidProtocolBufferException {
        if (i9 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        int iD = d() + i9;
        int i10 = this.f6867j;
        if (iD > i10) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        this.f6867j = iD;
        F();
        return i10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final boolean i() {
        return D() != 0;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r
    public final ByteString j() throws InvalidProtocolBufferException {
        int iC = C();
        if (iC > 0) {
            long j2 = this.f6862e;
            long j3 = this.f6863f;
            if (iC <= ((int) (j2 - j3))) {
                byte[] bArr = new byte[iC];
                long j4 = iC;
                x1.d.c(j3, bArr, j4);
                this.f6863f += j4;
                return ByteString.wrap(bArr);
            }
        }
        if (iC == 0) {
            return ByteString.EMPTY;
        }
        if (iC < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        throw InvalidProtocolBufferException.truncatedMessage();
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
            long j2 = this.f6862e;
            long j3 = this.f6863f;
            if (iC <= ((int) (j2 - j3))) {
                byte[] bArr = new byte[iC];
                long j4 = iC;
                x1.d.c(j3, bArr, j4);
                String str = new String(bArr, l0.f6837a);
                this.f6863f += j4;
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
        String strL;
        long j2;
        int iC = C();
        if (iC > 0) {
            long j3 = this.f6862e;
            long j4 = this.f6863f;
            if (iC <= ((int) (j3 - j4))) {
                int i9 = (int) (j4 - this.d);
                y1 y1Var = z1.f6917a;
                y1Var.getClass();
                ByteBuffer byteBuffer = this.c;
                if (byteBuffer.hasArray()) {
                    strL = y1Var.K(byteBuffer.arrayOffset() + i9, byteBuffer.array(), iC);
                } else if (byteBuffer.isDirect()) {
                    switch (y1Var.f6914a) {
                        case 0:
                            strL = y1.L(byteBuffer, i9, iC);
                            break;
                        default:
                            if ((i9 | iC | ((byteBuffer.limit() - i9) - iC)) < 0) {
                                throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i9), Integer.valueOf(iC)));
                            }
                            long jK = x1.d.k(byteBuffer, x1.f6910h) + ((long) i9);
                            long j10 = ((long) iC) + jK;
                            char[] cArr = new char[iC];
                            int i10 = 0;
                            while (true) {
                                j2 = 1;
                                if (jK < j10) {
                                    byte bE = x1.d.e(jK);
                                    if (y1.b(bE)) {
                                        jK++;
                                        cArr[i10] = (char) bE;
                                        i10++;
                                    }
                                }
                            }
                            int i11 = i10;
                            while (jK < j10) {
                                long j11 = jK + j2;
                                w1 w1Var = x1.d;
                                byte bE2 = w1Var.e(jK);
                                if (y1.b(bE2)) {
                                    int i12 = i11 + 1;
                                    cArr[i11] = (char) bE2;
                                    while (j11 < j10) {
                                        byte bE3 = x1.d.e(j11);
                                        if (y1.b(bE3)) {
                                            j11 += j2;
                                            cArr[i12] = (char) bE3;
                                            i12++;
                                        } else {
                                            i11 = i12;
                                            jK = j11;
                                        }
                                    }
                                    i11 = i12;
                                    jK = j11;
                                } else {
                                    if (!(bE2 < -32)) {
                                        if (bE2 < -16) {
                                            if (j11 >= j10 - j2) {
                                                throw InvalidProtocolBufferException.invalidUtf8();
                                            }
                                            long j12 = jK + 2;
                                            jK += 3;
                                            y1.d(bE2, w1Var.e(j11), w1Var.e(j12), cArr, i11);
                                            i11++;
                                        } else {
                                            if (j11 >= j10 - 2) {
                                                throw InvalidProtocolBufferException.invalidUtf8();
                                            }
                                            byte bE4 = w1Var.e(j11);
                                            long j13 = jK + 3;
                                            byte bE5 = w1Var.e(jK + 2);
                                            jK += 4;
                                            y1.a(bE2, bE4, bE5, w1Var.e(j13), cArr, i11);
                                            i11 += 2;
                                        }
                                    } else {
                                        if (j11 >= j10) {
                                            throw InvalidProtocolBufferException.invalidUtf8();
                                        }
                                        jK += 2;
                                        y1.c(bE2, w1Var.e(j11), cArr, i11);
                                        i11++;
                                    }
                                }
                                j10 = j10;
                                j2 = 1;
                            }
                            strL = new String(cArr, 0, i11);
                            break;
                            break;
                    }
                } else {
                    strL = y1.L(byteBuffer, i9, iC);
                }
                this.f6863f += (long) iC;
                return strL;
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
            this.f6866i = 0;
            return 0;
        }
        int iC = C();
        this.f6866i = iC;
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
