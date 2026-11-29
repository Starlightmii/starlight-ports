package org.apache.commons.compress.archivers.zip;

import defpackage.a7;
import defpackage.b8;
import defpackage.c8;
import defpackage.d4;
import defpackage.g4;
import defpackage.i8;
import defpackage.j4;
import defpackage.k3;
import defpackage.m;
import defpackage.mh;
import defpackage.nh;
import defpackage.o5;
import defpackage.oh;
import defpackage.s6;
import defpackage.v4;
import defpackage.yf;
import defpackage.z;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.SequenceInputStream;
import java.lang.invoke.VarHandle;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.channels.SeekableByteChannel;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.zip.Inflater;
import java.util.zip.ZipException;
import org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream;
import org.apache.commons.compress.compressors.deflate64.Deflate64CompressorInputStream;
import org.apache.commons.compress.utils.BoundedArchiveInputStream;
import org.apache.commons.compress.utils.BoundedSeekableByteChannelInputStream;
import org.apache.commons.compress.utils.CharsetNames;
import org.apache.commons.compress.utils.IOUtils;
import org.apache.commons.compress.utils.InputStreamStatistics;
import org.apache.commons.compress.utils.SeekableInMemoryByteChannel;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class ZipFile implements Closeable {
    static final int BYTE_SHIFT = 8;
    private static final int CFD_DISK_OFFSET = 6;
    private static final int CFD_LENGTH_OFFSET = 12;
    private static final int CFD_LOCATOR_RELATIVE_OFFSET = 8;
    private static final int CFH_LEN = 42;
    private static final int HASH_SIZE = 509;
    private static final long LFH_OFFSET_FOR_FILENAME_LENGTH = 26;
    private static final int MAX_EOCD_SIZE = 65557;
    static final int MIN_EOCD_SIZE = 22;
    static final int NIBLET_MASK = 15;
    private static final int POS_0 = 0;
    private static final int POS_1 = 1;
    private static final int POS_2 = 2;
    private static final int POS_3 = 3;
    private static final int ZIP64_EOCDL_LENGTH = 20;
    private static final int ZIP64_EOCDL_LOCATOR_OFFSET = 8;
    private static final int ZIP64_EOCD_CFD_DISK_OFFSET = 20;
    private static final int ZIP64_EOCD_CFD_LOCATOR_OFFSET = 48;
    private static final int ZIP64_EOCD_CFD_LOCATOR_RELATIVE_OFFSET = 24;
    private final SeekableByteChannel archive;
    private long centralDirectoryStartDiskNumber;
    private long centralDirectoryStartOffset;
    private long centralDirectoryStartRelativeOffset;
    private final ByteBuffer cfhBbuf;
    private final byte[] cfhBuf;
    private volatile boolean closed;
    private final ByteBuffer dwordBbuf;
    private final byte[] dwordBuf;
    private final Charset encoding;
    private final List<ZipArchiveEntry> entries;
    private long firstLocalFileHeaderOffset;
    private final boolean isSplitZipArchive;
    private final Map<String, LinkedList<ZipArchiveEntry>> nameMap;
    private final ByteBuffer shortBbuf;
    private final byte[] shortBuf;
    private final boolean useUnicodeExtraFields;
    private final ByteBuffer wordBbuf;
    private final byte[] wordBuf;
    private final ZipEncoding zipEncoding;
    private static final EnumSet<StandardOpenOption> READ = EnumSet.of(StandardOpenOption.READ);
    private static final byte[] ONE_ZERO_BYTE = new byte[1];
    private static final long CFH_SIG = ZipLong.getValue(ZipArchiveOutputStream.CFH_SIG);
    private static final Comparator<ZipArchiveEntry> offsetComparator = Comparator.comparingLong(new d4(3)).thenComparingLong(new d4(4));

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public static class Builder extends z {
        static final Charset DEFAULT_CHARSET = StandardCharsets.UTF_8;
        private boolean ignoreLocalFileHeader;
        private SeekableByteChannel seekableByteChannel;
        private boolean useUnicodeExtraFields = true;
        private long maxNumberOfDisks = 1;

        public Builder() {
            Charset charset = DEFAULT_CHARSET;
            setCharset(charset);
            setCharsetDefault(charset);
        }

        public Supplier asSupplier() {
            b8 b8Var = new b8();
            b8Var.a = this;
            VarHandle.storeStoreFence();
            return b8Var;
        }

        @Override // defpackage.a0
        public ZipFile get() throws IOException {
            String string;
            SeekableByteChannel seekableByteChannelOpenZipChannel = this.seekableByteChannel;
            if (seekableByteChannelOpenZipChannel != null) {
                string = seekableByteChannelOpenZipChannel.getClass().getSimpleName();
            } else if (checkOrigin() instanceof m) {
                seekableByteChannelOpenZipChannel = new SeekableInMemoryByteChannel(checkOrigin().a());
                string = "SeekableInMemoryByteChannel";
            } else {
                OpenOption[] openOptions = getOpenOptions();
                if (openOptions.length == 0) {
                    openOptions = new OpenOption[]{StandardOpenOption.READ};
                }
                Path path = getPath();
                seekableByteChannelOpenZipChannel = ZipFile.openZipChannel(path, this.maxNumberOfDisks, openOptions);
                string = path.toString();
            }
            return new ZipFile(seekableByteChannelOpenZipChannel, string, getCharset(), this.useUnicodeExtraFields, this.seekableByteChannel != null, this.ignoreLocalFileHeader, null);
        }

        public Builder setIgnoreLocalFileHeader(boolean z) {
            this.ignoreLocalFileHeader = z;
            return this;
        }

        public Builder setMaxNumberOfDisks(long j) {
            this.maxNumberOfDisks = j;
            return this;
        }

        public Builder setSeekableByteChannel(SeekableByteChannel seekableByteChannel) {
            this.seekableByteChannel = seekableByteChannel;
            return this;
        }

        public Builder setUseUnicodeExtraFields(boolean z) {
            this.useUnicodeExtraFields = z;
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public class a extends i8 {
        final /* synthetic */ Inflater val$inflater;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InputStream inputStream, Inflater inflater, Inflater inflater2) {
            super(inputStream, inflater);
            this.val$inflater = inflater2;
        }

        @Override // java.util.zip.InflaterInputStream, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            try {
                super.close();
            } finally {
                this.val$inflater.end();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public static class b extends BoundedArchiveInputStream {
        private final FileChannel archive;

        public b(long j, long j2, FileChannel fileChannel) {
            super(j, j2);
            this.archive = fileChannel;
        }

        @Override // org.apache.commons.compress.utils.BoundedArchiveInputStream
        public int read(long j, ByteBuffer byteBuffer) throws IOException {
            int i = this.archive.read(byteBuffer, j);
            byteBuffer.flip();
            return i;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public static final class e extends o5 implements InputStreamStatistics {
        public e(InputStream inputStream) {
            super(inputStream);
        }

        @Override // org.apache.commons.compress.utils.InputStreamStatistics
        public long getCompressedCount() {
            return super.getByteCount();
        }

        @Override // org.apache.commons.compress.utils.InputStreamStatistics
        public long getUncompressedCount() {
            return getCompressedCount();
        }
    }

    private ZipFile(SeekableByteChannel seekableByteChannel, String str, Charset charset, boolean z, boolean z2, boolean z3) {
        this.entries = new LinkedList();
        this.nameMap = new HashMap(HASH_SIZE);
        this.closed = true;
        byte[] bArr = new byte[8];
        this.dwordBuf = bArr;
        byte[] bArr2 = new byte[4];
        this.wordBuf = bArr2;
        byte[] bArr3 = new byte[CFH_LEN];
        this.cfhBuf = bArr3;
        byte[] bArr4 = new byte[2];
        this.shortBuf = bArr4;
        this.dwordBbuf = ByteBuffer.wrap(bArr);
        this.wordBbuf = ByteBuffer.wrap(bArr2);
        this.cfhBbuf = ByteBuffer.wrap(bArr3);
        this.shortBbuf = ByteBuffer.wrap(bArr4);
        this.isSplitZipArchive = seekableByteChannel instanceof ZipSplitReadOnlySeekableByteChannel;
        Charset charset2 = Builder.DEFAULT_CHARSET;
        int i = v4.a;
        this.encoding = charset != null ? charset : charset2;
        this.zipEncoding = ZipEncodingHelper.getZipEncoding(charset);
        this.useUnicodeExtraFields = z;
        this.archive = seekableByteChannel;
        try {
            try {
                Map<ZipArchiveEntry, d> mapPopulateFromCentralDirectory = populateFromCentralDirectory();
                if (!z3) {
                    resolveLocalFileHeaderData(mapPopulateFromCentralDirectory);
                }
                fillNameMap();
                this.closed = false;
            } catch (IOException e2) {
                throw new IOException("Error reading Zip content from " + str, e2);
            }
        } catch (Throwable th) {
            this.closed = true;
            if (z2) {
                c8.a(this.archive);
            }
            throw th;
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static void closeQuietly(ZipFile zipFile) {
        c8.a(zipFile);
    }

    private BoundedArchiveInputStream createBoundedInputStream(long j, long j2) {
        if (j >= 0 && j2 >= 0 && j + j2 >= j) {
            return this.archive instanceof FileChannel ? new b(j, j2, (FileChannel) this.archive) : new BoundedSeekableByteChannelInputStream(j, j2, this.archive);
        }
        k3.w("Corrupted archive, stream boundaries are out of range");
        return null;
    }

    private void fillNameMap() {
        List<ZipArchiveEntry> list = this.entries;
        j4 j4Var = new j4(7);
        j4Var.b = this;
        VarHandle.storeStoreFence();
        list.forEach(j4Var);
    }

    private long getDataOffset(ZipArchiveEntry zipArchiveEntry) throws IOException {
        long dataOffset = zipArchiveEntry.getDataOffset();
        if (dataOffset != -1) {
            return dataOffset;
        }
        setDataOffset(zipArchiveEntry);
        return zipArchiveEntry.getDataOffset();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ LinkedList lambda$fillNameMap$1(String str) {
        return new LinkedList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$fillNameMap$2(ZipArchiveEntry zipArchiveEntry) {
        this.nameMap.computeIfAbsent(zipArchiveEntry.getName(), new g4(11)).addLast(zipArchiveEntry);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Path lambda$openZipChannel$0(long j, Path path, Path path2, String str, int i) {
        if (i == j - 1) {
            return path;
        }
        int i2 = i + 1;
        Path pathResolve = path2.resolve(String.format("%s.z%02d", str, Integer.valueOf(i2)));
        if (!Files.exists(pathResolve, new LinkOption[0])) {
            Path pathResolve2 = path2.resolve(String.format("%s.Z%02d", str, Integer.valueOf(i2)));
            if (Files.exists(pathResolve2, new LinkOption[0])) {
                return pathResolve2;
            }
        }
        return pathResolve;
    }

    private static SeekableByteChannel newReadByteChannel(Path path) {
        return Files.newByteChannel(path, READ, new FileAttribute[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static SeekableByteChannel openZipChannel(Path path, long j, OpenOption[] openOptionArr) throws IOException {
        long j2;
        FileChannel fileChannelOpen = FileChannel.open(path, StandardOpenOption.READ);
        ArrayList arrayList = new ArrayList();
        try {
            if (positionAtEndOfCentralDirectoryRecord(fileChannelOpen)) {
                fileChannelOpen.position(fileChannelOpen.position() + 16);
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
                byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
                IOUtils.readFully(fileChannelOpen, byteBufferAllocate);
                byteBufferAllocate.flip();
                j2 = ((long) byteBufferAllocate.getInt()) & 4294967295L;
            } else {
                fileChannelOpen.position(fileChannelOpen.position() + 4);
                ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(2);
                byteBufferAllocate2.order(ByteOrder.LITTLE_ENDIAN);
                IOUtils.readFully(fileChannelOpen, byteBufferAllocate2);
                byteBufferAllocate2.flip();
                j2 = (byteBufferAllocate2.getShort() & 65535) + 1;
            }
            if (j2 > Math.min(j, 2147483647L)) {
                throw new IOException("Too many disks for zip archive, max=" + Math.min(j, 2147483647L) + " actual=" + j2);
            }
            if (j2 <= 1) {
                return fileChannelOpen;
            }
            fileChannelOpen.close();
            Path parent = path.getParent();
            String strB = a7.b(path.getFileName().toString());
            IntStream intStreamRange = IntStream.range(0, (int) j2);
            nh nhVar = new nh();
            nhVar.a = j2;
            nhVar.b = path;
            nhVar.c = parent;
            nhVar.d = strB;
            VarHandle.storeStoreFence();
            return ZipSplitReadOnlySeekableByteChannel.forPaths((List<Path>) intStreamRange.mapToObj(nhVar).collect(Collectors.toList()), openOptionArr);
        } catch (Throwable th) {
            c8.a(fileChannelOpen);
            arrayList.forEach(new oh());
            throw th;
        }
    }

    private Map<ZipArchiveEntry, d> populateFromCentralDirectory() throws IOException {
        HashMap map = new HashMap();
        positionAtCentralDirectory();
        this.centralDirectoryStartOffset = this.archive.position();
        this.wordBbuf.rewind();
        IOUtils.readFully(this.archive, this.wordBbuf);
        long value = ZipLong.getValue(this.wordBuf);
        if (value != CFH_SIG && startsWithLocalFileHeader()) {
            k3.y("Central directory is empty, can't expand corrupt archive.");
            return null;
        }
        while (value == CFH_SIG) {
            readCentralDirectoryEntry(map);
            this.wordBbuf.rewind();
            IOUtils.readFully(this.archive, this.wordBbuf);
            value = ZipLong.getValue(this.wordBuf);
        }
        return map;
    }

    private void positionAtCentralDirectory() throws IOException {
        if (positionAtEndOfCentralDirectoryRecord(this.archive)) {
            positionAtCentralDirectory64();
        } else {
            positionAtCentralDirectory32();
        }
    }

    private void positionAtCentralDirectory32() throws IOException {
        long jPosition = this.archive.position();
        if (this.isSplitZipArchive) {
            skipBytes(6);
            this.shortBbuf.rewind();
            IOUtils.readFully(this.archive, this.shortBbuf);
            this.centralDirectoryStartDiskNumber = ZipShort.getValue(this.shortBuf);
            skipBytes(8);
            this.wordBbuf.rewind();
            IOUtils.readFully(this.archive, this.wordBbuf);
            long value = ZipLong.getValue(this.wordBuf);
            this.centralDirectoryStartRelativeOffset = value;
            ((ZipSplitReadOnlySeekableByteChannel) this.archive).position(this.centralDirectoryStartDiskNumber, value);
            return;
        }
        skipBytes(12);
        this.wordBbuf.rewind();
        IOUtils.readFully(this.archive, this.wordBbuf);
        long value2 = ZipLong.getValue(this.wordBuf);
        this.wordBbuf.rewind();
        IOUtils.readFully(this.archive, this.wordBbuf);
        this.centralDirectoryStartDiskNumber = 0L;
        long value3 = ZipLong.getValue(this.wordBuf);
        this.centralDirectoryStartRelativeOffset = value3;
        long jMax = Long.max((jPosition - value2) - value3, 0L);
        this.firstLocalFileHeaderOffset = jMax;
        this.archive.position(this.centralDirectoryStartRelativeOffset + jMax);
    }

    private void positionAtCentralDirectory64() throws IOException {
        skipBytes(4);
        if (this.isSplitZipArchive) {
            this.wordBbuf.rewind();
            IOUtils.readFully(this.archive, this.wordBbuf);
            long value = ZipLong.getValue(this.wordBuf);
            this.dwordBbuf.rewind();
            IOUtils.readFully(this.archive, this.dwordBbuf);
            ((ZipSplitReadOnlySeekableByteChannel) this.archive).position(value, ZipEightByteInteger.getLongValue(this.dwordBuf));
        } else {
            skipBytes(4);
            this.dwordBbuf.rewind();
            IOUtils.readFully(this.archive, this.dwordBbuf);
            this.archive.position(ZipEightByteInteger.getLongValue(this.dwordBuf));
        }
        this.wordBbuf.rewind();
        IOUtils.readFully(this.archive, this.wordBbuf);
        if (!Arrays.equals(this.wordBuf, ZipArchiveOutputStream.ZIP64_EOCD_SIG)) {
            mh.a("Archive's ZIP64 end of central directory locator is corrupt.");
            return;
        }
        if (!this.isSplitZipArchive) {
            skipBytes(44);
            this.dwordBbuf.rewind();
            IOUtils.readFully(this.archive, this.dwordBbuf);
            this.centralDirectoryStartDiskNumber = 0L;
            long longValue = ZipEightByteInteger.getLongValue(this.dwordBuf);
            this.centralDirectoryStartRelativeOffset = longValue;
            this.archive.position(longValue);
            return;
        }
        skipBytes(16);
        this.wordBbuf.rewind();
        IOUtils.readFully(this.archive, this.wordBbuf);
        this.centralDirectoryStartDiskNumber = ZipLong.getValue(this.wordBuf);
        skipBytes(24);
        this.dwordBbuf.rewind();
        IOUtils.readFully(this.archive, this.dwordBbuf);
        long longValue2 = ZipEightByteInteger.getLongValue(this.dwordBuf);
        this.centralDirectoryStartRelativeOffset = longValue2;
        ((ZipSplitReadOnlySeekableByteChannel) this.archive).position(this.centralDirectoryStartDiskNumber, longValue2);
    }

    private static boolean positionAtEndOfCentralDirectoryRecord(SeekableByteChannel seekableByteChannel) throws IOException {
        if (!tryToLocateSignature(seekableByteChannel, 22L, 65557L, ZipArchiveOutputStream.EOCD_SIG)) {
            mh.a("Archive is not a ZIP archive");
            return false;
        }
        long jPosition = seekableByteChannel.position();
        if (jPosition <= 20) {
            return false;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        seekableByteChannel.position(seekableByteChannel.position() - 20);
        byteBufferAllocate.rewind();
        IOUtils.readFully(seekableByteChannel, byteBufferAllocate);
        byteBufferAllocate.flip();
        boolean zEquals = byteBufferAllocate.equals(ByteBuffer.wrap(ZipArchiveOutputStream.ZIP64_EOCD_LOC_SIG));
        if (zEquals) {
            seekableByteChannel.position(seekableByteChannel.position() - 4);
            return zEquals;
        }
        seekableByteChannel.position(jPosition);
        return zEquals;
    }

    private void readCentralDirectoryEntry(Map<ZipArchiveEntry, d> map) throws IOException {
        this.cfhBbuf.rewind();
        IOUtils.readFully(this.archive, this.cfhBbuf);
        a aVar = null;
        c cVar = new c(aVar);
        int value = ZipShort.getValue(this.cfhBuf, 0);
        cVar.setVersionMadeBy(value);
        cVar.setPlatform((value >> 8) & 15);
        cVar.setVersionRequired(ZipShort.getValue(this.cfhBuf, 2));
        GeneralPurposeBit generalPurposeBit = GeneralPurposeBit.parse(this.cfhBuf, 4);
        boolean zUsesUTF8ForNames = generalPurposeBit.usesUTF8ForNames();
        ZipEncoding zipEncoding = zUsesUTF8ForNames ? ZipEncodingHelper.ZIP_ENCODING_UTF_8 : this.zipEncoding;
        if (zUsesUTF8ForNames) {
            cVar.setNameSource(ZipArchiveEntry.NameSource.NAME_WITH_EFS_FLAG);
        }
        cVar.setGeneralPurposeBit(generalPurposeBit);
        cVar.setRawFlag(ZipShort.getValue(this.cfhBuf, 4));
        cVar.setMethod(ZipShort.getValue(this.cfhBuf, 6));
        cVar.setTime(ZipUtil.dosToJavaTime(ZipLong.getValue(this.cfhBuf, 8)));
        cVar.setCrc(ZipLong.getValue(this.cfhBuf, 12));
        long value2 = ZipLong.getValue(this.cfhBuf, 16);
        if (value2 < 0) {
            k3.y("broken archive, entry with negative compressed size");
            return;
        }
        cVar.setCompressedSize(value2);
        long value3 = ZipLong.getValue(this.cfhBuf, 20);
        if (value3 < 0) {
            k3.y("broken archive, entry with negative size");
            return;
        }
        cVar.setSize(value3);
        int value4 = ZipShort.getValue(this.cfhBuf, 24);
        if (value4 < 0) {
            k3.y("broken archive, entry with negative fileNameLen");
            return;
        }
        int value5 = ZipShort.getValue(this.cfhBuf, 26);
        if (value5 < 0) {
            k3.y("broken archive, entry with negative extraLen");
            return;
        }
        int value6 = ZipShort.getValue(this.cfhBuf, 28);
        if (value6 < 0) {
            k3.y("broken archive, entry with negative commentLen");
            return;
        }
        cVar.setDiskNumberStart(ZipShort.getValue(this.cfhBuf, 30));
        cVar.setInternalAttributes(ZipShort.getValue(this.cfhBuf, 32));
        cVar.setExternalAttributes(ZipLong.getValue(this.cfhBuf, 34));
        byte[] range = IOUtils.readRange(this.archive, value4);
        if (range.length < value4) {
            k3.d();
            return;
        }
        cVar.setName(zipEncoding.decode(range), range);
        cVar.setLocalHeaderOffset(ZipLong.getValue(this.cfhBuf, 38) + this.firstLocalFileHeaderOffset);
        this.entries.add(cVar);
        byte[] range2 = IOUtils.readRange(this.archive, value5);
        if (range2.length < value5) {
            k3.d();
            return;
        }
        try {
            cVar.setCentralDirectoryExtra(range2);
            setSizesAndOffsetFromZip64Extra(cVar);
            sanityCheckLFHOffset(cVar);
            byte[] range3 = IOUtils.readRange(this.archive, value6);
            if (range3.length < value6) {
                k3.d();
                return;
            }
            cVar.setComment(zipEncoding.decode(range3));
            if (!zUsesUTF8ForNames && this.useUnicodeExtraFields) {
                map.put(cVar, new d(range, range3, aVar));
            }
            cVar.setStreamContiguous(true);
        } catch (RuntimeException e2) {
            ZipException zipException = new ZipException("Invalid extra data in entry " + cVar.getName());
            zipException.initCause(e2);
            throw zipException;
        }
    }

    private void resolveLocalFileHeaderData(Map<ZipArchiveEntry, d> map) throws IOException {
        Iterator<ZipArchiveEntry> it = this.entries.iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            int[] dataOffset = setDataOffset(cVar);
            int i = dataOffset[0];
            int i2 = dataOffset[1];
            skipBytes(i);
            byte[] range = IOUtils.readRange(this.archive, i2);
            if (range.length < i2) {
                k3.d();
                return;
            }
            try {
                cVar.setExtra(range);
                if (map.containsKey(cVar)) {
                    d dVar = map.get(cVar);
                    ZipUtil.setNameAndCommentFromExtraFields(cVar, dVar.name, dVar.comment);
                }
            } catch (RuntimeException e2) {
                ZipException zipException = new ZipException("Invalid extra data in entry " + cVar.getName());
                zipException.initCause(e2);
                throw zipException;
            }
        }
    }

    private void sanityCheckLFHOffset(ZipArchiveEntry zipArchiveEntry) throws IOException {
        if (zipArchiveEntry.getDiskNumberStart() < 0) {
            k3.y("broken archive, entry with negative disk number");
            return;
        }
        if (zipArchiveEntry.getLocalHeaderOffset() < 0) {
            k3.y("broken archive, entry with negative local file header offset");
            return;
        }
        if (!this.isSplitZipArchive) {
            if (zipArchiveEntry.getLocalHeaderOffset() <= this.centralDirectoryStartOffset) {
                return;
            }
            mh.b("local file header for ", zipArchiveEntry.getName(), " starts after central directory");
        } else if (zipArchiveEntry.getDiskNumberStart() > this.centralDirectoryStartDiskNumber) {
            mh.b("local file header for ", zipArchiveEntry.getName(), " starts on a later disk than central directory");
        } else {
            if (zipArchiveEntry.getDiskNumberStart() != this.centralDirectoryStartDiskNumber || zipArchiveEntry.getLocalHeaderOffset() <= this.centralDirectoryStartRelativeOffset) {
                return;
            }
            mh.b("local file header for ", zipArchiveEntry.getName(), " starts after central directory");
        }
    }

    private int[] setDataOffset(ZipArchiveEntry zipArchiveEntry) throws IOException {
        long localHeaderOffset = zipArchiveEntry.getLocalHeaderOffset();
        boolean z = this.isSplitZipArchive;
        SeekableByteChannel seekableByteChannel = this.archive;
        if (z) {
            ((ZipSplitReadOnlySeekableByteChannel) seekableByteChannel).position(zipArchiveEntry.getDiskNumberStart(), localHeaderOffset + LFH_OFFSET_FOR_FILENAME_LENGTH);
            localHeaderOffset = this.archive.position() - LFH_OFFSET_FOR_FILENAME_LENGTH;
        } else {
            seekableByteChannel.position(LFH_OFFSET_FOR_FILENAME_LENGTH + localHeaderOffset);
        }
        this.wordBbuf.rewind();
        IOUtils.readFully(this.archive, this.wordBbuf);
        this.wordBbuf.flip();
        this.wordBbuf.get(this.shortBuf);
        int value = ZipShort.getValue(this.shortBuf);
        this.wordBbuf.get(this.shortBuf);
        int value2 = ZipShort.getValue(this.shortBuf);
        zipArchiveEntry.setDataOffset(localHeaderOffset + 30 + ((long) value) + ((long) value2));
        if (zipArchiveEntry.getCompressedSize() + zipArchiveEntry.getDataOffset() <= this.centralDirectoryStartOffset) {
            return new int[]{value, value2};
        }
        mh.b("data for ", zipArchiveEntry.getName(), " overlaps with central directory.");
        return null;
    }

    private void setSizesAndOffsetFromZip64Extra(ZipArchiveEntry zipArchiveEntry) throws IOException {
        ZipExtraField extraField = zipArchiveEntry.getExtraField(Zip64ExtendedInformationExtraField.HEADER_ID);
        if (extraField != null && !(extraField instanceof Zip64ExtendedInformationExtraField)) {
            mh.a("archive contains unparseable zip64 extra field");
            return;
        }
        Zip64ExtendedInformationExtraField zip64ExtendedInformationExtraField = (Zip64ExtendedInformationExtraField) extraField;
        if (zip64ExtendedInformationExtraField != null) {
            boolean z = zipArchiveEntry.getSize() == 4294967295L;
            boolean z2 = zipArchiveEntry.getCompressedSize() == 4294967295L;
            boolean z3 = zipArchiveEntry.getLocalHeaderOffset() == 4294967295L;
            boolean z4 = zipArchiveEntry.getDiskNumberStart() == 65535;
            zip64ExtendedInformationExtraField.reparseCentralDirectoryData(z, z2, z3, z4);
            if (z) {
                long longValue = zip64ExtendedInformationExtraField.getSize().getLongValue();
                if (longValue < 0) {
                    k3.y("broken archive, entry with negative size");
                    return;
                }
                zipArchiveEntry.setSize(longValue);
            } else if (z2) {
                zip64ExtendedInformationExtraField.setSize(new ZipEightByteInteger(zipArchiveEntry.getSize()));
            }
            if (z2) {
                long longValue2 = zip64ExtendedInformationExtraField.getCompressedSize().getLongValue();
                if (longValue2 < 0) {
                    k3.y("broken archive, entry with negative compressed size");
                    return;
                }
                zipArchiveEntry.setCompressedSize(longValue2);
            } else if (z) {
                zip64ExtendedInformationExtraField.setCompressedSize(new ZipEightByteInteger(zipArchiveEntry.getCompressedSize()));
            }
            if (z3) {
                zipArchiveEntry.setLocalHeaderOffset(zip64ExtendedInformationExtraField.getRelativeHeaderOffset().getLongValue());
            }
            if (z4) {
                zipArchiveEntry.setDiskNumberStart(zip64ExtendedInformationExtraField.getDiskStartNumber().getValue());
            }
        }
    }

    private void skipBytes(int i) throws IOException {
        long jPosition = this.archive.position() + ((long) i);
        if (jPosition <= this.archive.size()) {
            this.archive.position(jPosition);
        } else {
            k3.d();
        }
    }

    private ZipArchiveEntry[] sortByOffset(ZipArchiveEntry[] zipArchiveEntryArr) {
        Arrays.sort(zipArchiveEntryArr, offsetComparator);
        return zipArchiveEntryArr;
    }

    private boolean startsWithLocalFileHeader() throws IOException {
        this.archive.position(this.firstLocalFileHeaderOffset);
        this.wordBbuf.rewind();
        IOUtils.readFully(this.archive, this.wordBbuf);
        return Arrays.equals(this.wordBuf, ZipArchiveOutputStream.LFH_SIG);
    }

    private static boolean tryToLocateSignature(SeekableByteChannel seekableByteChannel, long j, long j2, byte[] bArr) throws IOException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        long size = seekableByteChannel.size() - j;
        long jMax = Math.max(0L, seekableByteChannel.size() - j2);
        boolean z = false;
        if (size >= 0) {
            while (size >= jMax) {
                seekableByteChannel.position(size);
                try {
                    byteBufferAllocate.rewind();
                    IOUtils.readFully(seekableByteChannel, byteBufferAllocate);
                    byteBufferAllocate.flip();
                    if (byteBufferAllocate.get() == bArr[0] && byteBufferAllocate.get() == bArr[1] && byteBufferAllocate.get() == bArr[2] && byteBufferAllocate.get() == bArr[3]) {
                        z = true;
                        break;
                    }
                    size--;
                } catch (EOFException unused) {
                }
            }
        }
        if (z) {
            seekableByteChannel.position(size);
        }
        return z;
    }

    public boolean canReadEntryData(ZipArchiveEntry zipArchiveEntry) {
        return ZipUtil.canHandleEntryData(zipArchiveEntry);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.closed = true;
        this.archive.close();
    }

    public void copyRawEntries(ZipArchiveOutputStream zipArchiveOutputStream, ZipArchiveEntryPredicate zipArchiveEntryPredicate) {
        Enumeration<ZipArchiveEntry> entriesInPhysicalOrder = getEntriesInPhysicalOrder();
        while (entriesInPhysicalOrder.hasMoreElements()) {
            ZipArchiveEntry zipArchiveEntryNextElement = entriesInPhysicalOrder.nextElement();
            if (zipArchiveEntryPredicate.test(zipArchiveEntryNextElement)) {
                zipArchiveOutputStream.addRawArchiveEntry(zipArchiveEntryNextElement, getRawInputStream(zipArchiveEntryNextElement));
            }
        }
    }

    public void finalize() throws Throwable {
        try {
            if (!this.closed) {
                close();
            }
        } finally {
            super.finalize();
        }
    }

    public InputStream getContentBeforeFirstLocalFileHeader() {
        long j = this.firstLocalFileHeaderOffset;
        if (j == 0) {
            return null;
        }
        return createBoundedInputStream(0L, j);
    }

    public String getEncoding() {
        return this.encoding.name();
    }

    public Iterable<ZipArchiveEntry> getEntries(String str) {
        return this.nameMap.getOrDefault(str, ZipArchiveEntry.EMPTY_LINKED_LIST);
    }

    public Iterable<ZipArchiveEntry> getEntriesInPhysicalOrder(String str) {
        return Arrays.asList(sortByOffset((ZipArchiveEntry[]) this.nameMap.getOrDefault(str, ZipArchiveEntry.EMPTY_LINKED_LIST).toArray(ZipArchiveEntry.EMPTY_ARRAY)));
    }

    public ZipArchiveEntry getEntry(String str) {
        LinkedList<ZipArchiveEntry> linkedList = this.nameMap.get(str);
        if (linkedList != null) {
            return linkedList.getFirst();
        }
        return null;
    }

    public long getFirstLocalFileHeaderOffset() {
        return this.firstLocalFileHeaderOffset;
    }

    public InputStream getInputStream(ZipArchiveEntry zipArchiveEntry) throws IOException {
        if (!(zipArchiveEntry instanceof c)) {
            return null;
        }
        ZipUtil.checkRequestedFeatures(zipArchiveEntry);
        BufferedInputStream bufferedInputStream = new BufferedInputStream(getRawInputStream(zipArchiveEntry));
        switch (org.apache.commons.compress.archivers.zip.b.$SwitchMap$org$apache$commons$compress$archivers$zip$ZipMethod[ZipMethod.getMethodByCode(zipArchiveEntry.getMethod()).ordinal()]) {
            case 1:
                return new e(bufferedInputStream);
            case 2:
                return new yf(bufferedInputStream);
            case 3:
                try {
                    return new s6(zipArchiveEntry.getGeneralPurposeBit().getSlidingDictionarySize(), zipArchiveEntry.getGeneralPurposeBit().getNumberOfShannonFanoTrees(), bufferedInputStream);
                } catch (IllegalArgumentException e2) {
                    throw new IOException("bad IMPLODE data", e2);
                }
            case 4:
                Inflater inflater = new Inflater(true);
                return new a(new SequenceInputStream(bufferedInputStream, new ByteArrayInputStream(ONE_ZERO_BYTE)), inflater, inflater);
            case 5:
                return new BZip2CompressorInputStream(bufferedInputStream);
            case 6:
                return new Deflate64CompressorInputStream(bufferedInputStream);
            default:
                throw new UnsupportedZipFeatureException(ZipMethod.getMethodByCode(zipArchiveEntry.getMethod()), zipArchiveEntry);
        }
    }

    public InputStream getRawInputStream(ZipArchiveEntry zipArchiveEntry) throws IOException {
        if (!(zipArchiveEntry instanceof c)) {
            return null;
        }
        long dataOffset = getDataOffset(zipArchiveEntry);
        if (dataOffset == -1) {
            return null;
        }
        return createBoundedInputStream(dataOffset, zipArchiveEntry.getCompressedSize());
    }

    public String getUnixSymlink(ZipArchiveEntry zipArchiveEntry) throws IOException {
        if (zipArchiveEntry == null || !zipArchiveEntry.isUnixSymlink()) {
            return null;
        }
        InputStream inputStream = getInputStream(zipArchiveEntry);
        try {
            String strDecode = this.zipEncoding.decode(c8.g(inputStream));
            if (inputStream != null) {
                inputStream.close();
            }
            return strDecode;
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public static final class c extends ZipArchiveEntry {
        private c() {
        }

        @Override // org.apache.commons.compress.archivers.zip.ZipArchiveEntry
        public boolean equals(Object obj) {
            if (super.equals(obj)) {
                c cVar = (c) obj;
                if (getLocalHeaderOffset() == cVar.getLocalHeaderOffset() && super.getDataOffset() == cVar.getDataOffset() && super.getDiskNumberStart() == cVar.getDiskNumberStart()) {
                    return true;
                }
            }
            return false;
        }

        @Override // org.apache.commons.compress.archivers.zip.ZipArchiveEntry, java.util.zip.ZipEntry
        public int hashCode() {
            return (super.hashCode() * 3) + ((int) getLocalHeaderOffset()) + ((int) (getLocalHeaderOffset() >> 32));
        }

        public /* synthetic */ c(a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public static final class d {
        private final byte[] comment;
        private final byte[] name;

        private d(byte[] bArr, byte[] bArr2) {
            this.name = bArr;
            this.comment = bArr2;
        }

        public /* synthetic */ d(byte[] bArr, byte[] bArr2, a aVar) {
            this(bArr, bArr2);
        }
    }

    public Enumeration<ZipArchiveEntry> getEntries() {
        return Collections.enumeration(this.entries);
    }

    public Enumeration<ZipArchiveEntry> getEntriesInPhysicalOrder() {
        return Collections.enumeration(Arrays.asList(sortByOffset((ZipArchiveEntry[]) this.entries.toArray(ZipArchiveEntry.EMPTY_ARRAY))));
    }

    @Deprecated
    public ZipFile(File file) {
        this(file, CharsetNames.UTF_8);
    }

    @Deprecated
    public ZipFile(File file, String str) {
        this(file.toPath(), str, true);
    }

    @Deprecated
    public ZipFile(File file, String str, boolean z) {
        this(file.toPath(), str, z, false);
    }

    @Deprecated
    public ZipFile(File file, String str, boolean z, boolean z2) {
        this(newReadByteChannel(file.toPath()), file.getAbsolutePath(), str, z, true, z2);
    }

    @Deprecated
    public ZipFile(Path path) {
        this(path, CharsetNames.UTF_8);
    }

    @Deprecated
    public ZipFile(Path path, String str) {
        this(path, str, true);
    }

    @Deprecated
    public ZipFile(Path path, String str, boolean z) {
        this(path, str, z, false);
    }

    @Deprecated
    public ZipFile(Path path, String str, boolean z, boolean z2) {
        this(newReadByteChannel(path), path.toAbsolutePath().toString(), str, z, true, z2);
    }

    @Deprecated
    public ZipFile(SeekableByteChannel seekableByteChannel) {
        this(seekableByteChannel, "a SeekableByteChannel", CharsetNames.UTF_8, true);
    }

    @Deprecated
    public ZipFile(SeekableByteChannel seekableByteChannel, String str) {
        this(seekableByteChannel, "a SeekableByteChannel", str, true);
    }

    public /* synthetic */ ZipFile(SeekableByteChannel seekableByteChannel, String str, Charset charset, boolean z, boolean z2, boolean z3, a aVar) {
        this(seekableByteChannel, str, charset, z, z2, z3);
    }

    @Deprecated
    public ZipFile(SeekableByteChannel seekableByteChannel, String str, String str2, boolean z) {
        this(seekableByteChannel, str, str2, z, false, false);
    }

    @Deprecated
    public ZipFile(SeekableByteChannel seekableByteChannel, String str, String str2, boolean z, boolean z2) {
        this(seekableByteChannel, str, str2, z, false, z2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private ZipFile(SeekableByteChannel seekableByteChannel, String str, String str2, boolean z, boolean z2, boolean z3) {
        this(seekableByteChannel, str, str2 != null ? Charset.forName(str2) : Charset.defaultCharset(), z, z2, z3);
        int i = v4.a;
    }

    @Deprecated
    public ZipFile(String str) {
        this(new File(str).toPath(), CharsetNames.UTF_8);
    }

    @Deprecated
    public ZipFile(String str, String str2) {
        this(new File(str).toPath(), str2, true);
    }
}
