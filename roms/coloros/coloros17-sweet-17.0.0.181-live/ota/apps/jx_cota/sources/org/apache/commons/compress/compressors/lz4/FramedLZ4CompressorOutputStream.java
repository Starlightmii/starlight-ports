package org.apache.commons.compress.compressors.lz4;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.apache.commons.compress.compressors.CompressorOutputStream;
import org.apache.commons.compress.harmony.unpack200.IcTuple;
import org.apache.commons.compress.utils.ByteUtils;

/* JADX INFO: loaded from: classes.dex */
public class FramedLZ4CompressorOutputStream extends CompressorOutputStream {
    private static final byte[] END_MARK = new byte[4];
    private final byte[] blockData;
    private final byte[] blockDependencyBuffer;
    private final org.apache.commons.codec.digest.XXHash32 blockHash;
    private int collectedBlockDependencyBytes;
    private final org.apache.commons.codec.digest.XXHash32 contentHash;
    private int currentIndex;
    private boolean finished;
    private final byte[] oneByte;
    private final OutputStream out;
    private final Parameters params;

    public enum BlockSize {
        K64(IcTuple.NESTED_CLASS_FLAG, 4),
        K256(262144, 5),
        M1(1048576, 6),
        M4(4194304, 7);

        private final int index;
        private final int size;

        BlockSize(int i7, int i10) {
            this.size = i7;
            this.index = i10;
        }

        public int getIndex() {
            return this.index;
        }

        public int getSize() {
            return this.size;
        }
    }

    public static class Parameters {
        public static final Parameters DEFAULT = new Parameters(BlockSize.M4, true, false, false);
        private final BlockSize blockSize;
        private final org.apache.commons.compress.compressors.lz77support.Parameters lz77params;
        private final boolean withBlockChecksum;
        private final boolean withBlockDependency;
        private final boolean withContentChecksum;

        public Parameters(BlockSize blockSize) {
            this(blockSize, true, false, false);
        }

        public String toString() {
            return "LZ4 Parameters with BlockSize " + this.blockSize + ", withContentChecksum " + this.withContentChecksum + ", withBlockChecksum " + this.withBlockChecksum + ", withBlockDependency " + this.withBlockDependency;
        }

        public Parameters(BlockSize blockSize, boolean z10, boolean z11, boolean z12) {
            this(blockSize, z10, z11, z12, BlockLZ4CompressorOutputStream.createParameterBuilder().build());
        }

        public Parameters(BlockSize blockSize, boolean z10, boolean z11, boolean z12, org.apache.commons.compress.compressors.lz77support.Parameters parameters) {
            this.blockSize = blockSize;
            this.withContentChecksum = z10;
            this.withBlockChecksum = z11;
            this.withBlockDependency = z12;
            this.lz77params = parameters;
        }

        public Parameters(BlockSize blockSize, org.apache.commons.compress.compressors.lz77support.Parameters parameters) {
            this(blockSize, true, false, false, parameters);
        }
    }

    public FramedLZ4CompressorOutputStream(OutputStream outputStream) {
        this(outputStream, Parameters.DEFAULT);
    }

    private void appendToBlockDependencyBuffer(byte[] bArr, int i7, int i10) {
        int iMin = Math.min(i10, this.blockDependencyBuffer.length);
        if (iMin > 0) {
            byte[] bArr2 = this.blockDependencyBuffer;
            int length = bArr2.length - iMin;
            if (length > 0) {
                System.arraycopy(bArr2, iMin, bArr2, 0, length);
            }
            System.arraycopy(bArr, i7, this.blockDependencyBuffer, length, iMin);
            this.collectedBlockDependencyBytes = Math.min(this.collectedBlockDependencyBytes + iMin, this.blockDependencyBuffer.length);
        }
    }

