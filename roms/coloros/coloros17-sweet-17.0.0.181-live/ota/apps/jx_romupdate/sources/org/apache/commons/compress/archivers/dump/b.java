package org.apache.commons.compress.archivers.dump;

import defpackage.a9;
import defpackage.k3;
import defpackage.k6;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import org.apache.commons.compress.utils.ExactMath;
import org.apache.commons.compress.utils.IOUtils;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class b extends FilterInputStream {
    private static final int RECORD_SIZE = 1024;
    private byte[] blockBuffer;
    private int blockSize;
    private long bytesRead;
    private int currBlkIdx;
    private boolean isCompressed;
    private int readOffset;

    public b(InputStream inputStream) {
        super(inputStream);
        this.blockBuffer = new byte[1024];
        this.currBlkIdx = -1;
        this.blockSize = 1024;
        this.readOffset = 1024;
    }

    private void readBlock(boolean z) throws IOException {
        if (((FilterInputStream) this).in == null) {
            k3.y("Input buffer is closed");
            return;
        }
        if (!this.isCompressed || this.currBlkIdx == -1) {
            readFully(this.blockBuffer, 0, this.blockSize);
            this.bytesRead += (long) this.blockSize;
        } else {
            readFully(this.blockBuffer, 0, 4);
            this.bytesRead += 4;
            int iConvert32 = k6.convert32(this.blockBuffer, 0);
            if ((iConvert32 & 1) == 1) {
                int i = iConvert32 >> 1;
                int i2 = (iConvert32 >> 4) & 268435455;
                byte[] range = readRange(i2);
                this.bytesRead += (long) i2;
                if (z) {
                    int i3 = a.$SwitchMap$org$apache$commons$compress$archivers$dump$DumpArchiveConstants$COMPRESSION_TYPE[DumpArchiveConstants.COMPRESSION_TYPE.find(i & 3).ordinal()];
                    if (i3 != 1) {
                        if (i3 == 2) {
                            throw new UnsupportedCompressionAlgorithmException("BZLIB2");
                        }
                        if (i3 == 3) {
                            throw new UnsupportedCompressionAlgorithmException("LZO");
                        }
                        throw new UnsupportedCompressionAlgorithmException();
                    }
                    Inflater inflater = new Inflater();
                    try {
                        try {
                            inflater.setInput(range, 0, range.length);
                            if (inflater.inflate(this.blockBuffer) != this.blockSize) {
                                throw new ShortFileException();
                            }
                            inflater.end();
                        } catch (DataFormatException e) {
                            throw new DumpArchiveException("Bad data", e);
                        }
                    } catch (Throwable th) {
                        inflater.end();
                        throw th;
                    }
                    inflater.end();
                    throw th;
                }
                Arrays.fill(this.blockBuffer, (byte) 0);
            } else {
                readFully(this.blockBuffer, 0, this.blockSize);
                this.bytesRead += (long) this.blockSize;
            }
        }
        this.currBlkIdx++;
        this.readOffset = 0;
    }

    private void readFully(byte[] bArr, int i, int i2) throws ShortFileException {
        if (IOUtils.readFully(((FilterInputStream) this).in, bArr, i, i2) < i2) {
            throw new ShortFileException();
        }
    }

    private byte[] readRange(int i) throws ShortFileException {
        byte[] range = IOUtils.readRange(((FilterInputStream) this).in, i);
        if (range.length >= i) {
            return range;
        }
        throw new ShortFileException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() {
        int i = this.readOffset;
        int i2 = this.blockSize;
        return i < i2 ? i2 - i : ((FilterInputStream) this).in.available();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (((FilterInputStream) this).in == null || ((FilterInputStream) this).in == System.in) {
            return;
        }
        ((FilterInputStream) this).in.close();
    }

    public long getBytesRead() {
        return this.bytesRead;
    }

    public byte[] peek() {
        if (this.readOffset == this.blockSize) {
            try {
                readBlock(true);
            } catch (ShortFileException unused) {
                return null;
            }
        }
        byte[] bArr = new byte[1024];
        System.arraycopy(this.blockBuffer, this.readOffset, bArr, 0, 1024);
        return bArr;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = 0;
        if (i2 == 0) {
            return 0;
        }
        if (i2 % 1024 != 0) {
            k3.w("All reads must be multiple of record size (1024 bytes.");
            return 0;
        }
        while (i3 < i2) {
            if (this.readOffset == this.blockSize) {
                try {
                    readBlock(true);
                } catch (ShortFileException unused) {
                    return -1;
                }
            }
            int i4 = this.readOffset;
            int i5 = (i4 + i2) - i3;
            int i6 = this.blockSize;
            int i7 = i5 <= i6 ? i2 - i3 : i6 - i4;
            System.arraycopy(this.blockBuffer, i4, bArr, i, i7);
            this.readOffset += i7;
            i3 += i7;
            i += i7;
        }
        return i3;
    }

    public byte[] readRecord() {
        byte[] bArr = new byte[1024];
        if (-1 != read(bArr, 0, 1024)) {
            return bArr;
        }
        throw new ShortFileException();
    }

    public void resetBlockSize(int i, boolean z) {
        this.isCompressed = z;
        if (i < 1) {
            k3.y(a9.b("Block with ", i, " records found, must be at least 1"));
            return;
        }
        int i2 = i * 1024;
        this.blockSize = i2;
        if (i2 < 1) {
            k3.e(this.blockSize, "Block size cannot be less than or equal to 0: ");
            return;
        }
        byte[] bArr = this.blockBuffer;
        byte[] bArr2 = new byte[i2];
        this.blockBuffer = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, 1024);
        readFully(this.blockBuffer, 1024, this.blockSize - 1024);
        this.currBlkIdx = 0;
        this.readOffset = 1024;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) throws IOException {
        long j2 = 0;
        if (j % 1024 != 0) {
            k3.w("All reads must be multiple of record size (1024 bytes.");
            return 0L;
        }
        while (j2 < j) {
            int i = this.readOffset;
            int i2 = this.blockSize;
            if (i == i2) {
                try {
                    readBlock(j - j2 < ((long) i2));
                } catch (ShortFileException unused) {
                    return -1L;
                }
            }
            int i3 = this.readOffset;
            long j3 = j - j2;
            long j4 = ((long) i3) + j3;
            int i4 = this.blockSize;
            if (j4 > i4) {
                j3 = ((long) i4) - ((long) i3);
            }
            this.readOffset = ExactMath.add(i3, j3);
            j2 += j3;
        }
        return j2;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() {
        throw new IllegalArgumentException("All reads must be multiple of record size (1024 bytes.");
    }
}
