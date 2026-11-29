package org.apache.commons.compress.compressors.lzw;

import a0.c;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;
import org.apache.commons.compress.MemoryLimitException;
import org.apache.commons.compress.compressors.CompressorInputStream;
import org.apache.commons.compress.utils.BitInputStream;
import org.apache.commons.compress.utils.InputStreamStatistics;

/* JADX INFO: loaded from: classes.dex */
public abstract class LZWInputStream extends CompressorInputStream implements InputStreamStatistics {
    protected static final int DEFAULT_CODE_SIZE = 9;
    protected static final int UNUSED_PREFIX = -1;
    private byte[] characters;
    protected final BitInputStream in;
    private byte[] outputStack;
    private int outputStackLocation;
    private int[] prefixes;
    private byte previousCodeFirstChar;
    private int tableSize;
    private final byte[] oneByte = new byte[1];
    private int clearCode = -1;
    private int codeSize = 9;
    private int previousCode = -1;

    public LZWInputStream(InputStream inputStream, ByteOrder byteOrder) {
        this.in = new BitInputStream(inputStream, byteOrder);
    }

    private int readFromStack(byte[] bArr, int i7, int i10) {
        int length = this.outputStack.length - this.outputStackLocation;
        if (length <= 0) {
            return 0;
        }
        int iMin = Math.min(length, i10);
        System.arraycopy(this.outputStack, this.outputStackLocation, bArr, i7, iMin);
        this.outputStackLocation += iMin;
        return iMin;
    }

    public abstract int addEntry(int i7, byte b10);

    public int addEntry(int i7, byte b10, int i10) {
        int i11 = this.tableSize;
        if (i11 >= i10) {
            return -1;
        }
        this.prefixes[i11] = i7;
        this.characters[i11] = b10;
        this.tableSize = i11 + 1;
        return i11;
    }

    public int addRepeatOfPreviousCode() throws IOException {
        int i7 = this.previousCode;
        if (i7 != -1) {
            return addEntry(i7, this.previousCodeFirstChar);
        }
        throw new IOException("The first code can't be a reference to its preceding code");
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.in.close();
    }

    public abstract int decompressNextSymbol();

    public int expandCodeToOutputStack(int i7, boolean z10) {
        int i10 = i7;
        while (i10 >= 0) {
            byte[] bArr = this.outputStack;
            int i11 = this.outputStackLocation - 1;
            this.outputStackLocation = i11;
            bArr[i11] = this.characters[i10];
            i10 = this.prefixes[i10];
        }
        int i12 = this.previousCode;
        if (i12 != -1 && !z10) {
            addEntry(i12, this.outputStack[this.outputStackLocation]);
        }
        this.previousCode = i7;
        byte[] bArr2 = this.outputStack;
        int i13 = this.outputStackLocation;
        this.previousCodeFirstChar = bArr2[i13];
        return i13;
    }

    public int getClearCode() {
        return this.clearCode;
    }

    public int getCodeSize() {
        return this.codeSize;
    }

    @Override // org.apache.commons.compress.utils.InputStreamStatistics
    public long getCompressedCount() {
        return this.in.getBytesRead();
    }

    public int getPrefix(int i7) {
        return this.prefixes[i7];
    }

    public int getPrefixesLength() {
        return this.prefixes.length;
    }

    public int getTableSize() {
        return this.tableSize;
    }

    public void incrementCodeSize() {
        this.codeSize++;
    }

    public void initializeTables(int i7) {
        int i10 = 1 << i7;
        if (i10 < 256 || getCodeSize() > i7) {
            throw new IllegalArgumentException(c.l("maxCodeSize ", i7, " is out of bounds."));
        }
        this.prefixes = new int[i10];
        this.characters = new byte[i10];
        this.outputStack = new byte[i10];
        this.outputStackLocation = i10;
        for (int i11 = 0; i11 < 256; i11++) {
            this.prefixes[i11] = -1;
            this.characters[i11] = (byte) i11;
        }
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        int i7 = read(this.oneByte);
        return i7 < 0 ? i7 : this.oneByte[0] & 255;
    }

    public int readNextCode() {
        int i7 = this.codeSize;
        if (i7 <= 31) {
            return (int) this.in.readBits(i7);
        }
        throw new IllegalArgumentException("Code size must not be bigger than 31");
    }

    public void resetCodeSize() {
        setCodeSize(9);
    }

    public void resetPreviousCode() {
        this.previousCode = -1;
    }

    public void setClearCode(int i7) {
        this.clearCode = 1 << (i7 - 1);
    }

    public void setCodeSize(int i7) {
        this.codeSize = i7;
    }

    public void setPrefix(int i7, int i10) {
        this.prefixes[i7] = i10;
    }

    public void setTableSize(int i7) {
        this.tableSize = i7;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i7, int i10) {
        if (i10 == 0) {
            return 0;
        }
        int fromStack = readFromStack(bArr, i7, i10);
        while (true) {
            int i11 = i10 - fromStack;
            if (i11 > 0) {
                int iDecompressNextSymbol = decompressNextSymbol();
                if (iDecompressNextSymbol < 0) {
                    if (fromStack <= 0) {
                        return iDecompressNextSymbol;
                    }
                    count(fromStack);
                    return fromStack;
                }
                fromStack += readFromStack(bArr, i7 + fromStack, i11);
            } else {
                count(fromStack);
                return fromStack;
            }
        }
    }

    public void initializeTables(int i7, int i10) throws MemoryLimitException {
        if (i7 > 0) {
            if (i10 > -1) {
                long j = (((long) (1 << i7)) * 6) >> 10;
                if (j > i10) {
                    throw new MemoryLimitException(j, i10);
                }
            }
            initializeTables(i7);
            return;
        }
        throw new IllegalArgumentException(c.l("maxCodeSize is ", i7, ", must be bigger than 0"));
    }
}
