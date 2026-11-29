package org.apache.commons.compress.archivers.zip;

import defpackage.k3;
import defpackage.k4;
import defpackage.mh;
import defpackage.s6;
import defpackage.yf;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Objects;
import java.util.function.Function;
import java.util.zip.CRC32;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import java.util.zip.ZipException;
import org.apache.commons.compress.archivers.ArchiveEntry;
import org.apache.commons.compress.archivers.ArchiveInputStream;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream;
import org.apache.commons.compress.compressors.deflate64.Deflate64CompressorInputStream;
import org.apache.commons.compress.utils.ArchiveUtils;
import org.apache.commons.compress.utils.CharsetNames;
import org.apache.commons.compress.utils.IOUtils;
import org.apache.commons.compress.utils.InputStreamStatistics;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class ZipArchiveInputStream extends ArchiveInputStream<ZipArchiveEntry> implements InputStreamStatistics {
    private static final int CFH_LEN = 46;
    private static final int LFH_LEN = 30;
    public static final int PREAMBLE_GARBAGE_MAX_SIZE = 4096;
    private static final long TWO_EXP_32 = 4294967296L;
    private static final String USE_ZIPFILE_INSTEAD_OF_STREAM_DISCLAIMER = " while reading a stored entry using data descriptor. Either the archive is broken or it can not be read using ZipArchiveInputStream and you must use ZipFile. A common cause for this is a ZIP archive containing a ZIP archive. See https://commons.apache.org/proper/commons-compress/zip.html#ZipArchiveInputStream_vs_ZipFile";
    private final boolean allowStoredEntriesWithDataDescriptor;
    private final ByteBuffer buf;
    private boolean closed;
    private b current;
    private int entriesRead;
    private Function<ZipShort, ZipExtraField> extraFieldSupport;
    private boolean hitCentralDirectory;
    private final Inflater inf;
    private ByteArrayInputStream lastStoredEntry;
    private final byte[] lfhBuf;
    private final byte[] shortBuf;
    private final byte[] skipBuf;
    private final boolean skipSplitSig;
    private final byte[] twoDwordBuf;
    private long uncompressedCount;
    private final boolean useUnicodeExtraFields;
    private final byte[] wordBuf;
    private final ZipEncoding zipEncoding;
    private static final byte[] LFH = ZipLong.LFH_SIG.getBytes();
    private static final byte[] CFH = ZipLong.CFH_SIG.getBytes();
    private static final byte[] DD = ZipLong.DD_SIG.getBytes();
    private static final byte[] APK_SIGNING_BLOCK_MAGIC = {65, 80, TarConstants.LF_GNUTYPE_LONGLINK, 32, TarConstants.LF_GNUTYPE_SPARSE, 105, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, 32, 66, 108, 111, 99, 107, 32, TarConstants.LF_BLK, TarConstants.LF_SYMLINK};
    private static final BigInteger LONG_MAX = BigInteger.valueOf(Long.MAX_VALUE);

    public ZipArchiveInputStream(InputStream inputStream, String str, boolean z, boolean z2, boolean z3) {
        super(inputStream, str);
        this.inf = new Inflater(true);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(512);
        this.buf = byteBufferAllocate;
        this.lfhBuf = new byte[LFH_LEN];
        this.skipBuf = new byte[1024];
        this.shortBuf = new byte[2];
        this.wordBuf = new byte[4];
        this.twoDwordBuf = new byte[16];
        ((FilterInputStream) this).in = new PushbackInputStream(inputStream, byteBufferAllocate.capacity());
        this.zipEncoding = ZipEncodingHelper.getZipEncoding(str);
        this.useUnicodeExtraFields = z;
        this.allowStoredEntriesWithDataDescriptor = z2;
        this.skipSplitSig = z3;
        byteBufferAllocate.limit(0);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0066  */
    private boolean bufferContainsSignature(ByteArrayOutputStream byteArrayOutputStream, int i, int i2, int i3) throws IOException {
        int i4;
        boolean z = false;
        int i5 = 0;
        while (!z) {
            int i6 = i + i2;
            if (i5 >= i6 - 4) {
                break;
            }
            byte b2 = this.buf.array()[i5];
            byte[] bArr = LFH;
            if (b2 == bArr[0] && this.buf.array()[i5 + 1] == bArr[1]) {
                if (i5 >= i3 && this.buf.array()[i5 + 2] == bArr[2] && this.buf.array()[i5 + 3] == bArr[3]) {
                    i4 = i5 - i3;
                    z = true;
                } else {
                    int i7 = i5 + 2;
                    byte b3 = this.buf.array()[i7];
                    byte[] bArr2 = CFH;
                    if (b3 == bArr2[2] && this.buf.array()[i5 + 3] == bArr2[3]) {
                        i4 = i5 - i3;
                    } else {
                        byte b4 = this.buf.array()[i7];
                        byte[] bArr3 = DD;
                        if (b4 == bArr3[2] && this.buf.array()[i5 + 3] == bArr3[3]) {
                            i4 = i5;
                        } else {
                            i4 = i5;
                        }
                    }
                    z = true;
                }
                if (z) {
                    pushback(this.buf.array(), i4, i6 - i4);
                    byteArrayOutputStream.write(this.buf.array(), 0, i4);
                    readDataDescriptor();
                }
            }
            i5++;
        }
        return z;
    }

    private int cacheBytesRead(ByteArrayOutputStream byteArrayOutputStream, int i, int i2, int i3) {
        int i4 = i + i2;
        int i5 = (i4 - i3) - 3;
        if (i5 <= 0) {
            return i4;
        }
        byteArrayOutputStream.write(this.buf.array(), 0, i5);
        int i6 = i3 + 3;
        System.arraycopy(this.buf.array(), i5, this.buf.array(), 0, i6);
        return i6;
    }

    private static boolean checksig(byte[] bArr, byte[] bArr2) {
        for (int i = 0; i < bArr.length; i++) {
            if (bArr2[i] != bArr[i]) {
                return false;
            }
        }
        return true;
    }

    private void closeEntry() throws IOException {
        if (this.closed) {
            k3.y("The stream is closed");
            return;
        }
        if (this.current == null) {
            return;
        }
        if (currentEntryHasOutstandingBytes()) {
            drainCurrentEntryData();
        } else {
            skip(Long.MAX_VALUE);
            int bytesInflated = (int) (this.current.bytesReadFromStream - (this.current.entry.getMethod() == 8 ? getBytesInflated() : this.current.bytesRead));
            if (bytesInflated > 0) {
                pushback(this.buf.array(), this.buf.limit() - bytesInflated, bytesInflated);
                b.access$222(this.current, bytesInflated);
            }
            if (currentEntryHasOutstandingBytes()) {
                drainCurrentEntryData();
            }
        }
        if (this.lastStoredEntry == null && this.current.hasDataDescriptor) {
            readDataDescriptor();
        }
        this.inf.reset();
        this.buf.clear().flip();
        this.current = null;
        this.lastStoredEntry = null;
    }

    private boolean currentEntryHasOutstandingBytes() {
        return this.current.bytesReadFromStream <= this.current.entry.getCompressedSize() && !this.current.hasDataDescriptor;
    }

    private void drainCurrentEntryData() throws EOFException {
        long compressedSize = this.current.entry.getCompressedSize() - this.current.bytesReadFromStream;
        while (compressedSize > 0) {
            long j = ((FilterInputStream) this).in.read(this.buf.array(), 0, (int) Math.min(this.buf.capacity(), compressedSize));
            if (j < 0) {
                throw new EOFException("Truncated ZIP entry: " + ArchiveUtils.sanitize(this.current.entry.getName()));
            }
            count(j);
            compressedSize -= j;
        }
    }

    private int fill() throws IOException {
        if (this.closed) {
            k3.y("The stream is closed");
            return 0;
        }
        int i = ((FilterInputStream) this).in.read(this.buf.array());
        if (i > 0) {
            this.buf.limit(i);
            count(this.buf.limit());
            this.inf.setInput(this.buf.array(), 0, this.buf.limit());
        }
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0013  */
    /* JADX WARN: Code duplicated, block: B:14:0x0021  */
    /* JADX WARN: Code duplicated, block: B:19:0x0032  */
    /* JADX WARN: Code duplicated, block: B:23:0x003e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0044  */
    /* JADX WARN: Code duplicated, block: B:28:0x003d A[EDGE_INSN: B:28:0x003d->B:22:0x003d BREAK  A[LOOP:0: B:3:0x0003->B:32:?, LOOP_LABEL: LOOP:0: B:3:0x0003->B:32:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x003d A[EDGE_INSN: B:29:0x003d->B:22:0x003d BREAK  A[LOOP:0: B:3:0x0003->B:32:?, LOOP_LABEL: LOOP:0: B:3:0x0003->B:32:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x003d A[EDGE_INSN: B:30:0x003d->B:22:0x003d BREAK  A[LOOP:0: B:3:0x0003->B:32:?, LOOP_LABEL: LOOP:0: B:3:0x0003->B:32:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0043 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0026 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x0037 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x001e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x002f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x000c A[PHI: r3
      0x000c: PHI (r3v3 int) = (r3v2 int), (r3v8 int) binds: [B:4:0x0004, B:6:0x000a] A[DONT_GENERATE, DONT_INLINE]] */
    private boolean findEocdRecord() throws IOException {
        byte[] bArr;
        int oneByte = -1;
        loop0: while (true) {
            boolean zIsFirstByteOfEocdSig = false;
            while (true) {
                if (!zIsFirstByteOfEocdSig) {
                    oneByte = readOneByte();
                    if (oneByte <= -1) {
                        break loop0;
                    }
                    if (!isFirstByteOfEocdSig(oneByte)) {
                        break;
                    }
                    oneByte = readOneByte();
                    bArr = ZipArchiveOutputStream.EOCD_SIG;
                    if (oneByte != bArr[1]) {
                        oneByte = readOneByte();
                        if (oneByte != bArr[2]) {
                            oneByte = readOneByte();
                            if (oneByte == -1) {
                                break loop0;
                                break loop0;
                            }
                            if (oneByte == bArr[3]) {
                                return true;
                            }
                            zIsFirstByteOfEocdSig = isFirstByteOfEocdSig(oneByte);
                        } else {
                            if (oneByte == -1) {
                                break loop0;
                                break loop0;
                            }
                            zIsFirstByteOfEocdSig = isFirstByteOfEocdSig(oneByte);
                        }
                    } else {
                        if (oneByte == -1) {
                            break loop0;
                            break loop0;
                        }
                        zIsFirstByteOfEocdSig = isFirstByteOfEocdSig(oneByte);
                    }
                } else {
                    if (!isFirstByteOfEocdSig(oneByte)) {
                        break;
                    }
                    oneByte = readOneByte();
                    bArr = ZipArchiveOutputStream.EOCD_SIG;
                    if (oneByte != bArr[1]) {
                        oneByte = readOneByte();
                        if (oneByte != bArr[2]) {
                            oneByte = readOneByte();
                            if (oneByte == -1) {
                                break loop0;
                            }
                            if (oneByte == bArr[3]) {
                                return true;
                            }
                            zIsFirstByteOfEocdSig = isFirstByteOfEocdSig(oneByte);
                        } else {
                            if (oneByte == -1) {
                                break loop0;
                            }
                            zIsFirstByteOfEocdSig = isFirstByteOfEocdSig(oneByte);
                        }
                    } else {
                        if (oneByte == -1) {
                            break loop0;
                        }
                        zIsFirstByteOfEocdSig = isFirstByteOfEocdSig(oneByte);
                    }
                }
            }
        }
        return false;
    }

    private long getBytesInflated() {
        long bytesRead = this.inf.getBytesRead();
        if (this.current.bytesReadFromStream >= TWO_EXP_32) {
            while (true) {
                long j = bytesRead + TWO_EXP_32;
                if (j > this.current.bytesReadFromStream) {
                    break;
                }
                bytesRead = j;
            }
        }
        return bytesRead;
    }

    private boolean isApkSigningBlock(byte[] bArr) throws IOException {
        BigInteger value = ZipEightByteInteger.getValue(bArr);
        long length = 8 - bArr.length;
        byte[] bArr2 = APK_SIGNING_BLOCK_MAGIC;
        BigInteger bigIntegerAdd = value.add(BigInteger.valueOf(length - ((long) bArr2.length)));
        int length2 = bArr2.length;
        byte[] bArr3 = new byte[length2];
        try {
            if (bigIntegerAdd.signum() < 0) {
                int length3 = bArr.length + bigIntegerAdd.intValue();
                if (length3 < 8) {
                    return false;
                }
                int iAbs = Math.abs(bigIntegerAdd.intValue());
                System.arraycopy(bArr, length3, bArr3, 0, Math.min(iAbs, length2));
                if (iAbs < length2) {
                    readFully(bArr3, iAbs);
                }
            } else {
                while (true) {
                    BigInteger bigInteger = LONG_MAX;
                    if (bigIntegerAdd.compareTo(bigInteger) <= 0) {
                        break;
                    }
                    realSkip(Long.MAX_VALUE);
                    bigIntegerAdd = bigIntegerAdd.add(bigInteger.negate());
                }
                realSkip(bigIntegerAdd.longValue());
                readFully(bArr3);
            }
            return Arrays.equals(bArr3, APK_SIGNING_BLOCK_MAGIC);
        } catch (EOFException unused) {
            return false;
        }
    }

    private boolean isFirstByteOfEocdSig(int i) {
        return i == ZipArchiveOutputStream.EOCD_SIG[0];
    }

    public static boolean matches(byte[] bArr, int i) {
        byte[] bArr2 = ZipArchiveOutputStream.LFH_SIG;
        if (i < bArr2.length) {
            return false;
        }
        return checksig(bArr2, bArr) || checksig(ZipArchiveOutputStream.EOCD_SIG, bArr) || checksig(ZipArchiveOutputStream.DD_SIG, bArr) || checksig(ZipLong.SINGLE_SEGMENT_SPLIT_MARKER.getBytes(), bArr);
    }

    private void processZip64Extra(ZipLong zipLong, ZipLong zipLong2) throws ZipException {
        ZipExtraField extraField = this.current.entry.getExtraField(Zip64ExtendedInformationExtraField.HEADER_ID);
        if (extraField != null && !(extraField instanceof Zip64ExtendedInformationExtraField)) {
            mh.a("archive contains unparseable zip64 extra field");
            return;
        }
        Zip64ExtendedInformationExtraField zip64ExtendedInformationExtraField = (Zip64ExtendedInformationExtraField) extraField;
        this.current.usesZip64 = zip64ExtendedInformationExtraField != null;
        if (this.current.hasDataDescriptor) {
            return;
        }
        if (zip64ExtendedInformationExtraField != null) {
            ZipLong zipLong3 = ZipLong.ZIP64_MAGIC;
            if (zipLong3.equals(zipLong2) || zipLong3.equals(zipLong)) {
                if (zip64ExtendedInformationExtraField.getCompressedSize() == null || zip64ExtendedInformationExtraField.getSize() == null) {
                    mh.a("archive contains corrupted zip64 extra field");
                    return;
                }
                long longValue = zip64ExtendedInformationExtraField.getCompressedSize().getLongValue();
                if (longValue < 0) {
                    mh.a("broken archive, entry with negative compressed size");
                    return;
                }
                this.current.entry.setCompressedSize(longValue);
                long longValue2 = zip64ExtendedInformationExtraField.getSize().getLongValue();
                if (longValue2 >= 0) {
                    this.current.entry.setSize(longValue2);
                    return;
                } else {
                    mh.a("broken archive, entry with negative size");
                    return;
                }
            }
        }
        if (zipLong2 == null || zipLong == null) {
            return;
        }
        if (zipLong2.getValue() < 0) {
            mh.a("broken archive, entry with negative compressed size");
            return;
        }
        this.current.entry.setCompressedSize(zipLong2.getValue());
        if (zipLong.getValue() >= 0) {
            this.current.entry.setSize(zipLong.getValue());
        } else {
            mh.a("broken archive, entry with negative size");
        }
    }

    private void pushback(byte[] bArr, int i, int i2) throws IOException {
        if (i < 0) {
            throw new IOException(String.format("Negative offset %,d into buffer", Integer.valueOf(i)));
        }
        ((PushbackInputStream) ((FilterInputStream) this).in).unread(bArr, i, i2);
        pushedBackBytes(i2);
    }

    private void readDataDescriptor() throws IOException {
        readFully(this.wordBuf);
        ZipLong zipLong = new ZipLong(this.wordBuf);
        if (ZipLong.DD_SIG.equals(zipLong)) {
            readFully(this.wordBuf);
            zipLong = new ZipLong(this.wordBuf);
        }
        this.current.entry.setCrc(zipLong.getValue());
        readFully(this.twoDwordBuf);
        ZipLong zipLong2 = new ZipLong(this.twoDwordBuf, 8);
        if (!zipLong2.equals(ZipLong.CFH_SIG) && !zipLong2.equals(ZipLong.LFH_SIG)) {
            long longValue = ZipEightByteInteger.getLongValue(this.twoDwordBuf);
            if (longValue < 0) {
                mh.a("broken archive, entry with negative compressed size");
                return;
            }
            this.current.entry.setCompressedSize(longValue);
            long longValue2 = ZipEightByteInteger.getLongValue(this.twoDwordBuf, 8);
            if (longValue2 >= 0) {
                this.current.entry.setSize(longValue2);
                return;
            } else {
                mh.a("broken archive, entry with negative size");
                return;
            }
        }
        pushback(this.twoDwordBuf, 8, 8);
        long value = ZipLong.getValue(this.twoDwordBuf);
        if (value < 0) {
            mh.a("broken archive, entry with negative compressed size");
            return;
        }
        this.current.entry.setCompressedSize(value);
        long value2 = ZipLong.getValue(this.twoDwordBuf, 4);
        if (value2 >= 0) {
            this.current.entry.setSize(value2);
        } else {
            mh.a("broken archive, entry with negative size");
        }
    }

    private int readDeflated(byte[] bArr, int i, int i2) throws IOException {
        int fromInflater = readFromInflater(bArr, i, i2);
        if (fromInflater <= 0) {
            if (this.inf.finished()) {
                return -1;
            }
            if (this.inf.needsDictionary()) {
                mh.a("This archive needs a preset dictionary which is not supported by Commons Compress.");
                return 0;
            }
            if (fromInflater == -1) {
                k3.y("Truncated ZIP file");
                return 0;
            }
        }
        return fromInflater;
    }

    private boolean readFirstLocalFileHeader() throws IOException {
        try {
            int iMin = Math.min(LFH_LEN, 22);
            byte[] bArr = new byte[iMin];
            readFully(bArr);
            int i = 0;
            while (true) {
                int i2 = 0;
                while (i <= 4092 && i2 <= iMin - 4) {
                    ZipLong zipLong = new ZipLong(bArr, i2);
                    if (!zipLong.equals(ZipLong.LFH_SIG) && !zipLong.equals(ZipLong.SINGLE_SEGMENT_SPLIT_MARKER) && !zipLong.equals(ZipLong.DD_SIG)) {
                        if (zipLong.equals(new ZipLong(ZipArchiveOutputStream.EOCD_SIG))) {
                            pushback(bArr, i2, iMin - i2);
                            return false;
                        }
                        i2++;
                        i++;
                    }
                    int i3 = iMin - i2;
                    System.arraycopy(bArr, i2, bArr, 0, i3);
                    readFully(bArr, i3);
                    System.arraycopy(bArr, 0, this.lfhBuf, 0, iMin);
                    readFully(this.lfhBuf, iMin);
                    ZipLong zipLong2 = new ZipLong(this.lfhBuf);
                    if (!this.skipSplitSig && zipLong2.equals(ZipLong.DD_SIG)) {
                        throw new UnsupportedZipFeatureException(UnsupportedZipFeatureException.Feature.SPLITTING);
                    }
                    if (!zipLong2.equals(ZipLong.SINGLE_SEGMENT_SPLIT_MARKER) && !zipLong2.equals(ZipLong.DD_SIG)) {
                        return true;
                    }
                    byte[] bArr2 = this.lfhBuf;
                    System.arraycopy(bArr2, 4, bArr2, 0, bArr2.length - 4);
                    byte[] bArr3 = this.lfhBuf;
                    readFully(bArr3, bArr3.length - 4);
                    return true;
                }
                if (i >= 4092) {
                    throw new ZipException("Cannot find zip signature within the first 4096 bytes");
                }
                System.arraycopy(bArr, iMin - 3, bArr, 0, 3);
                readFully(bArr, 3);
            }
        } catch (EOFException unused) {
            mh.a("Cannot find zip signature within the file");
            return false;
        }
    }

    private int readFromInflater(byte[] bArr, int i, int i2) throws IOException {
        int iInflate = 0;
        do {
            if (this.inf.needsInput()) {
                int iFill = fill();
                if (iFill <= 0) {
                    if (iFill == -1) {
                        return -1;
                    }
                    return iInflate;
                }
                b.access$214(this.current, this.buf.limit());
            }
            try {
                iInflate = this.inf.inflate(bArr, i, i2);
                if (iInflate != 0) {
                    break;
                }
            } catch (DataFormatException e) {
                throw ((IOException) new ZipException(e.getMessage()).initCause(e));
            }
        } while (this.inf.needsInput());
        return iInflate;
    }

    private void readFully(byte[] bArr, int i) throws IOException {
        int length = bArr.length - i;
        int fully = IOUtils.readFully(((FilterInputStream) this).in, bArr, i, length);
        count(fully);
        if (fully >= length) {
            return;
        }
        k3.d();
    }

    private int readOneByte() throws IOException {
        int i = ((FilterInputStream) this).in.read();
        if (i != -1) {
            count(1);
        }
        return i;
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

    private int readStored(byte[] bArr, int i, int i2) throws IOException {
        if (this.current.hasDataDescriptor) {
            if (this.lastStoredEntry == null) {
                readStoredEntry();
            }
            return this.lastStoredEntry.read(bArr, i, i2);
        }
        long size = this.current.entry.getSize();
        if (this.current.bytesRead >= size) {
            return -1;
        }
        if (this.buf.position() >= this.buf.limit()) {
            this.buf.position(0);
            int i3 = ((FilterInputStream) this).in.read(this.buf.array());
            ByteBuffer byteBuffer = this.buf;
            if (i3 == -1) {
                byteBuffer.limit(0);
                k3.y("Truncated ZIP file");
                return 0;
            }
            byteBuffer.limit(i3);
            count(i3);
            b.access$214(this.current, i3);
        }
        int iMin = Math.min(this.buf.remaining(), i2);
        if (size - this.current.bytesRead < iMin) {
            iMin = (int) (size - this.current.bytesRead);
        }
        this.buf.get(bArr, i, iMin);
        b.access$414(this.current, iMin);
        return iMin;
    }

    private void readStoredEntry() throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = this.current.usesZip64 ? 20 : 12;
        boolean zBufferContainsSignature = false;
        int iCacheBytesRead = 0;
        while (!zBufferContainsSignature) {
            int i2 = ((FilterInputStream) this).in.read(this.buf.array(), iCacheBytesRead, 512 - iCacheBytesRead);
            if (i2 <= 0) {
                k3.y("Truncated ZIP file");
                return;
            }
            int i3 = i2 + iCacheBytesRead;
            if (i3 < 4) {
                iCacheBytesRead = i3;
            } else {
                zBufferContainsSignature = bufferContainsSignature(byteArrayOutputStream, iCacheBytesRead, i2, i);
                if (!zBufferContainsSignature) {
                    iCacheBytesRead = cacheBytesRead(byteArrayOutputStream, iCacheBytesRead, i2, i);
                }
            }
        }
        if (this.current.entry.getCompressedSize() != this.current.entry.getSize()) {
            mh.a("compressed and uncompressed size don't match while reading a stored entry using data descriptor. Either the archive is broken or it can not be read using ZipArchiveInputStream and you must use ZipFile. A common cause for this is a ZIP archive containing a ZIP archive. See https://commons.apache.org/proper/commons-compress/zip.html#ZipArchiveInputStream_vs_ZipFile");
            return;
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (byteArray.length == this.current.entry.getSize()) {
            this.lastStoredEntry = new ByteArrayInputStream(byteArray);
        } else {
            mh.a("actual and claimed size don't match while reading a stored entry using data descriptor. Either the archive is broken or it can not be read using ZipArchiveInputStream and you must use ZipFile. A common cause for this is a ZIP archive containing a ZIP archive. See https://commons.apache.org/proper/commons-compress/zip.html#ZipArchiveInputStream_vs_ZipFile");
        }
    }

    private void realSkip(long j) throws IOException {
        long j2 = 0;
        if (j < 0) {
            throw new IllegalArgumentException();
        }
        while (j2 < j) {
            long length = j - j2;
            InputStream inputStream = ((FilterInputStream) this).in;
            byte[] bArr = this.skipBuf;
            if (bArr.length <= length) {
                length = bArr.length;
            }
            int i = inputStream.read(bArr, 0, (int) length);
            if (i == -1) {
                return;
            }
            count(i);
            j2 += (long) i;
        }
    }

    private void skipRemainderOfArchive(boolean z) throws IOException {
        int i = this.entriesRead;
        if (i > 0) {
            realSkip((((long) i) * 46) - 30);
        }
        if (findEocdRecord()) {
            realSkip(16L);
            readFully(this.shortBuf);
            int value = ZipShort.getValue(this.shortBuf);
            if (value >= 0) {
                realSkip(value);
                return;
            }
        }
        k3.y("Truncated ZIP file");
    }

    private boolean supportsCompressedSizeFor(ZipArchiveEntry zipArchiveEntry) {
        if (zipArchiveEntry.getCompressedSize() != -1 || zipArchiveEntry.getMethod() == 8 || zipArchiveEntry.getMethod() == ZipMethod.ENHANCED_DEFLATED.getCode()) {
            return true;
        }
        return zipArchiveEntry.getGeneralPurposeBit().usesDataDescriptor() && this.allowStoredEntriesWithDataDescriptor && zipArchiveEntry.getMethod() == 0;
    }

    private boolean supportsDataDescriptorFor(ZipArchiveEntry zipArchiveEntry) {
        if (zipArchiveEntry.getGeneralPurposeBit().usesDataDescriptor()) {
            return (this.allowStoredEntriesWithDataDescriptor && zipArchiveEntry.getMethod() == 0) || zipArchiveEntry.getMethod() == 8 || zipArchiveEntry.getMethod() == ZipMethod.ENHANCED_DEFLATED.getCode();
        }
        return true;
    }

    @Override // org.apache.commons.compress.archivers.ArchiveInputStream
    public boolean canReadEntryData(ArchiveEntry archiveEntry) {
        if (archiveEntry instanceof ZipArchiveEntry) {
            ZipArchiveEntry zipArchiveEntry = (ZipArchiveEntry) archiveEntry;
            if (ZipUtil.canHandleEntryData(zipArchiveEntry) && supportsDataDescriptorFor(zipArchiveEntry) && supportsCompressedSizeFor(zipArchiveEntry)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.closed) {
            return;
        }
        this.closed = true;
        try {
            ((FilterInputStream) this).in.close();
        } finally {
            this.inf.end();
        }
    }

    @Override // org.apache.commons.compress.utils.InputStreamStatistics
    public long getCompressedCount() {
        int method = this.current.entry.getMethod();
        if (method == 0) {
            return this.current.bytesRead;
        }
        if (method == 8) {
            return getBytesInflated();
        }
        if (method == ZipMethod.UNSHRINKING.getCode() || method == ZipMethod.IMPLODING.getCode() || method == ZipMethod.ENHANCED_DEFLATED.getCode() || method == ZipMethod.BZIP2.getCode()) {
            return ((InputStreamStatistics) this.current.checkInputStream()).getCompressedCount();
        }
        return -1L;
    }

    @Deprecated
    public ZipArchiveEntry getNextZipEntry() throws IOException {
        boolean z;
        ZipLong zipLong;
        ZipLong zipLong2;
        this.uncompressedCount = 0L;
        org.apache.commons.compress.archivers.zip.a aVar = null;
        if (!this.closed && !this.hitCentralDirectory) {
            if (this.current != null) {
                closeEntry();
                z = false;
            } else {
                z = true;
            }
            long bytesRead = getBytesRead();
            try {
                if (!z) {
                    readFully(this.lfhBuf);
                } else if (!readFirstLocalFileHeader()) {
                    this.hitCentralDirectory = true;
                    skipRemainderOfArchive(true);
                    return null;
                }
                ZipLong zipLong3 = new ZipLong(this.lfhBuf);
                if (!zipLong3.equals(ZipLong.LFH_SIG)) {
                    if (!zipLong3.equals(ZipLong.CFH_SIG) && !zipLong3.equals(ZipLong.AED_SIG) && !isApkSigningBlock(this.lfhBuf)) {
                        throw new ZipException(String.format("Unexpected record signature: 0x%x", Long.valueOf(zipLong3.getValue())));
                    }
                    this.hitCentralDirectory = true;
                    skipRemainderOfArchive(false);
                    return null;
                }
                this.current = new b(aVar);
                this.current.entry.setPlatform((ZipShort.getValue(this.lfhBuf, 4) >> 8) & 15);
                GeneralPurposeBit generalPurposeBit = GeneralPurposeBit.parse(this.lfhBuf, 6);
                boolean zUsesUTF8ForNames = generalPurposeBit.usesUTF8ForNames();
                ZipEncoding zipEncoding = zUsesUTF8ForNames ? ZipEncodingHelper.ZIP_ENCODING_UTF_8 : this.zipEncoding;
                this.current.hasDataDescriptor = generalPurposeBit.usesDataDescriptor();
                this.current.entry.setGeneralPurposeBit(generalPurposeBit);
                this.current.entry.setMethod(ZipShort.getValue(this.lfhBuf, 8));
                this.current.entry.setTime(ZipUtil.dosToJavaTime(ZipLong.getValue(this.lfhBuf, 10)));
                if (this.current.hasDataDescriptor) {
                    zipLong = null;
                    zipLong2 = null;
                } else {
                    this.current.entry.setCrc(ZipLong.getValue(this.lfhBuf, 14));
                    zipLong = new ZipLong(this.lfhBuf, 18);
                    zipLong2 = new ZipLong(this.lfhBuf, 22);
                }
                int value = ZipShort.getValue(this.lfhBuf, 26);
                int value2 = ZipShort.getValue(this.lfhBuf, 28);
                byte[] range = readRange(value);
                this.current.entry.setName(zipEncoding.decode(range), range);
                if (zUsesUTF8ForNames) {
                    this.current.entry.setNameSource(ZipArchiveEntry.NameSource.NAME_WITH_EFS_FLAG);
                }
                try {
                    this.current.entry.setExtra(readRange(value2));
                    if (!zUsesUTF8ForNames && this.useUnicodeExtraFields) {
                        ZipUtil.setNameAndCommentFromExtraFields(this.current.entry, range, null);
                    }
                    processZip64Extra(zipLong2, zipLong);
                    this.current.entry.setLocalHeaderOffset(bytesRead);
                    this.current.entry.setDataOffset(getBytesRead());
                    this.current.entry.setStreamContiguous(true);
                    ZipMethod methodByCode = ZipMethod.getMethodByCode(this.current.entry.getMethod());
                    if (this.current.entry.getCompressedSize() != -1) {
                        if (ZipUtil.canHandleEntryData(this.current.entry) && methodByCode != ZipMethod.STORED && methodByCode != ZipMethod.DEFLATED) {
                            a aVar2 = new a(((FilterInputStream) this).in, this.current.entry.getCompressedSize());
                            int i = org.apache.commons.compress.archivers.zip.a.$SwitchMap$org$apache$commons$compress$archivers$zip$ZipMethod[methodByCode.ordinal()];
                            if (i == 1) {
                                this.current.inputStream = new yf(aVar2);
                            } else if (i == 2) {
                                try {
                                    b bVar = this.current;
                                    bVar.inputStream = new s6(bVar.entry.getGeneralPurposeBit().getSlidingDictionarySize(), this.current.entry.getGeneralPurposeBit().getNumberOfShannonFanoTrees(), aVar2);
                                } catch (IllegalArgumentException e) {
                                    throw new IOException("bad IMPLODE data", e);
                                }
                            } else if (i == 3) {
                                this.current.inputStream = new BZip2CompressorInputStream(aVar2);
                            } else if (i == 4) {
                                this.current.inputStream = new Deflate64CompressorInputStream(aVar2);
                            }
                        }
                    } else if (methodByCode == ZipMethod.ENHANCED_DEFLATED) {
                        this.current.inputStream = new Deflate64CompressorInputStream(((FilterInputStream) this).in);
                    }
                    this.entriesRead++;
                    return this.current.entry;
                } catch (RuntimeException e2) {
                    ZipException zipException = new ZipException("Invalid extra data in entry " + this.current.entry.getName());
                    zipException.initCause(e2);
                    throw zipException;
                }
            } catch (EOFException unused) {
            }
        }
        return null;
    }

    @Override // org.apache.commons.compress.utils.InputStreamStatistics
    public long getUncompressedCount() {
        return this.uncompressedCount;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int deflated;
        if (i2 == 0) {
            return 0;
        }
        if (this.closed) {
            k3.y("The stream is closed");
            return 0;
        }
        b bVar = this.current;
        if (bVar == null) {
            return -1;
        }
        if (i > bArr.length || i2 < 0 || i < 0 || bArr.length - i < i2) {
            throw new ArrayIndexOutOfBoundsException();
        }
        ZipUtil.checkRequestedFeatures(bVar.entry);
        if (!supportsDataDescriptorFor(this.current.entry)) {
            throw new UnsupportedZipFeatureException(UnsupportedZipFeatureException.Feature.DATA_DESCRIPTOR, this.current.entry);
        }
        if (!supportsCompressedSizeFor(this.current.entry)) {
            throw new UnsupportedZipFeatureException(UnsupportedZipFeatureException.Feature.UNKNOWN_COMPRESSED_SIZE, this.current.entry);
        }
        if (this.current.entry.getMethod() == 0) {
            deflated = readStored(bArr, i, i2);
        } else if (this.current.entry.getMethod() == 8) {
            deflated = readDeflated(bArr, i, i2);
        } else {
            if (this.current.entry.getMethod() != ZipMethod.UNSHRINKING.getCode() && this.current.entry.getMethod() != ZipMethod.IMPLODING.getCode() && this.current.entry.getMethod() != ZipMethod.ENHANCED_DEFLATED.getCode() && this.current.entry.getMethod() != ZipMethod.BZIP2.getCode()) {
                throw new UnsupportedZipFeatureException(ZipMethod.getMethodByCode(this.current.entry.getMethod()), this.current.entry);
            }
            deflated = this.current.inputStream.read(bArr, i, i2);
        }
        if (deflated >= 0) {
            this.current.crc.update(bArr, i, deflated);
            this.uncompressedCount += (long) deflated;
        }
        return deflated;
    }

    public ZipArchiveInputStream setExtraFieldSupport(Function<ZipShort, ZipExtraField> function) {
        this.extraFieldSupport = function;
        return this;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) throws IOException {
        long j2 = 0;
        if (j < 0) {
            throw new IllegalArgumentException();
        }
        while (j2 < j) {
            long length = j - j2;
            byte[] bArr = this.skipBuf;
            if (bArr.length <= length) {
                length = bArr.length;
            }
            int i = read(bArr, 0, (int) length);
            if (i == -1) {
                break;
            }
            j2 += (long) i;
        }
        return j2;
    }

    @Override // org.apache.commons.compress.archivers.ArchiveInputStream
    public ZipArchiveEntry getNextEntry() {
        return getNextZipEntry();
    }

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public static final class b {
        private long bytesRead;
        private long bytesReadFromStream;
        private final CRC32 crc;
        private final ZipArchiveEntry entry;
        private boolean hasDataDescriptor;
        private InputStream inputStream;
        private boolean usesZip64;

        private b() {
            this.entry = new ZipArchiveEntry();
            this.crc = new CRC32();
        }

        public static /* synthetic */ long access$214(b bVar, long j) {
            long j2 = bVar.bytesReadFromStream + j;
            bVar.bytesReadFromStream = j2;
            return j2;
        }

        public static /* synthetic */ long access$222(b bVar, long j) {
            long j2 = bVar.bytesReadFromStream - j;
            bVar.bytesReadFromStream = j2;
            return j2;
        }

        public static /* synthetic */ long access$414(b bVar, long j) {
            long j2 = bVar.bytesRead + j;
            bVar.bytesRead = j2;
            return j2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public <T extends InputStream> T checkInputStream() {
            T t = (T) this.inputStream;
            Objects.requireNonNull(t, "inputStream");
            return t;
        }

        public /* synthetic */ b(org.apache.commons.compress.archivers.zip.a aVar) {
            this();
        }
    }

    private void readFully(byte[] bArr) throws IOException {
        readFully(bArr, 0);
    }

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public final class a extends k4 {
        public a(InputStream inputStream, long j) {
            super(inputStream, j);
        }

        private boolean atMaxLength() {
            return getMaxLength() >= 0 && getCount() >= getMaxLength();
        }

        private int readCount(int i) {
            if (i != -1) {
                ZipArchiveInputStream.this.count(i);
                b.access$214(ZipArchiveInputStream.this.current, i);
            }
            return i;
        }

        @Override // defpackage.k4, java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            if (i2 == 0) {
                return 0;
            }
            if (atMaxLength()) {
                return -1;
            }
            return readCount(super.read(bArr, i, (int) (getMaxLength() >= 0 ? Math.min(i2, getMaxLength() - getCount()) : i2)));
        }

        @Override // defpackage.k4, java.io.FilterInputStream, java.io.InputStream
        public int read() throws IOException {
            if (atMaxLength()) {
                return -1;
            }
            int i = super.read();
            if (i != -1) {
                readCount(1);
            }
            return i;
        }
    }

    public ZipArchiveInputStream(InputStream inputStream, String str) {
        this(inputStream, str, true);
    }

    public ZipArchiveInputStream(InputStream inputStream, String str, boolean z) {
        this(inputStream, str, z, false);
    }

    public ZipArchiveInputStream(InputStream inputStream, String str, boolean z, boolean z2) {
        this(inputStream, str, z, z2, false);
    }

    public ZipArchiveInputStream(InputStream inputStream) {
        this(inputStream, CharsetNames.UTF_8);
    }
}
