package okio;

import com.heytap.mcssdk.constant.a;
import defpackage.a9;
import defpackage.k3;
import java.io.Closeable;
import java.io.EOFException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.invoke.VarHandle;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.compress.harmony.pack200.PackingOptions;
import org.apache.commons.compress.harmony.unpack200.IcTuple;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class Buffer implements BufferedSource, BufferedSink, Cloneable, ByteChannel {
    public static final byte[] c = {TarConstants.LF_NORMAL, TarConstants.LF_LINK, TarConstants.LF_SYMLINK, TarConstants.LF_CHR, TarConstants.LF_BLK, TarConstants.LF_DIR, TarConstants.LF_FIFO, TarConstants.LF_CONTIG, 56, 57, 97, 98, 99, 100, 101, 102};
    public Segment a;
    public long b;

    /* JADX INFO: renamed from: okio.Buffer$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    class AnonymousClass1 extends OutputStream {
        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public final void flush() {
        }

        public final String toString() {
            return "null.outputStream()";
        }

        @Override // java.io.OutputStream
        public final void write(int i) {
            throw null;
        }

        @Override // java.io.OutputStream
        public final void write(byte[] bArr, int i, int i2) {
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public static final class UnsafeCursor implements Closeable {
        public Buffer a;
        public boolean b;
        public Segment c;
        public byte[] e;
        public long d = -1;
        public int f = -1;
        public int g = -1;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.a == null) {
                k3.k("not attached to a buffer");
                return;
            }
            this.a = null;
            this.c = null;
            this.d = -1L;
            this.e = null;
            this.f = -1;
            this.g = -1;
        }

        public final int x(long j) {
            if (j >= -1) {
                Buffer buffer = this.a;
                long j2 = buffer.b;
                if (j <= j2) {
                    if (j == -1 || j == j2) {
                        this.c = null;
                        this.d = j;
                        this.e = null;
                        this.f = -1;
                        this.g = -1;
                        return -1;
                    }
                    Segment segment = buffer.a;
                    Segment segment2 = this.c;
                    long j3 = 0;
                    if (segment2 != null) {
                        long j4 = this.d - ((long) (this.f - segment2.b));
                        if (j4 > j) {
                            segment2 = segment;
                            segment = segment2;
                            j2 = j4;
                        } else {
                            j3 = j4;
                        }
                    } else {
                        segment2 = segment;
                    }
                    if (j2 - j > j - j3) {
                        while (true) {
                            long j5 = ((long) (segment2.c - segment2.b)) + j3;
                            if (j < j5) {
                                break;
                            }
                            segment2 = segment2.f;
                            j3 = j5;
                        }
                    } else {
                        while (j2 > j) {
                            segment = segment.g;
                            j2 -= (long) (segment.c - segment.b);
                        }
                        segment2 = segment;
                        j3 = j2;
                    }
                    if (this.b && segment2.d) {
                        Segment segment3 = new Segment((byte[]) segment2.a.clone(), segment2.b, segment2.c, false, true);
                        Buffer buffer2 = this.a;
                        if (buffer2.a == segment2) {
                            buffer2.a = segment3;
                        }
                        segment2.b(segment3);
                        segment3.g.a();
                        segment2 = segment3;
                    }
                    this.c = segment2;
                    this.d = j;
                    this.e = segment2.a;
                    int i = segment2.b + ((int) (j - j3));
                    this.f = i;
                    int i2 = segment2.c;
                    this.g = i2;
                    return i2 - i;
                }
            }
            throw new ArrayIndexOutOfBoundsException("offset=" + j + " > size=" + this.a.b);
        }
    }

    public final void A(long j, Buffer buffer, long j2) {
        if (buffer == null) {
            k3.w("out == null");
            return;
        }
        long j3 = j;
        Util.a(this.b, j3, j2);
        if (j2 == 0) {
            return;
        }
        buffer.b += j2;
        Segment segment = this.a;
        while (true) {
            long j4 = segment.c - segment.b;
            if (j3 < j4) {
                break;
            }
            j3 -= j4;
            segment = segment.f;
        }
        long j5 = j2;
        while (j5 > 0) {
            Segment segmentC = segment.c();
            int i = (int) (((long) segmentC.b) + j3);
            segmentC.b = i;
            segmentC.c = Math.min(i + ((int) j5), segmentC.c);
            Segment segment2 = buffer.a;
            if (segment2 == null) {
                segmentC.g = segmentC;
                segmentC.f = segmentC;
                buffer.a = segmentC;
            } else {
                segment2.g.b(segmentC);
            }
            j5 -= (long) (segmentC.c - segmentC.b);
            segment = segment.f;
            j3 = 0;
        }
    }

    public final byte B(long j) {
        int i;
        Util.a(this.b, j, 1L);
        long j2 = this.b;
        long j3 = j2 - j;
        Segment segment = this.a;
        if (j3 <= j) {
            long j4 = j - j2;
            do {
                segment = segment.g;
                int i2 = segment.c;
                i = segment.b;
                j4 += (long) (i2 - i);
            } while (j4 < 0);
            return segment.a[i + ((int) j4)];
        }
        long j5 = j;
        while (true) {
            int i3 = segment.c;
            int i4 = segment.b;
            long j6 = i3 - i4;
            if (j5 < j6) {
                return segment.a[i4 + ((int) j5)];
            }
            j5 -= j6;
            segment = segment.f;
        }
    }

    public final long C(byte b, long j, long j2) {
        Segment segment;
        long j3 = 0;
        if (j < 0 || j2 < j) {
            throw new IllegalArgumentException("size=" + this.b + " fromIndex=" + j + " toIndex=" + j2);
        }
        long j4 = this.b;
        if (j2 > j4) {
            j2 = j4;
        }
        if (j == j2 || (segment = this.a) == null) {
            return -1L;
        }
        if (j4 - j < j) {
            while (j4 > j) {
                segment = segment.g;
                j4 -= (long) (segment.c - segment.b);
            }
        } else {
            while (true) {
                long j5 = ((long) (segment.c - segment.b)) + j3;
                if (j5 >= j) {
                    break;
                }
                segment = segment.f;
                j3 = j5;
            }
            j4 = j3;
        }
        while (j4 < j2) {
            byte[] bArr = segment.a;
            int iMin = (int) Math.min(segment.c, (((long) segment.b) + j2) - j4);
            for (int i = (int) ((((long) segment.b) + j) - j4); i < iMin; i++) {
                if (bArr[i] == b) {
                    return ((long) (i - segment.b)) + j4;
                }
            }
            j4 += (long) (segment.c - segment.b);
            segment = segment.f;
            j = j4;
        }
        return -1L;
    }

    public final long D(ByteString byteString) {
        int i;
        int i2;
        Segment segment = this.a;
        if (segment == null) {
            return -1L;
        }
        long j = this.b;
        long j2 = 0;
        if (j >= 0) {
            j = 0;
            while (true) {
                long j3 = ((long) (segment.c - segment.b)) + j;
                if (j3 >= 0) {
                    break;
                }
                segment = segment.f;
                j = j3;
            }
        } else {
            while (j > 0) {
                segment = segment.g;
                j -= (long) (segment.c - segment.b);
            }
        }
        if (byteString.m() == 2) {
            byte bG = byteString.g(0);
            byte bG2 = byteString.g(1);
            while (j < this.b) {
                byte[] bArr = segment.a;
                i = (int) ((((long) segment.b) + j2) - j);
                int i3 = segment.c;
                while (i < i3) {
                    byte b = bArr[i];
                    if (b == bG || b == bG2) {
                        i2 = segment.b;
                    } else {
                        i++;
                    }
                }
                j2 = ((long) (segment.c - segment.b)) + j;
                segment = segment.f;
                j = j2;
            }
            return -1L;
        }
        byte[] bArrI = byteString.i();
        while (j < this.b) {
            byte[] bArr2 = segment.a;
            i = (int) ((((long) segment.b) + j2) - j);
            int i4 = segment.c;
            while (i < i4) {
                byte b2 = bArr2[i];
                for (byte b3 : bArrI) {
                    if (b2 == b3) {
                        i2 = segment.b;
                    }
                }
                i++;
            }
            j2 = ((long) (segment.c - segment.b)) + j;
            segment = segment.f;
            j = j2;
        }
        return -1L;
        return ((long) (i - i2)) + j;
    }

    public final void E(UnsafeCursor unsafeCursor) {
        if (unsafeCursor.a != null) {
            k3.k("already attached to a buffer");
        } else {
            unsafeCursor.a = this;
            unsafeCursor.b = true;
        }
    }

    public final ByteString F() {
        return new ByteString(h());
    }

    public final String G(long j, Charset charset) {
        Util.a(this.b, 0L, j);
        if (charset == null) {
            k3.w("charset == null");
            return null;
        }
        if (j > 2147483647L) {
            k3.w(a9.c("byteCount > Integer.MAX_VALUE: ", j));
            return null;
        }
        if (j == 0) {
            return "";
        }
        Segment segment = this.a;
        int i = segment.b;
        if (((long) i) + j > segment.c) {
            return new String(k(j), charset);
        }
        String str = new String(segment.a, i, (int) j, charset);
        int i2 = (int) (((long) segment.b) + j);
        segment.b = i2;
        this.b -= j;
        if (i2 == segment.c) {
            this.a = segment.a();
            SegmentPool.a(segment);
        }
        return str;
    }

    public final String H() {
        try {
            return G(this.b, Util.a);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    public final String I(long j) {
        return G(j, Util.a);
    }

    public final String J(long j) throws EOFException {
        if (j > 0) {
            long j2 = j - 1;
            if (B(j2) == 13) {
                String strG = G(j2, Util.a);
                skip(2L);
                return strG;
            }
        }
        String strG2 = G(j, Util.a);
        skip(1L);
        return strG2;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x009b A[LOOP:0: B:9:0x001f->B:50:0x009b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:56:0x009a A[SYNTHETIC] */
    public final int K(Options options, boolean z) {
        int i;
        int i2;
        int i3;
        Segment segment;
        int i4;
        Segment segment2 = this.a;
        if (segment2 == null) {
            if (z) {
                return -2;
            }
            return options.indexOf(ByteString.e);
        }
        byte[] bArr = segment2.a;
        int i5 = segment2.b;
        int i6 = segment2.c;
        int[] iArr = options.b;
        Segment segment3 = segment2;
        int i7 = 0;
        int i8 = -1;
        loop0: while (true) {
            int i9 = i7 + 1;
            int i10 = iArr[i7];
            int i11 = i7 + 2;
            int i12 = iArr[i9];
            if (i12 != -1) {
                i8 = i12;
            }
            if (segment3 == null) {
                break;
            }
            if (i10 >= 0) {
                int i13 = i5 + 1;
                int i14 = bArr[i5] & 255;
                int i15 = i11 + i10;
                while (i11 != i15) {
                    if (i14 == iArr[i11]) {
                        i = iArr[i11 + i10];
                        if (i13 == i6) {
                            segment3 = segment3.f;
                            int i16 = segment3.b;
                            byte[] bArr2 = segment3.a;
                            i2 = segment3.c;
                            if (segment3 == segment2) {
                                i3 = i16;
                                bArr = bArr2;
                                segment3 = null;
                            } else {
                                i3 = i16;
                                bArr = bArr2;
                            }
                        } else {
                            i2 = i6;
                            i3 = i13;
                        }
                        if (i >= 0) {
                            return i;
                        }
                        int i17 = i2;
                        i7 = -i;
                        i5 = i3;
                        i6 = i17;
                    } else {
                        i11++;
                    }
                }
                return i8;
            }
            int i18 = (i10 * (-1)) + i11;
            while (true) {
                int i19 = i5 + 1;
                int i20 = i11 + 1;
                if ((bArr[i5] & 255) == iArr[i11]) {
                    boolean z2 = i20 == i18;
                    if (i19 == i6) {
                        Segment segment4 = segment3.f;
                        i3 = segment4.b;
                        byte[] bArr3 = segment4.a;
                        i4 = segment4.c;
                        if (segment4 != segment2) {
                            segment = segment4;
                            bArr = bArr3;
                        } else {
                            if (!z2) {
                                break loop0;
                            }
                            bArr = bArr3;
                            segment = null;
                        }
                    } else {
                        segment = segment3;
                        i4 = i6;
                        i3 = i19;
                    }
                    if (z2) {
                        i = iArr[i20];
                        int i21 = i4;
                        segment3 = segment;
                        i2 = i21;
                        break;
                    }
                    i5 = i3;
                    i6 = i4;
                    segment3 = segment;
                    i11 = i20;
                }
                return i8;
            }
            if (i >= 0) {
                return i;
            }
            int i110 = i2;
            i7 = -i;
            i5 = i3;
            i6 = i110;
        }
        if (z) {
            return -2;
        }
        return i8;
    }

    public final Segment L(int i) {
        if (i < 1 || i > 8192) {
            throw new IllegalArgumentException();
        }
        Segment segment = this.a;
        if (segment == null) {
            Segment segmentB = SegmentPool.b();
            this.a = segmentB;
            segmentB.g = segmentB;
            segmentB.f = segmentB;
            return segmentB;
        }
        Segment segment2 = segment.g;
        if (segment2.c + i <= 8192 && segment2.e) {
            return segment2;
        }
        Segment segmentB2 = SegmentPool.b();
        segment2.b(segmentB2);
        return segmentB2;
    }

    public final void M(ByteString byteString) {
        if (byteString != null) {
            byteString.r(this);
        } else {
            k3.w("byteString == null");
        }
    }

    public final void N(int i) {
        Segment segmentL = L(1);
        byte[] bArr = segmentL.a;
        int i2 = segmentL.c;
        segmentL.c = i2 + 1;
        bArr[i2] = (byte) i;
        this.b++;
    }

    public final void O(long j) {
        if (j == 0) {
            N(48);
            return;
        }
        boolean z = false;
        int i = 1;
        if (j < 0) {
            j = -j;
            if (j < 0) {
                V("-9223372036854775808", 0, 20);
                return;
            }
            z = true;
        }
        if (j < 100000000) {
            if (j < a.q) {
                if (j >= 100) {
                    i = j < 1000 ? 3 : 4;
                } else if (j >= 10) {
                    i = 2;
                }
            } else if (j < PackingOptions.SEGMENT_LIMIT) {
                i = j < 100000 ? 5 : 6;
            } else {
                i = j < 10000000 ? 7 : 8;
            }
        } else if (j < 1000000000000L) {
            if (j < 10000000000L) {
                i = j < 1000000000 ? 9 : 10;
            } else {
                i = j < 100000000000L ? 11 : 12;
            }
        } else if (j < 1000000000000000L) {
            if (j < 10000000000000L) {
                i = 13;
            } else {
                i = j < 100000000000000L ? 14 : 15;
            }
        } else if (j < 100000000000000000L) {
            i = j < 10000000000000000L ? 16 : 17;
        } else {
            i = j < 1000000000000000000L ? 18 : 19;
        }
        if (z) {
            i++;
        }
        Segment segmentL = L(i);
        byte[] bArr = segmentL.a;
        int i2 = segmentL.c + i;
        while (j != 0) {
            i2--;
            bArr[i2] = c[(int) (j % 10)];
            j /= 10;
        }
        if (z) {
            bArr[i2 - 1] = 45;
        }
        segmentL.c += i;
        this.b += (long) i;
    }

    public final void P(long j) {
        if (j == 0) {
            N(48);
            return;
        }
        int iNumberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j)) / 4) + 1;
        Segment segmentL = L(iNumberOfTrailingZeros);
        byte[] bArr = segmentL.a;
        int i = segmentL.c;
        for (int i2 = (i + iNumberOfTrailingZeros) - 1; i2 >= i; i2--) {
            bArr[i2] = c[(int) (15 & j)];
            j >>>= 4;
        }
        segmentL.c += iNumberOfTrailingZeros;
        this.b += (long) iNumberOfTrailingZeros;
    }

    public final void Q(int i) {
        Segment segmentL = L(4);
        byte[] bArr = segmentL.a;
        int i2 = segmentL.c;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
        segmentL.c = i2 + 4;
        this.b += 4;
    }

    public final void R(long j) {
        Segment segmentL = L(8);
        byte[] bArr = segmentL.a;
        int i = segmentL.c;
        bArr[i] = (byte) ((j >>> 56) & 255);
        bArr[i + 1] = (byte) ((j >>> 48) & 255);
        bArr[i + 2] = (byte) ((j >>> 40) & 255);
        bArr[i + 3] = (byte) ((j >>> 32) & 255);
        bArr[i + 4] = (byte) ((j >>> 24) & 255);
        bArr[i + 5] = (byte) ((j >>> 16) & 255);
        bArr[i + 6] = (byte) ((j >>> 8) & 255);
        bArr[i + 7] = (byte) (j & 255);
        segmentL.c = i + 8;
        this.b += 8;
    }

    public final void S(int i) {
        Segment segmentL = L(2);
        byte[] bArr = segmentL.a;
        int i2 = segmentL.c;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 1] = (byte) (i & 255);
        segmentL.c = i2 + 2;
        this.b += 2;
    }

    public final void T(String str, int i, int i2, Charset charset) {
        if (i < 0) {
            throw new IllegalAccessError(a9.a(i, "beginIndex < 0: "));
        }
        if (i2 < i) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
        }
        if (i2 > str.length()) {
            StringBuilder sbH = a9.h("endIndex > string.length: ", i2, " > ");
            sbH.append(str.length());
            throw new IllegalArgumentException(sbH.toString());
        }
        if (charset == null) {
            k3.w("charset == null");
        } else if (charset.equals(Util.a)) {
            V(str, i, i2);
        } else {
            byte[] bytes = str.substring(i, i2).getBytes(charset);
            m1write(bytes, 0, bytes.length);
        }
    }

    public final void U(String str) {
        V(str, 0, str.length());
    }

    public final void V(String str, int i, int i2) {
        if (str == null) {
            k3.w("string == null");
            return;
        }
        if (i < 0) {
            k3.w(a9.a(i, "beginIndex < 0: "));
            return;
        }
        if (i2 < i) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
        }
        if (i2 > str.length()) {
            StringBuilder sbH = a9.h("endIndex > string.length: ", i2, " > ");
            sbH.append(str.length());
            throw new IllegalArgumentException(sbH.toString());
        }
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt < 128) {
                Segment segmentL = L(1);
                byte[] bArr = segmentL.a;
                int i3 = segmentL.c - i;
                int iMin = Math.min(i2, 8192 - i3);
                int i4 = i + 1;
                bArr[i + i3] = (byte) cCharAt;
                while (i4 < iMin) {
                    char cCharAt2 = str.charAt(i4);
                    if (cCharAt2 >= 128) {
                        break;
                    }
                    bArr[i4 + i3] = (byte) cCharAt2;
                    i4++;
                }
                int i5 = segmentL.c;
                int i6 = (i3 + i4) - i5;
                segmentL.c = i5 + i6;
                this.b += (long) i6;
                i = i4;
            } else {
                if (cCharAt < 2048) {
                    N((cCharAt >> 6) | 192);
                    N((cCharAt & '?') | CpioConstants.C_IWUSR);
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    N((cCharAt >> '\f') | 224);
                    N(((cCharAt >> 6) & 63) | CpioConstants.C_IWUSR);
                    N((cCharAt & '?') | CpioConstants.C_IWUSR);
                } else {
                    int i7 = i + 1;
                    char cCharAt3 = i7 < i2 ? str.charAt(i7) : (char) 0;
                    if (cCharAt > 56319 || cCharAt3 < 56320 || cCharAt3 > 57343) {
                        N(63);
                        i = i7;
                    } else {
                        int i8 = (((cCharAt & 10239) << 10) | (9215 & cCharAt3)) + IcTuple.NESTED_CLASS_FLAG;
                        N((i8 >> 18) | 240);
                        N(((i8 >> 12) & 63) | CpioConstants.C_IWUSR);
                        N(((i8 >> 6) & 63) | CpioConstants.C_IWUSR);
                        N((i8 & 63) | CpioConstants.C_IWUSR);
                        i += 2;
                    }
                }
                i++;
            }
        }
    }

    public final void W(int i) {
        if (i < 128) {
            N(i);
            return;
        }
        if (i < 2048) {
            N((i >> 6) | 192);
            N((i & 63) | CpioConstants.C_IWUSR);
            return;
        }
        if (i < 65536) {
            if (i >= 55296 && i <= 57343) {
                N(63);
                return;
            }
            N((i >> 12) | 224);
            N(((i >> 6) & 63) | CpioConstants.C_IWUSR);
            N((i & 63) | CpioConstants.C_IWUSR);
            return;
        }
        if (i > 1114111) {
            k3.j(Integer.toHexString(i), "Unexpected code point: ");
            return;
        }
        N((i >> 18) | 240);
        N(((i >> 12) & 63) | CpioConstants.C_IWUSR);
        N(((i >> 6) & 63) | CpioConstants.C_IWUSR);
        N((i & 63) | CpioConstants.C_IWUSR);
    }

    @Override // okio.BufferedSource, okio.BufferedSink
    public final Buffer a() {
        return this;
    }

    @Override // okio.BufferedSink
    public final long b(Source source) {
        long j = 0;
        if (source == null) {
            k3.w("source == null");
            return 0L;
        }
        while (true) {
            long j2 = source.read(this, 8192L);
            if (j2 == -1) {
                return j;
            }
            j += j2;
        }
    }

    @Override // okio.BufferedSink
    public final /* bridge */ /* synthetic */ BufferedSink c(long j) {
        P(j);
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, okio.Sink
    public final void close() {
    }

    @Override // okio.BufferedSource
    public final ByteString d(long j) {
        return new ByteString(k(j));
    }

    @Override // okio.BufferedSink
    public final BufferedSink e() {
        return this;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Buffer)) {
            return false;
        }
        Buffer buffer = (Buffer) obj;
        long j = this.b;
        if (j != buffer.b) {
            return false;
        }
        long j2 = 0;
        if (j == 0) {
            return true;
        }
        Segment segment = this.a;
        Segment segment2 = buffer.a;
        int i = segment.b;
        int i2 = segment2.b;
        while (j2 < this.b) {
            long jMin = Math.min(segment.c - i, segment2.c - i2);
            int i3 = 0;
            while (i3 < jMin) {
                int i4 = i + 1;
                int i5 = i2 + 1;
                if (segment.a[i] != segment2.a[i2]) {
                    return false;
                }
                i3++;
                i = i4;
                i2 = i5;
            }
            if (i == segment.c) {
                segment = segment.f;
                i = segment.b;
            }
            if (i2 == segment2.c) {
                segment2 = segment2.f;
                i2 = segment2.b;
            }
            j2 += jMin;
        }
        return true;
    }

    @Override // okio.BufferedSource
    public final boolean f(long j) {
        return this.b >= j;
    }

    @Override // okio.BufferedSink, okio.Sink, java.io.Flushable
    public final void flush() {
    }

    @Override // okio.BufferedSource
    public final String g() {
        return p(Long.MAX_VALUE);
    }

    @Override // okio.BufferedSource
    public final byte[] h() {
        try {
            return k(this.b);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    public final int hashCode() {
        Segment segment = this.a;
        if (segment == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = segment.c;
            for (int i3 = segment.b; i3 < i2; i3++) {
                i = (i * 31) + segment.a[i3];
            }
            segment = segment.f;
        } while (segment != this.a);
        return i;
    }

    @Override // okio.BufferedSource
    public final Buffer i() {
        return this;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    @Override // okio.BufferedSource
    public final boolean j() {
        return this.b == 0;
    }

    @Override // okio.BufferedSource
    public final byte[] k(long j) throws EOFException {
        Util.a(this.b, 0L, j);
        if (j > 2147483647L) {
            k3.w(a9.c("byteCount > Integer.MAX_VALUE: ", j));
            return null;
        }
        byte[] bArr = new byte[(int) j];
        readFully(bArr);
        return bArr;
    }

    @Override // okio.BufferedSink
    public final /* bridge */ /* synthetic */ BufferedSink l(ByteString byteString) {
        M(byteString);
        return this;
    }

    @Override // okio.BufferedSource
    public final void m(Buffer buffer, long j) throws EOFException {
        long j2 = this.b;
        if (j2 >= j) {
            buffer.write(this, j);
        } else {
            buffer.write(this, j2);
            k3.d();
        }
    }

    @Override // okio.BufferedSink
    public final BufferedSink n() {
        return this;
    }

    @Override // okio.BufferedSource
    public final long o() {
        if (this.b == 0) {
            k3.k("size == 0");
            return 0L;
        }
        int i = 0;
        boolean z = false;
        long j = -7;
        long j2 = 0;
        boolean z2 = false;
        do {
            Segment segment = this.a;
            byte[] bArr = segment.a;
            int i2 = segment.b;
            int i3 = segment.c;
            while (i2 < i3) {
                byte b = bArr[i2];
                if (b >= 48 && b <= 57) {
                    int i4 = 48 - b;
                    if (j2 < -922337203685477580L || (j2 == -922337203685477580L && i4 < j)) {
                        Buffer buffer = new Buffer();
                        buffer.O(j2);
                        buffer.N(b);
                        if (!z) {
                            buffer.readByte();
                        }
                        throw new NumberFormatException("Number too large: ".concat(buffer.H()));
                    }
                    j2 = (j2 * 10) + ((long) i4);
                } else {
                    if (b != 45 || i != 0) {
                        if (i != 0) {
                            z2 = true;
                            break;
                        }
                        throw new NumberFormatException("Expected leading [0-9] or '-' character but was 0x" + Integer.toHexString(b));
                    }
                    j--;
                    z = true;
                }
                i2++;
                i++;
            }
            if (i2 == i3) {
                this.a = segment.a();
                SegmentPool.a(segment);
            } else {
                segment.b = i2;
            }
            if (z2) {
                break;
            }
        } while (this.a != null);
        this.b -= (long) i;
        return z ? j2 : -j2;
    }

    @Override // okio.BufferedSource
    public final String p(long j) throws EOFException {
        if (j < 0) {
            k3.w(a9.c("limit < 0: ", j));
            return null;
        }
        long j2 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
        long jC = C((byte) 10, 0L, j2);
        if (jC != -1) {
            return J(jC);
        }
        if (j2 < this.b && B(j2 - 1) == 13 && B(j2) == 10) {
            return J(j2);
        }
        Buffer buffer = new Buffer();
        A(0L, buffer, Math.min(32L, this.b));
        throw new EOFException("\\n not found: limit=" + Math.min(this.b, j) + " content=" + buffer.F().h() + (char) 8230);
    }

    @Override // okio.BufferedSource
    public final BufferedSource peek() {
        return Okio.c(new PeekSource(this));
    }

    @Override // okio.BufferedSource
    public final void q(long j) throws EOFException {
        if (this.b >= j) {
            return;
        }
        k3.d();
    }

    @Override // okio.BufferedSink
    public final /* bridge */ /* synthetic */ BufferedSink r(String str) {
        U(str);
        return this;
    }

    public final int read(byte[] bArr, int i, int i2) {
        Util.a(bArr.length, i, i2);
        Segment segment = this.a;
        if (segment == null) {
            return -1;
        }
        int iMin = Math.min(i2, segment.c - segment.b);
        System.arraycopy(segment.a, segment.b, bArr, i, iMin);
        int i3 = segment.b + iMin;
        segment.b = i3;
        this.b -= (long) iMin;
        if (i3 == segment.c) {
            this.a = segment.a();
            SegmentPool.a(segment);
        }
        return iMin;
    }

    @Override // okio.BufferedSource
    public final byte readByte() {
        long j = this.b;
        if (j == 0) {
            k3.k("size == 0");
            return (byte) 0;
        }
        Segment segment = this.a;
        int i = segment.b;
        int i2 = segment.c;
        int i3 = i + 1;
        byte b = segment.a[i];
        this.b = j - 1;
        if (i3 != i2) {
            segment.b = i3;
            return b;
        }
        this.a = segment.a();
        SegmentPool.a(segment);
        return b;
    }

    @Override // okio.BufferedSource
    public final void readFully(byte[] bArr) throws EOFException {
        int i = 0;
        while (i < bArr.length) {
            int i2 = read(bArr, i, bArr.length - i);
            if (i2 == -1) {
                k3.d();
                return;
            }
            i += i2;
        }
    }

    @Override // okio.BufferedSource
    public final int readInt() {
        long j = this.b;
        if (j < 4) {
            throw new IllegalStateException("size < 4: " + this.b);
        }
        Segment segment = this.a;
        int i = segment.b;
        int i2 = segment.c;
        if (i2 - i < 4) {
            return (readByte() & 255) | ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8);
        }
        byte[] bArr = segment.a;
        int i3 = i + 3;
        int i4 = ((bArr[i + 1] & 255) << 16) | ((bArr[i] & 255) << 24) | ((bArr[i + 2] & 255) << 8);
        int i5 = i + 4;
        int i6 = (bArr[i3] & 255) | i4;
        this.b = j - 4;
        if (i5 != i2) {
            segment.b = i5;
            return i6;
        }
        this.a = segment.a();
        SegmentPool.a(segment);
        return i6;
    }

    @Override // okio.BufferedSource
    public final long readLong() {
        long j = this.b;
        if (j < 8) {
            throw new IllegalStateException("size < 8: " + this.b);
        }
        Segment segment = this.a;
        int i = segment.b;
        int i2 = segment.c;
        if (i2 - i < 8) {
            return ((((long) readInt()) & 4294967295L) << 32) | (4294967295L & ((long) readInt()));
        }
        byte[] bArr = segment.a;
        int i3 = i + 7;
        long j2 = ((((long) bArr[i + 1]) & 255) << 48) | ((((long) bArr[i]) & 255) << 56) | ((((long) bArr[i + 2]) & 255) << 40) | ((((long) bArr[i + 3]) & 255) << 32) | ((((long) bArr[i + 4]) & 255) << 24) | ((((long) bArr[i + 5]) & 255) << 16) | ((((long) bArr[i + 6]) & 255) << 8);
        int i4 = i + 8;
        long j3 = j2 | (((long) bArr[i3]) & 255);
        this.b = j - 8;
        if (i4 != i2) {
            segment.b = i4;
            return j3;
        }
        this.a = segment.a();
        SegmentPool.a(segment);
        return j3;
    }

    @Override // okio.BufferedSource
    public final short readShort() {
        long j = this.b;
        if (j < 2) {
            throw new IllegalStateException("size < 2: " + this.b);
        }
        Segment segment = this.a;
        int i = segment.b;
        int i2 = segment.c;
        if (i2 - i < 2) {
            return (short) ((readByte() & 255) | ((readByte() & 255) << 8));
        }
        byte[] bArr = segment.a;
        int i3 = i + 1;
        int i4 = (bArr[i] & 255) << 8;
        int i5 = i + 2;
        int i6 = (bArr[i3] & 255) | i4;
        this.b = j - 2;
        if (i5 == i2) {
            this.a = segment.a();
            SegmentPool.a(segment);
        } else {
            segment.b = i5;
        }
        return (short) i6;
    }

    @Override // okio.BufferedSink
    public final /* bridge */ /* synthetic */ BufferedSink s(long j) {
        O(j);
        return this;
    }

    @Override // okio.BufferedSource
    public final void skip(long j) throws EOFException {
        while (j > 0) {
            Segment segment = this.a;
            if (segment == null) {
                k3.d();
                return;
            }
            int iMin = (int) Math.min(j, segment.c - segment.b);
            long j2 = iMin;
            this.b -= j2;
            j -= j2;
            Segment segment2 = this.a;
            int i = segment2.b + iMin;
            segment2.b = i;
            if (i == segment2.c) {
                this.a = segment2.a();
                SegmentPool.a(segment2);
            }
        }
    }

    @Override // okio.BufferedSource
    public final long t() {
        int i;
        if (this.b == 0) {
            k3.k("size == 0");
            return 0L;
        }
        int i2 = 0;
        boolean z = false;
        long j = 0;
        do {
            Segment segment = this.a;
            byte[] bArr = segment.a;
            int i3 = segment.b;
            int i4 = segment.c;
            while (i3 < i4) {
                byte b = bArr[i3];
                if (b >= 48 && b <= 57) {
                    i = b - 48;
                } else if (b >= 97 && b <= 102) {
                    i = b - 87;
                } else {
                    if (b < 65 || b > 70) {
                        if (i2 != 0) {
                            z = true;
                            break;
                        }
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + Integer.toHexString(b));
                    }
                    i = b - 55;
                }
                if (((-1152921504606846976L) & j) != 0) {
                    Buffer buffer = new Buffer();
                    buffer.P(j);
                    buffer.N(b);
                    throw new NumberFormatException("Number too large: ".concat(buffer.H()));
                }
                j = (j << 4) | ((long) i);
                i3++;
                i2++;
            }
            if (i3 == i4) {
                this.a = segment.a();
                SegmentPool.a(segment);
            } else {
                segment.b = i3;
            }
            if (z) {
                break;
            }
        } while (this.a != null);
        this.b -= (long) i2;
        return j;
    }

    @Override // okio.Source
    public final Timeout timeout() {
        return Timeout.NONE;
    }

    public final String toString() {
        ByteString byteString;
        long j = this.b;
        if (j > 2147483647L) {
            throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.b);
        }
        int i = (int) j;
        if (i == 0) {
            byteString = ByteString.e;
        } else {
            SegmentedByteString segmentedByteString = new SegmentedByteString(null);
            Util.a(this.b, 0L, i);
            Segment segment = this.a;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            while (i3 < i) {
                int i5 = segment.c;
                int i6 = segment.b;
                if (i5 == i6) {
                    throw new AssertionError("s.limit == s.pos");
                }
                i3 += i5 - i6;
                i4++;
                segment = segment.f;
            }
            segmentedByteString.f = new byte[i4][];
            segmentedByteString.g = new int[i4 * 2];
            Segment segment2 = this.a;
            int i7 = 0;
            while (i2 < i) {
                byte[][] bArr = segmentedByteString.f;
                bArr[i7] = segment2.a;
                int i8 = segment2.c;
                int i9 = segment2.b;
                int i10 = (i8 - i9) + i2;
                i2 = i10 > i ? i : i10;
                int[] iArr = segmentedByteString.g;
                iArr[i7] = i2;
                iArr[bArr.length + i7] = i9;
                segment2.d = true;
                i7++;
                segment2 = segment2.f;
            }
            VarHandle.storeStoreFence();
            byteString = segmentedByteString;
        }
        return byteString.toString();
    }

    @Override // okio.BufferedSource
    public final String u(Charset charset) {
        try {
            return G(this.b, charset);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // okio.BufferedSource
    public final InputStream v() {
        return new InputStream() { // from class: okio.Buffer.2
            @Override // java.io.InputStream
            public final int available() {
                return (int) Math.min(Buffer.this.b, 2147483647L);
            }

            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
            }

            @Override // java.io.InputStream
            public final int read() {
                Buffer buffer = Buffer.this;
                if (buffer.b > 0) {
                    return buffer.readByte() & 255;
                }
                return -1;
            }

            public final String toString() {
                return Buffer.this + ".inputStream()";
            }

            @Override // java.io.InputStream
            public final int read(byte[] bArr, int i, int i2) {
                return Buffer.this.read(bArr, i, i2);
            }
        };
    }

    @Override // okio.BufferedSource
    public final int w(Options options) {
        int iK = K(options, false);
        if (iK == -1) {
            return -1;
        }
        try {
            skip(options.a[iK].m());
            return iK;
        } catch (EOFException unused) {
            throw new AssertionError();
        }
    }

    @Override // okio.Sink
    public final void write(Buffer buffer, long j) {
        Segment segmentB;
        if (buffer == null) {
            k3.w("source == null");
            return;
        }
        if (buffer == this) {
            k3.w("source == this");
            return;
        }
        Util.a(buffer.b, 0L, j);
        while (j > 0) {
            Segment segment = buffer.a;
            int i = segment.c - segment.b;
            if (j < i) {
                Segment segment2 = this.a;
                Segment segment3 = segment2 != null ? segment2.g : null;
                if (segment3 != null && segment3.e) {
                    if ((((long) segment3.c) + j) - ((long) (segment3.d ? 0 : segment3.b)) <= 8192) {
                        segment.d(segment3, (int) j);
                        buffer.b -= j;
                        this.b += j;
                        return;
                    }
                }
                int i2 = (int) j;
                if (i2 <= 0 || i2 > i) {
                    throw new IllegalArgumentException();
                }
                if (i2 >= 1024) {
                    segmentB = segment.c();
                } else {
                    segmentB = SegmentPool.b();
                    System.arraycopy(segment.a, segment.b, segmentB.a, 0, i2);
                }
                segmentB.c = segmentB.b + i2;
                segment.b += i2;
                segment.g.b(segmentB);
                buffer.a = segmentB;
            }
            Segment segment4 = buffer.a;
            long j2 = segment4.c - segment4.b;
            buffer.a = segment4.a();
            Segment segment5 = this.a;
            if (segment5 == null) {
                this.a = segment4;
                segment4.g = segment4;
                segment4.f = segment4;
            } else {
                segment5.g.b(segment4);
                Segment segment6 = segment4.g;
                if (segment6 == segment4) {
                    throw new IllegalStateException();
                }
                if (segment6.e) {
                    int i3 = segment4.c - segment4.b;
                    if (i3 <= (8192 - segment6.c) + (segment6.d ? 0 : segment6.b)) {
                        segment4.d(segment6, i3);
                        segment4.a();
                        SegmentPool.a(segment4);
                    }
                }
            }
            buffer.b -= j2;
            this.b += j2;
            j -= j2;
        }
    }

    @Override // okio.BufferedSink
    public final /* bridge */ /* synthetic */ BufferedSink writeByte(int i) {
        N(i);
        return this;
    }

    @Override // okio.BufferedSink
    public final /* bridge */ /* synthetic */ BufferedSink writeInt(int i) {
        Q(i);
        return this;
    }

    @Override // okio.BufferedSink
    public final /* bridge */ /* synthetic */ BufferedSink writeShort(int i) {
        S(i);
        return this;
    }

    public final void x() {
        try {
            skip(this.b);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public final Buffer clone() {
        Buffer buffer = new Buffer();
        if (this.b == 0) {
            return buffer;
        }
        Segment segmentC = this.a.c();
        buffer.a = segmentC;
        segmentC.g = segmentC;
        segmentC.f = segmentC;
        Segment segment = this.a;
        while (true) {
            segment = segment.f;
            if (segment == this.a) {
                buffer.b = this.b;
                return buffer;
            }
            buffer.a.g.b(segment.c());
        }
    }

    public final long z() {
        long j = this.b;
        if (j == 0) {
            return 0L;
        }
        Segment segment = this.a.g;
        int i = segment.c;
        return (i >= 8192 || !segment.e) ? j : j - ((long) (i - segment.b));
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        Segment segment = this.a;
        if (segment == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), segment.c - segment.b);
        byteBuffer.put(segment.a, segment.b, iMin);
        int i = segment.b + iMin;
        segment.b = i;
        this.b -= (long) iMin;
        if (i == segment.c) {
            this.a = segment.a();
            SegmentPool.a(segment);
        }
        return iMin;
    }

    @Override // okio.Source
    public final long read(Buffer buffer, long j) {
        if (buffer == null) {
            k3.w("sink == null");
            return 0L;
        }
        if (j >= 0) {
            long j2 = this.b;
            if (j2 == 0) {
                return -1L;
            }
            if (j > j2) {
                j = j2;
            }
            buffer.write(this, j);
            return j;
        }
        k3.w(a9.c("byteCount < 0: ", j));
        return 0L;
    }

    @Override // okio.BufferedSink
    public final /* bridge */ /* synthetic */ BufferedSink write(byte[] bArr, int i, int i2) {
        m1write(bArr, i, i2);
        return this;
    }

    /* JADX INFO: renamed from: write, reason: collision with other method in class */
    public final void m0write(byte[] bArr) {
        if (bArr != null) {
            m1write(bArr, 0, bArr.length);
        } else {
            k3.w("source == null");
        }
    }

    /* JADX INFO: renamed from: write, reason: collision with other method in class */
    public final void m1write(byte[] bArr, int i, int i2) {
        if (bArr != null) {
            long j = i2;
            Util.a(bArr.length, i, j);
            int i3 = i2 + i;
            while (i < i3) {
                Segment segmentL = L(1);
                int iMin = Math.min(i3 - i, 8192 - segmentL.c);
                System.arraycopy(bArr, i, segmentL.a, segmentL.c, iMin);
                i += iMin;
                segmentL.c += iMin;
            }
            this.b += j;
            return;
        }
        k3.w("source == null");
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        if (byteBuffer != null) {
            int iRemaining = byteBuffer.remaining();
            int i = iRemaining;
            while (i > 0) {
                Segment segmentL = L(1);
                int iMin = Math.min(i, 8192 - segmentL.c);
                byteBuffer.get(segmentL.a, segmentL.c, iMin);
                i -= iMin;
                segmentL.c += iMin;
            }
            this.b += (long) iRemaining;
            return iRemaining;
        }
        k3.w("source == null");
        return 0;
    }

    @Override // okio.BufferedSink
    public final /* bridge */ /* synthetic */ BufferedSink write(byte[] bArr) {
        m0write(bArr);
        return this;
    }
}
