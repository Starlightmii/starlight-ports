package org.apache.commons.compress.archivers.sevenz;

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.Channels;
import java.nio.channels.SeekableByteChannel;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.zip.CRC32;
import java.util.zip.CheckedInputStream;
import org.apache.commons.compress.MemoryLimitException;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.compress.utils.BoundedInputStream;
import org.apache.commons.compress.utils.ByteUtils;
import org.apache.commons.compress.utils.CRC32VerifyingInputStream;
import org.apache.commons.compress.utils.InputStreamStatistics;
import org.apache.commons.compress.utils.SeekableInMemoryByteChannel;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;
import org.apache.commons.io.build.AbstractOrigin;
import org.apache.commons.io.build.AbstractStreamBuilder;

/* JADX INFO: loaded from: classes.dex */
public class SevenZFile implements Closeable {
    private static final String DEFAULT_FILE_NAME = "unknown archive";
    static final int SIGNATURE_HEADER_SIZE = 32;
    static final byte[] sevenZSignature = {TarConstants.LF_CONTIG, 122, -68, -81, 39, 28};
    private final Archive archive;
    private SeekableByteChannel channel;
    private long compressedBytesReadFromCurrentEntry;
    private int currentEntryIndex;
    private int currentFolderIndex;
    private InputStream currentFolderInputStream;
    private final ArrayList<InputStream> deferredBlockStreams;
    private final String fileName;
    private final int maxMemoryLimitKb;
    private byte[] password;
    private final boolean tryToRecoverBrokenArchives;
    private long uncompressedBytesReadFromCurrentEntry;
    private final boolean useDefaultNameForUnnamedEntries;

    public static final class ArchiveStatistics {
        private BitSet folderHasCrc;
        private long numberOfCoders;
        private int numberOfEntries;
        private int numberOfEntriesWithStream;
        private int numberOfFolders;
        private long numberOfInStreams;
        private long numberOfOutStreams;
        private int numberOfPackedStreams;
        private long numberOfUnpackSubStreams;

        private ArchiveStatistics() {
        }

        public static /* synthetic */ long access$614(ArchiveStatistics archiveStatistics, long j) {
            long j3 = archiveStatistics.numberOfCoders + j;
            archiveStatistics.numberOfCoders = j3;
            return j3;
        }

        public static /* synthetic */ long access$714(ArchiveStatistics archiveStatistics, long j) {
            long j3 = archiveStatistics.numberOfOutStreams + j;
            archiveStatistics.numberOfOutStreams = j3;
            return j3;
        }

        public static /* synthetic */ long access$814(ArchiveStatistics archiveStatistics, long j) {
            long j3 = archiveStatistics.numberOfInStreams + j;
            archiveStatistics.numberOfInStreams = j3;
            return j3;
        }

        private long bindPairSize() {
            return 16L;
        }

        private long coderSize() {
            return 22L;
        }

        private long entrySize() {
            return 100L;
        }

        private long folderSize() {
            return 30L;
        }

        private long streamMapSize() {
            return (this.numberOfEntries * 4) + (this.numberOfPackedStreams * 8) + (this.numberOfFolders * 8);
        }

        public void assertValidity(int i7) throws IOException {
            int i10 = this.numberOfEntriesWithStream;
            if (i10 > 0 && this.numberOfFolders == 0) {
                throw new IOException("archive with entries but no folders");
            }
            if (i10 > this.numberOfUnpackSubStreams) {
                throw new IOException("archive doesn't contain enough substreams for entries");
            }
            long jEstimateSize = estimateSize() / 1024;
            if (i7 < jEstimateSize) {
                throw new MemoryLimitException(jEstimateSize, i7);
            }
        }

        public long estimateSize() {
            int i7 = this.numberOfPackedStreams;
            long jBindPairSize = ((this.numberOfOutStreams - ((long) this.numberOfFolders)) * bindPairSize()) + (this.numberOfCoders * coderSize()) + (((long) this.numberOfFolders) * folderSize()) + (((long) i7) * 16) + ((long) (i7 / 8));
            long j = this.numberOfInStreams;
            long j3 = this.numberOfOutStreams;
            return ((((long) this.numberOfEntries) * entrySize()) + (j3 * 8) + (((j - j3) + ((long) this.numberOfFolders)) * 8) + jBindPairSize + streamMapSize()) * 2;
        }

        public String toString() {
            return "Archive with " + this.numberOfEntries + " entries in " + this.numberOfFolders + " folders. Estimated size " + (estimateSize() / 1024) + " kB.";
        }
    }

    public static class Builder extends AbstractStreamBuilder<SevenZFile, Builder> {
        static final int MEMORY_LIMIT_IN_KB = Integer.MAX_VALUE;
        static final boolean TRY_TO_RECOVER_BROKEN_ARCHIVES = false;
        static final boolean USE_DEFAULTNAME_FOR_UNNAMED_ENTRIES = false;
        private byte[] password;
        private SeekableByteChannel seekableByteChannel;
        private String defaultName = SevenZFile.DEFAULT_FILE_NAME;
        private int maxMemoryLimitKb = MEMORY_LIMIT_IN_KB;
        private boolean useDefaultNameForUnnamedEntries = false;
        private boolean tryToRecoverBrokenArchives = false;

        public Builder setDefaultName(String str) {
            this.defaultName = str;
            return this;
        }

        public Builder setMaxMemoryLimitKb(int i7) {
            this.maxMemoryLimitKb = i7;
            return this;
        }

        public Builder setPassword(byte[] bArr) {
            this.password = bArr != null ? (byte[]) bArr.clone() : null;
            return this;
        }

        public Builder setSeekableByteChannel(SeekableByteChannel seekableByteChannel) {
            this.seekableByteChannel = seekableByteChannel;
            return this;
        }

        public Builder setTryToRecoverBrokenArchives(boolean z10) {
            this.tryToRecoverBrokenArchives = z10;
            return this;
        }

        public Builder setUseDefaultNameForUnnamedEntries(boolean z10) {
            this.useDefaultNameForUnnamedEntries = z10;
            return this;
        }

        @Override // org.apache.commons.io.function.IOSupplier, org.apache.commons.lang3.Functions.FailableSupplier
        public SevenZFile get() throws IOException {
            String string;
            SeekableByteChannel seekableByteChannelNewByteChannel = this.seekableByteChannel;
            if (seekableByteChannelNewByteChannel != null) {
                string = this.defaultName;
            } else if (checkOrigin() instanceof AbstractOrigin.ByteArrayOrigin) {
                seekableByteChannelNewByteChannel = new SeekableInMemoryByteChannel(checkOrigin().getByteArray());
                string = this.defaultName;
            } else {
                OpenOption[] openOptions = getOpenOptions();
                if (openOptions.length == 0) {
                    openOptions = new OpenOption[]{StandardOpenOption.READ};
                }
                Path path = getPath();
                seekableByteChannelNewByteChannel = Files.newByteChannel(path, openOptions);
                string = path.toAbsolutePath().toString();
            }
            return new SevenZFile(seekableByteChannelNewByteChannel, string, this.password, this.seekableByteChannel != null, this.maxMemoryLimitKb, this.useDefaultNameForUnnamedEntries, this.tryToRecoverBrokenArchives);
        }

        public Builder setPassword(char[] cArr) {
            this.password = cArr != null ? AES256SHA256Decoder.utf16Decode((char[]) cArr.clone()) : null;
            return this;
        }

        public Builder setPassword(String str) {
            this.password = str != null ? AES256SHA256Decoder.utf16Decode(str.toCharArray()) : null;
            return this;
        }
    }

    public static /* synthetic */ long access$114(SevenZFile sevenZFile, long j) {
        long j3 = sevenZFile.compressedBytesReadFromCurrentEntry + j;
        sevenZFile.compressedBytesReadFromCurrentEntry = j3;
        return j3;
    }

    private static int assertFitsIntoNonNegativeInt(String str, long j) throws IOException {
        if (j > 2147483647L || j < 0) {
            throw new IOException(String.format("Cannot handle % %,d", str, Long.valueOf(j)));
        }
        return (int) j;
    }

