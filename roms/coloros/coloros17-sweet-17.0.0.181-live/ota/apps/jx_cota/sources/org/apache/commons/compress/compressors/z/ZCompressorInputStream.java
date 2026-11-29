package org.apache.commons.compress.compressors.z;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.compressors.lzw.LZWInputStream;

/* JADX INFO: loaded from: classes.dex */
public class ZCompressorInputStream extends LZWInputStream {
    private static final int BLOCK_MODE_MASK = 128;
    private static final int MAGIC_1 = 31;
    private static final int MAGIC_2 = 157;
    private static final int MAX_CODE_SIZE_MASK = 31;
    private final boolean blockMode;
    private final int maxCodeSize;
    private long totalCodesRead;

    public ZCompressorInputStream(InputStream inputStream) {
        this(inputStream, -1);
    }

    private void clearEntries() {
        setTableSize((this.blockMode ? 1 : 0) + CpioConstants.C_IRUSR);
    }

    public static boolean matches(byte[] bArr, int i7) {
        return i7 > 3 && bArr[0] == 31 && bArr[1] == -99;
    }

    private void reAlignReading() {
        long j = 8 - (this.totalCodesRead % 8);
        if (j == 8) {
            j = 0;
        }
        for (long j3 = 0; j3 < j; j3++) {
            readNextCode();
        }
        this.in.clearBitCache();
    }

    @Override // org.apache.commons.compress.compressors.lzw.LZWInputStream
    public int addEntry(int i7, byte b10) {
        int codeSize = 1 << getCodeSize();
        int iAddEntry = addEntry(i7, b10, codeSize);
        if (getTableSize() == codeSize && getCodeSize() < this.maxCodeSize) {
            reAlignReading();
            incrementCodeSize();
        }
        return iAddEntry;
    }

    @Override // org.apache.commons.compress.compressors.lzw.LZWInputStream
    public int decompressNextSymbol() throws IOException {
        int nextCode = readNextCode();
        if (nextCode < 0) {
            return -1;
        }
        boolean z10 = false;
        if (this.blockMode && nextCode == getClearCode()) {
            clearEntries();
            reAlignReading();
            resetCodeSize();
            resetPreviousCode();
            return 0;
        }
        if (nextCode == getTableSize()) {
            addRepeatOfPreviousCode();
            z10 = true;
        } else if (nextCode > getTableSize()) {
            throw new IOException(String.format("Invalid %d bit code 0x%x", Integer.valueOf(getCodeSize()), Integer.valueOf(nextCode)));
        }
        return expandCodeToOutputStack(nextCode, z10);
    }

    @Override // org.apache.commons.compress.compressors.lzw.LZWInputStream
    public int readNextCode() {
        int nextCode = super.readNextCode();
        if (nextCode >= 0) {
            this.totalCodesRead++;
        }
        return nextCode;
    }

    public ZCompressorInputStream(InputStream inputStream, int i7) throws IOException {
        super(inputStream, ByteOrder.LITTLE_ENDIAN);
        int bits = (int) this.in.readBits(8);
        int bits2 = (int) this.in.readBits(8);
        int bits3 = (int) this.in.readBits(8);
        if (bits != 31 || bits2 != MAGIC_2 || bits3 < 0) {
            throw new IOException("Input is not in .Z format");
        }
        boolean z10 = (bits3 & 128) != 0;
        this.blockMode = z10;
        int i10 = bits3 & 31;
        this.maxCodeSize = i10;
        if (z10) {
            setClearCode(9);
        }
        initializeTables(i10, i7);
        clearEntries();
    }
}
