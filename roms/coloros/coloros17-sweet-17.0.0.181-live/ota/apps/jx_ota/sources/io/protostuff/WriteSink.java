package io.protostuff;

import java.io.IOException;
import okio.Utf8;

/* JADX INFO: loaded from: classes2.dex */
public enum WriteSink {
    BUFFERED { // from class: io.protostuff.WriteSink.1
        @Override // io.protostuff.WriteSink
        public h drain(v vVar, h hVar) throws IOException {
            vVar.getClass();
            return new h(512, hVar);
        }

        @Override // io.protostuff.WriteSink
        public h writeByte(byte b4, v vVar, h hVar) throws IOException {
            vVar.f10248b++;
            if (hVar.c == hVar.f9998a.length) {
                hVar = new h(512, hVar);
            }
            int i9 = hVar.c;
            hVar.c = i9 + 1;
            hVar.f9998a[i9] = b4;
            return hVar;
        }

        @Override // io.protostuff.WriteSink
        public h writeByteArray(byte[] bArr, int i9, int i10, v vVar, h hVar) throws IOException {
            if (i10 == 0) {
                return hVar;
            }
            vVar.f10248b += i10;
            byte[] bArr2 = hVar.f9998a;
            int length = bArr2.length;
            int i11 = hVar.c;
            int i12 = length - i11;
            if (i10 <= i12) {
                System.arraycopy(bArr, i9, bArr2, i11, i10);
                hVar.c += i10;
                return hVar;
            }
            if (i12 + 512 < i10) {
                return i12 == 0 ? new h(512, new h(bArr, i9, i10 + i9, hVar)) : new h(hVar, new h(bArr, i9, i10 + i9, hVar));
            }
            System.arraycopy(bArr, i9, bArr2, i11, i12);
            hVar.c += i12;
            h hVar2 = new h(512, hVar);
            int i13 = i10 - i12;
            System.arraycopy(bArr, i9 + i12, hVar2.f9998a, 0, i13);
            hVar2.c += i13;
            return hVar2;
        }

        @Override // io.protostuff.WriteSink
        public h writeByteArrayB64(byte[] bArr, int i9, int i10, v vVar, h hVar) throws IOException {
            byte[] bArr2 = a.f9988a;
            int i11 = ((i10 + 2) / 3) * 4;
            vVar.f10248b += i11;
            byte[] bArr3 = hVar.f9998a;
            int length = bArr3.length;
            int i12 = hVar.c;
            int i13 = length - i12;
            if (i11 <= i13) {
                a.a(bArr, i9, bArr3, i10, i12);
                hVar.c += i11;
                return hVar;
            }
            int i14 = i13 / 4;
            if (i14 == 0) {
                if (i11 > 512) {
                    byte[] bArr4 = new byte[i11];
                    a.a(bArr, i9, bArr4, i10, 0);
                    return new h(512, new h(bArr4, 0, i11, hVar));
                }
                byte[] bArr5 = new byte[512];
                a.a(bArr, i9, bArr5, i10, 0);
                return new h(bArr5, 0, i11, hVar);
            }
            int i15 = i9;
            while (true) {
                int i16 = i14 - 1;
                if (i14 <= 0) {
                    break;
                }
                byte b4 = bArr[i15];
                int i17 = i15 + 2;
                byte b6 = bArr[i15 + 1];
                i15 += 3;
                byte b10 = bArr[i17];
                byte[] bArr6 = a.f9988a;
                bArr3[i12] = bArr6[(b4 >>> 2) & 63];
                bArr3[i12 + 1] = bArr6[((b4 << 4) & 63) | ((b6 >>> 4) & 15)];
                int i18 = i12 + 3;
                bArr3[i12 + 2] = bArr6[((b6 << 2) & 63) | ((b10 >>> 6) & 3)];
                i12 += 4;
                bArr3[i18] = bArr6[b10 & Utf8.REPLACEMENT_BYTE];
                i14 = i16;
            }
            int i19 = i10 - (i15 - i9);
            int i20 = i11 - (i12 - hVar.c);
            hVar.c = i12;
            if (i20 > 512) {
                byte[] bArr7 = new byte[i20];
                a.a(bArr, i15, bArr7, i19, 0);
                return new h(512, new h(bArr7, 0, i20, hVar));
            }
            byte[] bArr8 = new byte[512];
            a.a(bArr, i15, bArr8, i19, 0);
            return new h(bArr8, 0, i20, hVar);
        }

        @Override // io.protostuff.WriteSink
        public h writeInt16(int i9, v vVar, h hVar) throws IOException {
            vVar.f10248b += 2;
            if (hVar.c + 2 > hVar.f9998a.length) {
                hVar = new h(512, hVar);
            }
            int i10 = hVar.c;
            byte[] bArr = hVar.f9998a;
            bArr[i10] = (byte) ((i9 >>> 8) & 255);
            bArr[i10 + 1] = (byte) i9;
            hVar.c = i10 + 2;
            return hVar;
        }

        @Override // io.protostuff.WriteSink
        public h writeInt16LE(int i9, v vVar, h hVar) throws IOException {
            vVar.f10248b += 2;
            if (hVar.c + 2 > hVar.f9998a.length) {
                hVar = new h(512, hVar);
            }
            int i10 = hVar.c;
            byte[] bArr = hVar.f9998a;
            bArr[i10] = (byte) i9;
            bArr[i10 + 1] = (byte) ((i9 >>> 8) & 255);
            hVar.c = i10 + 2;
            return hVar;
        }

        @Override // io.protostuff.WriteSink
        public h writeInt32(int i9, v vVar, h hVar) throws IOException {
            vVar.f10248b += 4;
            if (hVar.c + 4 > hVar.f9998a.length) {
                hVar = new h(512, hVar);
            }
            s.n(i9, hVar.f9998a, hVar.c);
            hVar.c += 4;
            return hVar;
        }

        @Override // io.protostuff.WriteSink
        public h writeInt32LE(int i9, v vVar, h hVar) throws IOException {
            vVar.f10248b += 4;
            if (hVar.c + 4 > hVar.f9998a.length) {
                hVar = new h(512, hVar);
            }
            s.o(i9, hVar.f9998a, hVar.c);
            hVar.c += 4;
            return hVar;
        }

        @Override // io.protostuff.WriteSink
        public h writeInt64(long j2, v vVar, h hVar) throws IOException {
            vVar.f10248b += 8;
            if (hVar.c + 8 > hVar.f9998a.length) {
                hVar = new h(512, hVar);
            }
            s.p(j2, hVar.f9998a, hVar.c);
            hVar.c += 8;
            return hVar;
        }

        @Override // io.protostuff.WriteSink
        public h writeInt64LE(long j2, v vVar, h hVar) throws IOException {
            vVar.f10248b += 8;
            if (hVar.c + 8 > hVar.f9998a.length) {
                hVar = new h(512, hVar);
            }
            s.q(j2, hVar.f9998a, hVar.c);
            hVar.c += 8;
            return hVar;
        }

        @Override // io.protostuff.WriteSink
        public h writeStrAscii(CharSequence charSequence, v vVar, h hVar) throws IOException {
            return s.k(charSequence, vVar, hVar);
        }

        @Override // io.protostuff.WriteSink
        public h writeStrFromDouble(double d, v vVar, h hVar) throws IOException {
            return s.k(Double.toString(d), vVar, hVar);
        }

        @Override // io.protostuff.WriteSink
        public h writeStrFromFloat(float f3, v vVar, h hVar) throws IOException {
            return s.k(Float.toString(f3), vVar, hVar);
        }

        @Override // io.protostuff.WriteSink
        public h writeStrFromInt(int i9, v vVar, h hVar) throws IOException {
            if (i9 == Integer.MIN_VALUE) {
                if (hVar.c + 11 > hVar.f9998a.length) {
                    vVar.getClass();
                    hVar = new h(512, hVar);
                }
                System.arraycopy(s.f10245e, 0, hVar.f9998a, hVar.c, 11);
                hVar.c += 11;
                vVar.f10248b += 11;
            } else {
                int iH = i9 < 0 ? s.h(-i9) + 1 : s.h(i9);
                if (hVar.c + iH > hVar.f9998a.length) {
                    vVar.getClass();
                    hVar = new h(512, hVar);
                }
                s.e(i9, hVar.c, hVar.f9998a, iH);
                hVar.c += iH;
                vVar.f10248b += iH;
            }
            return hVar;
        }

        @Override // io.protostuff.WriteSink
        public h writeStrFromLong(long j2, v vVar, h hVar) throws IOException {
            if (j2 == Long.MIN_VALUE) {
                if (hVar.c + 20 > hVar.f9998a.length) {
                    vVar.getClass();
                    hVar = new h(512, hVar);
                }
                System.arraycopy(s.f10246f, 0, hVar.f9998a, hVar.c, 20);
                hVar.c += 20;
                vVar.f10248b += 20;
            } else {
                int i9 = j2 < 0 ? s.i(-j2) + 1 : s.i(j2);
                if (hVar.c + i9 > hVar.f9998a.length) {
                    vVar.getClass();
                    hVar = new h(512, hVar);
                }
                s.g(j2, hVar.f9998a, hVar.c, i9);
                hVar.c += i9;
                vVar.f10248b += i9;
            }
            return hVar;
        }

        @Override // io.protostuff.WriteSink
        public h writeStrUTF8(CharSequence charSequence, v vVar, h hVar) throws IOException {
            int length = charSequence.length();
            if (length == 0) {
                return hVar;
            }
            int i9 = hVar.c;
            int i10 = i9 + length;
            byte[] bArr = hVar.f9998a;
            return i10 > bArr.length ? s.r(charSequence, 0, length, bArr, i9, bArr.length, vVar, hVar) : s.s(charSequence, length, vVar, hVar);
        }

        @Override // io.protostuff.WriteSink
        public h writeStrUTF8FixedDelimited(CharSequence charSequence, boolean z10, v vVar, h hVar) throws IOException {
            int i9 = vVar.f10248b;
            int length = charSequence.length();
            int i10 = hVar.c;
            int i11 = i10 + 2;
            byte[] bArr = hVar.f9998a;
            if (i11 > bArr.length) {
                int i12 = length + 2;
                if (i12 <= 512) {
                    i12 = 512;
                }
                h hVar2 = new h(i12, hVar);
                hVar2.c = 2;
                byte[] bArr2 = hVar2.f9998a;
                if (length == 0) {
                    s.m(bArr2, 0, 0, z10);
                    vVar.f10248b += 2;
                    return hVar2;
                }
                h hVarS = s.s(charSequence, length, vVar, hVar2);
                s.m(bArr2, vVar.f10248b - i9, 0, z10);
                vVar.f10248b += 2;
                return hVarS;
            }
            if (length == 0) {
                s.m(bArr, 0, i10, z10);
                hVar.c = i11;
                vVar.f10248b += 2;
                return hVar;
            }
            if (i11 + length > bArr.length) {
                hVar.c = i11;
                h hVarR = s.r(charSequence, 0, length, bArr, i11, bArr.length, vVar, hVar);
                s.m(bArr, vVar.f10248b - i9, i10, z10);
                vVar.f10248b += 2;
                return hVarR;
            }
            hVar.c = i11;
            h hVarS2 = s.s(charSequence, length, vVar, hVar);
            s.m(bArr, vVar.f10248b - i9, i10, z10);
            vVar.f10248b += 2;
            return hVarS2;
        }

        @Override // io.protostuff.WriteSink
        public h writeStrUTF8VarDelimited(CharSequence charSequence, v vVar, h hVar) throws IOException {
            h hVarS;
            int length = charSequence.length();
            if (length == 0) {
                if (hVar.c == hVar.f9998a.length) {
                    vVar.getClass();
                    hVar = new h(512, hVar);
                }
                int i9 = hVar.c;
                hVar.c = i9 + 1;
                hVar.f9998a[i9] = 0;
                vVar.f10248b++;
                return hVar;
            }
            if (length >= 43) {
                if (length < 5462) {
                    return s.t(charSequence, length, 128, 2, vVar, hVar);
                }
                if (length < 699051) {
                    return s.t(charSequence, length, 16384, 3, vVar, hVar);
                }
                return length < 89478486 ? s.t(charSequence, length, 2097152, 4, vVar, hVar) : s.t(charSequence, length, 268435456, 5, vVar, hVar);
            }
            int i10 = vVar.f10248b;
            int i11 = hVar.c;
            byte[] bArr = hVar.f9998a;
            if (i11 == bArr.length) {
                int i12 = length + 1;
                h hVar2 = new h(i12 > 512 ? i12 : 512, hVar);
                hVar2.c = 1;
                hVarS = s.s(charSequence, length, vVar, hVar2);
                int i13 = vVar.f10248b;
                hVar2.f9998a[0] = (byte) (i13 - i10);
                vVar.f10248b = i13 + 1;
            } else {
                int i14 = i11 + 1;
                if (i14 + length > bArr.length) {
                    hVar.c = i14;
                    hVarS = s.r(charSequence, 0, length, bArr, i14, bArr.length, vVar, hVar);
                    int i15 = vVar.f10248b;
                    bArr[i11] = (byte) (i15 - i10);
                    vVar.f10248b = i15 + 1;
                } else {
                    hVar.c = i14;
                    hVarS = s.s(charSequence, length, vVar, hVar);
                    int i16 = vVar.f10248b;
                    bArr[i11] = (byte) (i16 - i10);
                    vVar.f10248b = i16 + 1;
                }
            }
            return hVarS;
        }

        @Override // io.protostuff.WriteSink
        public h writeVarInt32(int i9, v vVar, h hVar) throws IOException {
            while (true) {
                vVar.f10248b++;
                if (hVar.c == hVar.f9998a.length) {
                    hVar = new h(512, hVar);
                }
                int i10 = i9 & (-128);
                byte[] bArr = hVar.f9998a;
                if (i10 == 0) {
                    int i11 = hVar.c;
                    hVar.c = i11 + 1;
                    bArr[i11] = (byte) i9;
                    return hVar;
                }
                int i12 = hVar.c;
                hVar.c = i12 + 1;
                bArr[i12] = (byte) ((i9 & 127) | 128);
                i9 >>>= 7;
            }
        }

        @Override // io.protostuff.WriteSink
        public h writeVarInt64(long j2, v vVar, h hVar) throws IOException {
            while (true) {
                vVar.f10248b++;
                if (hVar.c == hVar.f9998a.length) {
                    hVar = new h(512, hVar);
                }
                long j3 = (-128) & j2;
                byte[] bArr = hVar.f9998a;
                if (j3 == 0) {
                    int i9 = hVar.c;
                    hVar.c = i9 + 1;
                    bArr[i9] = (byte) j2;
                    return hVar;
                }
                int i10 = hVar.c;
                hVar.c = i10 + 1;
                bArr[i10] = (byte) ((((int) j2) & 127) | 128);
                j2 >>>= 7;
            }
        }
    },
    STREAMED { // from class: io.protostuff.WriteSink.2
        @Override // io.protostuff.WriteSink
        public h drain(v vVar, h hVar) throws IOException {
            byte[] bArr = hVar.f9998a;
            vVar.getClass();
            throw null;
        }

        @Override // io.protostuff.WriteSink
        public h writeByte(byte b4, v vVar, h hVar) throws IOException {
            vVar.f10248b++;
            int i9 = hVar.c;
            byte[] bArr = hVar.f9998a;
            if (i9 == bArr.length) {
                throw null;
            }
            hVar.c = i9 + 1;
            bArr[i9] = b4;
            return hVar;
        }

        @Override // io.protostuff.WriteSink
        public h writeByteArray(byte[] bArr, int i9, int i10, v vVar, h hVar) throws IOException {
            if (i10 == 0) {
                return hVar;
            }
            vVar.f10248b += i10;
            int i11 = hVar.c;
            int i12 = i11 + i10;
            byte[] bArr2 = hVar.f9998a;
            if (i12 > bArr2.length) {
                throw null;
            }
            System.arraycopy(bArr, i9, bArr2, i11, i10);
            hVar.c += i10;
            return hVar;
        }

        @Override // io.protostuff.WriteSink
        public h writeByteArrayB64(byte[] bArr, int i9, int i10, v vVar, h hVar) throws IOException {
            int i11 = i9;
            byte[] bArr2 = a.f9988a;
            int i12 = ((i10 + 2) / 3) * 4;
            vVar.f10248b += i12;
            byte[] bArr3 = hVar.f9998a;
            int length = bArr3.length;
            int i13 = hVar.c;
            int i14 = length - i13;
            if (i12 > i14) {
                int i15 = i10 % 3;
                int i16 = i14 / 4;
                int i17 = (i10 - i15) + i11;
                while (true) {
                    byte[] bArr4 = a.f9988a;
                    if (i11 >= i17) {
                        if (i15 != 0) {
                            if (i15 != 1) {
                                if (i15 != 2) {
                                    throw new IllegalStateException("should not happen");
                                }
                                if (i16 == 0) {
                                    throw null;
                                }
                                int i18 = i11 + 1;
                                byte b4 = bArr[i11];
                                byte b6 = bArr[i18];
                                bArr3[i13] = bArr4[(b4 >>> 2) & 63];
                                bArr3[1 + i13] = bArr4[((b4 << 4) & 63) | ((b6 >>> 4) & 15)];
                                int i19 = i13 + 3;
                                bArr3[i13 + 2] = bArr4[(b6 << 2) & 63];
                                i13 += 4;
                                bArr3[i19] = 61;
                            } else {
                                if (i16 == 0) {
                                    throw null;
                                }
                                byte b10 = bArr[i11];
                                bArr3[i13] = bArr4[(b10 >>> 2) & 63];
                                bArr3[1 + i13] = bArr4[(b10 << 4) & 63];
                                int i20 = i13 + 3;
                                bArr3[2 + i13] = 61;
                                i13 += 4;
                                bArr3[i20] = 61;
                            }
                        }
                        hVar.c = i13;
                        break;
                    }
                    if (i16 == 0) {
                        throw null;
                    }
                    byte b11 = bArr[i11];
                    int i21 = i11 + 2;
                    byte b12 = bArr[i11 + 1];
                    i11 += 3;
                    byte b13 = bArr[i21];
                    bArr3[i13] = bArr4[(b11 >>> 2) & 63];
                    bArr3[i13 + 1] = bArr4[((b11 << 4) & 63) | ((b12 >>> 4) & 15)];
                    int i22 = i13 + 3;
                    bArr3[i13 + 2] = bArr4[((b12 << 2) & 63) | ((b13 >>> 6) & 3)];
                    i13 += 4;
                    bArr3[i22] = bArr4[b13 & Utf8.REPLACEMENT_BYTE];
                    i16--;
                }
            } else {
                a.a(bArr, i11, bArr3, i10, i13);
                hVar.c += i12;
            }
            return hVar;
        }

        @Override // io.protostuff.WriteSink
        public h writeInt16(int i9, v vVar, h hVar) throws IOException {
            vVar.f10248b += 2;
            int i10 = hVar.c;
            int i11 = i10 + 2;
            byte[] bArr = hVar.f9998a;
            if (i11 > bArr.length) {
                throw null;
            }
            bArr[i10] = (byte) ((i9 >>> 8) & 255);
            bArr[i10 + 1] = (byte) i9;
            hVar.c = i10 + 2;
            return hVar;
        }

        @Override // io.protostuff.WriteSink
        public h writeInt16LE(int i9, v vVar, h hVar) throws IOException {
            vVar.f10248b += 2;
            int i10 = hVar.c;
            int i11 = i10 + 2;
            byte[] bArr = hVar.f9998a;
            if (i11 > bArr.length) {
                throw null;
            }
            bArr[i10] = (byte) i9;
            bArr[i10 + 1] = (byte) ((i9 >>> 8) & 255);
            hVar.c = i10 + 2;
            return hVar;
        }

        @Override // io.protostuff.WriteSink
        public h writeInt32(int i9, v vVar, h hVar) throws IOException {
            vVar.f10248b += 4;
            int i10 = hVar.c;
            int i11 = i10 + 4;
            byte[] bArr = hVar.f9998a;
            if (i11 > bArr.length) {
                throw null;
            }
            s.n(i9, bArr, i10);
            hVar.c += 4;
            return hVar;
        }

        @Override // io.protostuff.WriteSink
        public h writeInt32LE(int i9, v vVar, h hVar) throws IOException {
            vVar.f10248b += 4;
            int i10 = hVar.c;
            int i11 = i10 + 4;
            byte[] bArr = hVar.f9998a;
            if (i11 > bArr.length) {
                throw null;
            }
            s.o(i9, bArr, i10);
            hVar.c += 4;
            return hVar;
        }

        @Override // io.protostuff.WriteSink
        public h writeInt64(long j2, v vVar, h hVar) throws IOException {
            vVar.f10248b += 8;
            int i9 = hVar.c;
            int i10 = i9 + 8;
            byte[] bArr = hVar.f9998a;
            if (i10 > bArr.length) {
                throw null;
            }
            s.p(j2, bArr, i9);
            hVar.c += 8;
            return hVar;
        }

        @Override // io.protostuff.WriteSink
        public h writeInt64LE(long j2, v vVar, h hVar) throws IOException {
            vVar.f10248b += 8;
            int i9 = hVar.c;
            int i10 = i9 + 8;
            byte[] bArr = hVar.f9998a;
            if (i10 > bArr.length) {
                throw null;
            }
            s.q(j2, bArr, i9);
            hVar.c += 8;
            return hVar;
        }

        @Override // io.protostuff.WriteSink
        public h writeStrAscii(CharSequence charSequence, v vVar, h hVar) throws IOException {
            return s.l(charSequence, vVar, hVar);
        }

        @Override // io.protostuff.WriteSink
        public h writeStrFromDouble(double d, v vVar, h hVar) throws IOException {
            return s.l(Double.toString(d), vVar, hVar);
        }

        @Override // io.protostuff.WriteSink
        public h writeStrFromFloat(float f3, v vVar, h hVar) throws IOException {
            return s.l(Float.toString(f3), vVar, hVar);
        }

        @Override // io.protostuff.WriteSink
        public h writeStrFromInt(int i9, v vVar, h hVar) throws IOException {
            if (i9 == Integer.MIN_VALUE) {
                vVar.f10248b += 11;
                int i10 = hVar.c;
                int i11 = i10 + 11;
                byte[] bArr = hVar.f9998a;
                if (i11 > bArr.length) {
                    throw null;
                }
                System.arraycopy(s.f10245e, 0, bArr, i10, 11);
                hVar.c += 11;
            } else {
                int iH = i9 < 0 ? s.h(-i9) + 1 : s.h(i9);
                vVar.f10248b += iH;
                int i12 = hVar.c;
                int i13 = i12 + iH;
                byte[] bArr2 = hVar.f9998a;
                if (i13 > bArr2.length) {
                    throw null;
                }
                s.e(i9, i12, bArr2, iH);
                hVar.c += iH;
            }
            return hVar;
        }

        @Override // io.protostuff.WriteSink
        public h writeStrFromLong(long j2, v vVar, h hVar) throws IOException {
            if (j2 == Long.MIN_VALUE) {
                vVar.f10248b += 20;
                int i9 = hVar.c;
                int i10 = i9 + 20;
                byte[] bArr = hVar.f9998a;
                if (i10 > bArr.length) {
                    throw null;
                }
                System.arraycopy(s.f10246f, 0, bArr, i9, 20);
                hVar.c += 20;
            } else {
                int i11 = j2 < 0 ? s.i(-j2) + 1 : s.i(j2);
                vVar.f10248b += i11;
                int i12 = hVar.c;
                int i13 = i12 + i11;
                byte[] bArr2 = hVar.f9998a;
                if (i13 > bArr2.length) {
                    throw null;
                }
                s.g(j2, bArr2, i12, i11);
                hVar.c += i11;
            }
            return hVar;
        }

        @Override // io.protostuff.WriteSink
        public h writeStrUTF8(CharSequence charSequence, v vVar, h hVar) throws IOException {
            int i9;
            int length = charSequence.length();
            if (length != 0) {
                byte[] bArr = hVar.f9998a;
                int length2 = bArr.length;
                int i10 = hVar.c;
                int i11 = 0;
                do {
                    int i12 = i11 + 1;
                    char cCharAt = charSequence.charAt(i11);
                    if (cCharAt < 128) {
                        if (i10 == length2) {
                            vVar.f10248b = (i10 - hVar.c) + vVar.f10248b;
                            throw null;
                        }
                        i9 = i10 + 1;
                        bArr[i10] = (byte) cCharAt;
                    } else if (cCharAt < 2048) {
                        i9 = i10 + 2;
                        if (i9 > length2) {
                            vVar.f10248b = (i10 - hVar.c) + vVar.f10248b;
                            throw null;
                        }
                        bArr[i10] = (byte) (((cCharAt >> 6) & 31) | 192);
                        bArr[i10 + 1] = (byte) ((cCharAt & '?') | 128);
                    } else if (Character.isHighSurrogate(cCharAt) && i12 < length && Character.isLowSurrogate(charSequence.charAt(i12))) {
                        int i13 = i10 + 4;
                        if (i13 > bArr.length) {
                            vVar.f10248b = (i10 - hVar.c) + vVar.f10248b;
                            throw null;
                        }
                        int codePoint = Character.toCodePoint(cCharAt, charSequence.charAt(i12));
                        bArr[i10] = (byte) (((codePoint >> 18) & 7) | 240);
                        bArr[i10 + 1] = (byte) (((codePoint >> 12) & 63) | 128);
                        bArr[i10 + 2] = (byte) (((codePoint >> 6) & 63) | 128);
                        bArr[i10 + 3] = (byte) ((codePoint & 63) | 128);
                        i11 += 2;
                        i10 = i13;
                    } else {
                        i9 = i10 + 3;
                        if (i9 > length2) {
                            vVar.f10248b = (i10 - hVar.c) + vVar.f10248b;
                            throw null;
                        }
                        bArr[i10] = (byte) (((cCharAt >> '\f') & 15) | 224);
                        bArr[i10 + 1] = (byte) (((cCharAt >> 6) & 63) | 128);
                        bArr[i10 + 2] = (byte) ((cCharAt & '?') | 128);
                    }
                    i10 = i9;
                    i11 = i12;
                } while (i11 < length);
                vVar.f10248b = (i10 - hVar.c) + vVar.f10248b;
                hVar.c = i10;
            }
            return hVar;
        }

        @Override // io.protostuff.WriteSink
        public h writeStrUTF8FixedDelimited(CharSequence charSequence, boolean z10, v vVar, h hVar) throws IOException {
            int i9 = vVar.f10248b;
            int length = charSequence.length();
            int i10 = hVar.c;
            int i11 = i10 + 2;
            int i12 = i11 + length;
            byte[] bArr = hVar.f9998a;
            if (i12 > bArr.length) {
                throw null;
            }
            if (length == 0) {
                s.m(bArr, 0, i10, z10);
                hVar.c = i11;
                vVar.f10248b += 2;
            } else {
                hVar.c = i11;
                h hVarS = s.s(charSequence, length, vVar, hVar);
                s.m(bArr, vVar.f10248b - i9, i10, z10);
                vVar.f10248b += 2;
                if (hVarS != hVar) {
                    s.c(vVar, hVar);
                }
            }
            return hVar;
        }

        @Override // io.protostuff.WriteSink
        public h writeStrUTF8VarDelimited(CharSequence charSequence, v vVar, h hVar) throws IOException {
            int length = charSequence.length();
            if (length == 0) {
                int i9 = hVar.c;
                byte[] bArr = hVar.f9998a;
                if (i9 == bArr.length) {
                    vVar.getClass();
                    throw null;
                }
                hVar.c = i9 + 1;
                bArr[i9] = 0;
                vVar.f10248b++;
            } else if (length < 43) {
                int i10 = vVar.f10248b;
                int i11 = hVar.c;
                int i12 = i11 + 1;
                int i13 = i12 + length;
                byte[] bArr2 = hVar.f9998a;
                if (i13 > bArr2.length) {
                    throw null;
                }
                hVar.c = i12;
                h hVarS = s.s(charSequence, length, vVar, hVar);
                int i14 = vVar.f10248b;
                bArr2[i11] = (byte) (i14 - i10);
                vVar.f10248b = i14 + 1;
                if (hVarS != hVar) {
                    s.c(vVar, hVar);
                }
            } else if (length < 5462) {
                s.u(charSequence, length, 128, 2, vVar, hVar);
            } else if (length < 699051) {
                s.u(charSequence, length, 16384, 3, vVar, hVar);
            } else if (length < 89478486) {
                s.u(charSequence, length, 2097152, 4, vVar, hVar);
            } else {
                s.u(charSequence, length, 268435456, 5, vVar, hVar);
            }
            return hVar;
        }

        @Override // io.protostuff.WriteSink
        public h writeVarInt32(int i9, v vVar, h hVar) throws IOException {
            while (true) {
                vVar.f10248b++;
                int i10 = hVar.c;
                byte[] bArr = hVar.f9998a;
                if (i10 == bArr.length) {
                    throw null;
                }
                if ((i9 & (-128)) == 0) {
                    hVar.c = i10 + 1;
                    bArr[i10] = (byte) i9;
                    return hVar;
                }
                hVar.c = i10 + 1;
                bArr[i10] = (byte) ((i9 & 127) | 128);
                i9 >>>= 7;
            }
        }

        @Override // io.protostuff.WriteSink
        public h writeVarInt64(long j2, v vVar, h hVar) throws IOException {
            while (true) {
                vVar.f10248b++;
                int i9 = hVar.c;
                byte[] bArr = hVar.f9998a;
                if (i9 == bArr.length) {
                    throw null;
                }
                if (((-128) & j2) == 0) {
                    hVar.c = i9 + 1;
                    bArr[i9] = (byte) j2;
                    return hVar;
                }
                hVar.c = i9 + 1;
                bArr[i9] = (byte) ((((int) j2) & 127) | 128);
                j2 >>>= 7;
            }
        }
    };

