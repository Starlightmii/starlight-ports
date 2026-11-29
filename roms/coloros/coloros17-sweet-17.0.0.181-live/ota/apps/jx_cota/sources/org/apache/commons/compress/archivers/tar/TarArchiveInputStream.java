package org.apache.commons.compress.archivers.tar;

import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.commons.compress.archivers.ArchiveEntry;
import org.apache.commons.compress.archivers.ArchiveInputStream;
import org.apache.commons.compress.archivers.zip.ZipEncoding;
import org.apache.commons.compress.archivers.zip.ZipEncodingHelper;
import org.apache.commons.compress.utils.ArchiveUtils;
import org.apache.commons.compress.utils.BoundedInputStream;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes.dex */
public class TarArchiveInputStream extends ArchiveInputStream<TarArchiveEntry> {
    private static final int SMALL_BUFFER_SIZE = 256;
    private boolean atEof;
    private final int blockSize;
    private TarArchiveEntry currEntry;
    private int currentSparseInputStreamIndex;
    private long entryOffset;
    private long entrySize;
    private Map<String, String> globalPaxHeaders;
    private final List<TarArchiveStructSparse> globalSparseHeaders;
    private final boolean lenient;
    private final byte[] recordBuffer;
    private final int recordSize;
    private final byte[] smallBuf;
    private List<InputStream> sparseInputStreams;
    private final ZipEncoding zipEncoding;

    public TarArchiveInputStream(InputStream inputStream) {
        this(inputStream, TarConstants.DEFAULT_BLKSIZE, 512);
    }

    private void applyPaxHeadersToCurrentEntry(Map<String, String> map, List<TarArchiveStructSparse> list) throws IOException {
        this.currEntry.updateEntryFromPaxHeaders(map);
        this.currEntry.setSparseHeaders(list);
    }

    private void buildSparseInputStreams() throws IOException {
        this.currentSparseInputStreamIndex = -1;
        this.sparseInputStreams = new ArrayList();
        List<TarArchiveStructSparse> orderedSparseHeaders = this.currEntry.getOrderedSparseHeaders();
        TarArchiveSparseZeroInputStream tarArchiveSparseZeroInputStream = new TarArchiveSparseZeroInputStream();
        long offset = 0;
        for (TarArchiveStructSparse tarArchiveStructSparse : orderedSparseHeaders) {
            long offset2 = tarArchiveStructSparse.getOffset() - offset;
            if (offset2 < 0) {
                throw new IOException("Corrupted struct sparse detected");
            }
            if (offset2 > 0) {
                this.sparseInputStreams.add(new BoundedInputStream(tarArchiveSparseZeroInputStream, tarArchiveStructSparse.getOffset() - offset));
            }
            if (tarArchiveStructSparse.getNumbytes() > 0) {
                this.sparseInputStreams.add(new BoundedInputStream(((FilterInputStream) this).in, tarArchiveStructSparse.getNumbytes()));
            }
            offset = tarArchiveStructSparse.getOffset() + tarArchiveStructSparse.getNumbytes();
        }
        if (this.sparseInputStreams.isEmpty()) {
            return;
        }
        this.currentSparseInputStreamIndex = 0;
    }

    private void consumeRemainderOfLastBlock() {
        long bytesRead = getBytesRead() % ((long) this.blockSize);
        if (bytesRead > 0) {
            count(IOUtils.skip(((FilterInputStream) this).in, ((long) this.blockSize) - bytesRead));
        }
    }

    private long getActuallySkipped(long j, long j3, long j4) throws IOException {
        if (((FilterInputStream) this).in instanceof FileInputStream) {
            j3 = Math.min(j3, j);
        }
        if (j3 == j4) {
            return j3;
        }
        throw new IOException("Truncated TAR archive");
    }

    private byte[] getRecord() throws IOException {
        byte[] record = readRecord();
        setAtEOF(isEOFRecord(record));
        if (!isAtEOF() || record == null) {
            return record;
        }
        tryToConsumeSecondEOFRecord();
        consumeRemainderOfLastBlock();
        return null;
    }

    private boolean isDirectory() {
        TarArchiveEntry tarArchiveEntry = this.currEntry;
        return tarArchiveEntry != null && tarArchiveEntry.isDirectory();
    }

