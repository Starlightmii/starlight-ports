package org.apache.commons.compress.archivers.cpio;

import defpackage.k3;
import defpackage.u5;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.apache.commons.compress.archivers.ArchiveInputStream;
import org.apache.commons.compress.archivers.zip.ZipEncoding;
import org.apache.commons.compress.archivers.zip.ZipEncodingHelper;
import org.apache.commons.compress.utils.ArchiveUtils;
import org.apache.commons.compress.utils.CharsetNames;
import org.apache.commons.compress.utils.IOUtils;
import org.apache.commons.compress.utils.ParsingUtils;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class CpioArchiveInputStream extends ArchiveInputStream<CpioArchiveEntry> implements CpioConstants {
    private final int blockSize;
    private boolean closed;
    private long crc;
    private CpioArchiveEntry entry;
    private long entryBytesRead;
    private boolean entryEOF;
    private final byte[] fourBytesBuf;
    private final byte[] sixBytesBuf;
    private final byte[] tmpbuf;
    private final byte[] twoBytesBuf;
    private final ZipEncoding zipEncoding;

    public CpioArchiveInputStream(InputStream inputStream, int i, String str) {
        super(inputStream, str);
        this.tmpbuf = new byte[4096];
        this.twoBytesBuf = new byte[2];
        this.fourBytesBuf = new byte[4];
        this.sixBytesBuf = new byte[6];
        ((FilterInputStream) this).in = inputStream;
        if (i <= 0) {
            k3.w("blockSize must be bigger than 0");
            throw null;
        }
        this.blockSize = i;
        this.zipEncoding = ZipEncodingHelper.getZipEncoding(str);
    }

    private void closeEntry() {
        while (skip(2147483647L) == 2147483647L) {
        }
    }

    private void ensureOpen() throws IOException {
        if (this.closed) {
            k3.y("Stream closed");
        }
    }

    public static boolean matches(byte[] bArr, int i) {
        if (i < 6) {
            return false;
        }
        byte b = bArr[0];
        if (b == 113 && (bArr[1] & 255) == 199) {
            return true;
        }
        byte b2 = bArr[1];
        if (b2 == 113 && (b & 255) == 199) {
            return true;
        }
        if (b != 48 || b2 != 55 || bArr[2] != 48 || bArr[3] != 55 || bArr[4] != 48) {
            return false;
        }
        byte b3 = bArr[5];
        return b3 == 49 || b3 == 50 || b3 == 55;
    }

    private long readAsciiLong(int i, int i2) {
        return ParsingUtils.parseLongValue(ArchiveUtils.toAsciiString(readRange(i)), i2);
    }

    private long readBinaryLong(int i, boolean z) {
        return u5.byteArray2long(readRange(i), z);
    }

    private String readCString(int i) throws EOFException {
        byte[] range = readRange(i - 1);
        if (((FilterInputStream) this).in.read() != -1) {
            return this.zipEncoding.decode(range);
        }
        k3.d();
        return null;
    }

    private int readFully(byte[] bArr, int i, int i2) throws IOException {
        int fully = IOUtils.readFully(((FilterInputStream) this).in, bArr, i, i2);
        count(fully);
        if (fully >= i2) {
            return fully;
        }
        k3.d();
        return 0;
    }

    private CpioArchiveEntry readNewEntry(boolean z) throws IOException {
        CpioArchiveEntry cpioArchiveEntry = z ? new CpioArchiveEntry((short) 2) : new CpioArchiveEntry((short) 1);
        cpioArchiveEntry.setInode(readAsciiLong(8, 16));
        long asciiLong = readAsciiLong(8, 16);
        if (u5.fileType(asciiLong) != 0) {
            cpioArchiveEntry.setMode(asciiLong);
        }
        cpioArchiveEntry.setUID(readAsciiLong(8, 16));
        cpioArchiveEntry.setGID(readAsciiLong(8, 16));
        cpioArchiveEntry.setNumberOfLinks(readAsciiLong(8, 16));
        cpioArchiveEntry.setTime(readAsciiLong(8, 16));
        cpioArchiveEntry.setSize(readAsciiLong(8, 16));
        if (cpioArchiveEntry.getSize() < 0) {
            k3.y("Found illegal entry with negative length");
            return null;
        }
        cpioArchiveEntry.setDeviceMaj(readAsciiLong(8, 16));
        cpioArchiveEntry.setDeviceMin(readAsciiLong(8, 16));
        cpioArchiveEntry.setRemoteDeviceMaj(readAsciiLong(8, 16));
        cpioArchiveEntry.setRemoteDeviceMin(readAsciiLong(8, 16));
        long asciiLong2 = readAsciiLong(8, 16);
        if (asciiLong2 < 0) {
            k3.y("Found illegal entry with negative name length");
            return null;
        }
        cpioArchiveEntry.setChksum(readAsciiLong(8, 16));
        String cString = readCString((int) asciiLong2);
        cpioArchiveEntry.setName(cString);
        if (u5.fileType(asciiLong) != 0 || cString.equals(CpioConstants.CPIO_TRAILER)) {
            skip(cpioArchiveEntry.getHeaderPadCount(asciiLong2 - 1));
            return cpioArchiveEntry;
        }
        k3.o("Mode 0 only allowed in the trailer. Found entry name: ", ArchiveUtils.sanitize(cString), " Occurred at byte: ", getBytesRead());
        return null;
    }

    private CpioArchiveEntry readOldAsciiEntry() throws IOException {
        CpioArchiveEntry cpioArchiveEntry = new CpioArchiveEntry((short) 4);
        cpioArchiveEntry.setDevice(readAsciiLong(6, 8));
        cpioArchiveEntry.setInode(readAsciiLong(6, 8));
        long asciiLong = readAsciiLong(6, 8);
        if (u5.fileType(asciiLong) != 0) {
            cpioArchiveEntry.setMode(asciiLong);
        }
        cpioArchiveEntry.setUID(readAsciiLong(6, 8));
        cpioArchiveEntry.setGID(readAsciiLong(6, 8));
        cpioArchiveEntry.setNumberOfLinks(readAsciiLong(6, 8));
        cpioArchiveEntry.setRemoteDevice(readAsciiLong(6, 8));
        cpioArchiveEntry.setTime(readAsciiLong(11, 8));
        long asciiLong2 = readAsciiLong(6, 8);
        if (asciiLong2 < 0) {
            k3.y("Found illegal entry with negative name length");
            return null;
        }
        cpioArchiveEntry.setSize(readAsciiLong(11, 8));
        if (cpioArchiveEntry.getSize() < 0) {
            k3.y("Found illegal entry with negative length");
            return null;
        }
        String cString = readCString((int) asciiLong2);
        cpioArchiveEntry.setName(cString);
        if (u5.fileType(asciiLong) != 0 || cString.equals(CpioConstants.CPIO_TRAILER)) {
            return cpioArchiveEntry;
        }
        k3.o("Mode 0 only allowed in the trailer. Found entry: ", ArchiveUtils.sanitize(cString), " Occurred at byte: ", getBytesRead());
        return null;
    }

    private CpioArchiveEntry readOldBinaryEntry(boolean z) throws IOException {
        CpioArchiveEntry cpioArchiveEntry = new CpioArchiveEntry((short) 8);
        cpioArchiveEntry.setDevice(readBinaryLong(2, z));
        cpioArchiveEntry.setInode(readBinaryLong(2, z));
        long binaryLong = readBinaryLong(2, z);
        if (u5.fileType(binaryLong) != 0) {
            cpioArchiveEntry.setMode(binaryLong);
        }
        cpioArchiveEntry.setUID(readBinaryLong(2, z));
        cpioArchiveEntry.setGID(readBinaryLong(2, z));
        cpioArchiveEntry.setNumberOfLinks(readBinaryLong(2, z));
        cpioArchiveEntry.setRemoteDevice(readBinaryLong(2, z));
        cpioArchiveEntry.setTime(readBinaryLong(4, z));
        long binaryLong2 = readBinaryLong(2, z);
        if (binaryLong2 < 0) {
            k3.y("Found illegal entry with negative name length");
            return null;
        }
        cpioArchiveEntry.setSize(readBinaryLong(4, z));
        if (cpioArchiveEntry.getSize() < 0) {
            k3.y("Found illegal entry with negative length");
            return null;
        }
        String cString = readCString((int) binaryLong2);
        cpioArchiveEntry.setName(cString);
        if (u5.fileType(binaryLong) != 0 || cString.equals(CpioConstants.CPIO_TRAILER)) {
            skip(cpioArchiveEntry.getHeaderPadCount(binaryLong2 - 1));
            return cpioArchiveEntry;
        }
        k3.o("Mode 0 only allowed in the trailer. Found entry: ", ArchiveUtils.sanitize(cString), "Occurred at byte: ", getBytesRead());
        return null;
    }

    private byte[] readRange(int i) throws EOFException {
        byte[] range = IOUtils.readRange(((FilterInputStream) this).in, i);
        count(range.length);
        if (range.length >= i) {
            return range;
        }
        k3.d();
        return null;
    }

    private void skipRemainderOfLastBlock() throws IOException {
        long bytesRead = getBytesRead();
        int i = this.blockSize;
        long j = bytesRead % ((long) i);
        long j2 = j == 0 ? 0L : ((long) i) - j;
        while (j2 > 0) {
            long jSkip = skip(((long) this.blockSize) - j);
            if (jSkip <= 0) {
                return;
            } else {
                j2 -= jSkip;
            }
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() throws IOException {
        ensureOpen();
        return this.entryEOF ? 0 : 1;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.closed) {
            return;
        }
        ((FilterInputStream) this).in.close();
        this.closed = true;
    }

    @Deprecated
    public CpioArchiveEntry getNextCPIOEntry() throws IOException {
        ensureOpen();
        if (this.entry != null) {
            closeEntry();
        }
        byte[] bArr = this.twoBytesBuf;
        readFully(bArr, 0, bArr.length);
        if (u5.byteArray2long(this.twoBytesBuf, false) == 29127) {
            this.entry = readOldBinaryEntry(false);
        } else if (u5.byteArray2long(this.twoBytesBuf, true) == 29127) {
            this.entry = readOldBinaryEntry(true);
        } else {
            byte[] bArr2 = this.twoBytesBuf;
            System.arraycopy(bArr2, 0, this.sixBytesBuf, 0, bArr2.length);
            readFully(this.sixBytesBuf, this.twoBytesBuf.length, this.fourBytesBuf.length);
            String asciiString = ArchiveUtils.toAsciiString(this.sixBytesBuf);
            asciiString.getClass();
            switch (asciiString) {
                case "070701":
                    this.entry = readNewEntry(false);
                    break;
                case "070702":
                    this.entry = readNewEntry(true);
                    break;
                case "070707":
                    this.entry = readOldAsciiEntry();
                    break;
                default:
                    k3.o("Unknown magic [", asciiString, "]. Occurred at byte: ", getBytesRead());
                    return null;
            }
        }
        this.entryBytesRead = 0L;
        this.entryEOF = false;
        this.crc = 0L;
        if (!this.entry.getName().equals(CpioConstants.CPIO_TRAILER)) {
            return this.entry;
        }
        this.entryEOF = true;
        skipRemainderOfLastBlock();
        return null;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        ensureOpen();
        if (i < 0 || i2 < 0 || i > bArr.length - i2) {
            throw new IndexOutOfBoundsException();
        }
        if (i2 == 0) {
            return 0;
        }
        CpioArchiveEntry cpioArchiveEntry = this.entry;
        if (cpioArchiveEntry == null || this.entryEOF) {
            return -1;
        }
        long j = this.entryBytesRead;
        long size = cpioArchiveEntry.getSize();
        CpioArchiveEntry cpioArchiveEntry2 = this.entry;
        if (j == size) {
            skip(cpioArchiveEntry2.getDataPadCount());
            this.entryEOF = true;
            if (this.entry.getFormat() != 2 || this.crc == this.entry.getChksum()) {
                return -1;
            }
            k3.m("CRC Error. Occurred at byte: ", getBytesRead());
            return 0;
        }
        int iMin = (int) Math.min(i2, cpioArchiveEntry2.getSize() - this.entryBytesRead);
        if (iMin < 0) {
            return -1;
        }
        int fully = readFully(bArr, i, iMin);
        if (this.entry.getFormat() == 2) {
            for (int i3 = 0; i3 < fully; i3++) {
                this.crc = (this.crc + ((long) (bArr[i3] & 255))) & 4294967295L;
            }
        }
        if (fully > 0) {
            this.entryBytesRead += (long) fully;
        }
        return fully;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) throws IOException {
        if (j < 0) {
            k3.w("Negative skip length");
            return 0L;
        }
        ensureOpen();
        int iMin = (int) Math.min(j, 2147483647L);
        int i = 0;
        while (i < iMin) {
            int length = iMin - i;
            byte[] bArr = this.tmpbuf;
            if (length > bArr.length) {
                length = bArr.length;
            }
            int i2 = read(bArr, 0, length);
            if (i2 == -1) {
                this.entryEOF = true;
                break;
            }
            i += i2;
        }
        return i;
    }

    @Override // org.apache.commons.compress.archivers.ArchiveInputStream
    public CpioArchiveEntry getNextEntry() {
        return getNextCPIOEntry();
    }

    public CpioArchiveInputStream(InputStream inputStream, int i) {
        this(inputStream, i, CharsetNames.US_ASCII);
    }

    public CpioArchiveInputStream(InputStream inputStream) {
        this(inputStream, 512, CharsetNames.US_ASCII);
    }

    public CpioArchiveInputStream(InputStream inputStream, String str) {
        this(inputStream, 512, str);
    }

    private void skip(int i) throws IOException {
        if (i > 0) {
            readFully(this.fourBytesBuf, 0, i);
        }
    }
}
