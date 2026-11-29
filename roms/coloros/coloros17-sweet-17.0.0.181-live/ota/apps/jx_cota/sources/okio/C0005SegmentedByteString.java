package okio;

import a0.c;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import ka.i;
import x9.j;

/* JADX INFO: renamed from: okio.SegmentedByteString, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0005SegmentedByteString extends ByteString {
    private final transient int[] directory;
    private final transient byte[][] segments;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0005SegmentedByteString(byte[][] bArr, int[] iArr) {
        super(ByteString.EMPTY.getData$okio());
        i.e(bArr, "segments");
        i.e(iArr, "directory");
        this.segments = bArr;
        this.directory = iArr;
    }

    private final ByteString toByteString() {
        return new ByteString(toByteArray());
    }

    private final Object writeReplace() {
        ByteString byteString = toByteString();
        i.c(byteString, "null cannot be cast to non-null type java.lang.Object");
        return byteString;
    }

    @Override // okio.ByteString
    public ByteBuffer asByteBuffer() {
        ByteBuffer byteBufferAsReadOnlyBuffer = ByteBuffer.wrap(toByteArray()).asReadOnlyBuffer();
        i.d(byteBufferAsReadOnlyBuffer, "asReadOnlyBuffer(...)");
        return byteBufferAsReadOnlyBuffer;
    }

    @Override // okio.ByteString
    public String base64() {
        return toByteString().base64();
    }

    @Override // okio.ByteString
    public String base64Url() {
        return toByteString().base64Url();
    }

    @Override // okio.ByteString
    public void copyInto(int i7, byte[] bArr, int i10, int i11) {
        i.e(bArr, "target");
        long j = i11;
        SegmentedByteString.checkOffsetAndCount(size(), i7, j);
        SegmentedByteString.checkOffsetAndCount(bArr.length, i10, j);
        int i12 = i11 + i7;
        int iSegment = okio.internal.SegmentedByteString.segment(this, i7);
        while (i7 < i12) {
            int i13 = iSegment == 0 ? 0 : getDirectory$okio()[iSegment - 1];
            int i14 = getDirectory$okio()[iSegment] - i13;
            int i15 = getDirectory$okio()[getSegments$okio().length + iSegment];
            int iMin = Math.min(i12, i14 + i13) - i7;
            int i16 = (i7 - i13) + i15;
            j.C(getSegments$okio()[iSegment], i10, bArr, i16, i16 + iMin);
            i10 += iMin;
            i7 += iMin;
            iSegment++;
        }
    }

    @Override // okio.ByteString
    public ByteString digest$okio(String str) throws NoSuchAlgorithmException {
        i.e(str, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        int length = getSegments$okio().length;
        int i7 = 0;
        int i10 = 0;
        while (i7 < length) {
            int i11 = getDirectory$okio()[length + i7];
            int i12 = getDirectory$okio()[i7];
            messageDigest.update(getSegments$okio()[i7], i11, i12 - i10);
            i7++;
            i10 = i12;
        }
        byte[] bArrDigest = messageDigest.digest();
        i.b(bArrDigest);
        return new ByteString(bArrDigest);
    }

    @Override // okio.ByteString
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            if (byteString.size() == size() && rangeEquals(0, byteString, 0, size())) {
                return true;
            }
        }
        return false;
    }

    public final int[] getDirectory$okio() {
        return this.directory;
    }

    public final byte[][] getSegments$okio() {
        return this.segments;
    }

    @Override // okio.ByteString
    public int getSize$okio() {
        return getDirectory$okio()[getSegments$okio().length - 1];
    }

    @Override // okio.ByteString
    public int hashCode() {
        int hashCode$okio = getHashCode$okio();
        if (hashCode$okio != 0) {
            return hashCode$okio;
        }
        int length = getSegments$okio().length;
        int i7 = 0;
        int i10 = 1;
        int i11 = 0;
        while (i7 < length) {
            int i12 = getDirectory$okio()[length + i7];
            int i13 = getDirectory$okio()[i7];
            byte[] bArr = getSegments$okio()[i7];
            int i14 = (i13 - i11) + i12;
            while (i12 < i14) {
                i10 = (i10 * 31) + bArr[i12];
                i12++;
            }
            i7++;
            i11 = i13;
        }
        setHashCode$okio(i10);
        return i10;
    }

    @Override // okio.ByteString
    public String hex() {
        return toByteString().hex();
    }

    @Override // okio.ByteString
    public ByteString hmac$okio(String str, ByteString byteString) throws NoSuchAlgorithmException {
        i.e(str, "algorithm");
        i.e(byteString, "key");
        try {
            Mac mac = Mac.getInstance(str);
            mac.init(new SecretKeySpec(byteString.toByteArray(), str));
            int length = getSegments$okio().length;
            int i7 = 0;
            int i10 = 0;
            while (i7 < length) {
                int i11 = getDirectory$okio()[length + i7];
                int i12 = getDirectory$okio()[i7];
                mac.update(getSegments$okio()[i7], i11, i12 - i10);
                i7++;
                i10 = i12;
            }
            byte[] bArrDoFinal = mac.doFinal();
            i.d(bArrDoFinal, "doFinal(...)");
            return new ByteString(bArrDoFinal);
        } catch (InvalidKeyException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    @Override // okio.ByteString
    public int indexOf(byte[] bArr, int i7) {
        i.e(bArr, "other");
        return toByteString().indexOf(bArr, i7);
    }

    @Override // okio.ByteString
    public byte[] internalArray$okio() {
        return toByteArray();
    }

    @Override // okio.ByteString
    public byte internalGet$okio(int i7) {
        SegmentedByteString.checkOffsetAndCount(getDirectory$okio()[getSegments$okio().length - 1], i7, 1L);
        int iSegment = okio.internal.SegmentedByteString.segment(this, i7);
        return getSegments$okio()[iSegment][(i7 - (iSegment == 0 ? 0 : getDirectory$okio()[iSegment - 1])) + getDirectory$okio()[getSegments$okio().length + iSegment]];
    }

    @Override // okio.ByteString
    public int lastIndexOf(byte[] bArr, int i7) {
        i.e(bArr, "other");
        return toByteString().lastIndexOf(bArr, i7);
    }

    @Override // okio.ByteString
    public boolean rangeEquals(int i7, ByteString byteString, int i10, int i11) {
        i.e(byteString, "other");
        if (i7 < 0 || i7 > size() - i11) {
            return false;
        }
        int i12 = i11 + i7;
        int iSegment = okio.internal.SegmentedByteString.segment(this, i7);
        while (i7 < i12) {
            int i13 = iSegment == 0 ? 0 : getDirectory$okio()[iSegment - 1];
            int i14 = getDirectory$okio()[iSegment] - i13;
            int i15 = getDirectory$okio()[getSegments$okio().length + iSegment];
            int iMin = Math.min(i12, i14 + i13) - i7;
            if (!byteString.rangeEquals(i10, getSegments$okio()[iSegment], (i7 - i13) + i15, iMin)) {
                return false;
            }
            i10 += iMin;
            i7 += iMin;
            iSegment++;
        }
        return true;
    }

    @Override // okio.ByteString
    public String string(Charset charset) {
        i.e(charset, "charset");
        return toByteString().string(charset);
    }

    @Override // okio.ByteString
    public ByteString substring(int i7, int i10) {
        int iResolveDefaultParameter = SegmentedByteString.resolveDefaultParameter(this, i10);
        if (i7 < 0) {
            throw new IllegalArgumentException(c.l("beginIndex=", i7, " < 0").toString());
        }
        if (iResolveDefaultParameter > size()) {
            StringBuilder sbS = c.s("endIndex=", iResolveDefaultParameter, " > length(");
            sbS.append(size());
            sbS.append(')');
            throw new IllegalArgumentException(sbS.toString().toString());
        }
        int i11 = iResolveDefaultParameter - i7;
        if (i11 < 0) {
            throw new IllegalArgumentException(a.i("endIndex=", iResolveDefaultParameter, i7, " < beginIndex=").toString());
        }
        if (i7 == 0 && iResolveDefaultParameter == size()) {
            return this;
        }
        if (i7 == iResolveDefaultParameter) {
            return ByteString.EMPTY;
        }
        int iSegment = okio.internal.SegmentedByteString.segment(this, i7);
        int iSegment2 = okio.internal.SegmentedByteString.segment(this, iResolveDefaultParameter - 1);
        byte[][] bArr = (byte[][]) j.F(getSegments$okio(), iSegment, iSegment2 + 1);
        int[] iArr = new int[bArr.length * 2];
        if (iSegment <= iSegment2) {
            int i12 = iSegment;
            int i13 = 0;
            while (true) {
                iArr[i13] = Math.min(getDirectory$okio()[i12] - i7, i11);
                int i14 = i13 + 1;
                iArr[i13 + bArr.length] = getDirectory$okio()[getSegments$okio().length + i12];
                if (i12 == iSegment2) {
                    break;
                }
                i12++;
                i13 = i14;
            }
        }
        int i15 = iSegment != 0 ? getDirectory$okio()[iSegment - 1] : 0;
        int length = bArr.length;
        iArr[length] = (i7 - i15) + iArr[length];
        return new C0005SegmentedByteString(bArr, iArr);
    }

    @Override // okio.ByteString
    public ByteString toAsciiLowercase() {
        return toByteString().toAsciiLowercase();
    }

    @Override // okio.ByteString
    public ByteString toAsciiUppercase() {
        return toByteString().toAsciiUppercase();
    }

    @Override // okio.ByteString
    public byte[] toByteArray() {
        byte[] bArr = new byte[size()];
        int length = getSegments$okio().length;
        int i7 = 0;
        int i10 = 0;
        int i11 = 0;
        while (i7 < length) {
            int i12 = getDirectory$okio()[length + i7];
            int i13 = getDirectory$okio()[i7];
            int i14 = i13 - i10;
            j.C(getSegments$okio()[i7], i11, bArr, i12, i12 + i14);
            i11 += i14;
            i7++;
            i10 = i13;
        }
        return bArr;
    }

    @Override // okio.ByteString
    public String toString() {
        return toByteString().toString();
    }

    @Override // okio.ByteString
    public void write(OutputStream outputStream) throws IOException {
        i.e(outputStream, "out");
        int length = getSegments$okio().length;
        int i7 = 0;
        int i10 = 0;
        while (i7 < length) {
            int i11 = getDirectory$okio()[length + i7];
            int i12 = getDirectory$okio()[i7];
            outputStream.write(getSegments$okio()[i7], i11, i12 - i10);
            i7++;
            i10 = i12;
        }
    }

    @Override // okio.ByteString
    public void write$okio(Buffer buffer, int i7, int i10) {
        i.e(buffer, "buffer");
        int i11 = i7 + i10;
        int iSegment = okio.internal.SegmentedByteString.segment(this, i7);
        while (i7 < i11) {
            int i12 = iSegment == 0 ? 0 : getDirectory$okio()[iSegment - 1];
            int i13 = getDirectory$okio()[iSegment] - i12;
            int i14 = getDirectory$okio()[getSegments$okio().length + iSegment];
            int iMin = Math.min(i11, i13 + i12) - i7;
            int i15 = (i7 - i12) + i14;
            Segment segment = new Segment(getSegments$okio()[iSegment], i15, i15 + iMin, true, false);
            Segment segment2 = buffer.head;
            if (segment2 == null) {
                segment.prev = segment;
                segment.next = segment;
                buffer.head = segment;
            } else {
                i.b(segment2);
                Segment segment3 = segment2.prev;
                i.b(segment3);
                segment3.push(segment);
            }
            i7 += iMin;
            iSegment++;
        }
        buffer.setSize$okio(buffer.size() + ((long) i10));
    }

    @Override // okio.ByteString
    public boolean rangeEquals(int i7, byte[] bArr, int i10, int i11) {
        i.e(bArr, "other");
        if (i7 < 0 || i7 > size() - i11 || i10 < 0 || i10 > bArr.length - i11) {
            return false;
        }
        int i12 = i11 + i7;
        int iSegment = okio.internal.SegmentedByteString.segment(this, i7);
        while (i7 < i12) {
            int i13 = iSegment == 0 ? 0 : getDirectory$okio()[iSegment - 1];
            int i14 = getDirectory$okio()[iSegment] - i13;
            int i15 = getDirectory$okio()[getSegments$okio().length + iSegment];
            int iMin = Math.min(i12, i14 + i13) - i7;
            if (!SegmentedByteString.arrayRangeEquals(getSegments$okio()[iSegment], (i7 - i13) + i15, bArr, i10, iMin)) {
                return false;
            }
            i10 += iMin;
            i7 += iMin;
            iSegment++;
        }
        return true;
    }
}
