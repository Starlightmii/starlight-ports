package okio;

import com.oplus.systemui.plugins.r8.AbstractC0523rp;
import com.oplus.systemui.plugins.r8.C0268il;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class SegmentedByteString extends ByteString {
    public final transient byte[][] f;
    public final transient int[] g;

    public SegmentedByteString(a aVar, int i) {
        super(null);
        AbstractC0523rp.a(aVar.c, 0L, i);
        C0268il c0268il = aVar.b;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            int i5 = c0268il.c;
            int i6 = c0268il.b;
            if (i5 == i6) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += i5 - i6;
            i4++;
            c0268il = c0268il.f;
        }
        this.f = new byte[i4][];
        this.g = new int[i4 * 2];
        C0268il c0268il2 = aVar.b;
        int i7 = 0;
        while (i2 < i) {
            byte[][] bArr = this.f;
            bArr[i7] = c0268il2.a;
            int i8 = c0268il2.c;
            int i9 = c0268il2.b;
            int i10 = (i8 - i9) + i2;
            i2 = i10 > i ? i : i10;
            int[] iArr = this.g;
            iArr[i7] = i2;
            iArr[bArr.length + i7] = i9;
            c0268il2.d = true;
            i7++;
            c0268il2 = c0268il2.f;
        }
    }

    private Object writeReplace() {
        return new ByteString(j());
    }

    @Override // okio.ByteString
    public final byte b(int i) {
        byte[][] bArr = this.f;
        int length = bArr.length - 1;
        int[] iArr = this.g;
        AbstractC0523rp.a(iArr[length], i, 1L);
        int i2 = i(i);
        return bArr[i2][(i - (i2 == 0 ? 0 : iArr[i2 - 1])) + iArr[bArr.length + i2]];
    }

    @Override // okio.ByteString
    public final String c() {
        return new ByteString(j()).c();
    }

    @Override // okio.ByteString
    public final boolean d(int i, byte[] bArr, int i2, int i3) {
        if (i >= 0 && i <= f() - i3 && i2 >= 0 && i2 <= bArr.length - i3) {
            int i4 = i(i);
            while (i3 > 0) {
                int[] iArr = this.g;
                int i5 = i4 == 0 ? 0 : iArr[i4 - 1];
                int iMin = Math.min(i3, ((iArr[i4] - i5) + i5) - i);
                byte[][] bArr2 = this.f;
                int i6 = (i - i5) + iArr[bArr2.length + i4];
                byte[] bArr3 = bArr2[i4];
                Charset charset = AbstractC0523rp.a;
                for (int i7 = 0; i7 < iMin; i7++) {
                    if (bArr3[i7 + i6] == bArr[i7 + i2]) {
                    }
                }
                i += iMin;
                i2 += iMin;
                i3 -= iMin;
                i4++;
            }
            return true;
        }
        return false;
    }

    @Override // okio.ByteString
    public final boolean e(ByteString byteString, int i) {
        if (f() - i >= 0) {
            int i2 = i(0);
            int i3 = 0;
            int i4 = 0;
            while (i > 0) {
                int[] iArr = this.g;
                int i5 = i2 == 0 ? 0 : iArr[i2 - 1];
                int iMin = Math.min(i, ((iArr[i2] - i5) + i5) - i3);
                byte[][] bArr = this.f;
                if (byteString.d(i4, bArr[i2], (i3 - i5) + iArr[bArr.length + i2], iMin)) {
                    i3 += iMin;
                    i4 += iMin;
                    i -= iMin;
                    i2++;
                }
            }
            return true;
        }
        return false;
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
        return byteString.f() == f() && e(byteString, f());
    }

    @Override // okio.ByteString
    public final int f() {
        return this.g[this.f.length - 1];
    }

    @Override // okio.ByteString
    public final ByteString g() {
        return new ByteString(j()).g();
    }

    @Override // okio.ByteString
    public final String h() {
        return new ByteString(j()).h();
    }

    @Override // okio.ByteString
    public final int hashCode() {
        int i = this.b;
        if (i != 0) {
            return i;
        }
        byte[][] bArr = this.f;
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

    public final int i(int i) {
        int iBinarySearch = Arrays.binarySearch(this.g, 0, this.f.length, i + 1);
        return iBinarySearch >= 0 ? iBinarySearch : ~iBinarySearch;
    }

    public final byte[] j() {
        byte[][] bArr = this.f;
        int length = bArr.length - 1;
        int[] iArr = this.g;
        byte[] bArr2 = new byte[iArr[length]];
        int length2 = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length2) {
            int i3 = iArr[length2 + i];
            int i4 = iArr[i];
            System.arraycopy(bArr[i], i3, bArr2, i2, i4 - i2);
            i++;
            i2 = i4;
        }
        return bArr2;
    }

    @Override // okio.ByteString
    public final String toString() {
        return new ByteString(j()).toString();
    }
}