    private InputStream buildDecoderStack(Folder folder, long j, int i7, SevenZArchiveEntry sevenZArchiveEntry) throws IOException {
        this.channel.position(j);
        FilterInputStream filterInputStream = new FilterInputStream(new BufferedInputStream(new BoundedSeekableByteChannelInputStream(this.channel, this.archive.packSizes[i7]))) { // from class: org.apache.commons.compress.archivers.sevenz.SevenZFile.1
            private void count(int i10) {
                SevenZFile.access$114(SevenZFile.this, i10);
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read() throws IOException {
                int i10 = ((FilterInputStream) this).in.read();
                if (i10 >= 0) {
                    count(1);
                }
                return i10;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read(byte[] bArr) {
                return read(bArr, 0, bArr.length);
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read(byte[] bArr, int i10, int i11) throws IOException {
                if (i11 == 0) {
                    return 0;
                }
                int i12 = ((FilterInputStream) this).in.read(bArr, i10, i11);
                if (i12 >= 0) {
                    count(i12);
                }
                return i12;
            }
        };
        LinkedList linkedList = new LinkedList();
        InputStream inputStreamAddDecoder = filterInputStream;
        for (Coder coder : folder.getOrderedCoders()) {
            if (coder.numInStreams != 1 || coder.numOutStreams != 1) {
                throw new IOException("Multi input/output stream coders are not yet supported");
            }
            SevenZMethod sevenZMethodById = SevenZMethod.byId(coder.decompressionMethodId);
            inputStreamAddDecoder = Coders.addDecoder(this.fileName, inputStreamAddDecoder, folder.getUnpackSizeForCoder(coder), coder, this.password, this.maxMemoryLimitKb);
            linkedList.addFirst(new SevenZMethodConfiguration(sevenZMethodById, Coders.findByMethod(sevenZMethodById).getOptionsFromCoder(coder, inputStreamAddDecoder)));
        }
        sevenZArchiveEntry.setContentMethods(linkedList);
        return folder.hasCrc ? new CRC32VerifyingInputStream(inputStreamAddDecoder, folder.getUnpackSize(), folder.crc) : inputStreamAddDecoder;
    }

    private void buildDecodingStream(int i7, boolean z10) throws IOException {
        boolean z11;
        Archive archive = this.archive;
        StreamMap streamMap = archive.streamMap;
        if (streamMap == null) {
            throw new IOException("Archive doesn't contain stream information to read entries");
        }
        int i10 = streamMap.fileFolderIndex[i7];
        if (i10 < 0) {
            this.deferredBlockStreams.clear();
            return;
        }
        SevenZArchiveEntry[] sevenZArchiveEntryArr = archive.files;
        SevenZArchiveEntry sevenZArchiveEntry = sevenZArchiveEntryArr[i7];
        if (this.currentFolderIndex == i10) {
            if (i7 > 0) {
                sevenZArchiveEntry.setContentMethods(sevenZArchiveEntryArr[i7 - 1].getContentMethods());
            }
            if (z10 && sevenZArchiveEntry.getContentMethods() == null) {
                Archive archive2 = this.archive;
                sevenZArchiveEntry.setContentMethods(archive2.files[archive2.streamMap.folderFirstFileIndex[i10]].getContentMethods());
            }
            z11 = true;
        } else {
            this.currentFolderIndex = i10;
            reopenFolderInputStream(i10, sevenZArchiveEntry);
            z11 = false;
        }
        boolean zSkipEntriesWhenNeeded = z10 ? skipEntriesWhenNeeded(i7, z11, i10) : false;
        if (z10 && this.currentEntryIndex == i7 && !zSkipEntriesWhenNeeded) {
            return;
        }
        InputStream boundedInputStream = new BoundedInputStream(this.currentFolderInputStream, sevenZArchiveEntry.getSize());
        if (sevenZArchiveEntry.getHasCrc()) {
            boundedInputStream = new CRC32VerifyingInputStream(boundedInputStream, sevenZArchiveEntry.getSize(), sevenZArchiveEntry.getCrcValue());
        }
        this.deferredBlockStreams.add(boundedInputStream);
    }

    public static Builder builder() {
        return new Builder();
    }

    private void calculateStreamMap(Archive archive) throws IOException {
        Folder[] folderArr;
        Folder[] folderArr2 = archive.folders;
        int length = folderArr2 != null ? folderArr2.length : 0;
        int[] iArr = new int[length];
        int length2 = 0;
        for (int i7 = 0; i7 < length; i7++) {
            iArr[i7] = length2;
            length2 += archive.folders[i7].packedStreams.length;
        }
        int length3 = archive.packSizes.length;
        long[] jArr = new long[length3];
        long j = 0;
        for (int i10 = 0; i10 < length3; i10++) {
            jArr[i10] = j;
            j += archive.packSizes[i10];
        }
        int[] iArr2 = new int[length];
        int[] iArr3 = new int[archive.files.length];
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            SevenZArchiveEntry[] sevenZArchiveEntryArr = archive.files;
            if (i11 >= sevenZArchiveEntryArr.length) {
                archive.streamMap = new StreamMap(iArr, jArr, iArr2, iArr3);
                return;
            }
            if (sevenZArchiveEntryArr[i11].hasStream() || i12 != 0) {
                if (i12 == 0) {
                    while (true) {
                        folderArr = archive.folders;
                        if (i13 >= folderArr.length) {
                            break;
                        }
                        iArr2[i13] = i11;
                        if (folderArr[i13].numUnpackSubStreams > 0) {
                            break;
                        } else {
                            i13++;
                        }
                    }
                    if (i13 >= folderArr.length) {
                        throw new IOException("Too few folders in archive");
                    }
                }
                iArr3[i11] = i13;
                if (archive.files[i11].hasStream() && (i12 = i12 + 1) >= archive.folders[i13].numUnpackSubStreams) {
                    i13++;
                    i12 = 0;
                }
            } else {
                iArr3[i11] = -1;
            }
            i11++;
        }
    }

    private static ByteBuffer checkEndOfFile(ByteBuffer byteBuffer, int i7) throws EOFException {
        int iRemaining = byteBuffer.remaining();
        if (iRemaining >= i7) {
            return byteBuffer;
        }
        throw new EOFException(String.format("remaining %,d < expectRemaining %,d", Integer.valueOf(iRemaining), Integer.valueOf(i7)));
    }

    private void checkEntryIsInitialized(Map<Integer, SevenZArchiveEntry> map, int i7) {
        map.computeIfAbsent(Integer.valueOf(i7), new e(0));
    }

    private static void get(ByteBuffer byteBuffer, byte[] bArr) {
        checkEndOfFile(byteBuffer, bArr.length).get(bArr);
    }

    private static char getChar(ByteBuffer byteBuffer) {
        return checkEndOfFile(byteBuffer, 2).getChar();
    }

    private InputStream getCurrentStream() throws IOException {
        if (this.archive.files[this.currentEntryIndex].getSize() == 0) {
            return new ByteArrayInputStream(ByteUtils.EMPTY_BYTE_ARRAY);
        }
        if (this.deferredBlockStreams.isEmpty()) {
            throw new IllegalStateException("No current 7z entry (call getNextEntry() first).");
        }
        while (this.deferredBlockStreams.size() > 1) {
            InputStream inputStreamRemove = this.deferredBlockStreams.remove(0);
            try {
                IOUtils.skip(inputStreamRemove, Long.MAX_VALUE);
                if (inputStreamRemove != null) {
                    inputStreamRemove.close();
                }
                this.compressedBytesReadFromCurrentEntry = 0L;
            } catch (Throwable th) {
                if (inputStreamRemove != null) {
                    try {
                        inputStreamRemove.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
        return this.deferredBlockStreams.get(0);
    }

    private static int getInt(ByteBuffer byteBuffer) {
        return checkEndOfFile(byteBuffer, 4).getInt();
    }

    private static long getLong(ByteBuffer byteBuffer) {
        return checkEndOfFile(byteBuffer, 8).getLong();
    }

    private static int getUnsignedByte(ByteBuffer byteBuffer) throws EOFException {
        if (byteBuffer.hasRemaining()) {
            return byteBuffer.get() & 255;
        }
        throw new EOFException();
    }

    private boolean hasCurrentEntryBeenRead() {
        if (this.deferredBlockStreams.isEmpty()) {
            return false;
        }
        ArrayList<InputStream> arrayList = this.deferredBlockStreams;
        InputStream inputStream = arrayList.get(arrayList.size() - 1);
        boolean z10 = (inputStream instanceof CRC32VerifyingInputStream) && ((CRC32VerifyingInputStream) inputStream).getBytesRemaining() != this.archive.files[this.currentEntryIndex].getSize();
        if (inputStream instanceof BoundedInputStream) {
            return ((BoundedInputStream) inputStream).getBytesRemaining() != this.archive.files[this.currentEntryIndex].getSize();
        }
        return z10;
    }

    private Archive initializeArchive(StartHeader startHeader, byte[] bArr, boolean z10) throws IOException {
        assertFitsIntoNonNegativeInt("nextHeaderSize", startHeader.nextHeaderSize);
        int i7 = (int) startHeader.nextHeaderSize;
        this.channel.position(startHeader.nextHeaderOffset + 32);
        if (z10) {
            long jPosition = this.channel.position();
            CheckedInputStream checkedInputStream = new CheckedInputStream(Channels.newInputStream(this.channel), new CRC32());
            long j = i7;
            if (checkedInputStream.skip(j) != j) {
                throw new IOException("Problem computing NextHeader CRC-32");
            }
            if (startHeader.nextHeaderCrc != checkedInputStream.getChecksum().getValue()) {
                throw new IOException("NextHeader CRC-32 mismatch");
            }
            this.channel.position(jPosition);
        }
        Archive archive = new Archive();
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(i7).order(ByteOrder.LITTLE_ENDIAN);
        readFully(byteBufferOrder);
        int unsignedByte = getUnsignedByte(byteBufferOrder);
        if (unsignedByte == 23) {
            byteBufferOrder = readEncodedHeader(byteBufferOrder, archive, bArr);
            archive = new Archive();
            unsignedByte = getUnsignedByte(byteBufferOrder);
        }
        if (unsignedByte != 1) {
            throw new IOException("Broken or unsupported archive: no Header");
        }
        readHeader(byteBufferOrder, archive);
        archive.subStreamsInfo = null;
        return archive;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ SevenZArchiveEntry lambda$checkEntryIsInitialized$0(Integer num) {
        return new SevenZArchiveEntry();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ SevenZArchiveEntry[] lambda$readFilesInfo$1(int i7) {
        return new SevenZArchiveEntry[i7];
    }

    public static boolean matches(byte[] bArr, int i7) {
        if (i7 < sevenZSignature.length) {
            return false;
        }
        int i10 = 0;
        while (true) {
            byte[] bArr2 = sevenZSignature;
            if (i10 >= bArr2.length) {
                return true;
            }
            if (bArr[i10] != bArr2[i10]) {
                return false;
            }
            i10++;
        }
    }

    private static SeekableByteChannel newByteChannel(File file) {
        return Files.newByteChannel(file.toPath(), EnumSet.of(StandardOpenOption.READ), new FileAttribute[0]);
    }

    private BitSet readAllOrBits(ByteBuffer byteBuffer, int i7) {
        if (getUnsignedByte(byteBuffer) == 0) {
            return readBits(byteBuffer, i7);
        }
        BitSet bitSet = new BitSet(i7);
        for (int i10 = 0; i10 < i7; i10++) {
            bitSet.set(i10, true);
        }
        return bitSet;
    }

    private void readArchiveProperties(ByteBuffer byteBuffer) throws EOFException {
        int unsignedByte = getUnsignedByte(byteBuffer);
        while (unsignedByte != 0) {
            get(byteBuffer, new byte[(int) readUint64(byteBuffer)]);
            unsignedByte = getUnsignedByte(byteBuffer);
        }
    }

    private BitSet readBits(ByteBuffer byteBuffer, int i7) throws EOFException {
        BitSet bitSet = new BitSet(i7);
        int i10 = 0;
        int unsignedByte = 0;
        for (int i11 = 0; i11 < i7; i11++) {
            if (i10 == 0) {
                unsignedByte = getUnsignedByte(byteBuffer);
                i10 = 128;
            }
            bitSet.set(i11, (unsignedByte & i10) != 0);
            i10 >>>= 1;
        }
        return bitSet;
    }

    private ByteBuffer readEncodedHeader(ByteBuffer byteBuffer, Archive archive, byte[] bArr) throws IOException {
        int iPosition = byteBuffer.position();
        ArchiveStatistics archiveStatistics = new ArchiveStatistics();
        sanityCheckStreamsInfo(byteBuffer, archiveStatistics);
        archiveStatistics.assertValidity(this.maxMemoryLimitKb);
        byteBuffer.position(iPosition);
        readStreamsInfo(byteBuffer, archive);
        Folder[] folderArr = archive.folders;
        if (folderArr == null || folderArr.length == 0) {
            throw new IOException("no folders, can't read encoded header");
        }
        long[] jArr = archive.packSizes;
        if (jArr == null || jArr.length == 0) {
            throw new IOException("no packed streams, can't read encoded header");
        }
        Folder folder = folderArr[0];
        this.channel.position(archive.packPos + 32);
        BoundedSeekableByteChannelInputStream boundedSeekableByteChannelInputStream = new BoundedSeekableByteChannelInputStream(this.channel, archive.packSizes[0]);
        InputStream cRC32VerifyingInputStream = boundedSeekableByteChannelInputStream;
        for (Coder coder : folder.getOrderedCoders()) {
            if (coder.numInStreams != 1 || coder.numOutStreams != 1) {
                throw new IOException("Multi input/output stream coders are not yet supported");
            }
            cRC32VerifyingInputStream = Coders.addDecoder(this.fileName, cRC32VerifyingInputStream, folder.getUnpackSizeForCoder(coder), coder, bArr, this.maxMemoryLimitKb);
        }
        if (folder.hasCrc) {
            cRC32VerifyingInputStream = new CRC32VerifyingInputStream(cRC32VerifyingInputStream, folder.getUnpackSize(), folder.crc);
        }
        int iAssertFitsIntoNonNegativeInt = assertFitsIntoNonNegativeInt("unpackSize", folder.getUnpackSize());
        byte[] range = org.apache.commons.compress.utils.IOUtils.readRange(cRC32VerifyingInputStream, iAssertFitsIntoNonNegativeInt);
        if (range.length < iAssertFitsIntoNonNegativeInt) {
            throw new IOException("premature end of stream");
        }
        cRC32VerifyingInputStream.close();
        return ByteBuffer.wrap(range).order(ByteOrder.LITTLE_ENDIAN);
    }

    private void readFilesInfo(ByteBuffer byteBuffer, Archive archive) throws IOException {
        int uint64 = (int) readUint64(byteBuffer);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        BitSet bits = null;
        BitSet bits2 = null;
        BitSet bits3 = null;
        while (true) {
            int unsignedByte = getUnsignedByte(byteBuffer);
            int i7 = 0;
            if (unsignedByte == 0) {
                int i10 = 0;
                int i11 = 0;
                for (int i12 = 0; i12 < uint64; i12++) {
                    SevenZArchiveEntry sevenZArchiveEntry = (SevenZArchiveEntry) linkedHashMap.get(Integer.valueOf(i12));
                    if (sevenZArchiveEntry != null) {
                        sevenZArchiveEntry.setHasStream(bits == null || !bits.get(i12));
                        if (!sevenZArchiveEntry.hasStream()) {
                            sevenZArchiveEntry.setDirectory(bits2 == null || !bits2.get(i10));
                            sevenZArchiveEntry.setAntiItem(bits3 != null && bits3.get(i10));
                            sevenZArchiveEntry.setHasCrc(false);
                            sevenZArchiveEntry.setSize(0L);
                            i10++;
                        } else {
                            if (archive.subStreamsInfo == null) {
                                throw new IOException("Archive contains file with streams but no subStreamsInfo");
                            }
                            sevenZArchiveEntry.setDirectory(false);
                            sevenZArchiveEntry.setAntiItem(false);
                            sevenZArchiveEntry.setHasCrc(archive.subStreamsInfo.hasCrc.get(i11));
                            sevenZArchiveEntry.setCrcValue(archive.subStreamsInfo.crcs[i11]);
                            sevenZArchiveEntry.setSize(archive.subStreamsInfo.unpackSizes[i11]);
                            if (sevenZArchiveEntry.getSize() < 0) {
                                throw new IOException("broken archive, entry with negative size");
                            }
                            i11++;
                        }
                    }
                }
                archive.files = (SevenZArchiveEntry[]) linkedHashMap.values().stream().filter(new c(0)).toArray(new d(0));
                calculateStreamMap(archive);
                return;
            }
            long uint65 = readUint64(byteBuffer);
            if (unsignedByte != 25) {
                switch (unsignedByte) {
                    case 14:
                        bits = readBits(byteBuffer, uint64);
                        break;
                    case 15:
                        bits2 = readBits(byteBuffer, bits.cardinality());
                        break;
                    case 16:
                        bits3 = readBits(byteBuffer, bits.cardinality());
                        break;
                    case 17:
                        getUnsignedByte(byteBuffer);
                        int i13 = (int) (uint65 - 1);
                        byte[] bArr = new byte[i13];
                        get(byteBuffer, bArr);
                        int i14 = 0;
                        int i15 = 0;
                        while (i7 < i13) {
                            if (bArr[i7] == 0 && bArr[i7 + 1] == 0) {
                                checkEntryIsInitialized(linkedHashMap, i15);
                                ((SevenZArchiveEntry) linkedHashMap.get(Integer.valueOf(i15))).setName(new String(bArr, i14, i7 - i14, StandardCharsets.UTF_16LE));
                                i15++;
                                i14 = i7 + 2;
                            }
                            i7 += 2;
                        }
                        if (i14 != i13 || i15 != uint64) {
                            throw new IOException("Error parsing file names");
                        }
                        break;
                        break;
                    case 18:
                        BitSet allOrBits = readAllOrBits(byteBuffer, uint64);
                        getUnsignedByte(byteBuffer);
                        while (i7 < uint64) {
                            checkEntryIsInitialized(linkedHashMap, i7);
                            SevenZArchiveEntry sevenZArchiveEntry2 = (SevenZArchiveEntry) linkedHashMap.get(Integer.valueOf(i7));
                            sevenZArchiveEntry2.setHasCreationDate(allOrBits.get(i7));
                            if (sevenZArchiveEntry2.getHasCreationDate()) {
                                sevenZArchiveEntry2.setCreationDate(getLong(byteBuffer));
                            }
                            i7++;
                        }
                        break;
                    case 19:
                        BitSet allOrBits2 = readAllOrBits(byteBuffer, uint64);
                        getUnsignedByte(byteBuffer);
                        while (i7 < uint64) {
                            checkEntryIsInitialized(linkedHashMap, i7);
                            SevenZArchiveEntry sevenZArchiveEntry3 = (SevenZArchiveEntry) linkedHashMap.get(Integer.valueOf(i7));
                            sevenZArchiveEntry3.setHasAccessDate(allOrBits2.get(i7));
                            if (sevenZArchiveEntry3.getHasAccessDate()) {
                                sevenZArchiveEntry3.setAccessDate(getLong(byteBuffer));
                            }
                            i7++;
                        }
                        break;
                    case 20:
                        BitSet allOrBits3 = readAllOrBits(byteBuffer, uint64);
                        getUnsignedByte(byteBuffer);
                        while (i7 < uint64) {
                            checkEntryIsInitialized(linkedHashMap, i7);
                            SevenZArchiveEntry sevenZArchiveEntry4 = (SevenZArchiveEntry) linkedHashMap.get(Integer.valueOf(i7));
                            sevenZArchiveEntry4.setHasLastModifiedDate(allOrBits3.get(i7));
                            if (sevenZArchiveEntry4.getHasLastModifiedDate()) {
                                sevenZArchiveEntry4.setLastModifiedDate(getLong(byteBuffer));
                            }
                            i7++;
                        }
                        break;
                    case 21:
                        BitSet allOrBits4 = readAllOrBits(byteBuffer, uint64);
                        getUnsignedByte(byteBuffer);
                        while (i7 < uint64) {
                            checkEntryIsInitialized(linkedHashMap, i7);
                            SevenZArchiveEntry sevenZArchiveEntry5 = (SevenZArchiveEntry) linkedHashMap.get(Integer.valueOf(i7));
                            sevenZArchiveEntry5.setHasWindowsAttributes(allOrBits4.get(i7));
                            if (sevenZArchiveEntry5.getHasWindowsAttributes()) {
                                sevenZArchiveEntry5.setWindowsAttributes(getInt(byteBuffer));
                            }
                            i7++;
                        }
                        break;
                    default:
                        skipBytesFully(byteBuffer, uint65);
                        break;
                }
            } else {
                skipBytesFully(byteBuffer, uint65);
            }
        }
    }

    private Folder readFolder(ByteBuffer byteBuffer) throws IOException {
        long uint64;
        long uint65;
        byte[] bArr;
        Folder folder = new Folder();
        int uint66 = (int) readUint64(byteBuffer);
        Coder[] coderArr = new Coder[uint66];
        long j = 0;
        long j3 = 0;
        for (int i7 = 0; i7 < uint66; i7++) {
            int unsignedByte = getUnsignedByte(byteBuffer);
            int i10 = unsignedByte & 15;
            boolean z10 = (unsignedByte & 16) == 0;
            boolean z11 = (unsignedByte & 32) != 0;
            boolean z12 = (unsignedByte & 128) != 0;
            byte[] bArr2 = new byte[i10];
            get(byteBuffer, bArr2);
            if (z10) {
                uint64 = 1;
                uint65 = 1;
            } else {
                uint64 = readUint64(byteBuffer);
                uint65 = readUint64(byteBuffer);
            }
            j += uint64;
            j3 += uint65;
            if (z11) {
                bArr = new byte[(int) readUint64(byteBuffer)];
                get(byteBuffer, bArr);
            } else {
                bArr = null;
            }
            byte[] bArr3 = bArr;
            if (z12) {
                throw new IOException("Alternative methods are unsupported, please report. The reference implementation doesn't support them either.");
            }
            coderArr[i7] = new Coder(bArr2, uint64, uint65, bArr3);
        }
        folder.coders = coderArr;
        folder.totalInputStreams = j;
        folder.totalOutputStreams = j3;
        long j4 = j3 - 1;
        int i11 = (int) j4;
        BindPair[] bindPairArr = new BindPair[i11];
        int i12 = 0;
        while (i12 < i11) {
            bindPairArr[i12] = new BindPair(readUint64(byteBuffer), readUint64(byteBuffer));
            i12++;
            j4 = j4;
        }
        folder.bindPairs = bindPairArr;
        long j6 = j - j4;
        int i13 = (int) j6;
        long[] jArr = new long[i13];
        if (j6 == 1) {
            int i14 = 0;
            while (i14 < ((int) j) && folder.findBindPairForInStream(i14) >= 0) {
                i14++;
            }
            jArr[0] = i14;
        } else {
            for (int i15 = 0; i15 < i13; i15++) {
                jArr[i15] = readUint64(byteBuffer);
            }
        }
        folder.packedStreams = jArr;
        return folder;
    }

    private void readFully(ByteBuffer byteBuffer) {
        byteBuffer.rewind();
        org.apache.commons.compress.utils.IOUtils.readFully(this.channel, byteBuffer);
        byteBuffer.flip();
    }

    private void readHeader(ByteBuffer byteBuffer, Archive archive) throws IOException {
        int iPosition = byteBuffer.position();
        sanityCheckAndCollectStatistics(byteBuffer).assertValidity(this.maxMemoryLimitKb);
        byteBuffer.position(iPosition);
        int unsignedByte = getUnsignedByte(byteBuffer);
        if (unsignedByte == 2) {
            readArchiveProperties(byteBuffer);
            unsignedByte = getUnsignedByte(byteBuffer);
        }
        if (unsignedByte == 3) {
            throw new IOException("Additional streams unsupported");
        }
        if (unsignedByte == 4) {
            readStreamsInfo(byteBuffer, archive);
            unsignedByte = getUnsignedByte(byteBuffer);
        }
        if (unsignedByte == 5) {
            readFilesInfo(byteBuffer, archive);
            getUnsignedByte(byteBuffer);
        }
    }

    private Archive readHeaders(byte[] bArr) throws IOException {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(12).order(ByteOrder.LITTLE_ENDIAN);
        readFully(byteBufferOrder);
        byte[] bArr2 = new byte[6];
        byteBufferOrder.get(bArr2);
        if (!Arrays.equals(bArr2, sevenZSignature)) {
            throw new IOException("Bad 7z signature");
        }
        byte b10 = byteBufferOrder.get();
        byte b11 = byteBufferOrder.get();
        if (b10 != 0) {
            throw new IOException(String.format("Unsupported 7z version (%d,%d)", Byte.valueOf(b10), Byte.valueOf(b11)));
        }
        long j = ((long) byteBufferOrder.getInt()) & 4294967295L;
        if (j == 0) {
            long jPosition = this.channel.position();
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(20);
            readFully(byteBufferAllocate);
            this.channel.position(jPosition);
            while (byteBufferAllocate.hasRemaining()) {
                if (byteBufferAllocate.get() != 0) {
                }
            }
            if (this.tryToRecoverBrokenArchives) {
                return tryToLocateEndHeader(bArr);
            }
            throw new IOException("archive seems to be invalid.\nYou may want to retry and enable the tryToRecoverBrokenArchives if the archive could be a multi volume archive that has been closed prematurely.");
        }
        return initializeArchive(readStartHeader(j), bArr, true);
    }

    private void readPackInfo(ByteBuffer byteBuffer, Archive archive) throws EOFException {
        archive.packPos = readUint64(byteBuffer);
        int uint64 = (int) readUint64(byteBuffer);
        int unsignedByte = getUnsignedByte(byteBuffer);
        if (unsignedByte == 9) {
            archive.packSizes = new long[uint64];
            int i7 = 0;
            while (true) {
                long[] jArr = archive.packSizes;
                if (i7 >= jArr.length) {
                    break;
                }
                jArr[i7] = readUint64(byteBuffer);
                i7++;
            }
            unsignedByte = getUnsignedByte(byteBuffer);
        }
        if (unsignedByte == 10) {
            archive.packCrcsDefined = readAllOrBits(byteBuffer, uint64);
            archive.packCrcs = new long[uint64];
            for (int i10 = 0; i10 < uint64; i10++) {
                if (archive.packCrcsDefined.get(i10)) {
                    archive.packCrcs[i10] = ((long) getInt(byteBuffer)) & 4294967295L;
                }
            }
            getUnsignedByte(byteBuffer);
        }
    }

    private StartHeader readStartHeader(long j) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(new CRC32VerifyingInputStream(new BoundedSeekableByteChannelInputStream(this.channel, 20L), 20L, j));
        try {
            long jReverseBytes = Long.reverseBytes(dataInputStream.readLong());
            if (jReverseBytes < 0 || jReverseBytes + 32 > this.channel.size()) {
                throw new IOException("nextHeaderOffset is out of bounds");
            }
            long jReverseBytes2 = Long.reverseBytes(dataInputStream.readLong());
            long j3 = jReverseBytes + jReverseBytes2;
            if (j3 < jReverseBytes || j3 + 32 > this.channel.size()) {
                throw new IOException("nextHeaderSize is out of bounds");
            }
            StartHeader startHeader = new StartHeader(jReverseBytes, jReverseBytes2, 4294967295L & ((long) Integer.reverseBytes(dataInputStream.readInt())));
            dataInputStream.close();
            return startHeader;
        } catch (Throwable th) {
            try {
                dataInputStream.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    private void readStreamsInfo(ByteBuffer byteBuffer, Archive archive) throws IOException {
        int unsignedByte = getUnsignedByte(byteBuffer);
        if (unsignedByte == 6) {
            readPackInfo(byteBuffer, archive);
            unsignedByte = getUnsignedByte(byteBuffer);
        }
        if (unsignedByte == 7) {
            readUnpackInfo(byteBuffer, archive);
            unsignedByte = getUnsignedByte(byteBuffer);
        } else {
            archive.folders = Folder.EMPTY_FOLDER_ARRAY;
        }
        if (unsignedByte == 8) {
            readSubStreamsInfo(byteBuffer, archive);
            getUnsignedByte(byteBuffer);
        }
    }

    private void readSubStreamsInfo(ByteBuffer byteBuffer, Archive archive) throws IOException {
        for (Folder folder : archive.folders) {
            folder.numUnpackSubStreams = 1;
        }
        long length = archive.folders.length;
        int unsignedByte = getUnsignedByte(byteBuffer);
        if (unsignedByte == 13) {
            long j = 0;
            for (Folder folder2 : archive.folders) {
                long uint64 = readUint64(byteBuffer);
                folder2.numUnpackSubStreams = (int) uint64;
                j += uint64;
            }
            unsignedByte = getUnsignedByte(byteBuffer);
            length = j;
        }
        SubStreamsInfo subStreamsInfo = new SubStreamsInfo((int) length);
        int i7 = 0;
        for (Folder folder3 : archive.folders) {
            if (folder3.numUnpackSubStreams != 0) {
                long j3 = 0;
                if (unsignedByte == 9) {
                    int i10 = 0;
                    while (i10 < folder3.numUnpackSubStreams - 1) {
                        long uint65 = readUint64(byteBuffer);
                        subStreamsInfo.unpackSizes[i7] = uint65;
                        j3 += uint65;
                        i10++;
                        i7++;
                    }
                }
                if (j3 > folder3.getUnpackSize()) {
                    throw new IOException("sum of unpack sizes of folder exceeds total unpack size");
                }
                subStreamsInfo.unpackSizes[i7] = folder3.getUnpackSize() - j3;
                i7++;
            }
        }
        if (unsignedByte == 9) {
            unsignedByte = getUnsignedByte(byteBuffer);
        }
        int i11 = 0;
        for (Folder folder4 : archive.folders) {
            int i12 = folder4.numUnpackSubStreams;
            if (i12 != 1 || !folder4.hasCrc) {
                i11 += i12;
            }
        }
        if (unsignedByte == 10) {
            BitSet allOrBits = readAllOrBits(byteBuffer, i11);
            long[] jArr = new long[i11];
            for (int i13 = 0; i13 < i11; i13++) {
                if (allOrBits.get(i13)) {
                    jArr[i13] = ((long) getInt(byteBuffer)) & 4294967295L;
                }
            }
            int i14 = 0;
            int i15 = 0;
            for (Folder folder5 : archive.folders) {
                if (folder5.numUnpackSubStreams == 1 && folder5.hasCrc) {
                    subStreamsInfo.hasCrc.set(i14, true);
                    subStreamsInfo.crcs[i14] = folder5.crc;
                    i14++;
                } else {
                    for (int i16 = 0; i16 < folder5.numUnpackSubStreams; i16++) {
                        subStreamsInfo.hasCrc.set(i14, allOrBits.get(i15));
                        subStreamsInfo.crcs[i14] = jArr[i15];
                        i14++;
                        i15++;
                    }
                }
            }
            getUnsignedByte(byteBuffer);
        }
        archive.subStreamsInfo = subStreamsInfo;
    }

    private static long readUint64(ByteBuffer byteBuffer) {
        long unsignedByte = getUnsignedByte(byteBuffer);
        int i7 = 128;
        long unsignedByte2 = 0;
        for (int i10 = 0; i10 < 8; i10++) {
            if ((((long) i7) & unsignedByte) == 0) {
                return ((unsignedByte & ((long) (i7 - 1))) << (i10 * 8)) | unsignedByte2;
            }
            unsignedByte2 |= ((long) getUnsignedByte(byteBuffer)) << (i10 * 8);
            i7 >>>= 1;
        }
        return unsignedByte2;
    }

    private void readUnpackInfo(ByteBuffer byteBuffer, Archive archive) throws IOException {
        getUnsignedByte(byteBuffer);
        int uint64 = (int) readUint64(byteBuffer);
        Folder[] folderArr = new Folder[uint64];
        archive.folders = folderArr;
        getUnsignedByte(byteBuffer);
        for (int i7 = 0; i7 < uint64; i7++) {
            folderArr[i7] = readFolder(byteBuffer);
        }
        getUnsignedByte(byteBuffer);
        for (int i10 = 0; i10 < uint64; i10++) {
            Folder folder = folderArr[i10];
            assertFitsIntoNonNegativeInt("totalOutputStreams", folder.totalOutputStreams);
            folder.unpackSizes = new long[(int) folder.totalOutputStreams];
            for (int i11 = 0; i11 < folder.totalOutputStreams; i11++) {
                folder.unpackSizes[i11] = readUint64(byteBuffer);
            }
        }
        if (getUnsignedByte(byteBuffer) == 10) {
            BitSet allOrBits = readAllOrBits(byteBuffer, uint64);
            for (int i12 = 0; i12 < uint64; i12++) {
                if (allOrBits.get(i12)) {
                    Folder folder2 = folderArr[i12];
                    folder2.hasCrc = true;
                    folder2.crc = ((long) getInt(byteBuffer)) & 4294967295L;
                } else {
                    folderArr[i12].hasCrc = false;
                }
            }
            getUnsignedByte(byteBuffer);
        }
    }

    private void reopenFolderInputStream(int i7, SevenZArchiveEntry sevenZArchiveEntry) throws IOException {
        this.deferredBlockStreams.clear();
        InputStream inputStream = this.currentFolderInputStream;
        if (inputStream != null) {
            inputStream.close();
            this.currentFolderInputStream = null;
        }
        Archive archive = this.archive;
        Folder folder = archive.folders[i7];
        StreamMap streamMap = archive.streamMap;
        int i10 = streamMap.folderFirstPackStreamIndex[i7];
        this.currentFolderInputStream = buildDecoderStack(folder, archive.packPos + 32 + streamMap.packStreamOffsets[i10], i10, sevenZArchiveEntry);
    }

    private ArchiveStatistics sanityCheckAndCollectStatistics(ByteBuffer byteBuffer) throws IOException {
        ArchiveStatistics archiveStatistics = new ArchiveStatistics();
        int unsignedByte = getUnsignedByte(byteBuffer);
        if (unsignedByte == 2) {
            sanityCheckArchiveProperties(byteBuffer);
            unsignedByte = getUnsignedByte(byteBuffer);
        }
        if (unsignedByte == 3) {
            throw new IOException("Additional streams unsupported");
        }
        if (unsignedByte == 4) {
            sanityCheckStreamsInfo(byteBuffer, archiveStatistics);
            unsignedByte = getUnsignedByte(byteBuffer);
        }
        if (unsignedByte == 5) {
            sanityCheckFilesInfo(byteBuffer, archiveStatistics);
            unsignedByte = getUnsignedByte(byteBuffer);
        }
        if (unsignedByte == 0) {
            return archiveStatistics;
        }
        throw new IOException(okio.a.f(unsignedByte, "Badly terminated header, found "));
    }

    private void sanityCheckArchiveProperties(ByteBuffer byteBuffer) throws IOException {
        int unsignedByte = getUnsignedByte(byteBuffer);
        while (unsignedByte != 0) {
            long jAssertFitsIntoNonNegativeInt = assertFitsIntoNonNegativeInt("propertySize", readUint64(byteBuffer));
            if (skipBytesFully(byteBuffer, jAssertFitsIntoNonNegativeInt) < jAssertFitsIntoNonNegativeInt) {
                throw new IOException("invalid property size");
            }
            unsignedByte = getUnsignedByte(byteBuffer);
        }
    }

    private void sanityCheckFilesInfo(ByteBuffer byteBuffer, ArchiveStatistics archiveStatistics) throws IOException {
        archiveStatistics.numberOfEntries = assertFitsIntoNonNegativeInt("numFiles", readUint64(byteBuffer));
        int iCardinality = -1;
        while (true) {
            int unsignedByte = getUnsignedByte(byteBuffer);
            if (unsignedByte == 0) {
                archiveStatistics.numberOfEntriesWithStream = archiveStatistics.numberOfEntries - Math.max(iCardinality, 0);
                return;
            }
            long uint64 = readUint64(byteBuffer);
            switch (unsignedByte) {
                case 14:
                    iCardinality = readBits(byteBuffer, archiveStatistics.numberOfEntries).cardinality();
                    break;
                case 15:
                    if (iCardinality == -1) {
                        throw new IOException("Header format error: kEmptyStream must appear before kEmptyFile");
                    }
                    readBits(byteBuffer, iCardinality);
                    break;
                    break;
                case 16:
                    if (iCardinality == -1) {
                        throw new IOException("Header format error: kEmptyStream must appear before kAnti");
                    }
                    readBits(byteBuffer, iCardinality);
                    break;
                    break;
                case 17:
                    if (getUnsignedByte(byteBuffer) != 0) {
                        throw new IOException("Not implemented");
                    }
                    int iAssertFitsIntoNonNegativeInt = assertFitsIntoNonNegativeInt("file names length", uint64 - 1);
                    if ((iAssertFitsIntoNonNegativeInt & 1) != 0) {
                        throw new IOException("File names length invalid");
                    }
                    int i7 = 0;
                    for (int i10 = 0; i10 < iAssertFitsIntoNonNegativeInt; i10 += 2) {
                        if (getChar(byteBuffer) == 0) {
                            i7++;
                        }
                    }
                    if (i7 != archiveStatistics.numberOfEntries) {
                        throw new IOException(okio.a.l(a0.c.s("Invalid number of file names (", i7, " instead of "), archiveStatistics.numberOfEntries, ")"));
                    }
                    break;
                    break;
                case 18:
                    int iCardinality2 = readAllOrBits(byteBuffer, archiveStatistics.numberOfEntries).cardinality();
                    if (getUnsignedByte(byteBuffer) != 0) {
                        throw new IOException("Not implemented");
                    }
                    long j = iCardinality2 * 8;
                    if (skipBytesFully(byteBuffer, j) < j) {
                        throw new IOException("invalid creation dates size");
                    }
                    break;
                    break;
                case 19:
                    int iCardinality3 = readAllOrBits(byteBuffer, archiveStatistics.numberOfEntries).cardinality();
                    if (getUnsignedByte(byteBuffer) != 0) {
                        throw new IOException("Not implemented");
                    }
                    long j3 = iCardinality3 * 8;
                    if (skipBytesFully(byteBuffer, j3) < j3) {
                        throw new IOException("invalid access dates size");
                    }
                    break;
                    break;
                case 20:
                    int iCardinality4 = readAllOrBits(byteBuffer, archiveStatistics.numberOfEntries).cardinality();
                    if (getUnsignedByte(byteBuffer) != 0) {
                        throw new IOException("Not implemented");
                    }
                    long j4 = iCardinality4 * 8;
                    if (skipBytesFully(byteBuffer, j4) < j4) {
                        throw new IOException("invalid modification dates size");
                    }
                    break;
                    break;
                case 21:
                    int iCardinality5 = readAllOrBits(byteBuffer, archiveStatistics.numberOfEntries).cardinality();
                    if (getUnsignedByte(byteBuffer) != 0) {
                        throw new IOException("Not implemented");
                    }
                    long j6 = iCardinality5 * 4;
                    if (skipBytesFully(byteBuffer, j6) < j6) {
                        throw new IOException("invalid windows attributes size");
                    }
                    break;
                    break;
                case 22:
                case 23:
                default:
                    if (skipBytesFully(byteBuffer, uint64) < uint64) {
                        throw new IOException(okio.a.f(unsignedByte, "Incomplete property of type "));
                    }
                    break;
                    break;
                case 24:
                    throw new IOException("kStartPos is unsupported, please report");
                case 25:
                    if (skipBytesFully(byteBuffer, uint64) < uint64) {
                        throw new IOException("Incomplete kDummy property");
                    }
                    break;
                    break;
            }
        }
    }

    private int sanityCheckFolder(ByteBuffer byteBuffer, ArchiveStatistics archiveStatistics) throws IOException {
        int iAssertFitsIntoNonNegativeInt = assertFitsIntoNonNegativeInt("numCoders", readUint64(byteBuffer));
        if (iAssertFitsIntoNonNegativeInt == 0) {
            throw new IOException("Folder without coders");
        }
        ArchiveStatistics.access$614(archiveStatistics, iAssertFitsIntoNonNegativeInt);
        long jAssertFitsIntoNonNegativeInt = 0;
        long j = 0;
        int i7 = 0;
        while (true) {
            long jAssertFitsIntoNonNegativeInt2 = 1;
            if (i7 >= iAssertFitsIntoNonNegativeInt) {
                assertFitsIntoNonNegativeInt("totalInStreams", jAssertFitsIntoNonNegativeInt);
                assertFitsIntoNonNegativeInt("totalOutStreams", j);
                ArchiveStatistics.access$714(archiveStatistics, j);
                ArchiveStatistics.access$814(archiveStatistics, jAssertFitsIntoNonNegativeInt);
                if (j == 0) {
                    throw new IOException("Total output streams can't be 0");
                }
                int iAssertFitsIntoNonNegativeInt2 = assertFitsIntoNonNegativeInt("numBindPairs", j - 1);
                long j3 = iAssertFitsIntoNonNegativeInt2;
                if (jAssertFitsIntoNonNegativeInt < j3) {
                    throw new IOException("Total input streams can't be less than the number of bind pairs");
                }
                BitSet bitSet = new BitSet((int) jAssertFitsIntoNonNegativeInt);
                for (int i10 = 0; i10 < iAssertFitsIntoNonNegativeInt2; i10++) {
                    int iAssertFitsIntoNonNegativeInt3 = assertFitsIntoNonNegativeInt("inIndex", readUint64(byteBuffer));
                    if (jAssertFitsIntoNonNegativeInt <= iAssertFitsIntoNonNegativeInt3) {
                        throw new IOException("inIndex is bigger than number of inStreams");
                    }
                    bitSet.set(iAssertFitsIntoNonNegativeInt3);
                    if (j <= assertFitsIntoNonNegativeInt("outIndex", readUint64(byteBuffer))) {
                        throw new IOException("outIndex is bigger than number of outStreams");
                    }
                }
                int iAssertFitsIntoNonNegativeInt4 = assertFitsIntoNonNegativeInt("numPackedStreams", jAssertFitsIntoNonNegativeInt - j3);
                if (iAssertFitsIntoNonNegativeInt4 != 1) {
                    for (int i11 = 0; i11 < iAssertFitsIntoNonNegativeInt4; i11++) {
                        if (assertFitsIntoNonNegativeInt("packedStreamIndex", readUint64(byteBuffer)) >= jAssertFitsIntoNonNegativeInt) {
                            throw new IOException("packedStreamIndex is bigger than number of totalInStreams");
                        }
                    }
                } else if (bitSet.nextClearBit(0) == -1) {
                    throw new IOException("Couldn't find stream's bind pair index");
                }
                return (int) j;
            }
            int unsignedByte = getUnsignedByte(byteBuffer);
            get(byteBuffer, new byte[unsignedByte & 15]);
            boolean z10 = (unsignedByte & 16) == 0;
            boolean z11 = (unsignedByte & 32) != 0;
            if ((unsignedByte & 128) != 0) {
                throw new IOException("Alternative methods are unsupported, please report. The reference implementation doesn't support them either.");
            }
            if (z10) {
                jAssertFitsIntoNonNegativeInt++;
            } else {
                jAssertFitsIntoNonNegativeInt += (long) assertFitsIntoNonNegativeInt("numInStreams", readUint64(byteBuffer));
                jAssertFitsIntoNonNegativeInt2 = assertFitsIntoNonNegativeInt("numOutStreams", readUint64(byteBuffer));
            }
            j += jAssertFitsIntoNonNegativeInt2;
            if (z11) {
                long jAssertFitsIntoNonNegativeInt3 = assertFitsIntoNonNegativeInt("propertiesSize", readUint64(byteBuffer));
                if (skipBytesFully(byteBuffer, jAssertFitsIntoNonNegativeInt3) < jAssertFitsIntoNonNegativeInt3) {
                    throw new IOException("invalid propertiesSize in folder");
                }
            }
            i7++;
        }
    }

    private void sanityCheckPackInfo(ByteBuffer byteBuffer, ArchiveStatistics archiveStatistics) throws IOException {
        long uint64 = readUint64(byteBuffer);
        long j = 0;
        if (uint64 >= 0) {
            long j3 = 32 + uint64;
            if (j3 <= this.channel.size() && j3 >= 0) {
                archiveStatistics.numberOfPackedStreams = assertFitsIntoNonNegativeInt("numPackStreams", readUint64(byteBuffer));
                int unsignedByte = getUnsignedByte(byteBuffer);
                if (unsignedByte == 9) {
                    int i7 = 0;
                    long j4 = 0;
                    while (i7 < archiveStatistics.numberOfPackedStreams) {
                        long uint65 = readUint64(byteBuffer);
                        j4 += uint65;
                        long j6 = j3 + j4;
                        if (uint65 < j || j6 > this.channel.size() || j6 < uint64) {
                            throw new IOException("packSize (" + uint65 + ") is out of range");
                        }
                        i7++;
                        j = 0;
                    }
                    unsignedByte = getUnsignedByte(byteBuffer);
                }
                if (unsignedByte == 10) {
                    long jCardinality = readAllOrBits(byteBuffer, archiveStatistics.numberOfPackedStreams).cardinality() * 4;
                    if (skipBytesFully(byteBuffer, jCardinality) < jCardinality) {
                        throw new IOException("invalid number of CRCs in PackInfo");
                    }
                    unsignedByte = getUnsignedByte(byteBuffer);
                }
                if (unsignedByte != 0) {
                    throw new IOException(a0.c.l("Badly terminated PackInfo (", unsignedByte, ")"));
                }
                return;
            }
        }
        throw new IOException("packPos (" + uint64 + ") is out of range");
    }

    private void sanityCheckStreamsInfo(ByteBuffer byteBuffer, ArchiveStatistics archiveStatistics) throws IOException {
        int unsignedByte = getUnsignedByte(byteBuffer);
        if (unsignedByte == 6) {
            sanityCheckPackInfo(byteBuffer, archiveStatistics);
            unsignedByte = getUnsignedByte(byteBuffer);
        }
        if (unsignedByte == 7) {
            sanityCheckUnpackInfo(byteBuffer, archiveStatistics);
            unsignedByte = getUnsignedByte(byteBuffer);
        }
        if (unsignedByte == 8) {
            sanityCheckSubStreamsInfo(byteBuffer, archiveStatistics);
            unsignedByte = getUnsignedByte(byteBuffer);
        }
        if (unsignedByte != 0) {
            throw new IOException("Badly terminated StreamsInfo");
        }
    }

    private void sanityCheckSubStreamsInfo(ByteBuffer byteBuffer, ArchiveStatistics archiveStatistics) throws IOException {
        int iCardinality;
        int unsignedByte = getUnsignedByte(byteBuffer);
        LinkedList linkedList = new LinkedList();
        int i7 = 0;
        if (unsignedByte == 13) {
            for (int i10 = 0; i10 < archiveStatistics.numberOfFolders; i10++) {
                linkedList.add(Integer.valueOf(assertFitsIntoNonNegativeInt("numStreams", readUint64(byteBuffer))));
            }
            archiveStatistics.numberOfUnpackSubStreams = linkedList.stream().mapToLong(new f(0)).sum();
            unsignedByte = getUnsignedByte(byteBuffer);
        } else {
            archiveStatistics.numberOfUnpackSubStreams = archiveStatistics.numberOfFolders;
        }
        assertFitsIntoNonNegativeInt("totalUnpackStreams", archiveStatistics.numberOfUnpackSubStreams);
        if (unsignedByte == 9) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (iIntValue != 0) {
                    for (int i11 = 0; i11 < iIntValue - 1; i11++) {
                        if (readUint64(byteBuffer) < 0) {
                            throw new IOException("negative unpackSize");
                        }
                    }
                }
            }
            unsignedByte = getUnsignedByte(byteBuffer);
        }
        if (linkedList.isEmpty()) {
            iCardinality = archiveStatistics.folderHasCrc == null ? archiveStatistics.numberOfFolders : archiveStatistics.numberOfFolders - archiveStatistics.folderHasCrc.cardinality();
        } else {
            Iterator it2 = linkedList.iterator();
            int i12 = 0;
            while (it2.hasNext()) {
                int iIntValue2 = ((Integer) it2.next()).intValue();
                if (iIntValue2 == 1 && archiveStatistics.folderHasCrc != null) {
                    int i13 = i12 + 1;
                    if (archiveStatistics.folderHasCrc.get(i12)) {
                        i12 = i13;
                    } else {
                        i12 = i13;
                    }
                }
                i7 += iIntValue2;
            }
            iCardinality = i7;
        }
        if (unsignedByte == 10) {
            assertFitsIntoNonNegativeInt("numDigests", iCardinality);
            long jCardinality = readAllOrBits(byteBuffer, iCardinality).cardinality() * 4;
            if (skipBytesFully(byteBuffer, jCardinality) < jCardinality) {
                throw new IOException("invalid number of missing CRCs in SubStreamInfo");
            }
            unsignedByte = getUnsignedByte(byteBuffer);
        }
        if (unsignedByte != 0) {
            throw new IOException("Badly terminated SubStreamsInfo");
        }
    }

    private void sanityCheckUnpackInfo(ByteBuffer byteBuffer, ArchiveStatistics archiveStatistics) throws IOException {
        int unsignedByte = getUnsignedByte(byteBuffer);
        if (unsignedByte != 11) {
            throw new IOException(okio.a.f(unsignedByte, "Expected kFolder, got "));
        }
        archiveStatistics.numberOfFolders = assertFitsIntoNonNegativeInt("numFolders", readUint64(byteBuffer));
        if (getUnsignedByte(byteBuffer) != 0) {
            throw new IOException("External unsupported");
        }
        LinkedList linkedList = new LinkedList();
        for (int i7 = 0; i7 < archiveStatistics.numberOfFolders; i7++) {
            linkedList.add(Integer.valueOf(sanityCheckFolder(byteBuffer, archiveStatistics)));
        }
        if (archiveStatistics.numberOfInStreams - (archiveStatistics.numberOfOutStreams - ((long) archiveStatistics.numberOfFolders)) < archiveStatistics.numberOfPackedStreams) {
            throw new IOException("archive doesn't contain enough packed streams");
        }
        int unsignedByte2 = getUnsignedByte(byteBuffer);
        if (unsignedByte2 != 12) {
            throw new IOException(okio.a.f(unsignedByte2, "Expected kCodersUnpackSize, got "));
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            for (int i10 = 0; i10 < iIntValue; i10++) {
                if (readUint64(byteBuffer) < 0) {
                    throw new IllegalArgumentException("negative unpackSize");
                }
            }
        }
        int unsignedByte3 = getUnsignedByte(byteBuffer);
        if (unsignedByte3 == 10) {
            archiveStatistics.folderHasCrc = readAllOrBits(byteBuffer, archiveStatistics.numberOfFolders);
            long jCardinality = archiveStatistics.folderHasCrc.cardinality() * 4;
            if (skipBytesFully(byteBuffer, jCardinality) < jCardinality) {
                throw new IOException("invalid number of CRCs in UnpackInfo");
            }
            unsignedByte3 = getUnsignedByte(byteBuffer);
        }
        if (unsignedByte3 != 0) {
            throw new IOException("Badly terminated UnpackInfo");
        }
    }

    private static long skipBytesFully(ByteBuffer byteBuffer, long j) {
        if (j < 1) {
            return 0L;
        }
        int iPosition = byteBuffer.position();
        long jRemaining = byteBuffer.remaining();
        if (jRemaining < j) {
            j = jRemaining;
        }
        byteBuffer.position(iPosition + ((int) j));
        return j;
    }

    private boolean skipEntriesWhenNeeded(int i7, boolean z10, int i10) throws IOException {
        SevenZArchiveEntry sevenZArchiveEntry = this.archive.files[i7];
        if (this.currentEntryIndex == i7 && !hasCurrentEntryBeenRead()) {
            return false;
        }
        int i11 = this.archive.streamMap.folderFirstFileIndex[this.currentFolderIndex];
        if (z10) {
            int i12 = this.currentEntryIndex;
            if (i12 < i7) {
                i11 = i12 + 1;
            } else {
                reopenFolderInputStream(i10, sevenZArchiveEntry);
            }
        }
        while (i11 < i7) {
            SevenZArchiveEntry sevenZArchiveEntry2 = this.archive.files[i11];
            InputStream boundedInputStream = new BoundedInputStream(this.currentFolderInputStream, sevenZArchiveEntry2.getSize());
            if (sevenZArchiveEntry2.getHasCrc()) {
                boundedInputStream = new CRC32VerifyingInputStream(boundedInputStream, sevenZArchiveEntry2.getSize(), sevenZArchiveEntry2.getCrcValue());
            }
            this.deferredBlockStreams.add(boundedInputStream);
            sevenZArchiveEntry2.setContentMethods(sevenZArchiveEntry.getContentMethods());
            i11++;
        }
        return true;
    }

    private Archive tryToLocateEndHeader(byte[] bArr) throws IOException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(1);
        long jPosition = this.channel.position() + 20;
        long jPosition2 = this.channel.position() + FileUtils.ONE_MB > this.channel.size() ? this.channel.position() : this.channel.size() - FileUtils.ONE_MB;
        long size = this.channel.size() - 1;
        while (size > jPosition2) {
            size--;
            this.channel.position(size);
            byteBufferAllocate.rewind();
            if (this.channel.read(byteBufferAllocate) < 1) {
                throw new EOFException();
            }
            byte b10 = byteBufferAllocate.array()[0];
            if (b10 == 23 || b10 == 1) {
                try {
                    try {
                        Archive archiveInitializeArchive = initializeArchive(new StartHeader(size - jPosition, this.channel.size() - size, 0L), bArr, false);
                        if (archiveInitializeArchive.packSizes.length > 0 && archiveInitializeArchive.files.length > 0) {
                            return archiveInitializeArchive;
                        }
                    } catch (Exception unused) {
                        continue;
                    }
                } catch (Exception unused2) {
                }
            }
        }
        throw new IOException("Start header corrupt and unable to guess end header");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        SeekableByteChannel seekableByteChannel = this.channel;
        if (seekableByteChannel != null) {
            try {
                seekableByteChannel.close();
            } finally {
                this.channel = null;
                byte[] bArr = this.password;
                if (bArr != null) {
                    Arrays.fill(bArr, (byte) 0);
                }
                this.password = null;
            }
        }
    }

    public String getDefaultName() {
        if (DEFAULT_FILE_NAME.equals(this.fileName) || this.fileName == null) {
            return null;
        }
        String name = new File(this.fileName).getName();
        int iLastIndexOf = name.lastIndexOf(".");
        return iLastIndexOf > 0 ? name.substring(0, iLastIndexOf) : name.concat("~");
    }

    public Iterable<SevenZArchiveEntry> getEntries() {
        return new ArrayList(Arrays.asList(this.archive.files));
    }

    public InputStream getInputStream(SevenZArchiveEntry sevenZArchiveEntry) throws IOException {
        int i7 = 0;
        while (true) {
            SevenZArchiveEntry[] sevenZArchiveEntryArr = this.archive.files;
            if (i7 >= sevenZArchiveEntryArr.length) {
                i7 = -1;
                break;
            }
            if (sevenZArchiveEntry == sevenZArchiveEntryArr[i7]) {
                break;
            }
            i7++;
        }
        if (i7 >= 0) {
            buildDecodingStream(i7, true);
            this.currentEntryIndex = i7;
            this.currentFolderIndex = this.archive.streamMap.fileFolderIndex[i7];
            return getCurrentStream();
        }
        throw new IllegalArgumentException("Can not find " + sevenZArchiveEntry.getName() + " in " + this.fileName);
    }

    public SevenZArchiveEntry getNextEntry() throws IOException {
        int i7 = this.currentEntryIndex;
        SevenZArchiveEntry[] sevenZArchiveEntryArr = this.archive.files;
        if (i7 >= sevenZArchiveEntryArr.length - 1) {
            return null;
        }
        int i10 = i7 + 1;
        this.currentEntryIndex = i10;
        SevenZArchiveEntry sevenZArchiveEntry = sevenZArchiveEntryArr[i10];
        if (sevenZArchiveEntry.getName() == null && this.useDefaultNameForUnnamedEntries) {
            sevenZArchiveEntry.setName(getDefaultName());
        }
        buildDecodingStream(this.currentEntryIndex, false);
        this.compressedBytesReadFromCurrentEntry = 0L;
        this.uncompressedBytesReadFromCurrentEntry = 0L;
        return sevenZArchiveEntry;
    }

    public InputStreamStatistics getStatisticsForCurrentEntry() {
        return new InputStreamStatistics() { // from class: org.apache.commons.compress.archivers.sevenz.SevenZFile.2
            @Override // org.apache.commons.compress.utils.InputStreamStatistics
            public long getCompressedCount() {
                return SevenZFile.this.compressedBytesReadFromCurrentEntry;
            }

            @Override // org.apache.commons.compress.utils.InputStreamStatistics
            public long getUncompressedCount() {
                return SevenZFile.this.uncompressedBytesReadFromCurrentEntry;
            }
        };
    }

    public int read() throws IOException {
        int i7 = getCurrentStream().read();
        if (i7 >= 0) {
            this.uncompressedBytesReadFromCurrentEntry++;
        }
        return i7;
    }

    public String toString() {
        return this.archive.toString();
    }

    @Deprecated
    public SevenZFile(File file) {
        this(file, SevenZFileOptions.DEFAULT);
    }

    @Deprecated
    public SevenZFile(File file, byte[] bArr) {
        this(newByteChannel(file), file.getAbsolutePath(), bArr, true, SevenZFileOptions.DEFAULT);
    }

    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Deprecated
    public SevenZFile(File file, char[] cArr) {
        this(file, cArr, SevenZFileOptions.DEFAULT);
    }

    public int read(byte[] bArr, int i7, int i10) throws IOException {
        if (i10 == 0) {
            return 0;
        }
        int i11 = getCurrentStream().read(bArr, i7, i10);
        if (i11 > 0) {
            this.uncompressedBytesReadFromCurrentEntry += (long) i11;
        }
        return i11;
    }

    @Deprecated
    public SevenZFile(File file, char[] cArr, SevenZFileOptions sevenZFileOptions) {
        this(newByteChannel(file), file.getAbsolutePath(), AES256SHA256Decoder.utf16Decode(cArr), true, sevenZFileOptions);
    }

    @Deprecated
    public SevenZFile(File file, SevenZFileOptions sevenZFileOptions) {
        this(file, (char[]) null, sevenZFileOptions);
    }

    @Deprecated
    public SevenZFile(SeekableByteChannel seekableByteChannel) {
        this(seekableByteChannel, SevenZFileOptions.DEFAULT);
    }

    @Deprecated
    public SevenZFile(SeekableByteChannel seekableByteChannel, byte[] bArr) {
        this(seekableByteChannel, DEFAULT_FILE_NAME, bArr);
    }

    @Deprecated
    public SevenZFile(SeekableByteChannel seekableByteChannel, char[] cArr) {
        this(seekableByteChannel, cArr, SevenZFileOptions.DEFAULT);
    }

    @Deprecated
    public SevenZFile(SeekableByteChannel seekableByteChannel, char[] cArr, SevenZFileOptions sevenZFileOptions) {
        this(seekableByteChannel, DEFAULT_FILE_NAME, cArr, sevenZFileOptions);
    }

    @Deprecated
    public SevenZFile(SeekableByteChannel seekableByteChannel, SevenZFileOptions sevenZFileOptions) {
        this(seekableByteChannel, DEFAULT_FILE_NAME, null, sevenZFileOptions);
    }

    @Deprecated
    public SevenZFile(SeekableByteChannel seekableByteChannel, String str) {
        this(seekableByteChannel, str, SevenZFileOptions.DEFAULT);
    }

    @Deprecated
    public SevenZFile(SeekableByteChannel seekableByteChannel, String str, byte[] bArr) {
        this(seekableByteChannel, str, bArr, false, SevenZFileOptions.DEFAULT);
    }

    private SevenZFile(SeekableByteChannel seekableByteChannel, String str, byte[] bArr, boolean z10, int i7, boolean z11, boolean z12) throws IOException {
        this.currentEntryIndex = -1;
        this.currentFolderIndex = -1;
        this.deferredBlockStreams = new ArrayList<>();
        this.channel = seekableByteChannel;
        this.fileName = str;
        this.maxMemoryLimitKb = i7;
        this.useDefaultNameForUnnamedEntries = z11;
        this.tryToRecoverBrokenArchives = z12;
        try {
            this.archive = readHeaders(bArr);
            if (bArr != null) {
                this.password = Arrays.copyOf(bArr, bArr.length);
            } else {
                this.password = null;
            }
        } catch (Throwable th) {
            if (z10) {
                this.channel.close();
            }
            throw th;
        }
    }

    @Deprecated
    private SevenZFile(SeekableByteChannel seekableByteChannel, String str, byte[] bArr, boolean z10, SevenZFileOptions sevenZFileOptions) {
        this(seekableByteChannel, str, bArr, z10, sevenZFileOptions.getMaxMemoryLimitInKb(), sevenZFileOptions.getUseDefaultNameForUnnamedEntries(), sevenZFileOptions.getTryToRecoverBrokenArchives());
    }

    @Deprecated
    public SevenZFile(SeekableByteChannel seekableByteChannel, String str, char[] cArr) {
        this(seekableByteChannel, str, cArr, SevenZFileOptions.DEFAULT);
    }

    @Deprecated
    public SevenZFile(SeekableByteChannel seekableByteChannel, String str, char[] cArr, SevenZFileOptions sevenZFileOptions) {
        this(seekableByteChannel, str, AES256SHA256Decoder.utf16Decode(cArr), false, sevenZFileOptions);
    }

    @Deprecated
    public SevenZFile(SeekableByteChannel seekableByteChannel, String str, SevenZFileOptions sevenZFileOptions) {
        this(seekableByteChannel, str, null, false, sevenZFileOptions);
    }
}