    public static boolean matches(byte[] bArr, int i7) {
        if (i7 < 265) {
            return false;
        }
        if (ArchiveUtils.matchAsciiBuffer("ustar\u0000", bArr, TarConstants.MAGIC_OFFSET, 6) && ArchiveUtils.matchAsciiBuffer(TarConstants.VERSION_POSIX, bArr, TarConstants.VERSION_OFFSET, 2)) {
            return true;
        }
        if (ArchiveUtils.matchAsciiBuffer(TarConstants.MAGIC_GNU, bArr, TarConstants.MAGIC_OFFSET, 6) && (ArchiveUtils.matchAsciiBuffer(TarConstants.VERSION_GNU_SPACE, bArr, TarConstants.VERSION_OFFSET, 2) || ArchiveUtils.matchAsciiBuffer(TarConstants.VERSION_GNU_ZERO, bArr, TarConstants.VERSION_OFFSET, 2))) {
            return true;
        }
        return ArchiveUtils.matchAsciiBuffer("ustar\u0000", bArr, TarConstants.MAGIC_OFFSET, 6) && ArchiveUtils.matchAsciiBuffer(TarConstants.VERSION_ANT, bArr, TarConstants.VERSION_OFFSET, 2);
    }

    private void paxHeaders() throws IOException {
        ArrayList arrayList = new ArrayList();
        Map<String, String> paxHeaders = TarUtils.parsePaxHeaders(this, arrayList, this.globalPaxHeaders, this.entrySize);
        if (paxHeaders.containsKey("GNU.sparse.map")) {
            arrayList = new ArrayList(TarUtils.parseFromPAX01SparseHeaders(paxHeaders.get("GNU.sparse.map")));
        }
        getNextEntry();
        if (this.currEntry == null) {
            throw new IOException("premature end of tar archive. Didn't find any entry after PAX header.");
        }
        applyPaxHeadersToCurrentEntry(paxHeaders, arrayList);
        if (this.currEntry.isPaxGNU1XSparse()) {
            this.currEntry.setSparseHeaders(TarUtils.parsePAX1XSparseHeaders(((FilterInputStream) this).in, this.recordSize));
        }
        buildSparseInputStreams();
    }

    private void readGlobalPaxHeaders() throws IOException {
        this.globalPaxHeaders = TarUtils.parsePaxHeaders(this, this.globalSparseHeaders, this.globalPaxHeaders, this.entrySize);
        getNextEntry();
        if (this.currEntry == null) {
            throw new IOException("Error detected parsing the pax header");
        }
    }

    private void readOldGNUSparse() throws IOException {
        TarArchiveSparseEntry tarArchiveSparseEntry;
        if (this.currEntry.isExtended()) {
            do {
                byte[] record = getRecord();
                if (record == null) {
                    throw new IOException("premature end of tar archive. Didn't find extended_header after header with extended flag.");
                }
                tarArchiveSparseEntry = new TarArchiveSparseEntry(record);
                this.currEntry.getSparseHeaders().addAll(tarArchiveSparseEntry.getSparseHeaders());
            } while (tarArchiveSparseEntry.isExtended());
        }
        buildSparseInputStreams();
    }

    private int readSparse(byte[] bArr, int i7, int i10) throws IOException {
        List<InputStream> list = this.sparseInputStreams;
        if (list == null || list.isEmpty()) {
            return ((FilterInputStream) this).in.read(bArr, i7, i10);
        }
        if (this.currentSparseInputStreamIndex >= this.sparseInputStreams.size()) {
            return -1;
        }
        int i11 = this.sparseInputStreams.get(this.currentSparseInputStreamIndex).read(bArr, i7, i10);
        if (this.currentSparseInputStreamIndex == this.sparseInputStreams.size() - 1) {
            return i11;
        }
        if (i11 == -1) {
            this.currentSparseInputStreamIndex++;
            return readSparse(bArr, i7, i10);
        }
        if (i11 >= i10) {
            return i11;
        }
        this.currentSparseInputStreamIndex++;
        int sparse = readSparse(bArr, i7 + i11, i10 - i11);
        return sparse == -1 ? i11 : i11 + sparse;
    }

    private void skipRecordPadding() {
        if (isDirectory()) {
            return;
        }
        long j = this.entrySize;
        if (j <= 0 || j % ((long) this.recordSize) == 0) {
            return;
        }
        long jAvailable = ((FilterInputStream) this).in.available();
        long j3 = this.entrySize;
        int i7 = this.recordSize;
        long j4 = (((j3 / ((long) i7)) + 1) * ((long) i7)) - j3;
        count(getActuallySkipped(jAvailable, IOUtils.skip(((FilterInputStream) this).in, j4), j4));
    }