    WriteSink(AnonymousClass1 anonymousClass1) {
    }

    public abstract h drain(v vVar, h hVar) throws IOException;

    public abstract h writeByte(byte b4, v vVar, h hVar) throws IOException;

    public abstract h writeByteArray(byte[] bArr, int i9, int i10, v vVar, h hVar) throws IOException;

    public final h writeByteArray(byte[] bArr, v vVar, h hVar) throws IOException {
        return writeByteArray(bArr, 0, bArr.length, vVar, hVar);
    }

    public abstract h writeByteArrayB64(byte[] bArr, int i9, int i10, v vVar, h hVar) throws IOException;

    public final h writeByteArrayB64(byte[] bArr, v vVar, h hVar) throws IOException {
        return writeByteArrayB64(bArr, 0, bArr.length, vVar, hVar);
    }

    public final h writeDouble(double d, v vVar, h hVar) throws IOException {
        return writeInt64(Double.doubleToRawLongBits(d), vVar, hVar);
    }

    public final h writeDoubleLE(double d, v vVar, h hVar) throws IOException {
        return writeInt64LE(Double.doubleToRawLongBits(d), vVar, hVar);
    }

    public final h writeFloat(float f3, v vVar, h hVar) throws IOException {
        return writeInt32(Float.floatToRawIntBits(f3), vVar, hVar);
    }

