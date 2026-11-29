package okio.internal;

import a0.c;
import ja.p;
import java.io.EOFException;
import ka.i;
import n.f;
import okhttp3.internal.connection.RealConnection;
import okio.ByteString;
import okio.C0005SegmentedByteString;
import okio.Options;
import okio.Segment;
import okio.SegmentPool;
import okio.SegmentedByteString;
import okio.Sink;
import okio.Source;
import okio.Utf8;
import okio._JvmPlatformKt;
import okio.a;
import org.apache.commons.compress.harmony.pack200.PackingOptions;
import org.apache.commons.compress.harmony.unpack200.IcTuple;
import x9.j;

/* JADX INFO: renamed from: okio.internal.-Buffer, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public final class Buffer {
    private static final byte[] HEX_DIGIT_BYTES = _JvmPlatformKt.asUtf8ToByteArray("0123456789abcdef");
    public static final long OVERFLOW_DIGIT_START = -7;
    public static final long OVERFLOW_ZONE = -922337203685477580L;
    public static final int SEGMENTING_THRESHOLD = 4096;

    public static final void commonClear(okio.Buffer buffer) throws EOFException {
        i.e(buffer, "<this>");
        buffer.skip(buffer.size());
    }

    public static final void commonClose(okio.Buffer.UnsafeCursor unsafeCursor) {
        i.e(unsafeCursor, "<this>");
        if (unsafeCursor.buffer == null) {
            throw new IllegalStateException("not attached to a buffer");
        }
        unsafeCursor.buffer = null;
        unsafeCursor.setSegment$okio(null);
        unsafeCursor.offset = -1L;
        unsafeCursor.data = null;
        unsafeCursor.start = -1;
        unsafeCursor.end = -1;
    }

    public static final long commonCompleteSegmentByteCount(okio.Buffer buffer) {
        i.e(buffer, "<this>");
        long size = buffer.size();
        if (size == 0) {
            return 0L;
        }
        Segment segment = buffer.head;
        i.b(segment);
        Segment segment2 = segment.prev;
        i.b(segment2);
        int i7 = segment2.limit;
        return (i7 >= 8192 || !segment2.owner) ? size : size - ((long) (i7 - segment2.pos));
    }

    public static final okio.Buffer commonCopy(okio.Buffer buffer) {
        i.e(buffer, "<this>");
        okio.Buffer buffer2 = new okio.Buffer();
        if (buffer.size() == 0) {
            return buffer2;
        }
        Segment segment = buffer.head;
        i.b(segment);
        Segment segmentSharedCopy = segment.sharedCopy();
        buffer2.head = segmentSharedCopy;
        segmentSharedCopy.prev = segmentSharedCopy;
        segmentSharedCopy.next = segmentSharedCopy;
        for (Segment segment2 = segment.next; segment2 != segment; segment2 = segment2.next) {
            Segment segment3 = segmentSharedCopy.prev;
            i.b(segment3);
            i.b(segment2);
            segment3.push(segment2.sharedCopy());
        }
        buffer2.setSize$okio(buffer.size());
        return buffer2;
    }

    public static final okio.Buffer commonCopyTo(okio.Buffer buffer, okio.Buffer buffer2, long j, long j3) {
        i.e(buffer, "<this>");
        i.e(buffer2, "out");
        long j4 = j;
        SegmentedByteString.checkOffsetAndCount(buffer.size(), j4, j3);
        if (j3 != 0) {
            buffer2.setSize$okio(buffer2.size() + j3);
            Segment segment = buffer.head;
            while (true) {
                i.b(segment);
                int i7 = segment.limit;
                int i10 = segment.pos;
                if (j4 < i7 - i10) {
                    break;
                }
                j4 -= (long) (i7 - i10);
                segment = segment.next;
            }
            Segment segment2 = segment;
            long j6 = j3;
            while (j6 > 0) {
                i.b(segment2);
                Segment segmentSharedCopy = segment2.sharedCopy();
                int i11 = segmentSharedCopy.pos + ((int) j4);
                segmentSharedCopy.pos = i11;
                segmentSharedCopy.limit = Math.min(i11 + ((int) j6), segmentSharedCopy.limit);
                Segment segment3 = buffer2.head;
                if (segment3 == null) {
                    segmentSharedCopy.prev = segmentSharedCopy;
                    segmentSharedCopy.next = segmentSharedCopy;
                    buffer2.head = segmentSharedCopy;
                } else {
                    i.b(segment3);
                    Segment segment4 = segment3.prev;
                    i.b(segment4);
                    segment4.push(segmentSharedCopy);
                }
                j6 -= (long) (segmentSharedCopy.limit - segmentSharedCopy.pos);
                segment2 = segment2.next;
                j4 = 0;
            }
        }
        return buffer;
    }

    public static final boolean commonEquals(okio.Buffer buffer, Object obj) {
        i.e(buffer, "<this>");
        if (buffer == obj) {
            return true;
        }
        if (!(obj instanceof okio.Buffer)) {
            return false;
        }
        okio.Buffer buffer2 = (okio.Buffer) obj;
        if (buffer.size() != buffer2.size()) {
            return false;
        }
        if (buffer.size() == 0) {
            return true;
        }
        Segment segment = buffer.head;
        i.b(segment);
        Segment segment2 = buffer2.head;
        i.b(segment2);
        int i7 = segment.pos;
        int i10 = segment2.pos;
        long j = 0;
        while (j < buffer.size()) {
            long jMin = Math.min(segment.limit - i7, segment2.limit - i10);
            long j3 = 0;
            while (j3 < jMin) {
                int i11 = i7 + 1;
                int i12 = i10 + 1;
                if (segment.data[i7] != segment2.data[i10]) {
                    return false;
                }
                j3++;
                i7 = i11;
                i10 = i12;
            }
            if (i7 == segment.limit) {
                segment = segment.next;
                i.b(segment);
                i7 = segment.pos;
            }
            if (i10 == segment2.limit) {
                segment2 = segment2.next;
                i.b(segment2);
                i10 = segment2.pos;
            }
            j += jMin;
        }
        return true;
    }

    public static final long commonExpandBuffer(okio.Buffer.UnsafeCursor unsafeCursor, int i7) {
        i.e(unsafeCursor, "<this>");
        if (i7 <= 0) {
            throw new IllegalArgumentException(a.f(i7, "minByteCount <= 0: ").toString());
        }
        if (i7 > 8192) {
            throw new IllegalArgumentException(a.f(i7, "minByteCount > Segment.SIZE: ").toString());
        }
        okio.Buffer buffer = unsafeCursor.buffer;
        if (buffer == null) {
            throw new IllegalStateException("not attached to a buffer");
        }
        if (!unsafeCursor.readWrite) {
            throw new IllegalStateException("expandBuffer() only permitted for read/write buffers");
        }
        long size = buffer.size();
        Segment segmentWritableSegment$okio = buffer.writableSegment$okio(i7);
        int i10 = 8192 - segmentWritableSegment$okio.limit;
        segmentWritableSegment$okio.limit = 8192;
        long j = i10;
        buffer.setSize$okio(size + j);
        unsafeCursor.setSegment$okio(segmentWritableSegment$okio);
        unsafeCursor.offset = size;
        unsafeCursor.data = segmentWritableSegment$okio.data;
        unsafeCursor.start = 8192 - i10;
        unsafeCursor.end = 8192;
        return j;
    }

    public static final byte commonGet(okio.Buffer buffer, long j) {
        i.e(buffer, "<this>");
        SegmentedByteString.checkOffsetAndCount(buffer.size(), j, 1L);
        Segment segment = buffer.head;
        if (segment == null) {
            i.b(null);
            throw null;
        }
        if (buffer.size() - j < j) {
            long size = buffer.size();
            while (size > j) {
                segment = segment.prev;
                i.b(segment);
                size -= (long) (segment.limit - segment.pos);
            }
            return segment.data[(int) ((((long) segment.pos) + j) - size)];
        }
        long j3 = 0;
        while (true) {
            int i7 = segment.limit;
            int i10 = segment.pos;
            long j4 = ((long) (i7 - i10)) + j3;
            if (j4 > j) {
                return segment.data[(int) ((((long) i10) + j) - j3)];
            }
            segment = segment.next;
            i.b(segment);
            j3 = j4;
        }
    }

    public static final int commonHashCode(okio.Buffer buffer) {
        i.e(buffer, "<this>");
        Segment segment = buffer.head;
        if (segment == null) {
            return 0;
        }
        int i7 = 1;
        do {
            int i10 = segment.limit;
            for (int i11 = segment.pos; i11 < i10; i11++) {
                i7 = (i7 * 31) + segment.data[i11];
            }
            segment = segment.next;
            i.b(segment);
        } while (segment != buffer.head);
        return i7;
    }

    public static final long commonIndexOf(okio.Buffer buffer, byte b10, long j, long j3) {
        Segment segment;
        int i7;
        i.e(buffer, "<this>");
        long size = 0;
        if (0 > j || j > j3) {
            throw new IllegalArgumentException(("size=" + buffer.size() + " fromIndex=" + j + " toIndex=" + j3).toString());
        }
        if (j3 > buffer.size()) {
            j3 = buffer.size();
        }
        if (j == j3 || (segment = buffer.head) == null) {
            return -1L;
        }
        if (buffer.size() - j < j) {
            size = buffer.size();
            while (size > j) {
                segment = segment.prev;
                i.b(segment);
                size -= (long) (segment.limit - segment.pos);
            }
            while (size < j3) {
                byte[] bArr = segment.data;
                int iMin = (int) Math.min(segment.limit, (((long) segment.pos) + j3) - size);
                i7 = (int) ((((long) segment.pos) + j) - size);
                while (i7 < iMin) {
                    if (bArr[i7] != b10) {
                        i7++;
                    }
                }
                size += (long) (segment.limit - segment.pos);
                segment = segment.next;
                i.b(segment);
                j = size;
            }
            return -1L;
        }
        while (true) {
            long j4 = ((long) (segment.limit - segment.pos)) + size;
            if (j4 > j) {
                break;
            }
            segment = segment.next;
            i.b(segment);
            size = j4;
        }
        while (size < j3) {
            byte[] bArr2 = segment.data;
            int iMin2 = (int) Math.min(segment.limit, (((long) segment.pos) + j3) - size);
            i7 = (int) ((((long) segment.pos) + j) - size);
            while (i7 < iMin2) {
                if (bArr2[i7] != b10) {
                    i7++;
                }
            }
            size += (long) (segment.limit - segment.pos);
            segment = segment.next;
            i.b(segment);
            j = size;
        }
        return -1L;
        return ((long) (i7 - segment.pos)) + size;
    }

    public static final long commonIndexOfElement(okio.Buffer buffer, ByteString byteString, long j) {
        int i7;
        int i10;
        i.e(buffer, "<this>");
        i.e(byteString, "targetBytes");
        long size = 0;
        if (j < 0) {
            throw new IllegalArgumentException(a.j("fromIndex < 0: ", j).toString());
        }
        Segment segment = buffer.head;
        if (segment == null) {
            return -1L;
        }
        if (buffer.size() - j < j) {
            size = buffer.size();
            while (size > j) {
                segment = segment.prev;
                i.b(segment);
                size -= (long) (segment.limit - segment.pos);
            }
            if (byteString.size() == 2) {
                byte b10 = byteString.getByte(0);
                byte b11 = byteString.getByte(1);
                while (size < buffer.size()) {
                    byte[] bArr = segment.data;
                    i7 = (int) ((((long) segment.pos) + j) - size);
                    int i11 = segment.limit;
                    while (true) {
                        if (i7 >= i11) {
                            size += (long) (segment.limit - segment.pos);
                            segment = segment.next;
                            i.b(segment);
                            j = size;
                        } else {
                            byte b12 = bArr[i7];
                            if (b12 == b10 || b12 == b11) {
                                i10 = segment.pos;
                            } else {
                                i7++;
                            }
                        }
                    }
                }
            } else {
                byte[] bArrInternalArray$okio = byteString.internalArray$okio();
                while (size < buffer.size()) {
                    byte[] bArr2 = segment.data;
                    i7 = (int) ((((long) segment.pos) + j) - size);
                    int i12 = segment.limit;
                    while (true) {
                        if (i7 < i12) {
                            byte b13 = bArr2[i7];
                            int length = bArrInternalArray$okio.length;
                            int i13 = 0;
                            while (true) {
                                if (i13 >= length) {
                                    i7++;
                                } else if (b13 == bArrInternalArray$okio[i13]) {
                                    i10 = segment.pos;
                                } else {
                                    i13++;
                                }
                            }
                        } else {
                            size += (long) (segment.limit - segment.pos);
                            segment = segment.next;
                            i.b(segment);
                            j = size;
                        }
                    }
                }
            }
            return -1L;
        }
        while (true) {
            long j3 = ((long) (segment.limit - segment.pos)) + size;
            if (j3 > j) {
                break;
            }
            segment = segment.next;
            i.b(segment);
            size = j3;
        }
        if (byteString.size() == 2) {
            byte b14 = byteString.getByte(0);
            byte b15 = byteString.getByte(1);
            while (size < buffer.size()) {
                byte[] bArr3 = segment.data;
                i7 = (int) ((((long) segment.pos) + j) - size);
                int i14 = segment.limit;
                while (true) {
                    if (i7 >= i14) {
                        size += (long) (segment.limit - segment.pos);
                        segment = segment.next;
                        i.b(segment);
                        j = size;
                    } else {
                        byte b16 = bArr3[i7];
                        if (b16 == b14 || b16 == b15) {
                            i10 = segment.pos;
                        } else {
                            i7++;
                        }
                    }
                }
            }
        } else {
            byte[] bArrInternalArray$okio2 = byteString.internalArray$okio();
            while (size < buffer.size()) {
                byte[] bArr4 = segment.data;
                i7 = (int) ((((long) segment.pos) + j) - size);
                int i15 = segment.limit;
                while (true) {
                    if (i7 < i15) {
                        byte b17 = bArr4[i7];
                        int length2 = bArrInternalArray$okio2.length;
                        int i16 = 0;
                        while (true) {
                            if (i16 >= length2) {
                                i7++;
                            } else if (b17 == bArrInternalArray$okio2[i16]) {
                                i10 = segment.pos;
                            } else {
                                i16++;
                            }
                        }
                    } else {
                        size += (long) (segment.limit - segment.pos);
                        segment = segment.next;
                        i.b(segment);
                        j = size;
                    }
                }
            }
        }
        return -1L;
        return ((long) (i7 - i10)) + size;
    }

    public static final int commonNext(okio.Buffer.UnsafeCursor unsafeCursor) {
        i.e(unsafeCursor, "<this>");
        long j = unsafeCursor.offset;
        okio.Buffer buffer = unsafeCursor.buffer;
        i.b(buffer);
        if (j == buffer.size()) {
            throw new IllegalStateException("no more bytes");
        }
        long j3 = unsafeCursor.offset;
        return unsafeCursor.seek(j3 == -1 ? 0L : j3 + ((long) (unsafeCursor.end - unsafeCursor.start)));
    }

    public static final boolean commonRangeEquals(okio.Buffer buffer, long j, ByteString byteString, int i7, int i10) {
        i.e(buffer, "<this>");
        i.e(byteString, "bytes");
        if (j < 0 || i7 < 0 || i10 < 0 || buffer.size() - j < i10 || byteString.size() - i7 < i10) {
            return false;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            if (buffer.getByte(((long) i11) + j) != byteString.getByte(i7 + i11)) {
                return false;
            }
        }
        return true;
    }

    public static final int commonRead(okio.Buffer buffer, byte[] bArr) {
        i.e(buffer, "<this>");
        i.e(bArr, "sink");
        return buffer.read(bArr, 0, bArr.length);
    }

    public static final long commonReadAll(okio.Buffer buffer, Sink sink) {
        i.e(buffer, "<this>");
        i.e(sink, "sink");
        long size = buffer.size();
        if (size > 0) {
            sink.write(buffer, size);
        }
        return size;
    }

    public static final okio.Buffer.UnsafeCursor commonReadAndWriteUnsafe(okio.Buffer buffer, okio.Buffer.UnsafeCursor unsafeCursor) {
        i.e(buffer, "<this>");
        i.e(unsafeCursor, "unsafeCursor");
        okio.Buffer.UnsafeCursor unsafeCursorResolveDefaultParameter = SegmentedByteString.resolveDefaultParameter(unsafeCursor);
        if (unsafeCursorResolveDefaultParameter.buffer != null) {
            throw new IllegalStateException("already attached to a buffer");
        }
        unsafeCursorResolveDefaultParameter.buffer = buffer;
        unsafeCursorResolveDefaultParameter.readWrite = true;
        return unsafeCursorResolveDefaultParameter;
    }

    public static final byte commonReadByte(okio.Buffer buffer) throws EOFException {
        i.e(buffer, "<this>");
        if (buffer.size() == 0) {
            throw new EOFException();
        }
        Segment segment = buffer.head;
        i.b(segment);
        int i7 = segment.pos;
        int i10 = segment.limit;
        int i11 = i7 + 1;
        byte b10 = segment.data[i7];
        buffer.setSize$okio(buffer.size() - 1);
        if (i11 != i10) {
            segment.pos = i11;
            return b10;
        }
        buffer.head = segment.pop();
        SegmentPool.recycle(segment);
        return b10;
    }

    public static final byte[] commonReadByteArray(okio.Buffer buffer) {
        i.e(buffer, "<this>");
        return buffer.readByteArray(buffer.size());
    }

    public static final ByteString commonReadByteString(okio.Buffer buffer) {
        i.e(buffer, "<this>");
        return buffer.readByteString(buffer.size());
    }

    public static final long commonReadDecimalLong(okio.Buffer buffer) throws EOFException {
        long j;
        byte b10;
        i.e(buffer, "<this>");
        long j3 = 0;
        if (buffer.size() == 0) {
            throw new EOFException();
        }
        int i7 = 0;
        boolean z10 = false;
        long j4 = 0;
        long j6 = -7;
        boolean z11 = false;
        loop0: while (true) {
            Segment segment = buffer.head;
            i.b(segment);
            byte[] bArr = segment.data;
            int i10 = segment.pos;
            int i11 = segment.limit;
            while (true) {
                if (i10 >= i11) {
                    j = j3;
                    break;
                }
                b10 = bArr[i10];
                if (b10 >= 48 && b10 <= 57) {
                    int i12 = 48 - b10;
                    if (j4 < OVERFLOW_ZONE) {
                        break loop0;
                    }
                    j = j3;
                    if (j4 == OVERFLOW_ZONE && i12 < j6) {
                        break loop0;
                    }
                    j4 = (j4 * 10) + ((long) i12);
                } else {
                    j = j3;
                    if (b10 != 45 || i7 != 0) {
                        z11 = true;
                        break;
                    }
                    j6--;
                    z10 = true;
                }
                i10++;
                i7++;
                j3 = j;
            }
            if (i10 == i11) {
                buffer.head = segment.pop();
                SegmentPool.recycle(segment);
            } else {
                segment.pos = i10;
            }
            if (z11 || buffer.head == null) {
                buffer.setSize$okio(buffer.size() - ((long) i7));
                if (i7 >= (z10 ? 2 : 1)) {
                    return z10 ? j4 : -j4;
                }
                if (buffer.size() == j) {
                    throw new EOFException();
                }
                StringBuilder sbB = f.b(z10 ? "Expected a digit" : "Expected a digit or '-'", " but was 0x");
                sbB.append(SegmentedByteString.toHexString(buffer.getByte(j)));
                throw new NumberFormatException(sbB.toString());
            }
            j3 = j;
        }
        okio.Buffer bufferWriteByte = new okio.Buffer().writeDecimalLong(j4).writeByte((int) b10);
        if (!z10) {
            bufferWriteByte.readByte();
        }
        throw new NumberFormatException("Number too large: " + bufferWriteByte.readUtf8());
    }

    public static final void commonReadFully(okio.Buffer buffer, byte[] bArr) throws EOFException {
        i.e(buffer, "<this>");
        i.e(bArr, "sink");
        int i7 = 0;
        while (i7 < bArr.length) {
            int i10 = buffer.read(bArr, i7, bArr.length - i7);
            if (i10 == -1) {
                throw new EOFException();
            }
            i7 += i10;
        }
    }

    public static final long commonReadHexadecimalUnsignedLong(okio.Buffer buffer) throws EOFException {
        int i7;
        i.e(buffer, "<this>");
        if (buffer.size() == 0) {
            throw new EOFException();
        }
        int i10 = 0;
        boolean z10 = false;
        long j = 0;
        do {
            Segment segment = buffer.head;
            i.b(segment);
            byte[] bArr = segment.data;
            int i11 = segment.pos;
            int i12 = segment.limit;
            while (i11 < i12) {
                byte b10 = bArr[i11];
                if (b10 >= 48 && b10 <= 57) {
                    i7 = b10 - 48;
                } else if (b10 >= 97 && b10 <= 102) {
                    i7 = b10 - 87;
                } else {
                    if (b10 < 65 || b10 > 70) {
                        if (i10 != 0) {
                            z10 = true;
                            break;
                        }
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + SegmentedByteString.toHexString(b10));
                    }
                    i7 = b10 - 55;
                }
                if (((-1152921504606846976L) & j) != 0) {
                    throw new NumberFormatException("Number too large: " + new okio.Buffer().writeHexadecimalUnsignedLong(j).writeByte((int) b10).readUtf8());
                }
                j = (j << 4) | ((long) i7);
                i11++;
                i10++;
            }
            if (i11 == i12) {
                buffer.head = segment.pop();
                SegmentPool.recycle(segment);
            } else {
                segment.pos = i11;
            }
            if (z10) {
                break;
            }
        } while (buffer.head != null);
        buffer.setSize$okio(buffer.size() - ((long) i10));
        return j;
    }

    public static final int commonReadInt(okio.Buffer buffer) throws EOFException {
        i.e(buffer, "<this>");
        if (buffer.size() < 4) {
            throw new EOFException();
        }
        Segment segment = buffer.head;
        i.b(segment);
        int i7 = segment.pos;
        int i10 = segment.limit;
        if (i10 - i7 < 4) {
            return (buffer.readByte() & 255) | ((buffer.readByte() & 255) << 24) | ((buffer.readByte() & 255) << 16) | ((buffer.readByte() & 255) << 8);
        }
        byte[] bArr = segment.data;
        int i11 = i7 + 3;
        int i12 = ((bArr[i7 + 1] & 255) << 16) | ((bArr[i7] & 255) << 24) | ((bArr[i7 + 2] & 255) << 8);
        int i13 = i7 + 4;
        int i14 = (bArr[i11] & 255) | i12;
        buffer.setSize$okio(buffer.size() - 4);
        if (i13 != i10) {
            segment.pos = i13;
            return i14;
        }
        buffer.head = segment.pop();
        SegmentPool.recycle(segment);
        return i14;
    }

    public static final long commonReadLong(okio.Buffer buffer) throws EOFException {
        i.e(buffer, "<this>");
        if (buffer.size() < 8) {
            throw new EOFException();
        }
        Segment segment = buffer.head;
        i.b(segment);
        int i7 = segment.pos;
        int i10 = segment.limit;
        if (i10 - i7 < 8) {
            return ((((long) buffer.readInt()) & 4294967295L) << 32) | (4294967295L & ((long) buffer.readInt()));
        }
        byte[] bArr = segment.data;
        int i11 = i7 + 7;
        long j = ((((long) bArr[i7]) & 255) << 56) | ((((long) bArr[i7 + 1]) & 255) << 48) | ((((long) bArr[i7 + 2]) & 255) << 40) | ((((long) bArr[i7 + 3]) & 255) << 32) | ((((long) bArr[i7 + 4]) & 255) << 24) | ((((long) bArr[i7 + 5]) & 255) << 16) | ((((long) bArr[i7 + 6]) & 255) << 8);
        int i12 = i7 + 8;
        long j3 = j | (((long) bArr[i11]) & 255);
        buffer.setSize$okio(buffer.size() - 8);
        if (i12 != i10) {
            segment.pos = i12;
            return j3;
        }
        buffer.head = segment.pop();
        SegmentPool.recycle(segment);
        return j3;
    }

    public static final short commonReadShort(okio.Buffer buffer) throws EOFException {
        i.e(buffer, "<this>");
        if (buffer.size() < 2) {
            throw new EOFException();
        }
        Segment segment = buffer.head;
        i.b(segment);
        int i7 = segment.pos;
        int i10 = segment.limit;
        if (i10 - i7 < 2) {
            return (short) ((buffer.readByte() & 255) | ((buffer.readByte() & 255) << 8));
        }
        byte[] bArr = segment.data;
        int i11 = i7 + 1;
        int i12 = (bArr[i7] & 255) << 8;
        int i13 = i7 + 2;
        int i14 = (bArr[i11] & 255) | i12;
        buffer.setSize$okio(buffer.size() - 2);
        if (i13 == i10) {
            buffer.head = segment.pop();
            SegmentPool.recycle(segment);
        } else {
            segment.pos = i13;
        }
        return (short) i14;
    }

    public static final okio.Buffer.UnsafeCursor commonReadUnsafe(okio.Buffer buffer, okio.Buffer.UnsafeCursor unsafeCursor) {
        i.e(buffer, "<this>");
        i.e(unsafeCursor, "unsafeCursor");
        okio.Buffer.UnsafeCursor unsafeCursorResolveDefaultParameter = SegmentedByteString.resolveDefaultParameter(unsafeCursor);
        if (unsafeCursorResolveDefaultParameter.buffer != null) {
            throw new IllegalStateException("already attached to a buffer");
        }
        unsafeCursorResolveDefaultParameter.buffer = buffer;
        unsafeCursorResolveDefaultParameter.readWrite = false;
        return unsafeCursorResolveDefaultParameter;
    }

    public static final String commonReadUtf8(okio.Buffer buffer, long j) throws EOFException {
        i.e(buffer, "<this>");
        if (j < 0 || j > 2147483647L) {
            throw new IllegalArgumentException(a.j("byteCount: ", j).toString());
        }
        if (buffer.size() < j) {
            throw new EOFException();
        }
        if (j == 0) {
            return "";
        }
        Segment segment = buffer.head;
        i.b(segment);
        int i7 = segment.pos;
        if (((long) i7) + j > segment.limit) {
            return _Utf8Kt.commonToUtf8String$default(buffer.readByteArray(j), 0, 0, 3, null);
        }
        int i10 = (int) j;
        String strCommonToUtf8String = _Utf8Kt.commonToUtf8String(segment.data, i7, i7 + i10);
        segment.pos += i10;
        buffer.setSize$okio(buffer.size() - j);
        if (segment.pos == segment.limit) {
            buffer.head = segment.pop();
            SegmentPool.recycle(segment);
        }
        return strCommonToUtf8String;
    }

    public static final int commonReadUtf8CodePoint(okio.Buffer buffer) throws EOFException {
        int i7;
        int i10;
        int i11;
        i.e(buffer, "<this>");
        if (buffer.size() == 0) {
            throw new EOFException();
        }
        byte b10 = buffer.getByte(0L);
        if ((b10 & 128) == 0) {
            i7 = b10 & 127;
            i11 = 0;
            i10 = 1;
        } else if ((b10 & 224) == 192) {
            i7 = b10 & 31;
            i10 = 2;
            i11 = 128;
        } else if ((b10 & 240) == 224) {
            i7 = b10 & 15;
            i10 = 3;
            i11 = 2048;
        } else {
            if ((b10 & 248) != 240) {
                buffer.skip(1L);
                return Utf8.REPLACEMENT_CODE_POINT;
            }
            i7 = b10 & 7;
            i10 = 4;
            i11 = IcTuple.NESTED_CLASS_FLAG;
        }
        long j = i10;
        if (buffer.size() < j) {
            StringBuilder sbS = c.s("size < ", i10, ": ");
            sbS.append(buffer.size());
            sbS.append(" (to read code point prefixed 0x");
            sbS.append(SegmentedByteString.toHexString(b10));
            sbS.append(')');
            throw new EOFException(sbS.toString());
        }
        for (int i12 = 1; i12 < i10; i12++) {
            long j3 = i12;
            byte b11 = buffer.getByte(j3);
            if ((b11 & 192) != 128) {
                buffer.skip(j3);
                return Utf8.REPLACEMENT_CODE_POINT;
            }
            i7 = (i7 << 6) | (b11 & Utf8.REPLACEMENT_BYTE);
        }
        buffer.skip(j);
        if (i7 > 1114111) {
            return Utf8.REPLACEMENT_CODE_POINT;
        }
        return ((55296 > i7 || i7 >= 57344) && i7 >= i11) ? i7 : Utf8.REPLACEMENT_CODE_POINT;
    }

    public static final String commonReadUtf8Line(okio.Buffer buffer) {
        i.e(buffer, "<this>");
        long jIndexOf = buffer.indexOf((byte) 10);
        if (jIndexOf != -1) {
            return readUtf8Line(buffer, jIndexOf);
        }
        if (buffer.size() != 0) {
            return buffer.readUtf8(buffer.size());
        }
        return null;
    }

    public static final String commonReadUtf8LineStrict(okio.Buffer buffer, long j) throws EOFException {
        i.e(buffer, "<this>");
        if (j < 0) {
            throw new IllegalArgumentException(a.j("limit < 0: ", j).toString());
        }
        long j3 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
        long jIndexOf = buffer.indexOf((byte) 10, 0L, j3);
        if (jIndexOf != -1) {
            return readUtf8Line(buffer, jIndexOf);
        }
        if (j3 < buffer.size() && buffer.getByte(j3 - 1) == 13 && buffer.getByte(j3) == 10) {
            return readUtf8Line(buffer, j3);
        }
        okio.Buffer buffer2 = new okio.Buffer();
        buffer.copyTo(buffer2, 0L, Math.min(32, buffer.size()));
        throw new EOFException("\\n not found: limit=" + Math.min(buffer.size(), j) + " content=" + buffer2.readByteString().hex() + (char) 8230);
    }

    public static final long commonResizeBuffer(okio.Buffer.UnsafeCursor unsafeCursor, long j) {
        i.e(unsafeCursor, "<this>");
        okio.Buffer buffer = unsafeCursor.buffer;
        if (buffer == null) {
            throw new IllegalStateException("not attached to a buffer");
        }
        if (!unsafeCursor.readWrite) {
            throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers");
        }
        long size = buffer.size();
        if (j <= size) {
            if (j < 0) {
                throw new IllegalArgumentException(a.j("newSize < 0: ", j).toString());
            }
            long j3 = size - j;
            while (j3 > 0) {
                Segment segment = buffer.head;
                i.b(segment);
                Segment segment2 = segment.prev;
                i.b(segment2);
                int i7 = segment2.limit;
                long j4 = i7 - segment2.pos;
                if (j4 > j3) {
                    segment2.limit = i7 - ((int) j3);
                    break;
                }
                buffer.head = segment2.pop();
                SegmentPool.recycle(segment2);
                j3 -= j4;
            }
            unsafeCursor.setSegment$okio(null);
            unsafeCursor.offset = j;
            unsafeCursor.data = null;
            unsafeCursor.start = -1;
            unsafeCursor.end = -1;
        } else if (j > size) {
            long j6 = j - size;
            boolean z10 = true;
            while (j6 > 0) {
                Segment segmentWritableSegment$okio = buffer.writableSegment$okio(1);
                int iMin = (int) Math.min(j6, 8192 - segmentWritableSegment$okio.limit);
                segmentWritableSegment$okio.limit += iMin;
                j6 -= (long) iMin;
                if (z10) {
                    unsafeCursor.setSegment$okio(segmentWritableSegment$okio);
                    unsafeCursor.offset = size;
                    unsafeCursor.data = segmentWritableSegment$okio.data;
                    int i10 = segmentWritableSegment$okio.limit;
                    unsafeCursor.start = i10 - iMin;
                    unsafeCursor.end = i10;
                    z10 = false;
                }
            }
        }
        buffer.setSize$okio(j);
        return size;
    }

    public static final int commonSeek(okio.Buffer.UnsafeCursor unsafeCursor, long j) {
        Segment segmentPush;
        i.e(unsafeCursor, "<this>");
        okio.Buffer buffer = unsafeCursor.buffer;
        if (buffer == null) {
            throw new IllegalStateException("not attached to a buffer");
        }
        if (j < -1 || j > buffer.size()) {
            throw new ArrayIndexOutOfBoundsException("offset=" + j + " > size=" + buffer.size());
        }
        if (j == -1 || j == buffer.size()) {
            unsafeCursor.setSegment$okio(null);
            unsafeCursor.offset = j;
            unsafeCursor.data = null;
            unsafeCursor.start = -1;
            unsafeCursor.end = -1;
            return -1;
        }
        long size = buffer.size();
        Segment segment$okio = buffer.head;
        long j3 = 0;
        if (unsafeCursor.getSegment$okio() != null) {
            long j4 = unsafeCursor.offset;
            int i7 = unsafeCursor.start;
            Segment segment$okio2 = unsafeCursor.getSegment$okio();
            i.b(segment$okio2);
            long j6 = j4 - ((long) (i7 - segment$okio2.pos));
            if (j6 > j) {
                segmentPush = segment$okio;
                segment$okio = unsafeCursor.getSegment$okio();
                size = j6;
            } else {
                segmentPush = unsafeCursor.getSegment$okio();
                j3 = j6;
            }
        } else {
            segmentPush = segment$okio;
        }
        if (size - j > j - j3) {
            while (true) {
                i.b(segmentPush);
                int i10 = segmentPush.limit;
                int i11 = segmentPush.pos;
                if (j < ((long) (i10 - i11)) + j3) {
                    break;
                }
                j3 += (long) (i10 - i11);
                segmentPush = segmentPush.next;
            }
        } else {
            while (size > j) {
                i.b(segment$okio);
                segment$okio = segment$okio.prev;
                i.b(segment$okio);
                size -= (long) (segment$okio.limit - segment$okio.pos);
            }
            j3 = size;
            segmentPush = segment$okio;
        }
        if (unsafeCursor.readWrite) {
            i.b(segmentPush);
            if (segmentPush.shared) {
                Segment segmentUnsharedCopy = segmentPush.unsharedCopy();
                if (buffer.head == segmentPush) {
                    buffer.head = segmentUnsharedCopy;
                }
                segmentPush = segmentPush.push(segmentUnsharedCopy);
                Segment segment = segmentPush.prev;
                i.b(segment);
                segment.pop();
            }
        }
        unsafeCursor.setSegment$okio(segmentPush);
        unsafeCursor.offset = j;
        i.b(segmentPush);
        unsafeCursor.data = segmentPush.data;
        int i12 = segmentPush.pos + ((int) (j - j3));
        unsafeCursor.start = i12;
        int i13 = segmentPush.limit;
        unsafeCursor.end = i13;
        return i13 - i12;
    }

    public static final int commonSelect(okio.Buffer buffer, Options options) throws EOFException {
        i.e(buffer, "<this>");
        i.e(options, "options");
        int iSelectPrefix$default = selectPrefix$default(buffer, options, false, 2, null);
        if (iSelectPrefix$default == -1) {
            return -1;
        }
        buffer.skip(options.getByteStrings$okio()[iSelectPrefix$default].size());
        return iSelectPrefix$default;
    }

    public static final void commonSkip(okio.Buffer buffer, long j) throws EOFException {
        i.e(buffer, "<this>");
        while (j > 0) {
            Segment segment = buffer.head;
            if (segment == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j, segment.limit - segment.pos);
            long j3 = iMin;
            buffer.setSize$okio(buffer.size() - j3);
            j -= j3;
            int i7 = segment.pos + iMin;
            segment.pos = i7;
            if (i7 == segment.limit) {
                buffer.head = segment.pop();
                SegmentPool.recycle(segment);
            }
        }
    }

    public static final ByteString commonSnapshot(okio.Buffer buffer) {
        i.e(buffer, "<this>");
        if (buffer.size() <= 2147483647L) {
            return buffer.snapshot((int) buffer.size());
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + buffer.size()).toString());
    }

    public static final Segment commonWritableSegment(okio.Buffer buffer, int i7) {
        i.e(buffer, "<this>");
        if (i7 < 1 || i7 > 8192) {
            throw new IllegalArgumentException("unexpected capacity");
        }
        Segment segment = buffer.head;
        if (segment != null) {
            i.b(segment);
            Segment segment2 = segment.prev;
            i.b(segment2);
            return (segment2.limit + i7 > 8192 || !segment2.owner) ? segment2.push(SegmentPool.take()) : segment2;
        }
        Segment segmentTake = SegmentPool.take();
        buffer.head = segmentTake;
        segmentTake.prev = segmentTake;
        segmentTake.next = segmentTake;
        return segmentTake;
    }

    public static final okio.Buffer commonWrite(okio.Buffer buffer, ByteString byteString, int i7, int i10) {
        i.e(buffer, "<this>");
        i.e(byteString, "byteString");
        byteString.write$okio(buffer, i7, i10);
        return buffer;
    }

    public static /* synthetic */ okio.Buffer commonWrite$default(okio.Buffer buffer, ByteString byteString, int i7, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i7 = 0;
        }
        if ((i11 & 4) != 0) {
            i10 = byteString.size();
        }
        i.e(buffer, "<this>");
        i.e(byteString, "byteString");
        byteString.write$okio(buffer, i7, i10);
        return buffer;
    }

    public static final long commonWriteAll(okio.Buffer buffer, Source source) {
        i.e(buffer, "<this>");
        i.e(source, "source");
        long j = 0;
        while (true) {
            long j3 = source.read(buffer, 8192L);
            if (j3 == -1) {
                return j;
            }
            j += j3;
        }
    }

    public static final okio.Buffer commonWriteByte(okio.Buffer buffer, int i7) {
        i.e(buffer, "<this>");
        Segment segmentWritableSegment$okio = buffer.writableSegment$okio(1);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i10 = segmentWritableSegment$okio.limit;
        segmentWritableSegment$okio.limit = i10 + 1;
        bArr[i10] = (byte) i7;
        buffer.setSize$okio(buffer.size() + 1);
        return buffer;
    }

    public static final okio.Buffer commonWriteDecimalLong(okio.Buffer buffer, long j) {
        boolean z10;
        i.e(buffer, "<this>");
        if (j == 0) {
            return buffer.writeByte(48);
        }
        int i7 = 1;
        if (j < 0) {
            j = -j;
            if (j < 0) {
                return buffer.writeUtf8("-9223372036854775808");
            }
            z10 = true;
        } else {
            z10 = false;
        }
        if (j < 100000000) {
            if (j < com.heytap.mcssdk.constant.a.f5014q) {
                if (j >= 100) {
                    i7 = j < 1000 ? 3 : 4;
                } else if (j >= 10) {
                    i7 = 2;
                }
            } else if (j < PackingOptions.SEGMENT_LIMIT) {
                i7 = j < 100000 ? 5 : 6;
            } else {
                i7 = j < 10000000 ? 7 : 8;
            }
        } else if (j < 1000000000000L) {
            if (j < RealConnection.IDLE_CONNECTION_HEALTHY_NS) {
                i7 = j < 1000000000 ? 9 : 10;
            } else {
                i7 = j < 100000000000L ? 11 : 12;
            }
        } else if (j < 1000000000000000L) {
            if (j < 10000000000000L) {
                i7 = 13;
            } else {
                i7 = j < 100000000000000L ? 14 : 15;
            }
        } else if (j < 100000000000000000L) {
            i7 = j < 10000000000000000L ? 16 : 17;
        } else {
            i7 = j < 1000000000000000000L ? 18 : 19;
        }
        if (z10) {
            i7++;
        }
        Segment segmentWritableSegment$okio = buffer.writableSegment$okio(i7);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i10 = segmentWritableSegment$okio.limit + i7;
        while (j != 0) {
            long j3 = 10;
            i10--;
            bArr[i10] = getHEX_DIGIT_BYTES()[(int) (j % j3)];
            j /= j3;
        }
        if (z10) {
            bArr[i10 - 1] = 45;
        }
        segmentWritableSegment$okio.limit += i7;
        buffer.setSize$okio(buffer.size() + ((long) i7));
        return buffer;
    }

    public static final okio.Buffer commonWriteHexadecimalUnsignedLong(okio.Buffer buffer, long j) {
        i.e(buffer, "<this>");
        if (j == 0) {
            return buffer.writeByte(48);
        }
        long j3 = (j >>> 1) | j;
        long j4 = j3 | (j3 >>> 2);
        long j6 = j4 | (j4 >>> 4);
        long j7 = j6 | (j6 >>> 8);
        long j10 = j7 | (j7 >>> 16);
        long j11 = j10 | (j10 >>> 32);
        long j12 = j11 - ((j11 >>> 1) & 6148914691236517205L);
        long j13 = ((j12 >>> 2) & 3689348814741910323L) + (j12 & 3689348814741910323L);
        long j14 = ((j13 >>> 4) + j13) & 1085102592571150095L;
        long j15 = j14 + (j14 >>> 8);
        long j16 = j15 + (j15 >>> 16);
        int i7 = (int) ((((j16 & 63) + ((j16 >>> 32) & 63)) + ((long) 3)) / ((long) 4));
        Segment segmentWritableSegment$okio = buffer.writableSegment$okio(i7);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i10 = segmentWritableSegment$okio.limit;
        for (int i11 = (i10 + i7) - 1; i11 >= i10; i11--) {
            bArr[i11] = getHEX_DIGIT_BYTES()[(int) (15 & j)];
            j >>>= 4;
        }
        segmentWritableSegment$okio.limit += i7;
        buffer.setSize$okio(buffer.size() + ((long) i7));
        return buffer;
    }

    public static final okio.Buffer commonWriteInt(okio.Buffer buffer, int i7) {
        i.e(buffer, "<this>");
        Segment segmentWritableSegment$okio = buffer.writableSegment$okio(4);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i10 = segmentWritableSegment$okio.limit;
        bArr[i10] = (byte) ((i7 >>> 24) & 255);
        bArr[i10 + 1] = (byte) ((i7 >>> 16) & 255);
        bArr[i10 + 2] = (byte) ((i7 >>> 8) & 255);
        bArr[i10 + 3] = (byte) (i7 & 255);
        segmentWritableSegment$okio.limit = i10 + 4;
        buffer.setSize$okio(buffer.size() + 4);
        return buffer;
    }

    public static final okio.Buffer commonWriteLong(okio.Buffer buffer, long j) {
        i.e(buffer, "<this>");
        Segment segmentWritableSegment$okio = buffer.writableSegment$okio(8);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i7 = segmentWritableSegment$okio.limit;
        bArr[i7] = (byte) ((j >>> 56) & 255);
        bArr[i7 + 1] = (byte) ((j >>> 48) & 255);
        bArr[i7 + 2] = (byte) ((j >>> 40) & 255);
        bArr[i7 + 3] = (byte) ((j >>> 32) & 255);
        bArr[i7 + 4] = (byte) ((j >>> 24) & 255);
        bArr[i7 + 5] = (byte) ((j >>> 16) & 255);
        bArr[i7 + 6] = (byte) ((j >>> 8) & 255);
        bArr[i7 + 7] = (byte) (j & 255);
        segmentWritableSegment$okio.limit = i7 + 8;
        buffer.setSize$okio(buffer.size() + 8);
        return buffer;
    }

    public static final okio.Buffer commonWriteShort(okio.Buffer buffer, int i7) {
        i.e(buffer, "<this>");
        Segment segmentWritableSegment$okio = buffer.writableSegment$okio(2);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i10 = segmentWritableSegment$okio.limit;
        bArr[i10] = (byte) ((i7 >>> 8) & 255);
        bArr[i10 + 1] = (byte) (i7 & 255);
        segmentWritableSegment$okio.limit = i10 + 2;
        buffer.setSize$okio(buffer.size() + 2);
        return buffer;
    }

    public static final okio.Buffer commonWriteUtf8(okio.Buffer buffer, String str, int i7, int i10) {
        char cCharAt;
        i.e(buffer, "<this>");
        i.e(str, "string");
        if (i7 < 0) {
            throw new IllegalArgumentException(a.f(i7, "beginIndex < 0: ").toString());
        }
        if (i10 < i7) {
            throw new IllegalArgumentException(a.i("endIndex < beginIndex: ", i10, i7, " < ").toString());
        }
        if (i10 > str.length()) {
            StringBuilder sbS = c.s("endIndex > string.length: ", i10, " > ");
            sbS.append(str.length());
            throw new IllegalArgumentException(sbS.toString().toString());
        }
        while (i7 < i10) {
            char cCharAt2 = str.charAt(i7);
            if (cCharAt2 < 128) {
                Segment segmentWritableSegment$okio = buffer.writableSegment$okio(1);
                byte[] bArr = segmentWritableSegment$okio.data;
                int i11 = segmentWritableSegment$okio.limit - i7;
                int iMin = Math.min(i10, 8192 - i11);
                int i12 = i7 + 1;
                bArr[i7 + i11] = (byte) cCharAt2;
                while (true) {
                    i7 = i12;
                    if (i7 >= iMin || (cCharAt = str.charAt(i7)) >= 128) {
                        break;
                    }
                    i12 = i7 + 1;
                    bArr[i7 + i11] = (byte) cCharAt;
                }
                int i13 = segmentWritableSegment$okio.limit;
                int i14 = (i11 + i7) - i13;
                segmentWritableSegment$okio.limit = i13 + i14;
                buffer.setSize$okio(buffer.size() + ((long) i14));
            } else {
                if (cCharAt2 < 2048) {
                    Segment segmentWritableSegment$okio2 = buffer.writableSegment$okio(2);
                    byte[] bArr2 = segmentWritableSegment$okio2.data;
                    int i15 = segmentWritableSegment$okio2.limit;
                    bArr2[i15] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i15 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    segmentWritableSegment$okio2.limit = i15 + 2;
                    buffer.setSize$okio(buffer.size() + 2);
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    Segment segmentWritableSegment$okio3 = buffer.writableSegment$okio(3);
                    byte[] bArr3 = segmentWritableSegment$okio3.data;
                    int i16 = segmentWritableSegment$okio3.limit;
                    bArr3[i16] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i16 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i16 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    segmentWritableSegment$okio3.limit = i16 + 3;
                    buffer.setSize$okio(buffer.size() + 3);
                } else {
                    int i17 = i7 + 1;
                    char cCharAt3 = i17 < i10 ? str.charAt(i17) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        buffer.writeByte(63);
                        i7 = i17;
                    } else {
                        int i18 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + IcTuple.NESTED_CLASS_FLAG;
                        Segment segmentWritableSegment$okio4 = buffer.writableSegment$okio(4);
                        byte[] bArr4 = segmentWritableSegment$okio4.data;
                        int i19 = segmentWritableSegment$okio4.limit;
                        bArr4[i19] = (byte) ((i18 >> 18) | 240);
                        bArr4[i19 + 1] = (byte) (((i18 >> 12) & 63) | 128);
                        bArr4[i19 + 2] = (byte) (((i18 >> 6) & 63) | 128);
                        bArr4[i19 + 3] = (byte) ((i18 & 63) | 128);
                        segmentWritableSegment$okio4.limit = i19 + 4;
                        buffer.setSize$okio(buffer.size() + 4);
                        i7 += 2;
                    }
                }
                i7++;
            }
        }
        return buffer;
    }

    public static final okio.Buffer commonWriteUtf8CodePoint(okio.Buffer buffer, int i7) {
        i.e(buffer, "<this>");
        if (i7 < 128) {
            buffer.writeByte(i7);
            return buffer;
        }
        if (i7 < 2048) {
            Segment segmentWritableSegment$okio = buffer.writableSegment$okio(2);
            byte[] bArr = segmentWritableSegment$okio.data;
            int i10 = segmentWritableSegment$okio.limit;
            bArr[i10] = (byte) ((i7 >> 6) | 192);
            bArr[i10 + 1] = (byte) ((i7 & 63) | 128);
            segmentWritableSegment$okio.limit = i10 + 2;
            buffer.setSize$okio(buffer.size() + 2);
            return buffer;
        }
        if (55296 <= i7 && i7 < 57344) {
            buffer.writeByte(63);
            return buffer;
        }
        if (i7 < 65536) {
            Segment segmentWritableSegment$okio2 = buffer.writableSegment$okio(3);
            byte[] bArr2 = segmentWritableSegment$okio2.data;
            int i11 = segmentWritableSegment$okio2.limit;
            bArr2[i11] = (byte) ((i7 >> 12) | 224);
            bArr2[i11 + 1] = (byte) (((i7 >> 6) & 63) | 128);
            bArr2[i11 + 2] = (byte) ((i7 & 63) | 128);
            segmentWritableSegment$okio2.limit = i11 + 3;
            buffer.setSize$okio(buffer.size() + 3);
            return buffer;
        }
        if (i7 > 1114111) {
            throw new IllegalArgumentException("Unexpected code point: 0x" + SegmentedByteString.toHexString(i7));
        }
        Segment segmentWritableSegment$okio3 = buffer.writableSegment$okio(4);
        byte[] bArr3 = segmentWritableSegment$okio3.data;
        int i12 = segmentWritableSegment$okio3.limit;
        bArr3[i12] = (byte) ((i7 >> 18) | 240);
        bArr3[i12 + 1] = (byte) (((i7 >> 12) & 63) | 128);
        bArr3[i12 + 2] = (byte) (((i7 >> 6) & 63) | 128);
        bArr3[i12 + 3] = (byte) ((i7 & 63) | 128);
        segmentWritableSegment$okio3.limit = i12 + 4;
        buffer.setSize$okio(buffer.size() + 4);
        return buffer;
    }

    public static final byte[] getHEX_DIGIT_BYTES() {
        return HEX_DIGIT_BYTES;
    }

    public static /* synthetic */ void getHEX_DIGIT_BYTES$annotations() {
    }

    public static final boolean rangeEquals(Segment segment, int i7, byte[] bArr, int i10, int i11) {
        i.e(segment, "segment");
        i.e(bArr, "bytes");
        int i12 = segment.limit;
        byte[] bArr2 = segment.data;
        while (i10 < i11) {
            if (i7 == i12) {
                segment = segment.next;
                i.b(segment);
                byte[] bArr3 = segment.data;
                bArr2 = bArr3;
                i7 = segment.pos;
                i12 = segment.limit;
            }
            if (bArr2[i7] != bArr[i10]) {
                return false;
            }
            i7++;
            i10++;
        }
        return true;
    }

    public static final String readUtf8Line(okio.Buffer buffer, long j) throws EOFException {
        i.e(buffer, "<this>");
        if (j > 0) {
            long j3 = j - 1;
            if (buffer.getByte(j3) == 13) {
                String utf8 = buffer.readUtf8(j3);
                buffer.skip(2L);
                return utf8;
            }
        }
        String utf9 = buffer.readUtf8(j);
        buffer.skip(1L);
        return utf9;
    }

    public static final <T> T seek(okio.Buffer buffer, long j, p pVar) {
        i.e(buffer, "<this>");
        i.e(pVar, "lambda");
        Segment segment = buffer.head;
        if (segment == null) {
            return (T) pVar.invoke(null, -1L);
        }
        if (buffer.size() - j < j) {
            long size = buffer.size();
            while (size > j) {
                segment = segment.prev;
                i.b(segment);
                size -= (long) (segment.limit - segment.pos);
            }
            return (T) pVar.invoke(segment, Long.valueOf(size));
        }
        long j3 = 0;
        while (true) {
            long j4 = ((long) (segment.limit - segment.pos)) + j3;
            if (j4 > j) {
                return (T) pVar.invoke(segment, Long.valueOf(j3));
            }
            segment = segment.next;
            i.b(segment);
            j3 = j4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00a5 A[LOOP:0: B:8:0x0026->B:46:0x00a5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:52:0x00a4 A[SYNTHETIC] */
    public static final int selectPrefix(okio.Buffer buffer, Options options, boolean z10) {
        int i7;
        int i10;
        Segment segment;
        int i11;
        int i12;
        i.e(buffer, "<this>");
        i.e(options, "options");
        Segment segment2 = buffer.head;
        if (segment2 == null) {
            return z10 ? -2 : -1;
        }
        byte[] bArr = segment2.data;
        int i13 = segment2.pos;
        int i14 = segment2.limit;
        int[] trie$okio = options.getTrie$okio();
        Segment segment3 = segment2;
        int i15 = -1;
        int i16 = 0;
        loop0: while (true) {
            int i17 = i16 + 1;
            int i18 = trie$okio[i16];
            int i19 = i16 + 2;
            int i20 = trie$okio[i17];
            if (i20 != -1) {
                i15 = i20;
            }
            if (segment3 == null) {
                break;
            }
            if (i18 >= 0) {
                i7 = i13 + 1;
                int i21 = bArr[i13] & 255;
                int i22 = i19 + i18;
                while (i19 != i22) {
                    if (i21 == trie$okio[i19]) {
                        i10 = trie$okio[i19 + i18];
                        if (i7 == i14) {
                            segment3 = segment3.next;
                            i.b(segment3);
                            i7 = segment3.pos;
                            bArr = segment3.data;
                            i14 = segment3.limit;
                            if (segment3 == segment2) {
                                segment3 = null;
                            }
                        }
                        if (i10 >= 0) {
                            return i10;
                        }
                        i16 = -i10;
                        i13 = i7;
                    } else {
                        i19++;
                    }
                }
                return i15;
            }
            int i23 = (i18 * (-1)) + i19;
            while (true) {
                int i24 = i13 + 1;
                int i25 = i19 + 1;
                if ((bArr[i13] & 255) == trie$okio[i19]) {
                    boolean z11 = i25 == i23;
                    if (i24 == i14) {
                        i.b(segment3);
                        Segment segment4 = segment3.next;
                        i.b(segment4);
                        i12 = segment4.pos;
                        byte[] bArr2 = segment4.data;
                        i11 = segment4.limit;
                        if (segment4 != segment2) {
                            segment = segment4;
                            bArr = bArr2;
                        } else {
                            if (!z11) {
                                break loop0;
                            }
                            bArr = bArr2;
                            segment = null;
                        }
                    } else {
                        segment = segment3;
                        i11 = i14;
                        i12 = i24;
                    }
                    if (z11) {
                        i10 = trie$okio[i25];
                        i7 = i12;
                        i14 = i11;
                        segment3 = segment;
                        break;
                    }
                    i13 = i12;
                    i14 = i11;
                    segment3 = segment;
                    i19 = i25;
                }
                return i15;
            }
            if (i10 >= 0) {
                return i10;
            }
            i16 = -i10;
            i13 = i7;
        }
        if (z10) {
            return -2;
        }
        return i15;
    }

    public static /* synthetic */ int selectPrefix$default(okio.Buffer buffer, Options options, boolean z10, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            z10 = false;
        }
        return selectPrefix(buffer, options, z10);
    }

    public static final int commonRead(okio.Buffer buffer, byte[] bArr, int i7, int i10) {
        i.e(buffer, "<this>");
        i.e(bArr, "sink");
        SegmentedByteString.checkOffsetAndCount(bArr.length, i7, i10);
        Segment segment = buffer.head;
        if (segment == null) {
            return -1;
        }
        int iMin = Math.min(i10, segment.limit - segment.pos);
        byte[] bArr2 = segment.data;
        int i11 = segment.pos;
        j.C(bArr2, i7, bArr, i11, i11 + iMin);
        segment.pos += iMin;
        buffer.setSize$okio(buffer.size() - ((long) iMin));
        if (segment.pos == segment.limit) {
            buffer.head = segment.pop();
            SegmentPool.recycle(segment);
        }
        return iMin;
    }

    public static final byte[] commonReadByteArray(okio.Buffer buffer, long j) throws EOFException {
        i.e(buffer, "<this>");
        if (j < 0 || j > 2147483647L) {
            throw new IllegalArgumentException(a.j("byteCount: ", j).toString());
        }
        if (buffer.size() < j) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j];
        buffer.readFully(bArr);
        return bArr;
    }

    public static final ByteString commonReadByteString(okio.Buffer buffer, long j) throws EOFException {
        i.e(buffer, "<this>");
        if (j < 0 || j > 2147483647L) {
            throw new IllegalArgumentException(a.j("byteCount: ", j).toString());
        }
        if (buffer.size() < j) {
            throw new EOFException();
        }
        if (j < 4096) {
            return new ByteString(buffer.readByteArray(j));
        }
        ByteString byteStringSnapshot = buffer.snapshot((int) j);
        buffer.skip(j);
        return byteStringSnapshot;
    }

    public static final okio.Buffer commonWrite(okio.Buffer buffer, byte[] bArr) {
        i.e(buffer, "<this>");
        i.e(bArr, "source");
        return buffer.write(bArr, 0, bArr.length);
    }

    public static final okio.Buffer commonWrite(okio.Buffer buffer, byte[] bArr, int i7, int i10) {
        i.e(buffer, "<this>");
        i.e(bArr, "source");
        long j = i10;
        SegmentedByteString.checkOffsetAndCount(bArr.length, i7, j);
        int i11 = i10 + i7;
        while (i7 < i11) {
            Segment segmentWritableSegment$okio = buffer.writableSegment$okio(1);
            int iMin = Math.min(i11 - i7, 8192 - segmentWritableSegment$okio.limit);
            int i12 = i7 + iMin;
            j.C(bArr, segmentWritableSegment$okio.limit, segmentWritableSegment$okio.data, i7, i12);
            segmentWritableSegment$okio.limit += iMin;
            i7 = i12;
        }
        buffer.setSize$okio(buffer.size() + j);
        return buffer;
    }

    public static final void commonReadFully(okio.Buffer buffer, okio.Buffer buffer2, long j) throws EOFException {
        i.e(buffer, "<this>");
        i.e(buffer2, "sink");
        if (buffer.size() >= j) {
            buffer2.write(buffer, j);
        } else {
            buffer2.write(buffer, buffer.size());
            throw new EOFException();
        }
    }

    public static final ByteString commonSnapshot(okio.Buffer buffer, int i7) {
        i.e(buffer, "<this>");
        if (i7 == 0) {
            return ByteString.EMPTY;
        }
        SegmentedByteString.checkOffsetAndCount(buffer.size(), 0L, i7);
        Segment segment = buffer.head;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i11 < i7) {
            i.b(segment);
            int i13 = segment.limit;
            int i14 = segment.pos;
            if (i13 != i14) {
                i11 += i13 - i14;
                i12++;
                segment = segment.next;
            } else {
                throw new AssertionError("s.limit == s.pos");
            }
        }
        byte[][] bArr = new byte[i12][];
        int[] iArr = new int[i12 * 2];
        Segment segment2 = buffer.head;
        int i15 = 0;
        while (i10 < i7) {
            i.b(segment2);
            bArr[i15] = segment2.data;
            i10 += segment2.limit - segment2.pos;
            iArr[i15] = Math.min(i10, i7);
            iArr[i15 + i12] = segment2.pos;
            segment2.shared = true;
            i15++;
            segment2 = segment2.next;
        }
        return new C0005SegmentedByteString(bArr, iArr);
    }

    public static final okio.Buffer commonWrite(okio.Buffer buffer, Source source, long j) throws EOFException {
        i.e(buffer, "<this>");
        i.e(source, "source");
        while (j > 0) {
            long j3 = source.read(buffer, j);
            if (j3 == -1) {
                throw new EOFException();
            }
            j -= j3;
        }
        return buffer;
    }

    public static final long commonRead(okio.Buffer buffer, okio.Buffer buffer2, long j) {
        i.e(buffer, "<this>");
        i.e(buffer2, "sink");
        if (j < 0) {
            throw new IllegalArgumentException(a.j("byteCount < 0: ", j).toString());
        }
        if (buffer.size() == 0) {
            return -1L;
        }
        if (j > buffer.size()) {
            j = buffer.size();
        }
        buffer2.write(buffer, j);
        return j;
    }

    public static final void commonWrite(okio.Buffer buffer, okio.Buffer buffer2, long j) {
        Segment segment;
        i.e(buffer, "<this>");
        i.e(buffer2, "source");
        if (buffer2 != buffer) {
            SegmentedByteString.checkOffsetAndCount(buffer2.size(), 0L, j);
            while (j > 0) {
                Segment segment2 = buffer2.head;
                i.b(segment2);
                int i7 = segment2.limit;
                Segment segment3 = buffer2.head;
                i.b(segment3);
                if (j < i7 - segment3.pos) {
                    Segment segment4 = buffer.head;
                    if (segment4 != null) {
                        i.b(segment4);
                        segment = segment4.prev;
                    } else {
                        segment = null;
                    }
                    if (segment != null && segment.owner) {
                        if ((((long) segment.limit) + j) - ((long) (segment.shared ? 0 : segment.pos)) <= 8192) {
                            Segment segment5 = buffer2.head;
                            i.b(segment5);
                            segment5.writeTo(segment, (int) j);
                            buffer2.setSize$okio(buffer2.size() - j);
                            buffer.setSize$okio(buffer.size() + j);
                            return;
                        }
                    }
                    Segment segment6 = buffer2.head;
                    i.b(segment6);
                    buffer2.head = segment6.split((int) j);
                }
                Segment segment7 = buffer2.head;
                i.b(segment7);
                long j3 = segment7.limit - segment7.pos;
                buffer2.head = segment7.pop();
                Segment segment8 = buffer.head;
                if (segment8 == null) {
                    buffer.head = segment7;
                    segment7.prev = segment7;
                    segment7.next = segment7;
                } else {
                    i.b(segment8);
                    Segment segment9 = segment8.prev;
                    i.b(segment9);
                    segment9.push(segment7).compact();
                }
                buffer2.setSize$okio(buffer2.size() - j3);
                buffer.setSize$okio(buffer.size() + j3);
                j -= j3;
            }
            return;
        }
        throw new IllegalArgumentException("source == this");
    }

    public static final long commonIndexOf(okio.Buffer buffer, ByteString byteString, long j) {
        int i7;
        long j3 = j;
        i.e(buffer, "<this>");
        i.e(byteString, "bytes");
        if (byteString.size() <= 0) {
            throw new IllegalArgumentException("bytes is empty");
        }
        long size = 0;
        if (j3 >= 0) {
            Segment segment = buffer.head;
            if (segment == null) {
                return -1L;
            }
            if (buffer.size() - j3 < j3) {
                size = buffer.size();
                while (size > j3) {
                    segment = segment.prev;
                    i.b(segment);
                    size -= (long) (segment.limit - segment.pos);
                }
                byte[] bArrInternalArray$okio = byteString.internalArray$okio();
                byte b10 = bArrInternalArray$okio[0];
                int size2 = byteString.size();
                long size3 = (buffer.size() - ((long) size2)) + 1;
                while (size < size3) {
                    byte[] bArr = segment.data;
                    int iMin = (int) Math.min(segment.limit, (((long) segment.pos) + size3) - size);
                    i7 = (int) ((((long) segment.pos) + j3) - size);
                    while (i7 < iMin) {
                        if (bArr[i7] != b10 || !rangeEquals(segment, i7 + 1, bArrInternalArray$okio, 1, size2)) {
                            i7++;
                        }
                    }
                    size += (long) (segment.limit - segment.pos);
                    segment = segment.next;
                    i.b(segment);
                    j3 = size;
                }
                return -1L;
            }
            while (true) {
                long j4 = ((long) (segment.limit - segment.pos)) + size;
                if (j4 > j3) {
                    break;
                }
                segment = segment.next;
                i.b(segment);
                size = j4;
            }
            byte[] bArrInternalArray$okio2 = byteString.internalArray$okio();
            byte b11 = bArrInternalArray$okio2[0];
            int size4 = byteString.size();
            long size5 = (buffer.size() - ((long) size4)) + 1;
            while (size < size5) {
                byte[] bArr2 = segment.data;
                long j6 = size5;
                int iMin2 = (int) Math.min(segment.limit, (((long) segment.pos) + size5) - size);
                i7 = (int) ((((long) segment.pos) + j3) - size);
                while (i7 < iMin2) {
                    if (bArr2[i7] == b11 && rangeEquals(segment, i7 + 1, bArrInternalArray$okio2, 1, size4)) {
                    }
                    i7++;
                }
                size += (long) (segment.limit - segment.pos);
                segment = segment.next;
                i.b(segment);
                size5 = j6;
                j3 = size;
            }
            return -1L;
            return ((long) (i7 - segment.pos)) + size;
        }
        throw new IllegalArgumentException(a.j("fromIndex < 0: ", j3).toString());
    }
}
