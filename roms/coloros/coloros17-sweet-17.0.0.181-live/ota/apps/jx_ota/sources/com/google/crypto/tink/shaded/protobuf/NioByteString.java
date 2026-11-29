package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.lang.ref.SoftReference;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.WritableByteChannel;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.List;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
final class NioByteString extends ByteString.LeafByteString {
    private final ByteBuffer buffer;

    public NioByteString(ByteBuffer byteBuffer) {
        l0.a(byteBuffer, "buffer");
        this.buffer = byteBuffer.slice().order(ByteOrder.nativeOrder());
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("NioByteString instances are not to be serialized directly");
    }

    private Object writeReplace() {
        return ByteString.copyFrom(this.buffer.slice());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public ByteBuffer asReadOnlyByteBuffer() {
        return this.buffer.asReadOnlyBuffer();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public List<ByteBuffer> asReadOnlyByteBufferList() {
        return Collections.singletonList(asReadOnlyByteBuffer());
    }

    public final ByteBuffer b(int i9, int i10) {
        if (i9 < this.buffer.position() || i10 > this.buffer.limit() || i9 > i10) {
            throw new IllegalArgumentException(String.format("Invalid indices [%d, %d]", Integer.valueOf(i9), Integer.valueOf(i10)));
        }
        ByteBuffer byteBufferSlice = this.buffer.slice();
        byteBufferSlice.position(i9 - this.buffer.position());
        byteBufferSlice.limit(i10 - this.buffer.position());
        return byteBufferSlice;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public byte byteAt(int i9) {
        try {
            return this.buffer.get(i9);
        } catch (ArrayIndexOutOfBoundsException e3) {
            throw e3;
        } catch (IndexOutOfBoundsException e10) {
            throw new ArrayIndexOutOfBoundsException(e10.getMessage());
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public void copyTo(ByteBuffer byteBuffer) {
        byteBuffer.put(this.buffer.slice());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public void copyToInternal(byte[] bArr, int i9, int i10, int i11) {
        ByteBuffer byteBufferSlice = this.buffer.slice();
        byteBufferSlice.position(i9);
        byteBufferSlice.get(bArr, i10, i11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ByteString)) {
            return false;
        }
        ByteString byteString = (ByteString) obj;
        if (size() != byteString.size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (obj instanceof NioByteString) {
            return this.buffer.equals(((NioByteString) obj).buffer);
        }
        return obj instanceof RopeByteString ? obj.equals(this) : this.buffer.equals(byteString.asReadOnlyByteBuffer());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString.LeafByteString
    public boolean equalsRange(ByteString byteString, int i9, int i10) {
        return substring(0, i10).equals(byteString.substring(i9, i10 + i9));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public byte internalByteAt(int i9) {
        return byteAt(i9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public boolean isValidUtf8() {
        ByteBuffer byteBuffer = this.buffer;
        y1 y1Var = z1.f6917a;
        return z1.f6917a.V(0, byteBuffer.position(), byteBuffer.remaining(), byteBuffer) == 0;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public r newCodedInput() {
        ByteBuffer byteBuffer = this.buffer;
        if (byteBuffer.hasArray()) {
            return r.f(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.remaining(), true);
        }
        if (byteBuffer.isDirect() && x1.f6907e) {
            return new q(byteBuffer);
        }
        int iRemaining = byteBuffer.remaining();
        byte[] bArr = new byte[iRemaining];
        byteBuffer.duplicate().get(bArr);
        return r.f(bArr, 0, iRemaining, true);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public InputStream newInput() {
        return new b1(this);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public int partialHash(int i9, int i10, int i11) {
        for (int i12 = i10; i12 < i10 + i11; i12++) {
            i9 = (i9 * 31) + this.buffer.get(i12);
        }
        return i9;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public int partialIsValidUtf8(int i9, int i10, int i11) {
        ByteBuffer byteBuffer = this.buffer;
        return z1.f6917a.V(i9, i10, i11 + i10, byteBuffer);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public int size() {
        return this.buffer.remaining();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public ByteString substring(int i9, int i10) {
        try {
            return new NioByteString(b(i9, i10));
        } catch (ArrayIndexOutOfBoundsException e3) {
            throw e3;
        } catch (IndexOutOfBoundsException e10) {
            throw new ArrayIndexOutOfBoundsException(e10.getMessage());
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public String toStringInternal(Charset charset) {
        byte[] byteArray;
        int length;
        int iPosition;
        if (this.buffer.hasArray()) {
            byteArray = this.buffer.array();
            iPosition = this.buffer.position() + this.buffer.arrayOffset();
            length = this.buffer.remaining();
        } else {
            byteArray = toByteArray();
            length = byteArray.length;
            iPosition = 0;
        }
        return new String(byteArray, iPosition, length, charset);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public void writeTo(OutputStream outputStream) throws IOException {
        outputStream.write(toByteArray());
    }

    /* JADX WARN: Code duplicated, block: B:21:0x006b A[Catch: all -> 0x0047, TryCatch #1 {all -> 0x0047, blocks: (B:7:0x002b, B:9:0x0031, B:12:0x004a, B:14:0x0053, B:16:0x005b, B:20:0x0067, B:21:0x006b, B:26:0x0089, B:28:0x008c, B:33:0x00a3, B:35:0x00a9, B:30:0x0095, B:32:0x009b, B:24:0x0080), top: B:43:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:23:0x007f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0080 A[Catch: all -> 0x0047, TryCatch #1 {all -> 0x0047, blocks: (B:7:0x002b, B:9:0x0031, B:12:0x004a, B:14:0x0053, B:16:0x005b, B:20:0x0067, B:21:0x006b, B:26:0x0089, B:28:0x008c, B:33:0x00a3, B:35:0x00a9, B:30:0x0095, B:32:0x009b, B:24:0x0080), top: B:43:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0095 A[Catch: all -> 0x0047, TryCatch #1 {all -> 0x0047, blocks: (B:7:0x002b, B:9:0x0031, B:12:0x004a, B:14:0x0053, B:16:0x005b, B:20:0x0067, B:21:0x006b, B:26:0x0089, B:28:0x008c, B:33:0x00a3, B:35:0x00a9, B:30:0x0095, B:32:0x009b, B:24:0x0080), top: B:43:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:32:0x009b A[Catch: all -> 0x0047, TryCatch #1 {all -> 0x0047, blocks: (B:7:0x002b, B:9:0x0031, B:12:0x004a, B:14:0x0053, B:16:0x005b, B:20:0x0067, B:21:0x006b, B:26:0x0089, B:28:0x008c, B:33:0x00a3, B:35:0x00a9, B:30:0x0095, B:32:0x009b, B:24:0x0080), top: B:43:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00a9 A[Catch: all -> 0x0047, LOOP:0: B:33:0x00a3->B:35:0x00a9, LOOP_END, TRY_LEAVE, TryCatch #1 {all -> 0x0047, blocks: (B:7:0x002b, B:9:0x0031, B:12:0x004a, B:14:0x0053, B:16:0x005b, B:20:0x0067, B:21:0x006b, B:26:0x0089, B:28:0x008c, B:33:0x00a3, B:35:0x00a9, B:30:0x0095, B:32:0x009b, B:24:0x0080), top: B:43:0x002b }] */
    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public void writeToInternal(OutputStream outputStream, int i9, int i10) throws IOException {
        int iMax;
        ThreadLocal threadLocal;
        SoftReference softReference;
        int length;
        WritableByteChannel writableByteChannel;
        if (this.buffer.hasArray()) {
            outputStream.write(this.buffer.array(), this.buffer.position() + this.buffer.arrayOffset() + i9, i10);
            return;
        }
        ByteBuffer byteBufferB = b(i9, i10 + i9);
        ThreadLocal threadLocal2 = f.f6820a;
        int iPosition = byteBufferB.position();
        try {
            if (byteBufferB.hasArray()) {
                outputStream.write(byteBufferB.array(), byteBufferB.arrayOffset() + byteBufferB.position(), byteBufferB.remaining());
            } else {
                long j2 = f.c;
                byte[] bArr = null;
                if (j2 < 0 || !f.f6821b.isInstance(outputStream)) {
                    iMax = Math.max(byteBufferB.remaining(), Segment.SHARE_MINIMUM);
                    threadLocal = f.f6820a;
                    softReference = (SoftReference) threadLocal.get();
                    if (softReference == null) {
                        bArr = (byte[]) softReference.get();
                    }
                    if (bArr != null || ((length = bArr.length) < iMax && length < iMax * 0.5f)) {
                        bArr = new byte[iMax];
                        if (iMax <= 16384) {
                            threadLocal.set(new SoftReference(bArr));
                        }
                    }
                    while (byteBufferB.hasRemaining()) {
                        int iMin = Math.min(byteBufferB.remaining(), bArr.length);
                        byteBufferB.get(bArr, 0, iMin);
                        outputStream.write(bArr, 0, iMin);
                    }
                } else {
                    try {
                        writableByteChannel = (WritableByteChannel) x1.d.l(outputStream, j2);
                    } catch (ClassCastException unused) {
                        writableByteChannel = null;
                    }
                    if (writableByteChannel != null) {
                        writableByteChannel.write(byteBufferB);
                    } else {
                        iMax = Math.max(byteBufferB.remaining(), Segment.SHARE_MINIMUM);
                        threadLocal = f.f6820a;
                        softReference = (SoftReference) threadLocal.get();
                        if (softReference == null) {
                            bArr = (byte[]) softReference.get();
                        }
                        if (bArr != null) {
                            bArr = new byte[iMax];
                            if (iMax <= 16384) {
                                threadLocal.set(new SoftReference(bArr));
                            }
                        } else {
                            bArr = new byte[iMax];
                            if (iMax <= 16384) {
                                threadLocal.set(new SoftReference(bArr));
                            }
                        }
                        while (byteBufferB.hasRemaining()) {
                            int iMin2 = Math.min(byteBufferB.remaining(), bArr.length);
                            byteBufferB.get(bArr, 0, iMin2);
                            outputStream.write(bArr, 0, iMin2);
                        }
                    }
                }
            }
        } finally {
            byteBufferB.position(iPosition);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public void writeTo(g gVar) throws IOException {
        ByteBuffer byteBufferSlice = this.buffer.slice();
        t tVar = (t) gVar;
        tVar.getClass();
        int iRemaining = byteBufferSlice.remaining();
        try {
            byteBufferSlice.get(tVar.f6881b, tVar.d, iRemaining);
            tVar.d += iRemaining;
        } catch (IndexOutOfBoundsException e3) {
            throw new CodedOutputStream$OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(tVar.d), Integer.valueOf(tVar.c), Integer.valueOf(iRemaining)), e3);
        }
    }
}