    public final h writeFloatLE(float f3, v vVar, h hVar) throws IOException {
        return writeInt32LE(Float.floatToRawIntBits(f3), vVar, hVar);
    }

    public abstract h writeInt16(int i9, v vVar, h hVar) throws IOException;

    public abstract h writeInt16LE(int i9, v vVar, h hVar) throws IOException;

    public abstract h writeInt32(int i9, v vVar, h hVar) throws IOException;

    public abstract h writeInt32LE(int i9, v vVar, h hVar) throws IOException;

    public abstract h writeInt64(long j2, v vVar, h hVar) throws IOException;

    public abstract h writeInt64LE(long j2, v vVar, h hVar) throws IOException;

    public abstract h writeStrAscii(CharSequence charSequence, v vVar, h hVar) throws IOException;

    public abstract h writeStrFromDouble(double d, v vVar, h hVar) throws IOException;

    public abstract h writeStrFromFloat(float f3, v vVar, h hVar) throws IOException;

    public abstract h writeStrFromInt(int i9, v vVar, h hVar) throws IOException;

    public abstract h writeStrFromLong(long j2, v vVar, h hVar) throws IOException;

    public abstract h writeStrUTF8(CharSequence charSequence, v vVar, h hVar) throws IOException;

    public abstract h writeStrUTF8FixedDelimited(CharSequence charSequence, boolean z10, v vVar, h hVar) throws IOException;

    public abstract h writeStrUTF8VarDelimited(CharSequence charSequence, v vVar, h hVar) throws IOException;

    public abstract h writeVarInt32(int i9, v vVar, h hVar) throws IOException;

    public abstract h writeVarInt64(long j2, v vVar, h hVar) throws IOException;
}