    private void flushBlock() throws IOException {
        if (this.currentIndex == 0) {
            return;
        }
        boolean z10 = this.params.withBlockDependency;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        BlockLZ4CompressorOutputStream blockLZ4CompressorOutputStream = new BlockLZ4CompressorOutputStream(byteArrayOutputStream, this.params.lz77params);
        if (z10) {
            try {
                byte[] bArr = this.blockDependencyBuffer;
                int length = bArr.length;
                int i7 = this.collectedBlockDependencyBytes;
                blockLZ4CompressorOutputStream.prefill(bArr, length - i7, i7);
            } catch (Throwable th) {
                try {
                    blockLZ4CompressorOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        blockLZ4CompressorOutputStream.write(this.blockData, 0, this.currentIndex);
        blockLZ4CompressorOutputStream.close();
        if (z10) {
            appendToBlockDependencyBuffer(this.blockData, 0, this.currentIndex);
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        int length2 = byteArray.length;
        int i10 = this.currentIndex;
        if (length2 > i10) {
            ByteUtils.toLittleEndian(this.out, Integer.MIN_VALUE | i10, 4);
            this.out.write(this.blockData, 0, this.currentIndex);
            if (this.params.withBlockChecksum) {
                this.blockHash.update(this.blockData, 0, this.currentIndex);
            }
        } else {
            ByteUtils.toLittleEndian(this.out, byteArray.length, 4);
            this.out.write(byteArray);
            if (this.params.withBlockChecksum) {
                this.blockHash.update(byteArray, 0, byteArray.length);
            }
        }
        if (this.params.withBlockChecksum) {
            ByteUtils.toLittleEndian(this.out, this.blockHash.getValue(), 4);
            this.blockHash.reset();
        }
        this.currentIndex = 0;
    }

    private void writeFrameDescriptor() throws IOException {
        int i7 = !this.params.withBlockDependency ? 96 : 64;
        if (this.params.withContentChecksum) {
            i7 |= 4;
        }
        if (this.params.withBlockChecksum) {
            i7 |= 16;
        }
        this.out.write(i7);
        this.contentHash.update(i7);
        int index = (this.params.blockSize.getIndex() << 4) & 112;
        this.out.write(index);
        this.contentHash.update(index);
        this.out.write((int) ((this.contentHash.getValue() >> 8) & 255));
        this.contentHash.reset();
    }

    private void writeTrailer() throws IOException {
        this.out.write(END_MARK);
        if (this.params.withContentChecksum) {
            ByteUtils.toLittleEndian(this.out, this.contentHash.getValue(), 4);
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            finish();
        } finally {
            this.out.close();
        }
    }

    public void finish() throws IOException {
        if (this.finished) {
            return;
        }
        flushBlock();
        writeTrailer();
        this.finished = true;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i7, int i10) throws IOException {
        if (this.params.withContentChecksum) {
            this.contentHash.update(bArr, i7, i10);
        }
        int length = this.blockData.length - this.currentIndex;
        while (i10 > 0) {
            int iMin = Math.min(i10, length);
            System.arraycopy(bArr, i7, this.blockData, this.currentIndex, iMin);
            i7 += iMin;
            length -= iMin;
            i10 -= iMin;
            this.currentIndex += iMin;
            if (length == 0) {
                flushBlock();
                length = this.blockData.length;
            }
        }
    }

    public FramedLZ4CompressorOutputStream(OutputStream outputStream, Parameters parameters) throws IOException {
        this.oneByte = new byte[1];
        this.contentHash = new org.apache.commons.codec.digest.XXHash32();
        this.params = parameters;
        this.blockData = new byte[parameters.blockSize.getSize()];
        this.out = outputStream;
        this.blockHash = parameters.withBlockChecksum ? new org.apache.commons.codec.digest.XXHash32() : null;
        outputStream.write(FramedLZ4CompressorInputStream.LZ4_SIGNATURE);
        writeFrameDescriptor();
        this.blockDependencyBuffer = parameters.withBlockDependency ? new byte[IcTuple.NESTED_CLASS_FLAG] : null;
    }

    @Override // java.io.OutputStream
    public void write(int i7) throws IOException {
        byte[] bArr = this.oneByte;
        bArr[0] = (byte) (i7 & 255);
        write(bArr);
    }
}
