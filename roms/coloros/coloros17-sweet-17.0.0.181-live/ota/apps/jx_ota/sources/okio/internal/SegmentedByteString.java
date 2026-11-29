package okio.internal;

import androidx.view.e;
import kotlin.Metadata;
import kotlin.collections.k;
import kotlin.jvm.internal.j;
import okio.Buffer;
import okio.ByteString;
import okio.C0044SegmentedByteString;
import okio.Segment;
import sf.d;

/* JADX INFO: renamed from: okio.internal.-SegmentedByteString, reason: invalid class name */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a+\u0010\u0005\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001b\u0010\t\u001a\u00020\u0001*\u00020\u00072\u0006\u0010\b\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\t\u0010\n\u001a7\u0010\u000f\u001a\u00020\r*\u00020\u00072\u001e\u0010\u000e\u001a\u001a\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\r0\u000bH\u0080\bø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001aD\u0010\u000f\u001a\u00020\r*\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00012\u001e\u0010\u000e\u001a\u001a\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\r0\u000bH\u0082\b¢\u0006\u0004\b\u000f\u0010\u0013\u001a$\u0010\u0015\u001a\u00020\u0014*\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001c\u0010\u0018\u001a\u00020\u0017*\u00020\u00072\u0006\u0010\b\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0014\u0010\u001a\u001a\u00020\u0001*\u00020\u0007H\u0080\b¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0014\u0010\u001c\u001a\u00020\f*\u00020\u0007H\u0080\b¢\u0006\u0004\b\u001c\u0010\u001d\u001a,\u0010\"\u001a\u00020\r*\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u00012\u0006\u0010!\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b\"\u0010#\u001a4\u0010'\u001a\u00020&*\u00020\u00072\u0006\u0010 \u001a\u00020\u00012\u0006\u0010$\u001a\u00020\u00142\u0006\u0010%\u001a\u00020\u00012\u0006\u0010!\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b'\u0010(\u001a4\u0010'\u001a\u00020&*\u00020\u00072\u0006\u0010 \u001a\u00020\u00012\u0006\u0010$\u001a\u00020\f2\u0006\u0010%\u001a\u00020\u00012\u0006\u0010!\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b'\u0010)\u001a4\u0010,\u001a\u00020\r*\u00020\u00072\u0006\u0010 \u001a\u00020\u00012\u0006\u0010*\u001a\u00020\f2\u0006\u0010+\u001a\u00020\u00012\u0006\u0010!\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b,\u0010-\u001a\u001e\u0010/\u001a\u00020&*\u00020\u00072\b\u0010$\u001a\u0004\u0018\u00010.H\u0080\b¢\u0006\u0004\b/\u00100\u001a\u0014\u00101\u001a\u00020\u0001*\u00020\u0007H\u0080\b¢\u0006\u0004\b1\u0010\u001b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00062"}, d2 = {"", "", "value", "fromIndex", "toIndex", "binarySearch", "([IIII)I", "Lokio/SegmentedByteString;", "pos", "segment", "(Lokio/SegmentedByteString;I)I", "Lkotlin/Function3;", "", "Lkotlin/n;", "action", "forEachSegment", "(Lokio/SegmentedByteString;Lsf/d;)V", "beginIndex", "endIndex", "(Lokio/SegmentedByteString;IILsf/d;)V", "Lokio/ByteString;", "commonSubstring", "(Lokio/SegmentedByteString;II)Lokio/ByteString;", "", "commonInternalGet", "(Lokio/SegmentedByteString;I)B", "commonGetSize", "(Lokio/SegmentedByteString;)I", "commonToByteArray", "(Lokio/SegmentedByteString;)[B", "Lokio/Buffer;", "buffer", "offset", "byteCount", "commonWrite", "(Lokio/SegmentedByteString;Lokio/Buffer;II)V", "other", "otherOffset", "", "commonRangeEquals", "(Lokio/SegmentedByteString;ILokio/ByteString;II)Z", "(Lokio/SegmentedByteString;I[BII)Z", "target", "targetOffset", "commonCopyInto", "(Lokio/SegmentedByteString;I[BII)V", "", "commonEquals", "(Lokio/SegmentedByteString;Ljava/lang/Object;)Z", "commonHashCode", "okio"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class SegmentedByteString {
    public static final int binarySearch(int[] iArr, int i9, int i10, int i11) {
        j.g(iArr, "<this>");
        int i12 = i11 - 1;
        while (i10 <= i12) {
            int i13 = (i10 + i12) >>> 1;
            int i14 = iArr[i13];
            if (i14 < i9) {
                i10 = i13 + 1;
            } else {
                if (i14 <= i9) {
                    return i13;
                }
                i12 = i13 - 1;
            }
        }
        return (-i10) - 1;
    }

    public static final void commonCopyInto(C0044SegmentedByteString c0044SegmentedByteString, int i9, byte[] target, int i10, int i11) {
        j.g(c0044SegmentedByteString, "<this>");
        j.g(target, "target");
        long j2 = i11;
        okio.SegmentedByteString.checkOffsetAndCount(c0044SegmentedByteString.size(), i9, j2);
        okio.SegmentedByteString.checkOffsetAndCount(target.length, i10, j2);
        int i12 = i11 + i9;
        int iSegment = segment(c0044SegmentedByteString, i9);
        while (i9 < i12) {
            int i13 = iSegment == 0 ? 0 : c0044SegmentedByteString.getDirectory()[iSegment - 1];
            int i14 = c0044SegmentedByteString.getDirectory()[iSegment] - i13;
            int i15 = c0044SegmentedByteString.getDirectory()[c0044SegmentedByteString.getSegments().length + iSegment];
            int iMin = Math.min(i12, i14 + i13) - i9;
            int i16 = (i9 - i13) + i15;
            k.L(c0044SegmentedByteString.getSegments()[iSegment], i10, target, i16, i16 + iMin);
            i10 += iMin;
            i9 += iMin;
            iSegment++;
        }
    }

    public static final boolean commonEquals(C0044SegmentedByteString c0044SegmentedByteString, Object obj) {
        j.g(c0044SegmentedByteString, "<this>");
        if (obj == c0044SegmentedByteString) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            if (byteString.size() == c0044SegmentedByteString.size() && c0044SegmentedByteString.rangeEquals(0, byteString, 0, c0044SegmentedByteString.size())) {
                return true;
            }
        }
        return false;
    }

    public static final int commonGetSize(C0044SegmentedByteString c0044SegmentedByteString) {
        j.g(c0044SegmentedByteString, "<this>");
        return c0044SegmentedByteString.getDirectory()[c0044SegmentedByteString.getSegments().length - 1];
    }

    public static final int commonHashCode(C0044SegmentedByteString c0044SegmentedByteString) {
        j.g(c0044SegmentedByteString, "<this>");
        int hashCode = c0044SegmentedByteString.getHashCode();
        if (hashCode != 0) {
            return hashCode;
        }
        int length = c0044SegmentedByteString.getSegments().length;
        int i9 = 0;
        int i10 = 1;
        int i11 = 0;
        while (i9 < length) {
            int i12 = c0044SegmentedByteString.getDirectory()[length + i9];
            int i13 = c0044SegmentedByteString.getDirectory()[i9];
            byte[] bArr = c0044SegmentedByteString.getSegments()[i9];
            int i14 = (i13 - i11) + i12;
            while (i12 < i14) {
                i10 = (i10 * 31) + bArr[i12];
                i12++;
            }
            i9++;
            i11 = i13;
        }
        c0044SegmentedByteString.setHashCode$okio(i10);
        return i10;
    }

    public static final byte commonInternalGet(C0044SegmentedByteString c0044SegmentedByteString, int i9) {
        j.g(c0044SegmentedByteString, "<this>");
        okio.SegmentedByteString.checkOffsetAndCount(c0044SegmentedByteString.getDirectory()[c0044SegmentedByteString.getSegments().length - 1], i9, 1L);
        int iSegment = segment(c0044SegmentedByteString, i9);
        return c0044SegmentedByteString.getSegments()[iSegment][(i9 - (iSegment == 0 ? 0 : c0044SegmentedByteString.getDirectory()[iSegment - 1])) + c0044SegmentedByteString.getDirectory()[c0044SegmentedByteString.getSegments().length + iSegment]];
    }

    public static final boolean commonRangeEquals(C0044SegmentedByteString c0044SegmentedByteString, int i9, ByteString other, int i10, int i11) {
        j.g(c0044SegmentedByteString, "<this>");
        j.g(other, "other");
        if (i9 < 0 || i9 > c0044SegmentedByteString.size() - i11) {
            return false;
        }
        int i12 = i11 + i9;
        int iSegment = segment(c0044SegmentedByteString, i9);
        while (i9 < i12) {
            int i13 = iSegment == 0 ? 0 : c0044SegmentedByteString.getDirectory()[iSegment - 1];
            int i14 = c0044SegmentedByteString.getDirectory()[iSegment] - i13;
            int i15 = c0044SegmentedByteString.getDirectory()[c0044SegmentedByteString.getSegments().length + iSegment];
            int iMin = Math.min(i12, i14 + i13) - i9;
            if (!other.rangeEquals(i10, c0044SegmentedByteString.getSegments()[iSegment], (i9 - i13) + i15, iMin)) {
                return false;
            }
            i10 += iMin;
            i9 += iMin;
            iSegment++;
        }
        return true;
    }

    public static final ByteString commonSubstring(C0044SegmentedByteString c0044SegmentedByteString, int i9, int i10) {
        j.g(c0044SegmentedByteString, "<this>");
        int iResolveDefaultParameter = okio.SegmentedByteString.resolveDefaultParameter(c0044SegmentedByteString, i10);
        if (i9 < 0) {
            throw new IllegalArgumentException(e.h(i9, "beginIndex=", " < 0").toString());
        }
        if (iResolveDefaultParameter > c0044SegmentedByteString.size()) {
            StringBuilder sbR = e.r(iResolveDefaultParameter, "endIndex=", " > length(");
            sbR.append(c0044SegmentedByteString.size());
            sbR.append(')');
            throw new IllegalArgumentException(sbR.toString().toString());
        }
        int i11 = iResolveDefaultParameter - i9;
        if (i11 < 0) {
            throw new IllegalArgumentException(e.g(iResolveDefaultParameter, "endIndex=", i9, " < beginIndex=").toString());
        }
        if (i9 == 0 && iResolveDefaultParameter == c0044SegmentedByteString.size()) {
            return c0044SegmentedByteString;
        }
        if (i9 == iResolveDefaultParameter) {
            return ByteString.EMPTY;
        }
        int iSegment = segment(c0044SegmentedByteString, i9);
        int iSegment2 = segment(c0044SegmentedByteString, iResolveDefaultParameter - 1);
        byte[][] bArr = (byte[][]) k.O(c0044SegmentedByteString.getSegments(), iSegment, iSegment2 + 1);
        int[] iArr = new int[bArr.length * 2];
        if (iSegment <= iSegment2) {
            int i12 = iSegment;
            int i13 = 0;
            while (true) {
                iArr[i13] = Math.min(c0044SegmentedByteString.getDirectory()[i12] - i9, i11);
                int i14 = i13 + 1;
                iArr[i13 + bArr.length] = c0044SegmentedByteString.getDirectory()[c0044SegmentedByteString.getSegments().length + i12];
                if (i12 == iSegment2) {
                    break;
                }
                i12++;
                i13 = i14;
            }
        }
        int i15 = iSegment != 0 ? c0044SegmentedByteString.getDirectory()[iSegment - 1] : 0;
        int length = bArr.length;
        iArr[length] = (i9 - i15) + iArr[length];
        return new C0044SegmentedByteString(bArr, iArr);
    }

    public static final byte[] commonToByteArray(C0044SegmentedByteString c0044SegmentedByteString) {
        j.g(c0044SegmentedByteString, "<this>");
        byte[] bArr = new byte[c0044SegmentedByteString.size()];
        int length = c0044SegmentedByteString.getSegments().length;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (i9 < length) {
            int i12 = c0044SegmentedByteString.getDirectory()[length + i9];
            int i13 = c0044SegmentedByteString.getDirectory()[i9];
            int i14 = i13 - i10;
            k.L(c0044SegmentedByteString.getSegments()[i9], i11, bArr, i12, i12 + i14);
            i11 += i14;
            i9++;
            i10 = i13;
        }
        return bArr;
    }

    public static final void commonWrite(C0044SegmentedByteString c0044SegmentedByteString, Buffer buffer, int i9, int i10) {
        j.g(c0044SegmentedByteString, "<this>");
        j.g(buffer, "buffer");
        int i11 = i9 + i10;
        int iSegment = segment(c0044SegmentedByteString, i9);
        while (i9 < i11) {
            int i12 = iSegment == 0 ? 0 : c0044SegmentedByteString.getDirectory()[iSegment - 1];
            int i13 = c0044SegmentedByteString.getDirectory()[iSegment] - i12;
            int i14 = c0044SegmentedByteString.getDirectory()[c0044SegmentedByteString.getSegments().length + iSegment];
            int iMin = Math.min(i11, i13 + i12) - i9;
            int i15 = (i9 - i12) + i14;
            Segment segment = new Segment(c0044SegmentedByteString.getSegments()[iSegment], i15, i15 + iMin, true, false);
            Segment segment2 = buffer.head;
            if (segment2 == null) {
                segment.prev = segment;
                segment.next = segment;
                buffer.head = segment;
            } else {
                j.d(segment2);
                Segment segment3 = segment2.prev;
                j.d(segment3);
                segment3.push(segment);
            }
            i9 += iMin;
            iSegment++;
        }
        buffer.setSize$okio(buffer.size() + ((long) i10));
    }

    public static final void forEachSegment(C0044SegmentedByteString c0044SegmentedByteString, d action) {
        j.g(c0044SegmentedByteString, "<this>");
        j.g(action, "action");
        int length = c0044SegmentedByteString.getSegments().length;
        int i9 = 0;
        int i10 = 0;
        while (i9 < length) {
            int i11 = c0044SegmentedByteString.getDirectory()[length + i9];
            int i12 = c0044SegmentedByteString.getDirectory()[i9];
            action.invoke(c0044SegmentedByteString.getSegments()[i9], Integer.valueOf(i11), Integer.valueOf(i12 - i10));
            i9++;
            i10 = i12;
        }
    }

    public static final int segment(C0044SegmentedByteString c0044SegmentedByteString, int i9) {
        j.g(c0044SegmentedByteString, "<this>");
        int iBinarySearch = binarySearch(c0044SegmentedByteString.getDirectory(), i9 + 1, 0, c0044SegmentedByteString.getSegments().length);
        return iBinarySearch >= 0 ? iBinarySearch : ~iBinarySearch;
    }

    private static final void forEachSegment(C0044SegmentedByteString c0044SegmentedByteString, int i9, int i10, d dVar) {
        int iSegment = segment(c0044SegmentedByteString, i9);
        while (i9 < i10) {
            int i11 = iSegment == 0 ? 0 : c0044SegmentedByteString.getDirectory()[iSegment - 1];
            int i12 = c0044SegmentedByteString.getDirectory()[iSegment] - i11;
            int i13 = c0044SegmentedByteString.getDirectory()[c0044SegmentedByteString.getSegments().length + iSegment];
            int iMin = Math.min(i10, i12 + i11) - i9;
            dVar.invoke(c0044SegmentedByteString.getSegments()[iSegment], Integer.valueOf((i9 - i11) + i13), Integer.valueOf(iMin));
            i9 += iMin;
            iSegment++;
        }
    }

    public static final boolean commonRangeEquals(C0044SegmentedByteString c0044SegmentedByteString, int i9, byte[] other, int i10, int i11) {
        j.g(c0044SegmentedByteString, "<this>");
        j.g(other, "other");
        if (i9 < 0 || i9 > c0044SegmentedByteString.size() - i11 || i10 < 0 || i10 > other.length - i11) {
            return false;
        }
        int i12 = i11 + i9;
        int iSegment = segment(c0044SegmentedByteString, i9);
        while (i9 < i12) {
            int i13 = iSegment == 0 ? 0 : c0044SegmentedByteString.getDirectory()[iSegment - 1];
            int i14 = c0044SegmentedByteString.getDirectory()[iSegment] - i13;
            int i15 = c0044SegmentedByteString.getDirectory()[c0044SegmentedByteString.getSegments().length + iSegment];
            int iMin = Math.min(i12, i14 + i13) - i9;
            if (!okio.SegmentedByteString.arrayRangeEquals(c0044SegmentedByteString.getSegments()[iSegment], (i9 - i13) + i15, other, i10, iMin)) {
                return false;
            }
            i10 += iMin;
            i9 += iMin;
            iSegment++;
        }
        return true;
    }
}
