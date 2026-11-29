package okio;

import a0.c;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import ka.i;
import n.f;
import okhttp3.internal.connection.RealConnection;
import org.apache.commons.compress.harmony.pack200.PackingOptions;
import org.apache.commons.compress.harmony.unpack200.IcTuple;
import x9.j;

/* JADX INFO: loaded from: classes.dex */
public final class Buffer implements BufferedSource, BufferedSink, Cloneable, ByteChannel {
    public Segment head;
    private long size;

    public static final class UnsafeCursor implements Closeable {
        public Buffer buffer;
        public byte[] data;
        public boolean readWrite;
        private Segment segment;
        public long offset = -1;
        public int start = -1;
        public int end = -1;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.buffer == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            this.buffer = null;
            setSegment$okio(null);
            this.offset = -1L;
            this.data = null;
            this.start = -1;
            this.end = -1;
        }

        public final long expandBuffer(int i7) {
            if (i7 <= 0) {
                throw new IllegalArgumentException(a.f(i7, "minByteCount <= 0: ").toString());
            }
            if (i7 > 8192) {
                throw new IllegalArgumentException(a.f(i7, "minByteCount > Segment.SIZE: ").toString());
            }
            Buffer buffer = this.buffer;
            if (buffer == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            if (!this.readWrite) {
                throw new IllegalStateException("expandBuffer() only permitted for read/write buffers");
            }
            long size = buffer.size();
            Segment segmentWritableSegment$okio = buffer.writableSegment$okio(i7);
            int i10 = 8192 - segmentWritableSegment$okio.limit;
            segmentWritableSegment$okio.limit = 8192;
            long j = i10;
            buffer.setSize$okio(size + j);
            setSegment$okio(segmentWritableSegment$okio);
            this.offset = size;
            this.data = segmentWritableSegment$okio.data;
            this.start = 8192 - i10;
            this.end = 8192;
            return j;
        }

        public final Segment getSegment$okio() {
            return this.segment;
        }

        public final int next() {
            long j = this.offset;
            Buffer buffer = this.buffer;
            i.b(buffer);
            if (j == buffer.size()) {
                throw new IllegalStateException("no more bytes");
            }
            long j3 = this.offset;
            return seek(j3 == -1 ? 0L : j3 + ((long) (this.end - this.start)));
        }

        public final long resizeBuffer(long j) {
            Buffer buffer = this.buffer;
            if (buffer == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            if (!this.readWrite) {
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
                setSegment$okio(null);
                this.offset = j;
                this.data = null;
                this.start = -1;
                this.end = -1;
            } else if (j > size) {
                long j6 = j - size;
                boolean z10 = true;
                while (j6 > 0) {
                    Segment segmentWritableSegment$okio = buffer.writableSegment$okio(1);
                    int iMin = (int) Math.min(j6, 8192 - segmentWritableSegment$okio.limit);
                    segmentWritableSegment$okio.limit += iMin;
                    j6 -= (long) iMin;
                    if (z10) {
                        setSegment$okio(segmentWritableSegment$okio);
                        this.offset = size;
                        this.data = segmentWritableSegment$okio.data;
                        int i10 = segmentWritableSegment$okio.limit;
                        this.start = i10 - iMin;
                        this.end = i10;
                        z10 = false;
                    }
                }
            }
            buffer.setSize$okio(j);
            return size;
        }

        public final int seek(long j) {
            Segment segmentPush;
            Buffer buffer = this.buffer;
            if (buffer == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            if (j < -1 || j > buffer.size()) {
                throw new ArrayIndexOutOfBoundsException("offset=" + j + " > size=" + buffer.size());
            }
            if (j == -1 || j == buffer.size()) {
                setSegment$okio(null);
                this.offset = j;
                this.data = null;
                this.start = -1;
                this.end = -1;
                return -1;
            }
            long size = buffer.size();
            Segment segment$okio = buffer.head;
            long j3 = 0;
            if (getSegment$okio() != null) {
                long j4 = this.offset;
                int i7 = this.start;
                Segment segment$okio2 = getSegment$okio();
                i.b(segment$okio2);
                long j6 = j4 - ((long) (i7 - segment$okio2.pos));
                if (j6 > j) {
                    segmentPush = segment$okio;
                    segment$okio = getSegment$okio();
                    size = j6;
                } else {
                    segmentPush = getSegment$okio();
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
            if (this.readWrite) {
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
            setSegment$okio(segmentPush);
            this.offset = j;
            i.b(segmentPush);
            this.data = segmentPush.data;
            int i12 = segmentPush.pos + ((int) (j - j3));
            this.start = i12;
            int i13 = segmentPush.limit;
            this.end = i13;
            return i13 - i12;
        }

        public final void setSegment$okio(Segment segment) {
            this.segment = segment;
        }
    }

    public static /* synthetic */ Buffer copyTo$default(Buffer buffer, OutputStream outputStream, long j, long j3, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            j = 0;
        }
        long j4 = j;
        if ((i7 & 4) != 0) {
            j3 = buffer.size - j4;
        }
        return buffer.copyTo(outputStream, j4, j3);
    }

    private final ByteString digest(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        Segment segment = this.head;
        if (segment != null) {
            byte[] bArr = segment.data;
            int i7 = segment.pos;
            messageDigest.update(bArr, i7, segment.limit - i7);
            Segment segment2 = segment.next;
            i.b(segment2);
            while (segment2 != segment) {
                byte[] bArr2 = segment2.data;
                int i10 = segment2.pos;
                messageDigest.update(bArr2, i10, segment2.limit - i10);
                segment2 = segment2.next;
                i.b(segment2);
            }
        }
        byte[] bArrDigest = messageDigest.digest();
        i.d(bArrDigest, "digest(...)");
        return new ByteString(bArrDigest);
    }

    private final ByteString hmac(String str, ByteString byteString) throws NoSuchAlgorithmException {
        try {
            Mac mac = Mac.getInstance(str);
            mac.init(new SecretKeySpec(byteString.internalArray$okio(), str));
            Segment segment = this.head;
            if (segment != null) {
                byte[] bArr = segment.data;
                int i7 = segment.pos;
                mac.update(bArr, i7, segment.limit - i7);
                Segment segment2 = segment.next;
                i.b(segment2);
                while (segment2 != segment) {
                    byte[] bArr2 = segment2.data;
                    int i10 = segment2.pos;
                    mac.update(bArr2, i10, segment2.limit - i10);
                    segment2 = segment2.next;
                    i.b(segment2);
                }
            }
            byte[] bArrDoFinal = mac.doFinal();
            i.d(bArrDoFinal, "doFinal(...)");
            return new ByteString(bArrDoFinal);
        } catch (InvalidKeyException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public static /* synthetic */ UnsafeCursor readAndWriteUnsafe$default(Buffer buffer, UnsafeCursor unsafeCursor, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            unsafeCursor = SegmentedByteString.getDEFAULT__new_UnsafeCursor();
        }
        return buffer.readAndWriteUnsafe(unsafeCursor);
    }

    public static /* synthetic */ UnsafeCursor readUnsafe$default(Buffer buffer, UnsafeCursor unsafeCursor, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            unsafeCursor = SegmentedByteString.getDEFAULT__new_UnsafeCursor();
        }
        return buffer.readUnsafe(unsafeCursor);
    }

    public static /* synthetic */ Buffer writeTo$default(Buffer buffer, OutputStream outputStream, long j, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            j = buffer.size;
        }
        return buffer.writeTo(outputStream, j);
    }

    /* JADX INFO: renamed from: -deprecated_getByte, reason: not valid java name */
    public final byte m141deprecated_getByte(long j) {
        return getByte(j);
    }

    /* JADX INFO: renamed from: -deprecated_size, reason: not valid java name */
    public final long m142deprecated_size() {
        return this.size;
    }

    @Override // okio.BufferedSource, okio.BufferedSink
    public Buffer buffer() {
        return this;
    }

    public final void clear() throws EOFException {
        skip(size());
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    public final long completeSegmentByteCount() {
        long size = size();
        if (size == 0) {
            return 0L;
        }
        Segment segment = this.head;
        i.b(segment);
        Segment segment2 = segment.prev;
        i.b(segment2);
        int i7 = segment2.limit;
        return (i7 >= 8192 || !segment2.owner) ? size : size - ((long) (i7 - segment2.pos));
    }

    public final Buffer copy() {
        Buffer buffer = new Buffer();
        if (size() == 0) {
            return buffer;
        }
        Segment segment = this.head;
        i.b(segment);
        Segment segmentSharedCopy = segment.sharedCopy();
        buffer.head = segmentSharedCopy;
        segmentSharedCopy.prev = segmentSharedCopy;
        segmentSharedCopy.next = segmentSharedCopy;
        for (Segment segment2 = segment.next; segment2 != segment; segment2 = segment2.next) {
            Segment segment3 = segmentSharedCopy.prev;
            i.b(segment3);
            i.b(segment2);
            segment3.push(segment2.sharedCopy());
        }
        buffer.setSize$okio(size());
        return buffer;
    }

    public final Buffer copyTo(OutputStream outputStream) {
        i.e(outputStream, "out");
        return copyTo$default(this, outputStream, 0L, 0L, 6, (Object) null);
    }

    @Override // okio.BufferedSink
    public Buffer emit() {
        return this;
    }

    @Override // okio.BufferedSink
    public Buffer emitCompleteSegments() {
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Buffer)) {
            return false;
        }
        Buffer buffer = (Buffer) obj;
        if (size() != buffer.size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        Segment segment = this.head;
        i.b(segment);
        Segment segment2 = buffer.head;
        i.b(segment2);
        int i7 = segment.pos;
        int i10 = segment2.pos;
        long j = 0;
        while (j < size()) {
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

    @Override // okio.BufferedSource
    public boolean exhausted() {
        return this.size == 0;
    }

    @Override // okio.BufferedSink, okio.Sink, java.io.Flushable
    public void flush() {
    }

    @Override // okio.BufferedSource, okio.BufferedSink
    public Buffer getBuffer() {
        return this;
    }

    public final byte getByte(long j) {
        SegmentedByteString.checkOffsetAndCount(size(), j, 1L);
        Segment segment = this.head;
        if (segment == null) {
            i.b(null);
            throw null;
        }
        if (size() - j < j) {
            long size = size();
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

    public int hashCode() {
        Segment segment = this.head;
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
        } while (segment != this.head);
        return i7;
    }

    public final ByteString hmacSha1(ByteString byteString) {
        i.e(byteString, "key");
        return hmac("HmacSHA1", byteString);
    }

    public final ByteString hmacSha256(ByteString byteString) {
        i.e(byteString, "key");
        return hmac("HmacSHA256", byteString);
    }

    public final ByteString hmacSha512(ByteString byteString) {
        i.e(byteString, "key");
        return hmac("HmacSHA512", byteString);
    }

    @Override // okio.BufferedSource
    public long indexOf(byte b10) {
        return indexOf(b10, 0L, Long.MAX_VALUE);
    }

    @Override // okio.BufferedSource
    public long indexOfElement(ByteString byteString) {
        i.e(byteString, "targetBytes");
        return indexOfElement(byteString, 0L);
    }

    @Override // okio.BufferedSource
    public InputStream inputStream() {
        return new InputStream() { // from class: okio.Buffer.inputStream.1
            @Override // java.io.InputStream
            public int available() {
                return (int) Math.min(Buffer.this.size(), Integer.MAX_VALUE);
            }

            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }

            @Override // java.io.InputStream
            public int read() {
                if (Buffer.this.size() > 0) {
                    return Buffer.this.readByte() & 255;
                }
                return -1;
            }

            public String toString() {
                return Buffer.this + ".inputStream()";
            }

            @Override // java.io.InputStream
            public int read(byte[] bArr, int i7, int i10) {
                i.e(bArr, "sink");
                return Buffer.this.read(bArr, i7, i10);
            }
        };
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    public final ByteString md5() {
        return digest("MD5");
    }

    @Override // okio.BufferedSink
    public OutputStream outputStream() {
        return new OutputStream() { // from class: okio.Buffer.outputStream.1
            @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }

            @Override // java.io.OutputStream, java.io.Flushable
            public void flush() {
            }

            public String toString() {
                return Buffer.this + ".outputStream()";
            }

            @Override // java.io.OutputStream
            public void write(int i7) {
                Buffer.this.writeByte(i7);
            }

            @Override // java.io.OutputStream
            public void write(byte[] bArr, int i7, int i10) {
                i.e(bArr, "data");
                Buffer.this.write(bArr, i7, i10);
            }
        };
    }

    @Override // okio.BufferedSource
    public BufferedSource peek() {
        return Okio.buffer(new PeekSource(this));
    }

    @Override // okio.BufferedSource
    public boolean rangeEquals(long j, ByteString byteString) {
        i.e(byteString, "bytes");
        return rangeEquals(j, byteString, 0, byteString.size());
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        i.e(byteBuffer, "sink");
        Segment segment = this.head;
        if (segment == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), segment.limit - segment.pos);
        byteBuffer.put(segment.data, segment.pos, iMin);
        int i7 = segment.pos + iMin;
        segment.pos = i7;
        this.size -= (long) iMin;
        if (i7 == segment.limit) {
            this.head = segment.pop();
            SegmentPool.recycle(segment);
        }
        return iMin;
    }

    @Override // okio.BufferedSource
    public long readAll(Sink sink) {
        i.e(sink, "sink");
        long size = size();
        if (size > 0) {
            sink.write(this, size);
        }
        return size;
    }

    public final UnsafeCursor readAndWriteUnsafe() {
        return readAndWriteUnsafe$default(this, null, 1, null);
    }

    @Override // okio.BufferedSource
    public byte readByte() throws EOFException {
        if (size() == 0) {
            throw new EOFException();
        }
        Segment segment = this.head;
        i.b(segment);
        int i7 = segment.pos;
        int i10 = segment.limit;
        int i11 = i7 + 1;
        byte b10 = segment.data[i7];
        setSize$okio(size() - 1);
        if (i11 != i10) {
            segment.pos = i11;
            return b10;
        }
        this.head = segment.pop();
        SegmentPool.recycle(segment);
        return b10;
    }

    @Override // okio.BufferedSource
    public byte[] readByteArray() {
        return readByteArray(size());
    }

    @Override // okio.BufferedSource
    public ByteString readByteString() {
        return readByteString(size());
    }

    @Override // okio.BufferedSource
    public long readDecimalLong() throws EOFException {
        long j;
        byte b10;
        long j3 = 0;
        if (size() == 0) {
            throw new EOFException();
        }
        int i7 = 0;
        boolean z10 = false;
        long j4 = 0;
        long j6 = -7;
        boolean z11 = false;
        loop0: while (true) {
            Segment segment = this.head;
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
                    if (j4 < okio.internal.Buffer.OVERFLOW_ZONE) {
                        break loop0;
                    }
                    j = j3;
                    if (j4 == okio.internal.Buffer.OVERFLOW_ZONE && i12 < j6) {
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
                this.head = segment.pop();
                SegmentPool.recycle(segment);
            } else {
                segment.pos = i10;
            }
            if (z11 || this.head == null) {
                setSize$okio(size() - ((long) i7));
                if (i7 >= (z10 ? 2 : 1)) {
                    return z10 ? j4 : -j4;
                }
                if (size() == j) {
                    throw new EOFException();
                }
                StringBuilder sbB = f.b(z10 ? "Expected a digit" : "Expected a digit or '-'", " but was 0x");
                sbB.append(SegmentedByteString.toHexString(getByte(j)));
                throw new NumberFormatException(sbB.toString());
            }
            j3 = j;
        }
        Buffer bufferWriteByte = new Buffer().writeDecimalLong(j4).writeByte((int) b10);
        if (!z10) {
            bufferWriteByte.readByte();
        }
        throw new NumberFormatException("Number too large: " + bufferWriteByte.readUtf8());
    }

    public final Buffer readFrom(InputStream inputStream) throws IOException {
        i.e(inputStream, "input");
        readFrom(inputStream, Long.MAX_VALUE, true);
        return this;
    }

    @Override // okio.BufferedSource
    public void readFully(Buffer buffer, long j) throws EOFException {
        i.e(buffer, "sink");
        if (size() >= j) {
            buffer.write(this, j);
        } else {
            buffer.write(this, size());
            throw new EOFException();
        }
    }

    @Override // okio.BufferedSource
    public long readHexadecimalUnsignedLong() throws EOFException {
        int i7;
        if (size() == 0) {
            throw new EOFException();
        }
        int i10 = 0;
        boolean z10 = false;
        long j = 0;
        do {
            Segment segment = this.head;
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
                    throw new NumberFormatException("Number too large: " + new Buffer().writeHexadecimalUnsignedLong(j).writeByte((int) b10).readUtf8());
                }
                j = (j << 4) | ((long) i7);
                i11++;
                i10++;
            }
            if (i11 == i12) {
                this.head = segment.pop();
                SegmentPool.recycle(segment);
            } else {
                segment.pos = i11;
            }
            if (z10) {
                break;
            }
        } while (this.head != null);
        setSize$okio(size() - ((long) i10));
        return j;
    }

    @Override // okio.BufferedSource
    public int readInt() throws EOFException {
        if (size() < 4) {
            throw new EOFException();
        }
        Segment segment = this.head;
        i.b(segment);
        int i7 = segment.pos;
        int i10 = segment.limit;
        if (i10 - i7 < 4) {
            return (readByte() & 255) | ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8);
        }
        byte[] bArr = segment.data;
        int i11 = i7 + 3;
        int i12 = ((bArr[i7 + 1] & 255) << 16) | ((bArr[i7] & 255) << 24) | ((bArr[i7 + 2] & 255) << 8);
        int i13 = i7 + 4;
        int i14 = (bArr[i11] & 255) | i12;
        setSize$okio(size() - 4);
        if (i13 != i10) {
            segment.pos = i13;
            return i14;
        }
        this.head = segment.pop();
        SegmentPool.recycle(segment);
        return i14;
    }

    @Override // okio.BufferedSource
    public int readIntLe() {
        return SegmentedByteString.reverseBytes(readInt());
    }

    @Override // okio.BufferedSource
    public long readLong() throws EOFException {
        if (size() < 8) {
            throw new EOFException();
        }
        Segment segment = this.head;
        i.b(segment);
        int i7 = segment.pos;
        int i10 = segment.limit;
        if (i10 - i7 < 8) {
            return ((((long) readInt()) & 4294967295L) << 32) | (4294967295L & ((long) readInt()));
        }
        byte[] bArr = segment.data;
        int i11 = i7 + 7;
        long j = ((((long) bArr[i7]) & 255) << 56) | ((((long) bArr[i7 + 1]) & 255) << 48) | ((((long) bArr[i7 + 2]) & 255) << 40) | ((((long) bArr[i7 + 3]) & 255) << 32) | ((((long) bArr[i7 + 4]) & 255) << 24) | ((((long) bArr[i7 + 5]) & 255) << 16) | ((((long) bArr[i7 + 6]) & 255) << 8);
        int i12 = i7 + 8;
        long j3 = j | (((long) bArr[i11]) & 255);
        setSize$okio(size() - 8);
        if (i12 != i10) {
            segment.pos = i12;
            return j3;
        }
        this.head = segment.pop();
        SegmentPool.recycle(segment);
        return j3;
    }

    @Override // okio.BufferedSource
    public long readLongLe() {
        return SegmentedByteString.reverseBytes(readLong());
    }

    @Override // okio.BufferedSource
    public short readShort() throws EOFException {
        if (size() < 2) {
            throw new EOFException();
        }
        Segment segment = this.head;
        i.b(segment);
        int i7 = segment.pos;
        int i10 = segment.limit;
        if (i10 - i7 < 2) {
            return (short) ((readByte() & 255) | ((readByte() & 255) << 8));
        }
        byte[] bArr = segment.data;
        int i11 = i7 + 1;
        int i12 = (bArr[i7] & 255) << 8;
        int i13 = i7 + 2;
        int i14 = (bArr[i11] & 255) | i12;
        setSize$okio(size() - 2);
        if (i13 == i10) {
            this.head = segment.pop();
            SegmentPool.recycle(segment);
        } else {
            segment.pos = i13;
        }
        return (short) i14;
    }

    @Override // okio.BufferedSource
    public short readShortLe() {
        return SegmentedByteString.reverseBytes(readShort());
    }

    @Override // okio.BufferedSource
    public String readString(Charset charset) {
        i.e(charset, "charset");
        return readString(this.size, charset);
    }

    public final UnsafeCursor readUnsafe() {
        return readUnsafe$default(this, null, 1, null);
    }

    @Override // okio.BufferedSource
    public String readUtf8() {
        return readString(this.size, sa.a.f9101a);
    }

    @Override // okio.BufferedSource
    public int readUtf8CodePoint() throws EOFException {
        int i7;
        int i10;
        int i11;
        if (size() == 0) {
            throw new EOFException();
        }
        byte b10 = getByte(0L);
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
                skip(1L);
                return Utf8.REPLACEMENT_CODE_POINT;
            }
            i7 = b10 & 7;
            i10 = 4;
            i11 = IcTuple.NESTED_CLASS_FLAG;
        }
        long j = i10;
        if (size() < j) {
            StringBuilder sbS = c.s("size < ", i10, ": ");
            sbS.append(size());
            sbS.append(" (to read code point prefixed 0x");
            sbS.append(SegmentedByteString.toHexString(b10));
            sbS.append(')');
            throw new EOFException(sbS.toString());
        }
        for (int i12 = 1; i12 < i10; i12++) {
            long j3 = i12;
            byte b11 = getByte(j3);
            if ((b11 & 192) != 128) {
                skip(j3);
                return Utf8.REPLACEMENT_CODE_POINT;
            }
            i7 = (i7 << 6) | (b11 & Utf8.REPLACEMENT_BYTE);
        }
        skip(j);
        if (i7 > 1114111) {
            return Utf8.REPLACEMENT_CODE_POINT;
        }
        return ((55296 > i7 || i7 >= 57344) && i7 >= i11) ? i7 : Utf8.REPLACEMENT_CODE_POINT;
    }

    @Override // okio.BufferedSource
    public String readUtf8Line() {
        long jIndexOf = indexOf((byte) 10);
        if (jIndexOf != -1) {
            return okio.internal.Buffer.readUtf8Line(this, jIndexOf);
        }
        if (size() != 0) {
            return readUtf8(size());
        }
        return null;
    }

    @Override // okio.BufferedSource
    public String readUtf8LineStrict() {
        return readUtf8LineStrict(Long.MAX_VALUE);
    }

    @Override // okio.BufferedSource
    public boolean request(long j) {
        return this.size >= j;
    }

    @Override // okio.BufferedSource
    public void require(long j) throws EOFException {
        if (this.size < j) {
            throw new EOFException();
        }
    }

    @Override // okio.BufferedSource
    public int select(Options options) throws EOFException {
        i.e(options, "options");
        int iSelectPrefix$default = okio.internal.Buffer.selectPrefix$default(this, options, false, 2, null);
        if (iSelectPrefix$default == -1) {
            return -1;
        }
        skip(options.getByteStrings$okio()[iSelectPrefix$default].size());
        return iSelectPrefix$default;
    }

    public final void setSize$okio(long j) {
        this.size = j;
    }

    public final ByteString sha1() {
        return digest("SHA-1");
    }

    public final ByteString sha256() {
        return digest("SHA-256");
    }

    public final ByteString sha512() {
        return digest("SHA-512");
    }

    public final long size() {
        return this.size;
    }

    @Override // okio.BufferedSource
    public void skip(long j) throws EOFException {
        while (j > 0) {
            Segment segment = this.head;
            if (segment == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j, segment.limit - segment.pos);
            long j3 = iMin;
            setSize$okio(size() - j3);
            j -= j3;
            int i7 = segment.pos + iMin;
            segment.pos = i7;
            if (i7 == segment.limit) {
                this.head = segment.pop();
                SegmentPool.recycle(segment);
            }
        }
    }

    public final ByteString snapshot() {
        if (size() <= 2147483647L) {
            return snapshot((int) size());
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + size()).toString());
    }

    @Override // okio.Source
    public Timeout timeout() {
        return Timeout.NONE;
    }

    public String toString() {
        return snapshot().toString();
    }

    public final Segment writableSegment$okio(int i7) {
        if (i7 < 1 || i7 > 8192) {
            throw new IllegalArgumentException("unexpected capacity");
        }
        Segment segment = this.head;
        if (segment != null) {
            i.b(segment);
            Segment segment2 = segment.prev;
            i.b(segment2);
            return (segment2.limit + i7 > 8192 || !segment2.owner) ? segment2.push(SegmentPool.take()) : segment2;
        }
        Segment segmentTake = SegmentPool.take();
        this.head = segmentTake;
        segmentTake.prev = segmentTake;
        segmentTake.next = segmentTake;
        return segmentTake;
    }

    @Override // okio.BufferedSink
    public long writeAll(Source source) {
        i.e(source, "source");
        long j = 0;
        while (true) {
            long j3 = source.read(this, 8192L);
            if (j3 == -1) {
                return j;
            }
            j += j3;
        }
    }

    public final Buffer writeTo(OutputStream outputStream) {
        i.e(outputStream, "out");
        return writeTo$default(this, outputStream, 0L, 2, null);
    }

    public Buffer clone() {
        return copy();
    }

    public final Buffer copyTo(OutputStream outputStream, long j) {
        i.e(outputStream, "out");
        return copyTo$default(this, outputStream, j, 0L, 4, (Object) null);
    }

    @Override // okio.BufferedSource
    public long indexOf(byte b10, long j) {
        return indexOf(b10, j, Long.MAX_VALUE);
    }

    @Override // okio.BufferedSource
    public long indexOfElement(ByteString byteString, long j) {
        int i7;
        int i10;
        i.e(byteString, "targetBytes");
        long size = 0;
        if (j < 0) {
            throw new IllegalArgumentException(a.j("fromIndex < 0: ", j).toString());
        }
        Segment segment = this.head;
        if (segment == null) {
            return -1L;
        }
        if (size() - j < j) {
            size = size();
            while (size > j) {
                segment = segment.prev;
                i.b(segment);
                size -= (long) (segment.limit - segment.pos);
            }
            if (byteString.size() == 2) {
                byte b10 = byteString.getByte(0);
                byte b11 = byteString.getByte(1);
                while (size < size()) {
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
                while (size < size()) {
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
            while (size < size()) {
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
            while (size < size()) {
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

    @Override // okio.BufferedSource
    public boolean rangeEquals(long j, ByteString byteString, int i7, int i10) {
        i.e(byteString, "bytes");
        if (j < 0 || i7 < 0 || i10 < 0 || size() - j < i10 || byteString.size() - i7 < i10) {
            return false;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            if (getByte(((long) i11) + j) != byteString.getByte(i7 + i11)) {
                return false;
            }
        }
        return true;
    }

    public final UnsafeCursor readAndWriteUnsafe(UnsafeCursor unsafeCursor) {
        i.e(unsafeCursor, "unsafeCursor");
        return okio.internal.Buffer.commonReadAndWriteUnsafe(this, unsafeCursor);
    }

    @Override // okio.BufferedSource
    public byte[] readByteArray(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            throw new IllegalArgumentException(a.j("byteCount: ", j).toString());
        }
        if (size() < j) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j];
        readFully(bArr);
        return bArr;
    }

    @Override // okio.BufferedSource
    public ByteString readByteString(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            throw new IllegalArgumentException(a.j("byteCount: ", j).toString());
        }
        if (size() < j) {
            throw new EOFException();
        }
        if (j < 4096) {
            return new ByteString(readByteArray(j));
        }
        ByteString byteStringSnapshot = snapshot((int) j);
        skip(j);
        return byteStringSnapshot;
    }

    public final Buffer readFrom(InputStream inputStream, long j) throws IOException {
        i.e(inputStream, "input");
        if (j < 0) {
            throw new IllegalArgumentException(a.j("byteCount < 0: ", j).toString());
        }
        readFrom(inputStream, j, false);
        return this;
    }

    @Override // okio.BufferedSource
    public String readString(long j, Charset charset) throws EOFException {
        i.e(charset, "charset");
        if (j < 0 || j > 2147483647L) {
            throw new IllegalArgumentException(a.j("byteCount: ", j).toString());
        }
        if (this.size < j) {
            throw new EOFException();
        }
        if (j == 0) {
            return "";
        }
        Segment segment = this.head;
        i.b(segment);
        int i7 = segment.pos;
        if (((long) i7) + j > segment.limit) {
            return new String(readByteArray(j), charset);
        }
        int i10 = (int) j;
        String str = new String(segment.data, i7, i10, charset);
        int i11 = segment.pos + i10;
        segment.pos = i11;
        this.size -= j;
        if (i11 == segment.limit) {
            this.head = segment.pop();
            SegmentPool.recycle(segment);
        }
        return str;
    }

    public final UnsafeCursor readUnsafe(UnsafeCursor unsafeCursor) {
        i.e(unsafeCursor, "unsafeCursor");
        return okio.internal.Buffer.commonReadUnsafe(this, unsafeCursor);
    }

    @Override // okio.BufferedSource
    public String readUtf8(long j) throws EOFException {
        return readString(j, sa.a.f9101a);
    }

    @Override // okio.BufferedSource
    public String readUtf8LineStrict(long j) throws EOFException {
        if (j < 0) {
            throw new IllegalArgumentException(a.j("limit < 0: ", j).toString());
        }
        long j3 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
        long jIndexOf = indexOf((byte) 10, 0L, j3);
        if (jIndexOf != -1) {
            return okio.internal.Buffer.readUtf8Line(this, jIndexOf);
        }
        if (j3 < size() && getByte(j3 - 1) == 13 && getByte(j3) == 10) {
            return okio.internal.Buffer.readUtf8Line(this, j3);
        }
        Buffer buffer = new Buffer();
        copyTo(buffer, 0L, Math.min(32, size()));
        throw new EOFException("\\n not found: limit=" + Math.min(size(), j) + " content=" + buffer.readByteString().hex() + (char) 8230);
    }

    @Override // okio.BufferedSink
    public Buffer writeByte(int i7) {
        Segment segmentWritableSegment$okio = writableSegment$okio(1);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i10 = segmentWritableSegment$okio.limit;
        segmentWritableSegment$okio.limit = i10 + 1;
        bArr[i10] = (byte) i7;
        setSize$okio(size() + 1);
        return this;
    }

    @Override // okio.BufferedSink
    public Buffer writeDecimalLong(long j) {
        boolean z10;
        if (j == 0) {
            return writeByte(48);
        }
        int i7 = 1;
        if (j < 0) {
            j = -j;
            if (j < 0) {
                return writeUtf8("-9223372036854775808");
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
        Segment segmentWritableSegment$okio = writableSegment$okio(i7);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i10 = segmentWritableSegment$okio.limit + i7;
        while (j != 0) {
            long j3 = 10;
            i10--;
            bArr[i10] = okio.internal.Buffer.getHEX_DIGIT_BYTES()[(int) (j % j3)];
            j /= j3;
        }
        if (z10) {
            bArr[i10 - 1] = 45;
        }
        segmentWritableSegment$okio.limit += i7;
        setSize$okio(size() + ((long) i7));
        return this;
    }

    @Override // okio.BufferedSink
    public Buffer writeHexadecimalUnsignedLong(long j) {
        if (j == 0) {
            return writeByte(48);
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
        Segment segmentWritableSegment$okio = writableSegment$okio(i7);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i10 = segmentWritableSegment$okio.limit;
        for (int i11 = (i10 + i7) - 1; i11 >= i10; i11--) {
            bArr[i11] = okio.internal.Buffer.getHEX_DIGIT_BYTES()[(int) (15 & j)];
            j >>>= 4;
        }
        segmentWritableSegment$okio.limit += i7;
        setSize$okio(size() + ((long) i7));
        return this;
    }

    @Override // okio.BufferedSink
    public Buffer writeInt(int i7) {
        Segment segmentWritableSegment$okio = writableSegment$okio(4);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i10 = segmentWritableSegment$okio.limit;
        bArr[i10] = (byte) ((i7 >>> 24) & 255);
        bArr[i10 + 1] = (byte) ((i7 >>> 16) & 255);
        bArr[i10 + 2] = (byte) ((i7 >>> 8) & 255);
        bArr[i10 + 3] = (byte) (i7 & 255);
        segmentWritableSegment$okio.limit = i10 + 4;
        setSize$okio(size() + 4);
        return this;
    }

    @Override // okio.BufferedSink
    public Buffer writeIntLe(int i7) {
        return writeInt(SegmentedByteString.reverseBytes(i7));
    }

    @Override // okio.BufferedSink
    public Buffer writeLong(long j) {
        Segment segmentWritableSegment$okio = writableSegment$okio(8);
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
        setSize$okio(size() + 8);
        return this;
    }

    @Override // okio.BufferedSink
    public Buffer writeLongLe(long j) {
        return writeLong(SegmentedByteString.reverseBytes(j));
    }

    @Override // okio.BufferedSink
    public Buffer writeShort(int i7) {
        Segment segmentWritableSegment$okio = writableSegment$okio(2);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i10 = segmentWritableSegment$okio.limit;
        bArr[i10] = (byte) ((i7 >>> 8) & 255);
        bArr[i10 + 1] = (byte) (i7 & 255);
        segmentWritableSegment$okio.limit = i10 + 2;
        setSize$okio(size() + 2);
        return this;
    }

    @Override // okio.BufferedSink
    public Buffer writeShortLe(int i7) {
        return writeShort((int) SegmentedByteString.reverseBytes((short) i7));
    }

    public final Buffer writeTo(OutputStream outputStream, long j) throws IOException {
        i.e(outputStream, "out");
        SegmentedByteString.checkOffsetAndCount(this.size, 0L, j);
        Segment segment = this.head;
        long j3 = j;
        while (j3 > 0) {
            i.b(segment);
            int iMin = (int) Math.min(j3, segment.limit - segment.pos);
            outputStream.write(segment.data, segment.pos, iMin);
            int i7 = segment.pos + iMin;
            segment.pos = i7;
            long j4 = iMin;
            this.size -= j4;
            j3 -= j4;
            if (i7 == segment.limit) {
                Segment segmentPop = segment.pop();
                this.head = segmentPop;
                SegmentPool.recycle(segment);
                segment = segmentPop;
            }
        }
        return this;
    }

    @Override // okio.BufferedSink
    public Buffer writeUtf8CodePoint(int i7) {
        if (i7 < 128) {
            writeByte(i7);
            return this;
        }
        if (i7 < 2048) {
            Segment segmentWritableSegment$okio = writableSegment$okio(2);
            byte[] bArr = segmentWritableSegment$okio.data;
            int i10 = segmentWritableSegment$okio.limit;
            bArr[i10] = (byte) ((i7 >> 6) | 192);
            bArr[i10 + 1] = (byte) ((i7 & 63) | 128);
            segmentWritableSegment$okio.limit = i10 + 2;
            setSize$okio(size() + 2);
            return this;
        }
        if (55296 <= i7 && i7 < 57344) {
            writeByte(63);
            return this;
        }
        if (i7 < 65536) {
            Segment segmentWritableSegment$okio2 = writableSegment$okio(3);
            byte[] bArr2 = segmentWritableSegment$okio2.data;
            int i11 = segmentWritableSegment$okio2.limit;
            bArr2[i11] = (byte) ((i7 >> 12) | 224);
            bArr2[i11 + 1] = (byte) (((i7 >> 6) & 63) | 128);
            bArr2[i11 + 2] = (byte) ((i7 & 63) | 128);
            segmentWritableSegment$okio2.limit = i11 + 3;
            setSize$okio(size() + 3);
            return this;
        }
        if (i7 > 1114111) {
            throw new IllegalArgumentException("Unexpected code point: 0x" + SegmentedByteString.toHexString(i7));
        }
        Segment segmentWritableSegment$okio3 = writableSegment$okio(4);
        byte[] bArr3 = segmentWritableSegment$okio3.data;
        int i12 = segmentWritableSegment$okio3.limit;
        bArr3[i12] = (byte) ((i7 >> 18) | 240);
        bArr3[i12 + 1] = (byte) (((i7 >> 12) & 63) | 128);
        bArr3[i12 + 2] = (byte) (((i7 >> 6) & 63) | 128);
        bArr3[i12 + 3] = (byte) ((i7 & 63) | 128);
        segmentWritableSegment$okio3.limit = i12 + 4;
        setSize$okio(size() + 4);
        return this;
    }

    public static /* synthetic */ Buffer copyTo$default(Buffer buffer, Buffer buffer2, long j, long j3, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            j = 0;
        }
        return buffer.copyTo(buffer2, j, j3);
    }

    public final Buffer copyTo(OutputStream outputStream, long j, long j3) throws IOException {
        i.e(outputStream, "out");
        long j4 = j;
        SegmentedByteString.checkOffsetAndCount(this.size, j4, j3);
        if (j3 != 0) {
            Segment segment = this.head;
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
                int i11 = (int) (((long) segment2.pos) + j4);
                int iMin = (int) Math.min(segment2.limit - i11, j6);
                outputStream.write(segment2.data, i11, iMin);
                j6 -= (long) iMin;
                segment2 = segment2.next;
                j4 = 0;
            }
        }
        return this;
    }

    @Override // okio.BufferedSource
    public long indexOf(ByteString byteString) {
        i.e(byteString, "bytes");
        return indexOf(byteString, 0L);
    }

    @Override // okio.BufferedSink
    public Buffer writeString(String str, Charset charset) {
        i.e(str, "string");
        i.e(charset, "charset");
        return writeString(str, 0, str.length(), charset);
    }

    @Override // okio.BufferedSink
    public Buffer writeUtf8(String str) {
        i.e(str, "string");
        return writeUtf8(str, 0, str.length());
    }

    public static /* synthetic */ Buffer copyTo$default(Buffer buffer, Buffer buffer2, long j, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            j = 0;
        }
        return buffer.copyTo(buffer2, j);
    }

    @Override // okio.BufferedSource
    public long indexOf(byte b10, long j, long j3) {
        Segment segment;
        int i7;
        long size = 0;
        if (0 > j || j > j3) {
            throw new IllegalArgumentException(("size=" + size() + " fromIndex=" + j + " toIndex=" + j3).toString());
        }
        if (j3 > size()) {
            j3 = size();
        }
        if (j == j3 || (segment = this.head) == null) {
            return -1L;
        }
        if (size() - j < j) {
            size = size();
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

    public final ByteString snapshot(int i7) {
        if (i7 == 0) {
            return ByteString.EMPTY;
        }
        SegmentedByteString.checkOffsetAndCount(size(), 0L, i7);
        Segment segment = this.head;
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
        Segment segment2 = this.head;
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

    @Override // okio.BufferedSink
    public Buffer writeUtf8(String str, int i7, int i10) {
        char cCharAt;
        i.e(str, "string");
        if (i7 < 0) {
            throw new IllegalArgumentException(a.f(i7, "beginIndex < 0: ").toString());
        }
        if (i10 >= i7) {
            if (i10 > str.length()) {
                StringBuilder sbS = c.s("endIndex > string.length: ", i10, " > ");
                sbS.append(str.length());
                throw new IllegalArgumentException(sbS.toString().toString());
            }
            while (i7 < i10) {
                char cCharAt2 = str.charAt(i7);
                if (cCharAt2 < 128) {
                    Segment segmentWritableSegment$okio = writableSegment$okio(1);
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
                    setSize$okio(size() + ((long) i14));
                } else {
                    if (cCharAt2 < 2048) {
                        Segment segmentWritableSegment$okio2 = writableSegment$okio(2);
                        byte[] bArr2 = segmentWritableSegment$okio2.data;
                        int i15 = segmentWritableSegment$okio2.limit;
                        bArr2[i15] = (byte) ((cCharAt2 >> 6) | 192);
                        bArr2[i15 + 1] = (byte) ((cCharAt2 & '?') | 128);
                        segmentWritableSegment$okio2.limit = i15 + 2;
                        setSize$okio(size() + 2);
                    } else if (cCharAt2 >= 55296 && cCharAt2 <= 57343) {
                        int i16 = i7 + 1;
                        char cCharAt3 = i16 < i10 ? str.charAt(i16) : (char) 0;
                        if (cCharAt2 <= 56319 && 56320 <= cCharAt3 && cCharAt3 < 57344) {
                            int i17 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + IcTuple.NESTED_CLASS_FLAG;
                            Segment segmentWritableSegment$okio3 = writableSegment$okio(4);
                            byte[] bArr3 = segmentWritableSegment$okio3.data;
                            int i18 = segmentWritableSegment$okio3.limit;
                            bArr3[i18] = (byte) ((i17 >> 18) | 240);
                            bArr3[i18 + 1] = (byte) (((i17 >> 12) & 63) | 128);
                            bArr3[i18 + 2] = (byte) (((i17 >> 6) & 63) | 128);
                            bArr3[i18 + 3] = (byte) ((i17 & 63) | 128);
                            segmentWritableSegment$okio3.limit = i18 + 4;
                            setSize$okio(size() + 4);
                            i7 += 2;
                        } else {
                            writeByte(63);
                            i7 = i16;
                        }
                    } else {
                        Segment segmentWritableSegment$okio4 = writableSegment$okio(3);
                        byte[] bArr4 = segmentWritableSegment$okio4.data;
                        int i19 = segmentWritableSegment$okio4.limit;
                        bArr4[i19] = (byte) ((cCharAt2 >> '\f') | 224);
                        bArr4[i19 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                        bArr4[i19 + 2] = (byte) ((cCharAt2 & '?') | 128);
                        segmentWritableSegment$okio4.limit = i19 + 3;
                        setSize$okio(size() + 3);
                    }
                    i7++;
                }
            }
            return this;
        }
        throw new IllegalArgumentException(a.i("endIndex < beginIndex: ", i10, i7, " < ").toString());
    }

    @Override // okio.BufferedSource
    public void readFully(byte[] bArr) throws EOFException {
        i.e(bArr, "sink");
        int i7 = 0;
        while (i7 < bArr.length) {
            int i10 = read(bArr, i7, bArr.length - i7);
            if (i10 == -1) {
                throw new EOFException();
            }
            i7 += i10;
        }
    }

    @Override // okio.BufferedSink
    public Buffer writeString(String str, int i7, int i10, Charset charset) {
        i.e(str, "string");
        i.e(charset, "charset");
        if (i7 < 0) {
            throw new IllegalArgumentException(a.f(i7, "beginIndex < 0: ").toString());
        }
        if (i10 >= i7) {
            if (i10 <= str.length()) {
                if (charset.equals(sa.a.f9101a)) {
                    return writeUtf8(str, i7, i10);
                }
                String strSubstring = str.substring(i7, i10);
                i.d(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                byte[] bytes = strSubstring.getBytes(charset);
                i.d(bytes, "this as java.lang.String).getBytes(charset)");
                return write(bytes, 0, bytes.length);
            }
            StringBuilder sbS = c.s("endIndex > string.length: ", i10, " > ");
            sbS.append(str.length());
            throw new IllegalArgumentException(sbS.toString().toString());
        }
        throw new IllegalArgumentException(a.i("endIndex < beginIndex: ", i10, i7, " < ").toString());
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        i.e(byteBuffer, "source");
        int iRemaining = byteBuffer.remaining();
        int i7 = iRemaining;
        while (i7 > 0) {
            Segment segmentWritableSegment$okio = writableSegment$okio(1);
            int iMin = Math.min(i7, 8192 - segmentWritableSegment$okio.limit);
            byteBuffer.get(segmentWritableSegment$okio.data, segmentWritableSegment$okio.limit, iMin);
            i7 -= iMin;
            segmentWritableSegment$okio.limit += iMin;
        }
        this.size += (long) iRemaining;
        return iRemaining;
    }

    @Override // okio.BufferedSource
    public int read(byte[] bArr) {
        i.e(bArr, "sink");
        return read(bArr, 0, bArr.length);
    }

    private final void readFrom(InputStream inputStream, long j, boolean z10) throws IOException {
        while (true) {
            if (j <= 0 && !z10) {
                return;
            }
            Segment segmentWritableSegment$okio = writableSegment$okio(1);
            int i7 = inputStream.read(segmentWritableSegment$okio.data, segmentWritableSegment$okio.limit, (int) Math.min(j, 8192 - segmentWritableSegment$okio.limit));
            if (i7 == -1) {
                if (segmentWritableSegment$okio.pos == segmentWritableSegment$okio.limit) {
                    this.head = segmentWritableSegment$okio.pop();
                    SegmentPool.recycle(segmentWritableSegment$okio);
                }
                if (!z10) {
                    throw new EOFException();
                }
                return;
            }
            segmentWritableSegment$okio.limit += i7;
            long j3 = i7;
            this.size += j3;
            j -= j3;
        }
    }

    @Override // okio.BufferedSource
    public int read(byte[] bArr, int i7, int i10) {
        i.e(bArr, "sink");
        SegmentedByteString.checkOffsetAndCount(bArr.length, i7, i10);
        Segment segment = this.head;
        if (segment == null) {
            return -1;
        }
        int iMin = Math.min(i10, segment.limit - segment.pos);
        byte[] bArr2 = segment.data;
        int i11 = segment.pos;
        j.C(bArr2, i7, bArr, i11, i11 + iMin);
        segment.pos += iMin;
        setSize$okio(size() - ((long) iMin));
        if (segment.pos == segment.limit) {
            this.head = segment.pop();
            SegmentPool.recycle(segment);
        }
        return iMin;
    }

    public final Buffer copyTo(Buffer buffer, long j) {
        i.e(buffer, "out");
        return copyTo(buffer, j, this.size - j);
    }

    @Override // okio.BufferedSink
    public Buffer write(ByteString byteString) {
        i.e(byteString, "byteString");
        byteString.write$okio(this, 0, byteString.size());
        return this;
    }

    public final Buffer copyTo(Buffer buffer, long j, long j3) {
        i.e(buffer, "out");
        long j4 = j;
        SegmentedByteString.checkOffsetAndCount(size(), j4, j3);
        if (j3 != 0) {
            buffer.setSize$okio(buffer.size() + j3);
            Segment segment = this.head;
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
                Segment segment3 = buffer.head;
                if (segment3 == null) {
                    segmentSharedCopy.prev = segmentSharedCopy;
                    segmentSharedCopy.next = segmentSharedCopy;
                    buffer.head = segmentSharedCopy;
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
        return this;
    }

    @Override // okio.BufferedSink
    public Buffer write(ByteString byteString, int i7, int i10) {
        i.e(byteString, "byteString");
        byteString.write$okio(this, i7, i10);
        return this;
    }

    @Override // okio.BufferedSink
    public Buffer write(byte[] bArr) {
        i.e(bArr, "source");
        return write(bArr, 0, bArr.length);
    }

    @Override // okio.BufferedSink
    public Buffer write(byte[] bArr, int i7, int i10) {
        i.e(bArr, "source");
        long j = i10;
        SegmentedByteString.checkOffsetAndCount(bArr.length, i7, j);
        int i11 = i10 + i7;
        while (i7 < i11) {
            Segment segmentWritableSegment$okio = writableSegment$okio(1);
            int iMin = Math.min(i11 - i7, 8192 - segmentWritableSegment$okio.limit);
            int i12 = i7 + iMin;
            j.C(bArr, segmentWritableSegment$okio.limit, segmentWritableSegment$okio.data, i7, i12);
            segmentWritableSegment$okio.limit += iMin;
            i7 = i12;
        }
        setSize$okio(size() + j);
        return this;
    }

    @Override // okio.Source
    public long read(Buffer buffer, long j) {
        i.e(buffer, "sink");
        if (j < 0) {
            throw new IllegalArgumentException(a.j("byteCount < 0: ", j).toString());
        }
        if (size() == 0) {
            return -1L;
        }
        if (j > size()) {
            j = size();
        }
        buffer.write(this, j);
        return j;
    }

    @Override // okio.BufferedSink
    public Buffer write(Source source, long j) throws EOFException {
        i.e(source, "source");
        while (j > 0) {
            long j3 = source.read(this, j);
            if (j3 == -1) {
                throw new EOFException();
            }
            j -= j3;
        }
        return this;
    }

    @Override // okio.BufferedSource
    public long indexOf(ByteString byteString, long j) {
        int i7;
        long j3 = j;
        i.e(byteString, "bytes");
        if (byteString.size() <= 0) {
            throw new IllegalArgumentException("bytes is empty");
        }
        long size = 0;
        if (j3 >= 0) {
            Segment segment = this.head;
            if (segment == null) {
                return -1L;
            }
            if (size() - j3 < j3) {
                size = size();
                while (size > j3) {
                    segment = segment.prev;
                    i.b(segment);
                    size -= (long) (segment.limit - segment.pos);
                }
                byte[] bArrInternalArray$okio = byteString.internalArray$okio();
                byte b10 = bArrInternalArray$okio[0];
                int size2 = byteString.size();
                long size3 = (size() - ((long) size2)) + 1;
                while (size < size3) {
                    byte[] bArr = segment.data;
                    int iMin = (int) Math.min(segment.limit, (((long) segment.pos) + size3) - size);
                    i7 = (int) ((((long) segment.pos) + j3) - size);
                    while (i7 < iMin) {
                        if (bArr[i7] != b10 || !okio.internal.Buffer.rangeEquals(segment, i7 + 1, bArrInternalArray$okio, 1, size2)) {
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
            long size5 = (size() - ((long) size4)) + 1;
            while (size < size5) {
                byte[] bArr2 = segment.data;
                long j6 = size5;
                int iMin2 = (int) Math.min(segment.limit, (((long) segment.pos) + size5) - size);
                i7 = (int) ((((long) segment.pos) + j3) - size);
                while (i7 < iMin2) {
                    if (bArr2[i7] == b11 && okio.internal.Buffer.rangeEquals(segment, i7 + 1, bArrInternalArray$okio2, 1, size4)) {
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

    @Override // okio.Sink
    public void write(Buffer buffer, long j) {
        Segment segment;
        i.e(buffer, "source");
        if (buffer != this) {
            SegmentedByteString.checkOffsetAndCount(buffer.size(), 0L, j);
            while (j > 0) {
                Segment segment2 = buffer.head;
                i.b(segment2);
                int i7 = segment2.limit;
                Segment segment3 = buffer.head;
                i.b(segment3);
                if (j < i7 - segment3.pos) {
                    Segment segment4 = this.head;
                    if (segment4 != null) {
                        i.b(segment4);
                        segment = segment4.prev;
                    } else {
                        segment = null;
                    }
                    if (segment != null && segment.owner) {
                        if ((((long) segment.limit) + j) - ((long) (segment.shared ? 0 : segment.pos)) <= 8192) {
                            Segment segment5 = buffer.head;
                            i.b(segment5);
                            segment5.writeTo(segment, (int) j);
                            buffer.setSize$okio(buffer.size() - j);
                            setSize$okio(size() + j);
                            return;
                        }
                    }
                    Segment segment6 = buffer.head;
                    i.b(segment6);
                    buffer.head = segment6.split((int) j);
                }
                Segment segment7 = buffer.head;
                i.b(segment7);
                long j3 = segment7.limit - segment7.pos;
                buffer.head = segment7.pop();
                Segment segment8 = this.head;
                if (segment8 == null) {
                    this.head = segment7;
                    segment7.prev = segment7;
                    segment7.next = segment7;
                } else {
                    i.b(segment8);
                    Segment segment9 = segment8.prev;
                    i.b(segment9);
                    segment9.push(segment7).compact();
                }
                buffer.setSize$okio(buffer.size() - j3);
                setSize$okio(size() + j3);
                j -= j3;
            }
            return;
        }
        throw new IllegalArgumentException("source == this");
    }
}
