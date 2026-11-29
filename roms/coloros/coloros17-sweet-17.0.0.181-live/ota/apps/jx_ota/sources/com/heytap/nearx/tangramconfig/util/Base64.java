package com.heytap.nearx.tangramconfig.util;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class Base64 {

    public static class DecInputStream extends InputStream {
        private final int[] base64;
        private final InputStream is;
        private final boolean isMIME;
        private int bits = 0;
        private int nextin = 18;
        private int nextout = -8;
        private boolean eof = false;
        private boolean closed = false;
        private byte[] sbBuf = new byte[1];

        public DecInputStream(InputStream inputStream, int[] iArr, boolean z10) {
            this.is = inputStream;
            this.base64 = iArr;
            this.isMIME = z10;
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            if (this.closed) {
                throw new IOException("Stream is closed");
            }
            return this.is.available();
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.closed) {
                return;
            }
            this.closed = true;
            this.is.close();
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            if (read(this.sbBuf, 0, 1) == -1) {
                return -1;
            }
            return this.sbBuf[0] & 255;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i9, int i10) throws IOException {
            int i11;
            if (this.closed) {
                throw new IOException("Stream is closed");
            }
            if (this.eof && this.nextout < 0) {
                return -1;
            }
            if (i9 < 0 || i10 < 0 || i10 > bArr.length - i9) {
                throw new IndexOutOfBoundsException();
            }
            if (this.nextout >= 0) {
                int i12 = i9;
                while (i10 != 0) {
                    i11 = i12 + 1;
                    int i13 = this.bits;
                    int i14 = this.nextout;
                    bArr[i12] = (byte) (i13 >> i14);
                    i10--;
                    int i15 = i14 - 8;
                    this.nextout = i15;
                    if (i15 < 0) {
                        this.bits = 0;
                    } else {
                        i12 = i11;
                    }
                }
                return i12 - i9;
            }
            i11 = i9;
            while (i10 > 0) {
                int i16 = this.is.read();
                if (i16 == -1) {
                    this.eof = true;
                    int i17 = this.nextin;
                    if (i17 != 18) {
                        if (i17 == 12) {
                            throw new IOException("Base64 stream has one un-decoded dangling byte.");
                        }
                        int i18 = i11 + 1;
                        int i19 = this.bits;
                        bArr[i11] = (byte) (i19 >> 16);
                        int i20 = i10 - 1;
                        if (i17 != 0) {
                            i11 = i18;
                        } else if (i20 == 0) {
                            this.bits = i19 >> 8;
                            this.nextout = 0;
                            i11 = i18;
                        } else {
                            i11 += 2;
                            bArr[i18] = (byte) (i19 >> 8);
                        }
                    }
                    if (i11 == i9) {
                        return -1;
                    }
                    return i11 - i9;
                }
                if (i16 == 61) {
                    int i21 = this.nextin;
                    if (i21 != 18 && i21 != 12 && (i21 != 6 || this.is.read() == 61)) {
                        int i22 = i11 + 1;
                        int i23 = this.bits;
                        bArr[i11] = (byte) (i23 >> 16);
                        int i24 = i10 - 1;
                        if (this.nextin != 0) {
                            i11 = i22;
                        } else if (i24 == 0) {
                            this.bits = i23 >> 8;
                            this.nextout = 0;
                            i11 = i22;
                        } else {
                            i11 += 2;
                            bArr[i22] = (byte) (i23 >> 8);
                        }
                        this.eof = true;
                        break;
                    }
                    throw new IOException("Illegal base64 ending sequence:" + this.nextin);
                }
                int i25 = this.base64[i16];
                if (i25 != -1) {
                    int i26 = this.bits;
                    int i27 = this.nextin;
                    this.bits = (i25 << i27) | i26;
                    if (i27 == 0) {
                        this.nextin = 18;
                        this.nextout = 16;
                        while (true) {
                            int i28 = this.nextout;
                            if (i28 < 0) {
                                this.bits = 0;
                                break;
                            }
                            int i29 = i11 + 1;
                            bArr[i11] = (byte) (this.bits >> i28);
                            i10--;
                            int i30 = i28 - 8;
                            this.nextout = i30;
                            if (i10 == 0 && i30 >= 0) {
                                return i29 - i9;
                            }
                            i11 = i29;
                        }
                    } else {
                        this.nextin = i27 - 6;
                    }
                } else if (!this.isMIME) {
                    throw new IOException("Illegal base64 character " + Integer.toString(i25, 16));
                }
            }
            return i11 - i9;
        }
    }

    public static class Encoder {
        private static final byte[] CRLF;
        private static final int MIMELINEMAX = 76;
        static final Encoder RFC2045;
        private final boolean doPadding;
        private final boolean isURL;
        private final int linemax;
        private final byte[] newline;
        private static final char[] toBase64 = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};
        private static final char[] toBase64URL = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '-', '_'};
        static final Encoder RFC4648 = new Encoder(false, null, -1, true);
        static final Encoder RFC4648_URLSAFE = new Encoder(true, null, -1, true);

        static {
            byte[] bArr = {13, 10};
            CRLF = bArr;
            RFC2045 = new Encoder(false, bArr, 76, true);
        }

        private int encode0(byte[] bArr, int i9, int i10, byte[] bArr2) {
            char[] cArr = this.isURL ? toBase64URL : toBase64;
            int i11 = ((i10 - i9) / 3) * 3;
            int i12 = i9 + i11;
            int i13 = this.linemax;
            if (i13 > 0 && i11 > (i13 / 4) * 3) {
                i11 = (i13 / 4) * 3;
            }
            int i14 = i9;
            int i15 = 0;
            while (i14 < i12) {
                int iMin = Math.min(i14 + i11, i12);
                int i16 = i14;
                int i17 = i15;
                while (i16 < iMin) {
                    int i18 = i16 + 2;
                    int i19 = ((bArr[i16 + 1] & 255) << 8) | ((bArr[i16] & 255) << 16);
                    i16 += 3;
                    int i20 = i19 | (bArr[i18] & 255);
                    bArr2[i17] = (byte) cArr[(i20 >>> 18) & 63];
                    bArr2[i17 + 1] = (byte) cArr[(i20 >>> 12) & 63];
                    int i21 = i17 + 3;
                    bArr2[i17 + 2] = (byte) cArr[(i20 >>> 6) & 63];
                    i17 += 4;
                    bArr2[i21] = (byte) cArr[i20 & 63];
                }
                int i22 = ((iMin - i14) / 3) * 4;
                i15 += i22;
                if (i22 == this.linemax && iMin < i10) {
                    byte[] bArr3 = this.newline;
                    int length = bArr3.length;
                    int i23 = 0;
                    while (i23 < length) {
                        bArr2[i15] = bArr3[i23];
                        i23++;
                        i15++;
                    }
                }
                i14 = iMin;
            }
            if (i14 >= i10) {
                return i15;
            }
            int i24 = i14 + 1;
            int i25 = bArr[i14] & 255;
            int i26 = i15 + 1;
            bArr2[i15] = (byte) cArr[i25 >> 2];
            if (i24 == i10) {
                int i27 = i15 + 2;
                bArr2[i26] = (byte) cArr[(i25 << 4) & 63];
                if (!this.doPadding) {
                    return i27;
                }
                int i28 = i15 + 3;
                bArr2[i27] = 61;
                int i29 = i15 + 4;
                bArr2[i28] = 61;
                return i29;
            }
            int i30 = bArr[i24] & 255;
            bArr2[i26] = (byte) cArr[((i25 << 4) & 63) | (i30 >> 4)];
            int i31 = i15 + 3;
            bArr2[i15 + 2] = (byte) cArr[(i30 << 2) & 63];
            if (!this.doPadding) {
                return i31;
            }
            int i32 = i15 + 4;
            bArr2[i31] = 61;
            return i32;
        }

        private final int outLength(int i9) {
            int i10;
            if (this.doPadding) {
                i10 = ((i9 + 2) / 3) * 4;
            } else {
                int i11 = i9 % 3;
                i10 = ((i9 / 3) * 4) + (i11 == 0 ? 0 : i11 + 1);
            }
            int i12 = this.linemax;
            return i12 > 0 ? i10 + (((i10 - 1) / i12) * this.newline.length) : i10;
        }

        public byte[] encode(byte[] bArr) {
            int iOutLength = outLength(bArr.length);
            byte[] bArr2 = new byte[iOutLength];
            int iEncode0 = encode0(bArr, 0, bArr.length, bArr2);
            return iEncode0 != iOutLength ? Arrays.copyOf(bArr2, iEncode0) : bArr2;
        }

        public String encodeToString(byte[] bArr) {
            byte[] bArrEncode = encode(bArr);
            return new String(bArrEncode, 0, 0, bArrEncode.length);
        }

        public Encoder withoutPadding() {
            return !this.doPadding ? this : new Encoder(this.isURL, this.newline, this.linemax, false);
        }

        public OutputStream wrap(OutputStream outputStream) {
            Objects.requireNonNull(outputStream);
            return new EncOutputStream(outputStream, this.isURL ? toBase64URL : toBase64, this.newline, this.linemax, this.doPadding);
        }

        private Encoder(boolean z10, byte[] bArr, int i9, boolean z11) {
            this.isURL = z10;
            this.newline = bArr;
            this.linemax = i9;
            this.doPadding = z11;
        }

        public int encode(byte[] bArr, byte[] bArr2) {
            if (bArr2.length >= outLength(bArr.length)) {
                return encode0(bArr, 0, bArr.length, bArr2);
            }
            throw new IllegalArgumentException("Output byte array is too small for encoding all input bytes");
        }

        public ByteBuffer encode(ByteBuffer byteBuffer) {
            int iEncode0;
            int iOutLength = outLength(byteBuffer.remaining());
            byte[] bArrCopyOf = new byte[iOutLength];
            if (byteBuffer.hasArray()) {
                iEncode0 = encode0(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.limit() + byteBuffer.arrayOffset(), bArrCopyOf);
                byteBuffer.position(byteBuffer.limit());
            } else {
                int iRemaining = byteBuffer.remaining();
                byte[] bArr = new byte[iRemaining];
                byteBuffer.get(bArr);
                iEncode0 = encode0(bArr, 0, iRemaining, bArrCopyOf);
            }
            if (iEncode0 != iOutLength) {
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, iEncode0);
            }
            return ByteBuffer.wrap(bArrCopyOf);
        }
    }

    private Base64() {
    }

    public static Decoder getDecoder() {
        return Decoder.RFC4648;
    }

    public static Encoder getEncoder() {
        return Encoder.RFC4648;
    }

    public static Decoder getMimeDecoder() {
        return Decoder.RFC2045;
    }

    public static Encoder getMimeEncoder() {
        return Encoder.RFC2045;
    }

    public static Decoder getUrlDecoder() {
        return Decoder.RFC4648_URLSAFE;
    }

    public static Encoder getUrlEncoder() {
        return Encoder.RFC4648_URLSAFE;
    }

    public static class EncOutputStream extends FilterOutputStream {

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        private int f7143b0;

        /* JADX INFO: renamed from: b1, reason: collision with root package name */
        private int f7144b1;

        /* JADX INFO: renamed from: b2, reason: collision with root package name */
        private int f7145b2;
        private final char[] base64;
        private boolean closed;
        private final boolean doPadding;
        private int leftover;
        private final int linemax;
        private int linepos;
        private final byte[] newline;

        public EncOutputStream(OutputStream outputStream, char[] cArr, byte[] bArr, int i9, boolean z10) {
            super(outputStream);
            this.leftover = 0;
            this.closed = false;
            this.linepos = 0;
            this.base64 = cArr;
            this.newline = bArr;
            this.linemax = i9;
            this.doPadding = z10;
        }

        private void checkNewline() throws IOException {
            if (this.linepos == this.linemax) {
                ((FilterOutputStream) this).out.write(this.newline);
                this.linepos = 0;
            }
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.closed) {
                return;
            }
            this.closed = true;
            int i9 = this.leftover;
            if (i9 == 1) {
                checkNewline();
                ((FilterOutputStream) this).out.write(this.base64[this.f7143b0 >> 2]);
                ((FilterOutputStream) this).out.write(this.base64[(this.f7143b0 << 4) & 63]);
                if (this.doPadding) {
                    ((FilterOutputStream) this).out.write(61);
                    ((FilterOutputStream) this).out.write(61);
                }
            } else if (i9 == 2) {
                checkNewline();
                ((FilterOutputStream) this).out.write(this.base64[this.f7143b0 >> 2]);
                ((FilterOutputStream) this).out.write(this.base64[((this.f7143b0 << 4) & 63) | (this.f7144b1 >> 4)]);
                ((FilterOutputStream) this).out.write(this.base64[(this.f7144b1 << 2) & 63]);
                if (this.doPadding) {
                    ((FilterOutputStream) this).out.write(61);
                }
            }
            this.leftover = 0;
            ((FilterOutputStream) this).out.close();
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(int i9) throws IOException {
            write(new byte[]{(byte) (i9 & 255)}, 0, 1);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i9, int i10) throws IOException {
            if (!this.closed) {
                if (i9 < 0 || i10 < 0 || i10 > bArr.length - i9) {
                    throw new ArrayIndexOutOfBoundsException();
                }
                if (i10 == 0) {
                    return;
                }
                int i11 = this.leftover;
                if (i11 != 0) {
                    if (i11 == 1) {
                        int i12 = i9 + 1;
                        this.f7144b1 = bArr[i9] & 255;
                        i10--;
                        if (i10 == 0) {
                            this.leftover = i11 + 1;
                            return;
                        }
                        i9 = i12;
                    }
                    this.f7145b2 = bArr[i9] & 255;
                    i10--;
                    checkNewline();
                    ((FilterOutputStream) this).out.write(this.base64[this.f7143b0 >> 2]);
                    ((FilterOutputStream) this).out.write(this.base64[((this.f7143b0 << 4) & 63) | (this.f7144b1 >> 4)]);
                    ((FilterOutputStream) this).out.write(this.base64[((this.f7144b1 << 2) & 63) | (this.f7145b2 >> 6)]);
                    ((FilterOutputStream) this).out.write(this.base64[this.f7145b2 & 63]);
                    this.linepos += 4;
                    i9++;
                }
                int i13 = i10 / 3;
                this.leftover = i10 - (i13 * 3);
                while (true) {
                    int i14 = i13 - 1;
                    if (i13 <= 0) {
                        break;
                    }
                    checkNewline();
                    int i15 = i9 + 2;
                    int i16 = ((bArr[i9 + 1] & 255) << 8) | ((bArr[i9] & 255) << 16);
                    i9 += 3;
                    int i17 = i16 | (bArr[i15] & 255);
                    ((FilterOutputStream) this).out.write(this.base64[(i17 >>> 18) & 63]);
                    ((FilterOutputStream) this).out.write(this.base64[(i17 >>> 12) & 63]);
                    ((FilterOutputStream) this).out.write(this.base64[(i17 >>> 6) & 63]);
                    ((FilterOutputStream) this).out.write(this.base64[i17 & 63]);
                    this.linepos += 4;
                    i13 = i14;
                }
                int i18 = this.leftover;
                if (i18 == 1) {
                    this.f7143b0 = bArr[i9] & 255;
                    return;
                } else {
                    if (i18 == 2) {
                        this.f7143b0 = bArr[i9] & 255;
                        this.f7144b1 = bArr[i9 + 1] & 255;
                        return;
                    }
                    return;
                }
            }
            throw new IOException("Stream is closed");
        }
    }

    public static Encoder getMimeEncoder(int i9, byte[] bArr) {
        Objects.requireNonNull(bArr);
        int[] iArr = Decoder.fromBase64;
        for (byte b4 : bArr) {
            if (iArr[b4 & 255] != -1) {
                throw new IllegalArgumentException("Illegal base64 line separator character 0x" + Integer.toString(b4, 16));
            }
        }
        if (i9 <= 0) {
            return Encoder.RFC4648;
        }
        return new Encoder(false, bArr, (i9 >> 2) << 2, true);
    }

    public static class Decoder {
        static final Decoder RFC2045;
        static final Decoder RFC4648;
        static final Decoder RFC4648_URLSAFE;
        private static final int[] fromBase64;
        private static final int[] fromBase64URL;
        private final boolean isMIME;
        private final boolean isURL;

        static {
            int[] iArr = new int[256];
            fromBase64 = iArr;
            Arrays.fill(iArr, -1);
            for (int i9 = 0; i9 < Encoder.toBase64.length; i9++) {
                fromBase64[Encoder.toBase64[i9]] = i9;
            }
            fromBase64[61] = -2;
            int[] iArr2 = new int[256];
            fromBase64URL = iArr2;
            Arrays.fill(iArr2, -1);
            for (int i10 = 0; i10 < Encoder.toBase64URL.length; i10++) {
                fromBase64URL[Encoder.toBase64URL[i10]] = i10;
            }
            fromBase64URL[61] = -2;
            RFC4648 = new Decoder(false, false);
            RFC4648_URLSAFE = new Decoder(true, false);
            RFC2045 = new Decoder(false, true);
        }

        private Decoder(boolean z10, boolean z11) {
            this.isURL = z10;
            this.isMIME = z11;
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x002f, code lost:
        
            if (r4 != 18) goto L32;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private int decode0(byte[] r12, int r13, int r14, byte[] r15) {
            /*
                r11 = this;
                boolean r0 = r11.isURL
                if (r0 == 0) goto L7
                int[] r0 = com.heytap.nearx.tangramconfig.util.Base64.Decoder.fromBase64URL
                goto L9
            L7:
                int[] r0 = com.heytap.nearx.tangramconfig.util.Base64.Decoder.fromBase64
            L9:
                r1 = 18
                r2 = 0
                r4 = r1
                r3 = r2
                r5 = r3
            Lf:
                r6 = 6
                r7 = 16
                if (r13 >= r14) goto L79
                int r8 = r13 + 1
                r9 = r12[r13]
                r9 = r9 & 255(0xff, float:3.57E-43)
                r9 = r0[r9]
                if (r9 >= 0) goto L5a
                r10 = -2
                if (r9 != r10) goto L3a
                if (r4 != r6) goto L2e
                if (r8 == r14) goto L32
                int r13 = r13 + 2
                r2 = r12[r8]
                r8 = 61
                if (r2 != r8) goto L32
                goto L2f
            L2e:
                r13 = r8
            L2f:
                if (r4 == r1) goto L32
                goto L79
            L32:
                java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
                java.lang.String r12 = "Input byte array has wrong 4-byte ending unit"
                r11.<init>(r12)
                throw r11
            L3a:
                boolean r6 = r11.isMIME
                if (r6 == 0) goto L40
            L3e:
                r13 = r8
                goto Lf
            L40:
                java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r14 = new java.lang.StringBuilder
                java.lang.String r15 = "Illegal base64 character "
                r14.<init>(r15)
                r12 = r12[r13]
                java.lang.String r12 = java.lang.Integer.toString(r12, r7)
                r14.append(r12)
                java.lang.String r12 = r14.toString()
                r11.<init>(r12)
                throw r11
            L5a:
                int r13 = r9 << r4
                r13 = r13 | r3
                int r4 = r4 + (-6)
                if (r4 >= 0) goto L77
                int r3 = r5 + 1
                int r4 = r13 >> 16
                byte r4 = (byte) r4
                r15[r5] = r4
                int r4 = r5 + 2
                int r6 = r13 >> 8
                byte r6 = (byte) r6
                r15[r3] = r6
                int r5 = r5 + 3
                byte r13 = (byte) r13
                r15[r4] = r13
                r4 = r1
                r3 = r2
                goto L3e
            L77:
                r3 = r13
                goto L3e
            L79:
                if (r4 != r6) goto L84
                int r1 = r5 + 1
                int r2 = r3 >> 16
                byte r2 = (byte) r2
                r15[r5] = r2
                r5 = r1
                goto L99
            L84:
                if (r4 != 0) goto L95
                int r1 = r5 + 1
                int r2 = r3 >> 16
                byte r2 = (byte) r2
                r15[r5] = r2
                int r5 = r5 + 2
                int r2 = r3 >> 8
                byte r2 = (byte) r2
                r15[r1] = r2
                goto L99
            L95:
                r15 = 12
                if (r4 == r15) goto Lb7
            L99:
                if (r13 >= r14) goto Lb6
                boolean r15 = r11.isMIME
                if (r15 == 0) goto Laa
                int r15 = r13 + 1
                r13 = r12[r13]
                r13 = r0[r13]
                if (r13 >= 0) goto La9
                r13 = r15
                goto L99
            La9:
                r13 = r15
            Laa:
                java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
                java.lang.String r12 = "Input byte array has incorrect ending byte at "
                java.lang.String r12 = androidx.view.e.f(r13, r12)
                r11.<init>(r12)
                throw r11
            Lb6:
                return r5
            Lb7:
                java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
                java.lang.String r12 = "Last unit does not have enough valid bits"
                r11.<init>(r12)
                throw r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.heytap.nearx.tangramconfig.util.Base64.Decoder.decode0(byte[], int, int, byte[]):int");
        }

        private int outLength(byte[] bArr, int i9, int i10) {
            int i11;
            int[] iArr = this.isURL ? fromBase64URL : fromBase64;
            int i12 = i10 - i9;
            int i13 = 0;
            if (i12 == 0) {
                return 0;
            }
            if (i12 < 2) {
                if (this.isMIME && iArr[0] == -1) {
                    return 0;
                }
                throw new IllegalArgumentException("Input byte[] should at least have 2 bytes for base64 bytes");
            }
            if (this.isMIME) {
                int i14 = 0;
                while (i9 < i10) {
                    int i15 = i9 + 1;
                    int i16 = bArr[i9] & 255;
                    if (i16 == 61) {
                        i12 -= (i10 - i15) + 1;
                        break;
                    }
                    if (iArr[i16] == -1) {
                        i14++;
                    }
                    i9 = i15;
                }
                i12 -= i14;
            } else if (bArr[i10 - 1] == 61) {
                i13 = bArr[i10 - 2] == 61 ? 2 : 1;
            }
            if (i13 == 0 && (i11 = i12 & 3) != 0) {
                i13 = 4 - i11;
            }
            return (((i12 + 3) / 4) * 3) - i13;
        }

        public byte[] decode(byte[] bArr) {
            int iOutLength = outLength(bArr, 0, bArr.length);
            byte[] bArr2 = new byte[iOutLength];
            int iDecode0 = decode0(bArr, 0, bArr.length, bArr2);
            return iDecode0 != iOutLength ? Arrays.copyOf(bArr2, iDecode0) : bArr2;
        }

        public InputStream wrap(InputStream inputStream) {
            Objects.requireNonNull(inputStream);
            return new DecInputStream(inputStream, this.isURL ? fromBase64URL : fromBase64, this.isMIME);
        }

        public byte[] decode(String str) {
            return decode(str.getBytes(StandardCharsets.ISO_8859_1));
        }

        public int decode(byte[] bArr, byte[] bArr2) {
            if (bArr2.length >= outLength(bArr, 0, bArr.length)) {
                return decode0(bArr, 0, bArr.length, bArr2);
            }
            throw new IllegalArgumentException("Output byte array is too small for decoding all input bytes");
        }

        public ByteBuffer decode(ByteBuffer byteBuffer) {
            int iRemaining;
            byte[] bArrArray;
            int iArrayOffset;
            int iPosition = byteBuffer.position();
            try {
                if (byteBuffer.hasArray()) {
                    bArrArray = byteBuffer.array();
                    iArrayOffset = byteBuffer.arrayOffset() + byteBuffer.position();
                    iRemaining = byteBuffer.arrayOffset() + byteBuffer.limit();
                    byteBuffer.position(byteBuffer.limit());
                } else {
                    iRemaining = byteBuffer.remaining();
                    bArrArray = new byte[iRemaining];
                    byteBuffer.get(bArrArray);
                    iArrayOffset = 0;
                }
                byte[] bArr = new byte[outLength(bArrArray, iArrayOffset, iRemaining)];
                return ByteBuffer.wrap(bArr, 0, decode0(bArrArray, iArrayOffset, iRemaining, bArr));
            } catch (IllegalArgumentException e3) {
                byteBuffer.position(iPosition);
                throw e3;
            }
        }
    }
}
