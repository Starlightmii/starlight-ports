package org.apache.commons.compress.archivers.dump;

import a0.c;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import org.apache.commons.compress.utils.ExactMath;
import org.apache.commons.compress.utils.IOUtils;

/* JADX INFO: loaded from: classes.dex */
final class TapeInputStream extends FilterInputStream {
    private static final int RECORD_SIZE = 1024;
    private byte[] blockBuffer;
    private int blockSize;
    private long bytesRead;
    private int currBlkIdx;
    private boolean isCompressed;
    private int readOffset;

    /* JADX INFO: renamed from: org.apache.commons.compress.archivers.dump.TapeInputStream$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$apache$commons$compress$archivers$dump$DumpArchiveConstants$COMPRESSION_TYPE;

        static {
            int[] iArr = new int[DumpArchiveConstants.COMPRESSION_TYPE.values().length];
            $SwitchMap$org$apache$commons$compress$archivers$dump$DumpArchiveConstants$COMPRESSION_TYPE = iArr;
            try {
                iArr[DumpArchiveConstants.COMPRESSION_TYPE.ZLIB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$apache$commons$compress$archivers$dump$DumpArchiveConstants$COMPRESSION_TYPE[DumpArchiveConstants.COMPRESSION_TYPE.BZLIB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$apache$commons$compress$archivers$dump$DumpArchiveConstants$COMPRESSION_TYPE[DumpArchiveConstants.COMPRESSION_TYPE.LZO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public TapeInputStream(InputStream inputStream) {
        super(inputStream);
        this.blockBuffer = new byte[1024];
        this.currBlkIdx = -1;
        this.blockSize = 1024;
        this.readOffset = 1024;
    }

    private void readBlock(boolean z10) throws IOException {
        if (((FilterInputStream) this).in == null) {
            throw new IOException("Input buffer is closed");
        }
        if (!this.isCompressed || this.currBlkIdx == -1) {
            readFully(this.blockBuffer, 0, this.blockSize);
            this.bytesRead += (long) this.blockSize;
        } else {
            readFully(this.blockBuffer, 0, 4);
            this.bytesRead += 4;
            int iConvert32 = DumpArchiveUtil.convert32(this.blockBuffer, 0);
            if ((iConvert32 & 1) == 1) {
                int i7 = iConvert32 >> 1;
                int i10 = (iConvert32 >> 4) & 268435455;
                byte[] range = readRange(i10);
                this.bytesRead += (long) i10;
                if (z10) {
                    int i11 = AnonymousClass1.$SwitchMap$org$apache$commons$compress$archivers$dump$DumpArchiveConstants$COMPRESSION_TYPE[DumpArchiveConstants.COMPRESSION_TYPE.find(i7 & 3).ordinal()];
                    if (i11 != 1) {
                        if (i11 == 2) {
                            throw new UnsupportedCompressionAlgorithmException("BZLIB2");
                        }
                        if (i11 == 3) {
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
                        } catch (DataFormatException e10) {
                            throw new DumpArchiveException("Bad data", e10);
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

    private void readFully(byte[] bArr, int i7, int i10) throws ShortFileException {
        if (IOUtils.readFully(((FilterInputStream) this).in, bArr, i7, i10) < i10) {
            throw new ShortFileException();
        }
    }

    private byte[] readRange(int i7) throws ShortFileException {
        byte[] range = IOUtils.readRange(((FilterInputStream) this).in, i7);
        if (range.length >= i7) {
            return range;
        }
        throw new ShortFileException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() {
        int i7 = this.readOffset;
        int i10 = this.blockSize;
        return i7 < i10 ? i10 - i7 : ((FilterInputStream) this).in.available();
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
    public int read() {
        throw new IllegalArgumentException("All reads must be multiple of record size (1024 bytes.");
    }

    public byte[] readRecord() {
        byte[] bArr = new byte[1024];
        if (-1 != read(bArr, 0, 1024)) {
            return bArr;
        }
        throw new ShortFileException();
    }

    public void resetBlockSize(int i7, boolean z10) {
        this.isCompressed = z10;
        if (i7 < 1) {
            throw new IOException(c.l("Block with ", i7, " records found, must be at least 1"));
        }
        int i10 = i7 * 1024;
        this.blockSize = i10;
        if (i10 < 1) {
            throw new IOException("Block size cannot be less than or equal to 0: " + this.blockSize);
        }
        byte[] bArr = this.blockBuffer;
        byte[] bArr2 = new byte[i10];
        this.blockBuffer = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, 1024);
        readFully(this.blockBuffer, 1024, this.blockSize - 1024);
        this.currBlkIdx = 0;
        this.readOffset = 1024;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) throws IOException {
        long j3 = 0;
        if (j % 1024 != 0) {
            throw new IllegalArgumentException("All reads must be multiple of record size (1024 bytes.");
        }
        while (j3 < j) {
            int i7 = this.readOffset;
            int i10 = this.blockSize;
            if (i7 == i10) {
                try {
                    readBlock(j - j3 < ((long) i10));
                } catch (ShortFileException unused) {
                    return -1L;
                }
            }
            int i11 = this.readOffset;
            long j4 = j - j3;
            long j6 = ((long) i11) + j4;
            int i12 = this.blockSize;
            if (j6 > i12) {
                j4 = ((long) i12) - ((long) i11);
            }
            this.readOffset = ExactMath.add(i11, j4);
            j3 += j4;
        }
        return j3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i7, int i10) throws IOException {
        int i11 = 0;
        if (i10 == 0) {
            return 0;
        }
        if (i10 % 1024 != 0) {
            throw new IllegalArgumentException("All reads must be multiple of record size (1024 bytes.");
        }
        while (i11 < i10) {
            if (this.readOffset == this.blockSize) {
                try {
                    readBlock(true);
                } catch (ShortFileException unused) {
                    return -1;
                }
            }
            int i12 = this.readOffset;
            int i13 = (i12 + i10) - i11;
            int i14 = this.blockSize;
            int i15 = i13 <= i14 ? i10 - i11 : i14 - i12;
            System.arraycopy(this.blockBuffer, i12, bArr, i7, i15);
            this.readOffset += i15;
            i11 += i15;
            i7 += i15;
        }
        return i11;
    }
}
