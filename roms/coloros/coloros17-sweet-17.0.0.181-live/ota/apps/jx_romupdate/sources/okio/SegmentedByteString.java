package okio;

import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
final class SegmentedByteString extends ByteString {
    public transient byte[][] f;
    public transient int[] g;

    @Override // okio.ByteString
    public final String a() {
        return t().a();
    }

    @Override // okio.ByteString
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ByteString)) {
            return false;
        }
        ByteString byteString = (ByteString) obj;
        return byteString.m() == m() && l(byteString, m());
    }

    @Override // okio.ByteString
    public final byte g(int i) {
        int[] iArr = this.g;
        byte[][] bArr = this.f;
        Util.a(iArr[bArr.length - 1], i, 1L);
        int iS = s(i);
        return bArr[iS][(i - (iS == 0 ? 0 : iArr[iS - 1])) + iArr[bArr.length + iS]];
    }

    @Override // okio.ByteString
    public final String h() {
        return t().h();
    }

    @Override // okio.ByteString
    public final int hashCode() {
        byte[][] bArr = this.f;
        int i = this.b;
        if (i != 0) {
            return i;
        }
        int length = bArr.length;
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        while (i2 < length) {
            byte[] bArr2 = bArr[i2];
            int[] iArr = this.g;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            int i7 = (i6 - i4) + i5;
            while (i5 < i7) {
                i3 = (i3 * 31) + bArr2[i5];
                i5++;
            }
            i2++;
            i4 = i6;
        }
        this.b = i3;
        return i3;
    }

    @Override // okio.ByteString
    public final byte[] i() {
        return p();
    }

    @Override // okio.ByteString
    public final boolean k(int i, int i2, byte[] bArr, int i3) {
        int[] iArr = this.g;
        if (i >= 0 && i <= m() - i3 && i2 >= 0 && i2 <= bArr.length - i3) {
            int iS = s(i);
            while (i3 > 0) {
                int i4 = iS == 0 ? 0 : iArr[iS - 1];
                int iMin = Math.min(i3, ((iArr[iS] - i4) + i4) - i);
                byte[][] bArr2 = this.f;
                int i5 = (i - i4) + iArr[bArr2.length + iS];
                byte[] bArr3 = bArr2[iS];
                Charset charset = Util.a;
                for (int i6 = 0; i6 < iMin; i6++) {
                    if (bArr3[i6 + i5] == bArr[i6 + i2]) {
                    }
                }
                i += iMin;
                i2 += iMin;
                i3 -= iMin;
                iS++;
            }
            return true;
        }
        return false;
    }

    @Override // okio.ByteString
    public final boolean l(ByteString byteString, int i) {
        int[] iArr = this.g;
        if (m() - i >= 0) {
            int iS = s(0);
            int i2 = 0;
            int i3 = 0;
            while (i > 0) {
                int i4 = iS == 0 ? 0 : iArr[iS - 1];
                int iMin = Math.min(i, ((iArr[iS] - i4) + i4) - i2);
                byte[][] bArr = this.f;
                if (byteString.k(i3, (i2 - i4) + iArr[bArr.length + iS], bArr[iS], iMin)) {
                    i2 += iMin;
                    i3 += iMin;
                    i -= iMin;
                    iS++;
                }
            }
            return true;
        }
        return false;
    }

    @Override // okio.ByteString
    public final int m() {
        return this.g[this.f.length - 1];
    }

    @Override // okio.ByteString
    public final ByteString n() {
        return t().n();
    }

    @Override // okio.ByteString
    public final ByteString o() {
        return t().o();
    }

    @Override // okio.ByteString
    public final byte[] p() {
        int[] iArr = this.g;
        byte[][] bArr = this.f;
        byte[] bArr2 = new byte[iArr[bArr.length - 1]];
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            System.arraycopy(bArr[i], i3, bArr2, i2, i4 - i2);
            i++;
            i2 = i4;
        }
        return bArr2;
    }

    @Override // okio.ByteString
    public final String q() {
        return t().q();
    }

    @Override // okio.ByteString
    public final void r(Buffer buffer) {
        byte[][] bArr = this.f;
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr = this.g;
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            Segment segment = new Segment(bArr[i], i3, (i3 + i4) - i2, true, false);
            Segment segment2 = buffer.a;
            if (segment2 == null) {
                segment.g = segment;
                segment.f = segment;
                buffer.a = segment;
            } else {
                segment2.g.b(segment);
            }
            i++;
            i2 = i4;
        }
        buffer.b += (long) i2;
    }

    public final int s(int i) {
        int iBinarySearch = Arrays.binarySearch(this.g, 0, this.f.length, i + 1);
        return iBinarySearch >= 0 ? iBinarySearch : ~iBinarySearch;
    }

    public final ByteString t() {
        return new ByteString(p());
    }

    @Override // okio.ByteString
    public final String toString() {
        return t().toString();
    }
}
