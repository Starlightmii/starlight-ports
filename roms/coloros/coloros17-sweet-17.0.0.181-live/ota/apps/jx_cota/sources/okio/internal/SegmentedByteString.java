package okio.internal;

import a0.c;
import ja.q;
import ka.i;
import okio.Buffer;
import okio.ByteString;
import okio.C0005SegmentedByteString;
import okio.Segment;
import okio.a;
import wa.f;
import x9.j;

/* JADX INFO: renamed from: okio.internal.-SegmentedByteString, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public final class SegmentedByteString {
    public static final int binarySearch(int[] iArr, int i7, int i10, int i11) {
        i.e(iArr, "<this>");
        int i12 = i11 - 1;
        while (i10 <= i12) {
            int i13 = (i10 + i12) >>> 1;
            int i14 = iArr[i13];
            if (i14 < i7) {
                i10 = i13 + 1;
            } else {
                if (i14 <= i7) {
                    return i13;
                }
                i12 = i13 - 1;
            }
        }
        return (-i10) - 1;
    }

    public static final void commonCopyInto(C0005SegmentedByteString c0005SegmentedByteString, int i7, byte[] bArr, int i10, int i11) {
        i.e(c0005SegmentedByteString, "<this>");
        i.e(bArr, "target");
        long j = i11;
        okio.SegmentedByteString.checkOffsetAndCount(c0005SegmentedByteString.size(), i7, j);
        okio.SegmentedByteString.checkOffsetAndCount(bArr.length, i10, j);
        int i12 = i11 + i7;
        int iSegment = segment(c0005SegmentedByteString, i7);
        while (i7 < i12) {
            int i13 = iSegment == 0 ? 0 : c0005SegmentedByteString.getDirectory$okio()[iSegment - 1];
            int i14 = c0005SegmentedByteString.getDirectory$okio()[iSegment] - i13;
            int i15 = c0005SegmentedByteString.getDirectory$okio()[c0005SegmentedByteString.getSegments$okio().length + iSegment];
            int iMin = Math.min(i12, i14 + i13) - i7;
            int i16 = (i7 - i13) + i15;
            j.C(c0005SegmentedByteString.getSegments$okio()[iSegment], i10, bArr, i16, i16 + iMin);
            i10 += iMin;
            i7 += iMin;
            iSegment++;
        }
    }

    public static final boolean commonEquals(C0005SegmentedByteString c0005SegmentedByteString, Object obj) {
        i.e(c0005SegmentedByteString, "<this>");
        if (obj == c0005SegmentedByteString) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            if (byteString.size() == c0005SegmentedByteString.size() && c0005SegmentedByteString.rangeEquals(0, byteString, 0, c0005SegmentedByteString.size())) {
                return true;
            }
        }
        return false;
    }

    public static final int commonGetSize(C0005SegmentedByteString c0005SegmentedByteString) {
        i.e(c0005SegmentedByteString, "<this>");
        return c0005SegmentedByteString.getDirectory$okio()[c0005SegmentedByteString.getSegments$okio().length - 1];
    }

    public static final int commonHashCode(C0005SegmentedByteString c0005SegmentedByteString) {
        i.e(c0005SegmentedByteString, "<this>");
        int hashCode$okio = c0005SegmentedByteString.getHashCode$okio();
        if (hashCode$okio != 0) {
            return hashCode$okio;
        }
        int length = c0005SegmentedByteString.getSegments$okio().length;
        int i7 = 0;
        int i10 = 1;
        int i11 = 0;
        while (i7 < length) {
            int i12 = c0005SegmentedByteString.getDirectory$okio()[length + i7];
            int i13 = c0005SegmentedByteString.getDirectory$okio()[i7];
            byte[] bArr = c0005SegmentedByteString.getSegments$okio()[i7];
            int i14 = (i13 - i11) + i12;
            while (i12 < i14) {
                i10 = (i10 * 31) + bArr[i12];
                i12++;
            }
            i7++;
            i11 = i13;
        }
        c0005SegmentedByteString.setHashCode$okio(i10);
        return i10;
    }

    public static final byte commonInternalGet(C0005SegmentedByteString c0005SegmentedByteString, int i7) {
        i.e(c0005SegmentedByteString, "<this>");
        okio.SegmentedByteString.checkOffsetAndCount(c0005SegmentedByteString.getDirectory$okio()[c0005SegmentedByteString.getSegments$okio().length - 1], i7, 1L);
        int iSegment = segment(c0005SegmentedByteString, i7);
        return c0005SegmentedByteString.getSegments$okio()[iSegment][(i7 - (iSegment == 0 ? 0 : c0005SegmentedByteString.getDirectory$okio()[iSegment - 1])) + c0005SegmentedByteString.getDirectory$okio()[c0005SegmentedByteString.getSegments$okio().length + iSegment]];
    }

    public static final boolean commonRangeEquals(C0005SegmentedByteString c0005SegmentedByteString, int i7, ByteString byteString, int i10, int i11) {
        i.e(c0005SegmentedByteString, "<this>");
        i.e(byteString, "other");
        if (i7 < 0 || i7 > c0005SegmentedByteString.size() - i11) {
            return false;
        }
        int i12 = i11 + i7;
        int iSegment = segment(c0005SegmentedByteString, i7);
        while (i7 < i12) {
            int i13 = iSegment == 0 ? 0 : c0005SegmentedByteString.getDirectory$okio()[iSegment - 1];
            int i14 = c0005SegmentedByteString.getDirectory$okio()[iSegment] - i13;
            int i15 = c0005SegmentedByteString.getDirectory$okio()[c0005SegmentedByteString.getSegments$okio().length + iSegment];
            int iMin = Math.min(i12, i14 + i13) - i7;
            if (!byteString.rangeEquals(i10, c0005SegmentedByteString.getSegments$okio()[iSegment], (i7 - i13) + i15, iMin)) {
                return false;
            }
            i10 += iMin;
            i7 += iMin;
            iSegment++;
        }
        return true;
    }

    public static final ByteString commonSubstring(C0005SegmentedByteString c0005SegmentedByteString, int i7, int i10) {
        i.e(c0005SegmentedByteString, "<this>");
        int iResolveDefaultParameter = okio.SegmentedByteString.resolveDefaultParameter(c0005SegmentedByteString, i10);
        if (i7 < 0) {
            throw new IllegalArgumentException(c.l("beginIndex=", i7, " < 0").toString());
        }
        if (iResolveDefaultParameter > c0005SegmentedByteString.size()) {
            StringBuilder sbS = c.s("endIndex=", iResolveDefaultParameter, " > length(");
            sbS.append(c0005SegmentedByteString.size());
            sbS.append(')');
            throw new IllegalArgumentException(sbS.toString().toString());
        }
        int i11 = iResolveDefaultParameter - i7;
        if (i11 < 0) {
            throw new IllegalArgumentException(a.i("endIndex=", iResolveDefaultParameter, i7, " < beginIndex=").toString());
        }
        if (i7 == 0 && iResolveDefaultParameter == c0005SegmentedByteString.size()) {
            return c0005SegmentedByteString;
        }
        if (i7 == iResolveDefaultParameter) {
            return ByteString.EMPTY;
        }
        int iSegment = segment(c0005SegmentedByteString, i7);
        int iSegment2 = segment(c0005SegmentedByteString, iResolveDefaultParameter - 1);
        byte[][] bArr = (byte[][]) j.F(c0005SegmentedByteString.getSegments$okio(), iSegment, iSegment2 + 1);
        int[] iArr = new int[bArr.length * 2];
        if (iSegment <= iSegment2) {
            int i12 = iSegment;
            int i13 = 0;
            while (true) {
                iArr[i13] = Math.min(c0005SegmentedByteString.getDirectory$okio()[i12] - i7, i11);
                int i14 = i13 + 1;
                iArr[i13 + bArr.length] = c0005SegmentedByteString.getDirectory$okio()[c0005SegmentedByteString.getSegments$okio().length + i12];
                if (i12 == iSegment2) {
                    break;
                }
                i12++;
                i13 = i14;
            }
        }
        int i15 = iSegment != 0 ? c0005SegmentedByteString.getDirectory$okio()[iSegment - 1] : 0;
        int length = bArr.length;
        iArr[length] = (i7 - i15) + iArr[length];
        return new C0005SegmentedByteString(bArr, iArr);
    }

    public static final byte[] commonToByteArray(C0005SegmentedByteString c0005SegmentedByteString) {
        i.e(c0005SegmentedByteString, "<this>");
        byte[] bArr = new byte[c0005SegmentedByteString.size()];
        int length = c0005SegmentedByteString.getSegments$okio().length;
        int i7 = 0;
        int i10 = 0;
        int i11 = 0;
        while (i7 < length) {
            int i12 = c0005SegmentedByteString.getDirectory$okio()[length + i7];
            int i13 = c0005SegmentedByteString.getDirectory$okio()[i7];
            int i14 = i13 - i10;
            j.C(c0005SegmentedByteString.getSegments$okio()[i7], i11, bArr, i12, i12 + i14);
            i11 += i14;
            i7++;
            i10 = i13;
        }
        return bArr;
    }

    public static final void commonWrite(C0005SegmentedByteString c0005SegmentedByteString, Buffer buffer, int i7, int i10) {
        i.e(c0005SegmentedByteString, "<this>");
        i.e(buffer, "buffer");
        int i11 = i7 + i10;
        int iSegment = segment(c0005SegmentedByteString, i7);
        while (i7 < i11) {
            int i12 = iSegment == 0 ? 0 : c0005SegmentedByteString.getDirectory$okio()[iSegment - 1];
            int i13 = c0005SegmentedByteString.getDirectory$okio()[iSegment] - i12;
            int i14 = c0005SegmentedByteString.getDirectory$okio()[c0005SegmentedByteString.getSegments$okio().length + iSegment];
            int iMin = Math.min(i11, i13 + i12) - i7;
            int i15 = (i7 - i12) + i14;
            Segment segment = new Segment(c0005SegmentedByteString.getSegments$okio()[iSegment], i15, i15 + iMin, true, false);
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

    public static final void forEachSegment(C0005SegmentedByteString c0005SegmentedByteString, q qVar) {
        i.e(c0005SegmentedByteString, "<this>");
        i.e(qVar, "action");
        int length = c0005SegmentedByteString.getSegments$okio().length;
        int i7 = 0;
        int i10 = 0;
        while (i7 < length) {
            int i11 = c0005SegmentedByteString.getDirectory$okio()[length + i7];
            int i12 = c0005SegmentedByteString.getDirectory$okio()[i7];
            ((f) c0005SegmentedByteString.getSegments$okio()[i7]).emit(Integer.valueOf(i11), (aa.f) Integer.valueOf(i12 - i10));
            i7++;
            i10 = i12;
        }
    }

    public static final int segment(C0005SegmentedByteString c0005SegmentedByteString, int i7) {
        i.e(c0005SegmentedByteString, "<this>");
        int iBinarySearch = binarySearch(c0005SegmentedByteString.getDirectory$okio(), i7 + 1, 0, c0005SegmentedByteString.getSegments$okio().length);
        return iBinarySearch >= 0 ? iBinarySearch : ~iBinarySearch;
    }

    private static final void forEachSegment(C0005SegmentedByteString c0005SegmentedByteString, int i7, int i10, q qVar) {
        int iSegment = segment(c0005SegmentedByteString, i7);
        while (i7 < i10) {
            int i11 = iSegment == 0 ? 0 : c0005SegmentedByteString.getDirectory$okio()[iSegment - 1];
            int i12 = c0005SegmentedByteString.getDirectory$okio()[iSegment] - i11;
            int i13 = c0005SegmentedByteString.getDirectory$okio()[c0005SegmentedByteString.getSegments$okio().length + iSegment];
            int iMin = Math.min(i10, i12 + i11) - i7;
            int i14 = (i7 - i11) + i13;
            Object obj = c0005SegmentedByteString.getSegments$okio()[iSegment];
            Integer numValueOf = Integer.valueOf(i14);
            Object objValueOf = Integer.valueOf(iMin);
            ((xa.f) qVar).getClass();
            ((f) obj).emit(numValueOf, (aa.f) objValueOf);
            i7 += iMin;
            iSegment++;
        }
    }

    public static final boolean commonRangeEquals(C0005SegmentedByteString c0005SegmentedByteString, int i7, byte[] bArr, int i10, int i11) {
        i.e(c0005SegmentedByteString, "<this>");
        i.e(bArr, "other");
        if (i7 < 0 || i7 > c0005SegmentedByteString.size() - i11 || i10 < 0 || i10 > bArr.length - i11) {
            return false;
        }
        int i12 = i11 + i7;
        int iSegment = segment(c0005SegmentedByteString, i7);
        while (i7 < i12) {
            int i13 = iSegment == 0 ? 0 : c0005SegmentedByteString.getDirectory$okio()[iSegment - 1];
            int i14 = c0005SegmentedByteString.getDirectory$okio()[iSegment] - i13;
            int i15 = c0005SegmentedByteString.getDirectory$okio()[c0005SegmentedByteString.getSegments$okio().length + iSegment];
            int iMin = Math.min(i12, i14 + i13) - i7;
            if (!okio.SegmentedByteString.arrayRangeEquals(c0005SegmentedByteString.getSegments$okio()[iSegment], (i7 - i13) + i15, bArr, i10, iMin)) {
                return false;
            }
            i10 += iMin;
            i7 += iMin;
            iSegment++;
        }
        return true;
    }
}