    private long skipSparse(long j) {
        List<InputStream> list = this.sparseInputStreams;
        if (list == null || list.isEmpty()) {
            return ((FilterInputStream) this).in.skip(j);
        }
        long jSkip = 0;
        while (jSkip < j && this.currentSparseInputStreamIndex < this.sparseInputStreams.size()) {
            jSkip += this.sparseInputStreams.get(this.currentSparseInputStreamIndex).skip(j - jSkip);
            if (jSkip < j) {
                this.currentSparseInputStreamIndex++;
            }
        }
        return jSkip;
    }

    private void tryToConsumeSecondEOFRecord() throws IOException {
        boolean zMarkSupported = ((FilterInputStream) this).in.markSupported();
        if (zMarkSupported) {
            ((FilterInputStream) this).in.mark(this.recordSize);
        }
        try {
            if (isEOFRecord(readRecord()) || !zMarkSupported) {
                return;
            }
            pushedBackBytes(this.recordSize);
            ((FilterInputStream) this).in.reset();
        } catch (Throwable th) {
            if (zMarkSupported) {
                pushedBackBytes(this.recordSize);
                ((FilterInputStream) this).in.reset();
            }
            throw th;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() {
        if (isDirectory()) {
            return 0;
        }
        if (this.currEntry.getRealSize() - this.entryOffset > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) (this.currEntry.getRealSize() - this.entryOffset);
    }

    @Override // org.apache.commons.compress.archivers.ArchiveInputStream
    public boolean canReadEntryData(ArchiveEntry archiveEntry) {
        return archiveEntry instanceof TarArchiveEntry;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        List<InputStream> list = this.sparseInputStreams;
        if (list != null) {
            Iterator<InputStream> it = list.iterator();
            while (it.hasNext()) {
                it.next().close();
            }
        }
        ((FilterInputStream) this).in.close();
    }

    public TarArchiveEntry getCurrentEntry() {
        return this.currEntry;
    }

    public byte[] getLongNameData() throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int i7 = read(this.smallBuf);
            if (i7 < 0) {
                break;
            }
            byteArrayOutputStream.write(this.smallBuf, 0, i7);
        }
        getNextEntry();
        if (this.currEntry == null) {
            return null;
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        int length = byteArray.length;
        while (length > 0 && byteArray[length - 1] == 0) {
            length--;
        }
        return length != byteArray.length ? Arrays.copyOf(byteArray, length) : byteArray;
    }

    @Deprecated
    public TarArchiveEntry getNextTarEntry() throws IOException {
        if (isAtEOF()) {
            return null;
        }
        if (this.currEntry != null) {
            IOUtils.skip(this, Long.MAX_VALUE);
            skipRecordPadding();
        }
        byte[] record = getRecord();
        if (record == null) {
            this.currEntry = null;
            return null;
        }
        try {
            TarArchiveEntry tarArchiveEntry = new TarArchiveEntry(this.globalPaxHeaders, record, this.zipEncoding, this.lenient);
            this.currEntry = tarArchiveEntry;
            this.entryOffset = 0L;
            this.entrySize = tarArchiveEntry.getSize();
            if (this.currEntry.isGNULongLinkEntry()) {
                byte[] longNameData = getLongNameData();
                if (longNameData == null) {
                    return null;
                }
                this.currEntry.setLinkName(this.zipEncoding.decode(longNameData));
            }
            if (this.currEntry.isGNULongNameEntry()) {
                byte[] longNameData2 = getLongNameData();
                if (longNameData2 == null) {
                    return null;
                }
                String strDecode = this.zipEncoding.decode(longNameData2);
                this.currEntry.setName(strDecode);
                if (this.currEntry.isDirectory() && !strDecode.endsWith("/")) {
                    this.currEntry.setName(strDecode.concat("/"));
                }
            }
            if (this.currEntry.isGlobalPaxHeader()) {
                readGlobalPaxHeaders();
            }
            try {
                if (this.currEntry.isPaxHeader()) {
                    paxHeaders();
                } else if (!this.globalPaxHeaders.isEmpty()) {
                    applyPaxHeadersToCurrentEntry(this.globalPaxHeaders, this.globalSparseHeaders);
                }
                if (this.currEntry.isOldGNUSparse()) {
                    readOldGNUSparse();
                }
                this.entrySize = this.currEntry.getSize();
                return this.currEntry;
            } catch (NumberFormatException e10) {
                throw new IOException("Error detected parsing the pax header", e10);
            }
        } catch (IllegalArgumentException e11) {
            throw new IOException("Error detected parsing the header", e11);
        }
    }

    public int getRecordSize() {
        return this.recordSize;
    }

    public final boolean isAtEOF() {
        return this.atEof;
    }

    public boolean isEOFRecord(byte[] bArr) {
        return bArr == null || ArchiveUtils.isArrayZero(bArr, this.recordSize);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i7) {
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i7, int i10) throws IOException {
        if (i10 == 0) {
            return 0;
        }
        if (isAtEOF() || isDirectory()) {
            return -1;
        }
        TarArchiveEntry tarArchiveEntry = this.currEntry;
        if (tarArchiveEntry == null) {
            throw new IllegalStateException("No current tar entry");
        }
        if (this.entryOffset >= tarArchiveEntry.getRealSize()) {
            return -1;
        }
        int iMin = Math.min(i10, available());
        int sparse = this.currEntry.isSparse() ? readSparse(bArr, i7, iMin) : ((FilterInputStream) this).in.read(bArr, i7, iMin);
        if (sparse != -1) {
            count(sparse);
            this.entryOffset += (long) sparse;
            return sparse;
        }
        if (iMin > 0) {
            throw new IOException("Truncated TAR archive");
        }
        setAtEOF(true);
        return sparse;
    }

    public byte[] readRecord() {
        int fully = org.apache.commons.compress.utils.IOUtils.readFully(((FilterInputStream) this).in, this.recordBuffer);
        count(fully);
        if (fully != this.recordSize) {
            return null;
        }
        return this.recordBuffer;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
    }

    public final void setAtEOF(boolean z10) {
        this.atEof = z10;
    }

    public final void setCurrentEntry(TarArchiveEntry tarArchiveEntry) {
        this.currEntry = tarArchiveEntry;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) throws IOException {
        TarArchiveInputStream tarArchiveInputStream;
        long jSkipSparse;
        if (j <= 0 || isDirectory()) {
            return 0L;
        }
        long jAvailable = ((FilterInputStream) this).in.available();
        long jMin = Math.min(j, this.currEntry.getRealSize() - this.entryOffset);
        if (this.currEntry.isSparse()) {
            tarArchiveInputStream = this;
            jSkipSparse = tarArchiveInputStream.skipSparse(jMin);
        } else {
            tarArchiveInputStream = this;
            jSkipSparse = tarArchiveInputStream.getActuallySkipped(jAvailable, IOUtils.skip(((FilterInputStream) this).in, jMin), jMin);
        }
        tarArchiveInputStream.count(jSkipSparse);
        tarArchiveInputStream.entryOffset += jSkipSparse;
        return jSkipSparse;
    }

    public TarArchiveInputStream(InputStream inputStream, boolean z10) {
        this(inputStream, TarConstants.DEFAULT_BLKSIZE, 512, null, z10);
    }

    @Override // org.apache.commons.compress.archivers.ArchiveInputStream
    public TarArchiveEntry getNextEntry() {
        return getNextTarEntry();
    }

    public TarArchiveInputStream(InputStream inputStream, int i7) {
        this(inputStream, i7, 512);
    }

    public TarArchiveInputStream(InputStream inputStream, int i7, int i10) {
        this(inputStream, i7, i10, null);
    }

    public TarArchiveInputStream(InputStream inputStream, int i7, int i10, String str) {
        this(inputStream, i7, i10, str, false);
    }

    public TarArchiveInputStream(InputStream inputStream, int i7, int i10, String str, boolean z10) {
        super(inputStream, str);
        this.smallBuf = new byte[256];
        this.globalPaxHeaders = new HashMap();
        this.globalSparseHeaders = new ArrayList();
        this.atEof = false;
        this.zipEncoding = ZipEncodingHelper.getZipEncoding(str);
        this.recordSize = i10;
        this.recordBuffer = new byte[i10];
        this.blockSize = i7;
        this.lenient = z10;
    }

    public TarArchiveInputStream(InputStream inputStream, int i7, String str) {
        this(inputStream, i7, 512, str);
    }

    public TarArchiveInputStream(InputStream inputStream, String str) {
        this(inputStream, TarConstants.DEFAULT_BLKSIZE, 512, str);
    }
}
