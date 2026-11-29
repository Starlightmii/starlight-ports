package okio;

import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.AbstractC0523rp;
import com.oplus.systemui.plugins.r8.C0268il;
import com.oplus.systemui.plugins.r8.InterfaceC0501r3;
import java.io.Closeable;
import java.io.EOFException;
import java.io.Flushable;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.channels.WritableByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class a implements InterfaceC0501r3, Closeable, Flushable, WritableByteChannel, Cloneable, ByteChannel, AutoCloseable {
    public C0268il b;
    public long c;

    public final byte[] A(long j) throws EOFException {
        AbstractC0523rp.a(this.c, 0L, j);
        if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j);
        }
        int i = (int) j;
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int iM = m(bArr, i2, i - i2);
            if (iM == -1) {
                throw new EOFException();
            }
            i2 += iM;
        }
        return bArr;
    }

    public final String B(long j, Charset charset) {
        AbstractC0523rp.a(this.c, 0L, j);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j);
        }
        if (j == 0) {
            return "";
        }
        C0268il c0268il = this.b;
        int i = c0268il.b;
        if (((long) i) + j > c0268il.c) {
            return new String(A(j), charset);
        }
        String str = new String(c0268il.a, i, (int) j, charset);
        int i2 = (int) (((long) c0268il.b) + j);
        c0268il.b = i2;
        this.c -= j;
        if (i2 == c0268il.c) {
            this.b = c0268il.a();
            AbstractC0324kl.J(c0268il);
        }
        return str;
    }

    public final void C(long j) throws EOFException {
        while (j > 0) {
            C0268il c0268il = this.b;
            if (c0268il == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j, c0268il.c - c0268il.b);
            long j2 = iMin;
            this.c -= j2;
            j -= j2;
            C0268il c0268il2 = this.b;
            int i = c0268il2.b + iMin;
            c0268il2.b = i;
            if (i == c0268il2.c) {
                this.b = c0268il2.a();
                AbstractC0324kl.J(c0268il2);
            }
        }
    }

    public final C0268il D(int i) {
        if (i < 1 || i > 8192) {
            throw new IllegalArgumentException();
        }
        C0268il c0268il = this.b;
        if (c0268il == null) {
            C0268il c0268ilO = AbstractC0324kl.O();
            this.b = c0268ilO;
            c0268ilO.g = c0268ilO;
            c0268ilO.f = c0268ilO;
            return c0268ilO;
        }
        C0268il c0268il2 = c0268il.g;
        if (c0268il2.c + i <= 8192 && c0268il2.e) {
            return c0268il2;
        }
        C0268il c0268ilO2 = AbstractC0324kl.O();
        c0268il2.b(c0268ilO2);
        return c0268ilO2;
    }

    public final void E(a aVar, long j) {
        C0268il c0268ilO;
        if (aVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (aVar == this) {
            throw new IllegalArgumentException("source == this");
        }
        AbstractC0523rp.a(aVar.c, 0L, j);
        while (j > 0) {
            C0268il c0268il = aVar.b;
            int i = c0268il.c - c0268il.b;
            if (j < i) {
                C0268il c0268il2 = this.b;
                C0268il c0268il3 = c0268il2 != null ? c0268il2.g : null;
                if (c0268il3 != null && c0268il3.e) {
                    if ((((long) c0268il3.c) + j) - ((long) (c0268il3.d ? 0 : c0268il3.b)) <= 8192) {
                        c0268il.d(c0268il3, (int) j);
                        aVar.c -= j;
                        this.c += j;
                        return;
                    }
                }
                int i2 = (int) j;
                if (i2 <= 0 || i2 > i) {
                    throw new IllegalArgumentException();
                }
                if (i2 >= 1024) {
                    c0268ilO = c0268il.c();
                } else {
                    c0268ilO = AbstractC0324kl.O();
                    System.arraycopy(c0268il.a, c0268il.b, c0268ilO.a, 0, i2);
                }
                c0268ilO.c = c0268ilO.b + i2;
                c0268il.b += i2;
                c0268il.g.b(c0268ilO);
                aVar.b = c0268ilO;
            }
            C0268il c0268il4 = aVar.b;
            long j2 = c0268il4.c - c0268il4.b;
            aVar.b = c0268il4.a();
            C0268il c0268il5 = this.b;
            if (c0268il5 == null) {
                this.b = c0268il4;
                c0268il4.g = c0268il4;
                c0268il4.f = c0268il4;
            } else {
                c0268il5.g.b(c0268il4);
                C0268il c0268il6 = c0268il4.g;
                if (c0268il6 == c0268il4) {
                    throw new IllegalStateException();
                }
                if (c0268il6.e) {
                    int i3 = c0268il4.c - c0268il4.b;
                    if (i3 <= (8192 - c0268il6.c) + (c0268il6.d ? 0 : c0268il6.b)) {
                        c0268il4.d(c0268il6, i3);
                        c0268il4.a();
                        AbstractC0324kl.J(c0268il4);
                    }
                }
            }
            aVar.c -= j2;
            this.c += j2;
            j -= j2;
        }
    }

    public final void F(int i) {
        C0268il c0268ilD = D(1);
        int i2 = c0268ilD.c;
        c0268ilD.c = i2 + 1;
        c0268ilD.a[i2] = (byte) i;
        this.c++;
    }

    public final void G(int i) {
        C0268il c0268ilD = D(4);
        int i2 = c0268ilD.c;
        byte[] bArr = c0268ilD.a;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
        c0268ilD.c = i2 + 4;
        this.c += 4;
    }

    public final void H(int i, int i2, String str) {
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC0517rj.h(i, "beginIndex < 0: "));
        }
        if (i2 < i) {
            throw new IllegalArgumentException(AbstractC0517rj.g(i2, i, "endIndex < beginIndex: ", " < "));
        }
        if (i2 > str.length()) {
            StringBuilder sbL = AbstractC0517rj.l(i2, "endIndex > string.length: ", " > ");
            sbL.append(str.length());
            throw new IllegalArgumentException(sbL.toString());
        }
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt < 128) {
                C0268il c0268ilD = D(1);
                int i3 = c0268ilD.c - i;
                int iMin = Math.min(i2, 8192 - i3);
                int i4 = i + 1;
                byte[] bArr = c0268ilD.a;
                bArr[i + i3] = (byte) cCharAt;
                while (i4 < iMin) {
                    char cCharAt2 = str.charAt(i4);
                    if (cCharAt2 >= 128) {
                        break;
                    }
                    bArr[i4 + i3] = (byte) cCharAt2;
                    i4++;
                }
                int i5 = c0268ilD.c;
                int i6 = (i3 + i4) - i5;
                c0268ilD.c = i5 + i6;
                this.c += (long) i6;
                i = i4;
            } else {
                if (cCharAt < 2048) {
                    F((cCharAt >> 6) | 192);
                    F((cCharAt & '?') | 128);
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    F((cCharAt >> '\f') | 224);
                    F(((cCharAt >> 6) & 63) | 128);
                    F((cCharAt & '?') | 128);
                } else {
                    int i7 = i + 1;
                    char cCharAt3 = i7 < i2 ? str.charAt(i7) : (char) 0;
                    if (cCharAt > 56319 || cCharAt3 < 56320 || cCharAt3 > 57343) {
                        F(63);
                        i = i7;
                    } else {
                        int i8 = (((cCharAt & 10239) << 10) | (9215 & cCharAt3)) + 65536;
                        F((i8 >> 18) | 240);
                        F(((i8 >> 12) & 63) | 128);
                        F(((i8 >> 6) & 63) | 128);
                        F((i8 & 63) | 128);
                        i += 2;
                    }
                }
                i++;
            }
        }
    }

    public final byte a(long j) {
        int i;
        AbstractC0523rp.a(this.c, j, 1L);
        long j2 = this.c;
        if (j2 - j <= j) {
            long j3 = j - j2;
            C0268il c0268il = this.b;
            do {
                c0268il = c0268il.g;
                int i2 = c0268il.c;
                i = c0268il.b;
                j3 += (long) (i2 - i);
            } while (j3 < 0);
            return c0268il.a[i + ((int) j3)];
        }
        C0268il c0268il2 = this.b;
        long j4 = j;
        while (true) {
            int i3 = c0268il2.c;
            int i4 = c0268il2.b;
            long j5 = i3 - i4;
            if (j4 < j5) {
                return c0268il2.a[i4 + ((int) j4)];
            }
            j4 -= j5;
            c0268il2 = c0268il2.f;
        }
    }

    public final long b(ByteString byteString, long j) {
        int i;
        int i2;
        long j2 = 0;
        if (j < 0) {
            throw new IllegalArgumentException("fromIndex < 0");
        }
        C0268il c0268il = this.b;
        if (c0268il == null) {
            return -1L;
        }
        long j3 = this.c;
        if (j3 - j < j) {
            while (j3 > j) {
                c0268il = c0268il.g;
                j3 -= (long) (c0268il.c - c0268il.b);
            }
        } else {
            while (true) {
                long j4 = ((long) (c0268il.c - c0268il.b)) + j2;
                if (j4 >= j) {
                    break;
                }
                c0268il = c0268il.f;
                j2 = j4;
            }
            j3 = j2;
        }
        byte[] bArr = byteString.data;
        if (bArr.length == 2) {
            byte b = bArr[0];
            byte b2 = bArr[1];
            while (j3 < this.c) {
                byte[] bArr2 = c0268il.a;
                i = (int) ((((long) c0268il.b) + j) - j3);
                int i3 = c0268il.c;
                while (i < i3) {
                    byte b3 = bArr2[i];
                    if (b3 == b || b3 == b2) {
                        i2 = c0268il.b;
                    } else {
                        i++;
                    }
                }
                j3 += (long) (c0268il.c - c0268il.b);
                c0268il = c0268il.f;
                j = j3;
            }
            return -1L;
        }
        while (j3 < this.c) {
            byte[] bArr3 = c0268il.a;
            i = (int) ((((long) c0268il.b) + j) - j3);
            int i4 = c0268il.c;
            while (i < i4) {
                byte b4 = bArr3[i];
                for (byte b5 : bArr) {
                    if (b4 == b5) {
                        i2 = c0268il.b;
                    }
                }
                i++;
            }
            j3 += (long) (c0268il.c - c0268il.b);
            c0268il = c0268il.f;
            j = j3;
        }
        return -1L;
        return ((long) (i - i2)) + j3;
    }

    public final Object clone() {
        a aVar = new a();
        if (this.c == 0) {
            return aVar;
        }
        C0268il c0268ilC = this.b.c();
        aVar.b = c0268ilC;
        c0268ilC.g = c0268ilC;
        c0268ilC.f = c0268ilC;
        C0268il c0268il = this.b;
        while (true) {
            c0268il = c0268il.f;
            if (c0268il == this.b) {
                aVar.c = this.c;
                return aVar;
            }
            aVar.b.g.b(c0268il.c());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        long j = this.c;
        if (j != aVar.c) {
            return false;
        }
        long j2 = 0;
        if (j == 0) {
            return true;
        }
        C0268il c0268il = this.b;
        C0268il c0268il2 = aVar.b;
        int i = c0268il.b;
        int i2 = c0268il2.b;
        while (j2 < this.c) {
            long jMin = Math.min(c0268il.c - i, c0268il2.c - i2);
            int i3 = 0;
            while (i3 < jMin) {
                int i4 = i + 1;
                int i5 = i2 + 1;
                if (c0268il.a[i] != c0268il2.a[i2]) {
                    return false;
                }
                i3++;
                i = i4;
                i2 = i5;
            }
            if (i == c0268il.c) {
                c0268il = c0268il.f;
                i = c0268il.b;
            }
            if (i2 == c0268il2.c) {
                c0268il2 = c0268il2.f;
                i2 = c0268il2.b;
            }
            j2 += jMin;
        }
        return true;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0501r3
    public final a f() {
        return this;
    }

    @Override // java.io.Flushable
    public final void flush() {
    }

    public final int hashCode() {
        C0268il c0268il = this.b;
        if (c0268il == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = c0268il.c;
            for (int i3 = c0268il.b; i3 < i2; i3++) {
                i = (i * 31) + c0268il.a[i3];
            }
            c0268il = c0268il.f;
        } while (c0268il != this.b);
        return i;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0501r3
    public final boolean i(long j) {
        return this.c >= j;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    public final int m(byte[] bArr, int i, int i2) {
        AbstractC0523rp.a(bArr.length, i, i2);
        C0268il c0268il = this.b;
        if (c0268il == null) {
            return -1;
        }
        int iMin = Math.min(i2, c0268il.c - c0268il.b);
        System.arraycopy(c0268il.a, c0268il.b, bArr, i, iMin);
        int i3 = c0268il.b + iMin;
        c0268il.b = i3;
        this.c -= (long) iMin;
        if (i3 == c0268il.c) {
            this.b = c0268il.a();
            AbstractC0324kl.J(c0268il);
        }
        return iMin;
    }

    public final byte p() {
        long j = this.c;
        if (j == 0) {
            throw new IllegalStateException("size == 0");
        }
        C0268il c0268il = this.b;
        int i = c0268il.b;
        int i2 = c0268il.c;
        int i3 = i + 1;
        byte b = c0268il.a[i];
        this.c = j - 1;
        if (i3 != i2) {
            c0268il.b = i3;
            return b;
        }
        this.b = c0268il.a();
        AbstractC0324kl.J(c0268il);
        return b;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0186fm
    public final long q(a aVar, long j) {
        if (aVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        long j2 = this.c;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        aVar.E(this, j);
        return j;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        C0268il c0268il = this.b;
        if (c0268il == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), c0268il.c - c0268il.b);
        byteBuffer.put(c0268il.a, c0268il.b, iMin);
        int i = c0268il.b + iMin;
        c0268il.b = i;
        this.c -= (long) iMin;
        if (i == c0268il.c) {
            this.b = c0268il.a();
            AbstractC0324kl.J(c0268il);
        }
        return iMin;
    }

    public final String toString() {
        long j = this.c;
        if (j <= 2147483647L) {
            int i = (int) j;
            return (i == 0 ? ByteString.e : new SegmentedByteString(this, i)).toString();
        }
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.c);
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            throw new IllegalArgumentException("source == null");
        }
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            C0268il c0268ilD = D(1);
            int iMin = Math.min(i, 8192 - c0268ilD.c);
            byteBuffer.get(c0268ilD.a, c0268ilD.c, iMin);
            i -= iMin;
            c0268ilD.c += iMin;
        }
        this.c += (long) iRemaining;
        return iRemaining;
    }
}
