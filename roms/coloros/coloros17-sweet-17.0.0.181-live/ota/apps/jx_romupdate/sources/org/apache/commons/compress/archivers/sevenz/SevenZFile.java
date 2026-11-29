package org.apache.commons.compress.archivers.sevenz;

import com.heytap.msp.push.mode.ErrorCode;
import defpackage.a9;
import defpackage.b8;
import defpackage.c8;
import defpackage.d4;
import defpackage.g4;
import defpackage.k3;
import defpackage.l4;
import defpackage.m;
import defpackage.wa;
import defpackage.y4;
import defpackage.z;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.VarHandle;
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
import java.util.function.Supplier;
import java.util.zip.CRC32;
import java.util.zip.CheckedInputStream;
import org.apache.commons.compress.MemoryLimitException;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.compress.utils.BoundedInputStream;
import org.apache.commons.compress.utils.ByteUtils;
import org.apache.commons.compress.utils.CRC32VerifyingInputStream;
import org.apache.commons.compress.utils.IOUtils;
import org.apache.commons.compress.utils.InputStreamStatistics;
import org.apache.commons.compress.utils.SeekableInMemoryByteChannel;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class SevenZFile implements Closeable {
    private static final String DEFAULT_FILE_NAME = "unknown archive";
    static final int SIGNATURE_HEADER_SIZE = 32;
    static final byte[] sevenZSignature = {TarConstants.LF_CONTIG, 122, -68, -81, 39, 28};
    private final org.apache.commons.compress.archivers.sevenz.b archive;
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

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public class b implements InputStreamStatistics {
        public b() {
        }

        @Override // org.apache.commons.compress.utils.InputStreamStatistics
        public long getCompressedCount() {
            return SevenZFile.this.compressedBytesReadFromCurrentEntry;
        }

        @Override // org.apache.commons.compress.utils.InputStreamStatistics
        public long getUncompressedCount() {
            return SevenZFile.this.uncompressedBytesReadFromCurrentEntry;
        }
    }

    private SevenZFile(SeekableByteChannel seekableByteChannel, String str, byte[] bArr, boolean z, int i, boolean z2, boolean z3) throws IOException {
        this.currentEntryIndex = -1;
        this.currentFolderIndex = -1;
        this.deferredBlockStreams = new ArrayList<>();
        this.channel = seekableByteChannel;
        this.fileName = str;
        this.maxMemoryLimitKb = i;
        this.useDefaultNameForUnnamedEntries = z2;
        this.tryToRecoverBrokenArchives = z3;
        try {
            this.archive = readHeaders(bArr);
            if (bArr != null) {
                this.password = Arrays.copyOf(bArr, bArr.length);
            } else {
                this.password = null;
            }
        } catch (Throwable th) {
            if (z) {
                this.channel.close();
            }
            throw th;
        }
    }

    public static /* synthetic */ long access$114(SevenZFile sevenZFile, long j) {
        long j2 = sevenZFile.compressedBytesReadFromCurrentEntry + j;
        sevenZFile.compressedBytesReadFromCurrentEntry = j2;
        return j2;
    }

    private static int assertFitsIntoNonNegativeInt(String str, long j) throws IOException {
        if (j > 2147483647L || j < 0) {
            throw new IOException(String.format("Cannot handle % %,d", str, Long.valueOf(j)));
        }
        return (int) j;
    }

    private InputStream buildDecoderStack(g gVar, long j, int i, SevenZArchiveEntry sevenZArchiveEntry) throws IOException {
        this.channel.position(j);
        a aVar = new a(new BufferedInputStream(new l4(this.channel, this.archive.packSizes[i])));
        LinkedList linkedList = new LinkedList();
        InputStream inputStreamAddDecoder = aVar;
        for (d dVar : gVar.getOrderedCoders()) {
            if (dVar.numInStreams != 1 || dVar.numOutStreams != 1) {
                k3.y("Multi input/output stream coders are not yet supported");
                return null;
            }
            SevenZMethod sevenZMethodById = SevenZMethod.byId(dVar.decompressionMethodId);
            inputStreamAddDecoder = e.addDecoder(this.fileName, inputStreamAddDecoder, gVar.getUnpackSizeForCoder(dVar), dVar, this.password, this.maxMemoryLimitKb);
            linkedList.addFirst(new SevenZMethodConfiguration(sevenZMethodById, e.findByMethod(sevenZMethodById).getOptionsFromCoder(dVar, inputStreamAddDecoder)));
        }
        sevenZArchiveEntry.setContentMethods(linkedList);
        return gVar.hasCrc ? new CRC32VerifyingInputStream(inputStreamAddDecoder, gVar.getUnpackSize(), gVar.crc) : inputStreamAddDecoder;
    }

    private void buildDecodingStream(int i, boolean z) throws IOException {
        boolean z2;
        org.apache.commons.compress.archivers.sevenz.b bVar = this.archive;
        k kVar = bVar.streamMap;
        if (kVar == null) {
            k3.y("Archive doesn't contain stream information to read entries");
            return;
        }
        int i2 = kVar.fileFolderIndex[i];
        if (i2 < 0) {
            this.deferredBlockStreams.clear();
            return;
        }
        SevenZArchiveEntry[] sevenZArchiveEntryArr = bVar.files;
        SevenZArchiveEntry sevenZArchiveEntry = sevenZArchiveEntryArr[i];
        if (this.currentFolderIndex == i2) {
            if (i > 0) {
                sevenZArchiveEntry.setContentMethods(sevenZArchiveEntryArr[i - 1].getContentMethods());
            }
            if (z && sevenZArchiveEntry.getContentMethods() == null) {
                org.apache.commons.compress.archivers.sevenz.b bVar2 = this.archive;
                sevenZArchiveEntry.setContentMethods(bVar2.files[bVar2.streamMap.folderFirstFileIndex[i2]].getContentMethods());
            }
            z2 = true;
        } else {
            this.currentFolderIndex = i2;
            reopenFolderInputStream(i2, sevenZArchiveEntry);
            z2 = false;
        }
        boolean zSkipEntriesWhenNeeded = z ? skipEntriesWhenNeeded(i, z2, i2) : false;
        if (z && this.currentEntryIndex == i && !zSkipEntriesWhenNeeded) {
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

    private void calculateStreamMap(org.apache.commons.compress.archivers.sevenz.b bVar) throws IOException {
        g[] gVarArr;
        g[] gVarArr2 = bVar.folders;
        int length = gVarArr2 != null ? gVarArr2.length : 0;
        int[] iArr = new int[length];
        int length2 = 0;
        for (int i = 0; i < length; i++) {
            iArr[i] = length2;
            length2 += bVar.folders[i].packedStreams.length;
        }
        int length3 = bVar.packSizes.length;
        long[] jArr = new long[length3];
        long j = 0;
        for (int i2 = 0; i2 < length3; i2++) {
            jArr[i2] = j;
            j += bVar.packSizes[i2];
        }
        int[] iArr2 = new int[length];
        int[] iArr3 = new int[bVar.files.length];
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            SevenZArchiveEntry[] sevenZArchiveEntryArr = bVar.files;
            if (i3 >= sevenZArchiveEntryArr.length) {
                bVar.streamMap = new k(iArr, jArr, iArr2, iArr3);
                return;
            }
            if (sevenZArchiveEntryArr[i3].hasStream() || i4 != 0) {
                if (i4 == 0) {
                    while (true) {
                        gVarArr = bVar.folders;
                        if (i5 >= gVarArr.length) {
                            break;
                        }
                        iArr2[i5] = i3;
                        if (gVarArr[i5].numUnpackSubStreams > 0) {
                            break;
                        } else {
                            i5++;
                        }
                    }
                    if (i5 >= gVarArr.length) {
                        k3.y("Too few folders in archive");
                        return;
                    }
                }
                iArr3[i3] = i5;
                if (bVar.files[i3].hasStream() && (i4 = i4 + 1) >= bVar.folders[i5].numUnpackSubStreams) {
                    i5++;
                    i4 = 0;
                }
            } else {
                iArr3[i3] = -1;
            }
            i3++;
        }
    }

    private static ByteBuffer checkEndOfFile(ByteBuffer byteBuffer, int i) throws EOFException {
        int iRemaining = byteBuffer.remaining();
        if (iRemaining >= i) {
            return byteBuffer;
        }
        throw new EOFException(String.format("remaining %,d < expectRemaining %,d", Integer.valueOf(iRemaining), Integer.valueOf(i)));
    }

    private void checkEntryIsInitialized(Map<Integer, SevenZArchiveEntry> map, int i) {
        map.computeIfAbsent(Integer.valueOf(i), new g4(10));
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
            k3.k("No current 7z entry (call getNextEntry() first).");
            return null;
        }
        while (true) {
            int size = this.deferredBlockStreams.size();
            ArrayList<InputStream> arrayList = this.deferredBlockStreams;
            if (size <= 1) {
                return arrayList.get(0);
            }
            InputStream inputStreamRemove = arrayList.remove(0);
            try {
                c8.f(inputStreamRemove, Long.MAX_VALUE);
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
        k3.d();
        return 0;
    }

    private boolean hasCurrentEntryBeenRead() {
        if (this.deferredBlockStreams.isEmpty()) {
            return false;
        }
        ArrayList<InputStream> arrayList = this.deferredBlockStreams;
        InputStream inputStream = arrayList.get(arrayList.size() - 1);
        boolean z = (inputStream instanceof CRC32VerifyingInputStream) && ((CRC32VerifyingInputStream) inputStream).getBytesRemaining() != this.archive.files[this.currentEntryIndex].getSize();
        if (inputStream instanceof BoundedInputStream) {
            return ((BoundedInputStream) inputStream).getBytesRemaining() != this.archive.files[this.currentEntryIndex].getSize();
        }
        return z;
    }

    private org.apache.commons.compress.archivers.sevenz.b initializeArchive(j jVar, byte[] bArr, boolean z) throws IOException {
        assertFitsIntoNonNegativeInt("nextHeaderSize", jVar.nextHeaderSize);
        int i = (int) jVar.nextHeaderSize;
        this.channel.position(jVar.nextHeaderOffset + 32);
        if (z) {
            long jPosition = this.channel.position();
            CheckedInputStream checkedInputStream = new CheckedInputStream(Channels.newInputStream(this.channel), new CRC32());
            long j = i;
            if (checkedInputStream.skip(j) != j) {
                k3.y("Problem computing NextHeader CRC-32");
                return null;
            }
            if (jVar.nextHeaderCrc != checkedInputStream.getChecksum().getValue()) {
                k3.y("NextHeader CRC-32 mismatch");
                return null;
            }
            this.channel.position(jPosition);
        }
        org.apache.commons.compress.archivers.sevenz.b bVar = new org.apache.commons.compress.archivers.sevenz.b();
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(i).order(ByteOrder.LITTLE_ENDIAN);
        readFully(byteBufferOrder);
        int unsignedByte = getUnsignedByte(byteBufferOrder);
        if (unsignedByte == 23) {
            byteBufferOrder = readEncodedHeader(byteBufferOrder, bVar, bArr);
            bVar = new org.apache.commons.compress.archivers.sevenz.b();
            unsignedByte = getUnsignedByte(byteBufferOrder);
        }
        if (unsignedByte != 1) {
            k3.y("Broken or unsupported archive: no Header");
            return null;
        }
        readHeader(byteBufferOrder, bVar);
        bVar.subStreamsInfo = null;
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ SevenZArchiveEntry lambda$checkEntryIsInitialized$0(Integer num) {
        return new SevenZArchiveEntry();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ SevenZArchiveEntry[] lambda$readFilesInfo$1(int i) {
        return new SevenZArchiveEntry[i];
    }

    public static boolean matches(byte[] bArr, int i) {
        if (i < sevenZSignature.length) {
            return false;
        }
        int i2 = 0;
        while (true) {
            byte[] bArr2 = sevenZSignature;
            if (i2 >= bArr2.length) {
                return true;
            }
            if (bArr[i2] != bArr2[i2]) {
                return false;
            }
            i2++;
        }
    }

    private static SeekableByteChannel newByteChannel(File file) {
        return Files.newByteChannel(file.toPath(), EnumSet.of(StandardOpenOption.READ), new FileAttribute[0]);
    }

    private BitSet readAllOrBits(ByteBuffer byteBuffer, int i) {
        if (getUnsignedByte(byteBuffer) == 0) {
            return readBits(byteBuffer, i);
        }
        BitSet bitSet = new BitSet(i);
        for (int i2 = 0; i2 < i; i2++) {
            bitSet.set(i2, true);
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

    private BitSet readBits(ByteBuffer byteBuffer, int i) throws EOFException {
        BitSet bitSet = new BitSet(i);
        int i2 = 0;
        int unsignedByte = 0;
        for (int i3 = 0; i3 < i; i3++) {
            if (i2 == 0) {
                unsignedByte = getUnsignedByte(byteBuffer);
                i2 = CpioConstants.C_IWUSR;
            }
            bitSet.set(i3, (unsignedByte & i2) != 0);
            i2 >>>= 1;
        }
        return bitSet;
    }

    private ByteBuffer readEncodedHeader(ByteBuffer byteBuffer, org.apache.commons.compress.archivers.sevenz.b bVar, byte[] bArr) throws IOException {
        int iPosition = byteBuffer.position();
        c cVar = new c(null);
        sanityCheckStreamsInfo(byteBuffer, cVar);
        cVar.assertValidity(this.maxMemoryLimitKb);
        byteBuffer.position(iPosition);
        readStreamsInfo(byteBuffer, bVar);
        g[] gVarArr = bVar.folders;
        if (gVarArr == null || gVarArr.length == 0) {
            k3.y("no folders, can't read encoded header");
            return null;
        }
        long[] jArr = bVar.packSizes;
        if (jArr == null || jArr.length == 0) {
            k3.y("no packed streams, can't read encoded header");
            return null;
        }
        g gVar = gVarArr[0];
        this.channel.position(bVar.packPos + 32);
        l4 l4Var = new l4(this.channel, bVar.packSizes[0]);
        InputStream cRC32VerifyingInputStream = l4Var;
        for (d dVar : gVar.getOrderedCoders()) {
            if (dVar.numInStreams != 1 || dVar.numOutStreams != 1) {
                k3.y("Multi input/output stream coders are not yet supported");
                return null;
            }
            cRC32VerifyingInputStream = e.addDecoder(this.fileName, cRC32VerifyingInputStream, gVar.getUnpackSizeForCoder(dVar), dVar, bArr, this.maxMemoryLimitKb);
        }
        if (gVar.hasCrc) {
            cRC32VerifyingInputStream = new CRC32VerifyingInputStream(cRC32VerifyingInputStream, gVar.getUnpackSize(), gVar.crc);
        }
        int iAssertFitsIntoNonNegativeInt = assertFitsIntoNonNegativeInt("unpackSize", gVar.getUnpackSize());
        byte[] range = IOUtils.readRange(cRC32VerifyingInputStream, iAssertFitsIntoNonNegativeInt);
        if (range.length >= iAssertFitsIntoNonNegativeInt) {
            cRC32VerifyingInputStream.close();
            return ByteBuffer.wrap(range).order(ByteOrder.LITTLE_ENDIAN);
        }
        k3.y("premature end of stream");
        return null;
    }

    private void readFilesInfo(ByteBuffer byteBuffer, org.apache.commons.compress.archivers.sevenz.b bVar) throws IOException {
        int uint64 = (int) readUint64(byteBuffer);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        BitSet bits = null;
        BitSet bits2 = null;
        BitSet bits3 = null;
        while (true) {
            int unsignedByte = getUnsignedByte(byteBuffer);
            int i = 0;
            if (unsignedByte == 0) {
                int i2 = 0;
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    char c2 = 1;
                    if (i2 >= uint64) {
                        bVar.files = (SevenZArchiveEntry[]) linkedHashMap.values().stream().filter(new wa(c2 == true ? 1 : 0)).toArray(new y4(2));
                        calculateStreamMap(bVar);
                        return;
                    }
                    SevenZArchiveEntry sevenZArchiveEntry = (SevenZArchiveEntry) linkedHashMap.get(Integer.valueOf(i2));
                    if (sevenZArchiveEntry != null) {
                        sevenZArchiveEntry.setHasStream(bits == null || !bits.get(i2));
                        if (!sevenZArchiveEntry.hasStream()) {
                            sevenZArchiveEntry.setDirectory(bits2 == null || !bits2.get(i3));
                            sevenZArchiveEntry.setAntiItem(bits3 != null && bits3.get(i3));
                            sevenZArchiveEntry.setHasCrc(false);
                            sevenZArchiveEntry.setSize(0L);
                            i3++;
                        } else {
                            if (bVar.subStreamsInfo == null) {
                                k3.y("Archive contains file with streams but no subStreamsInfo");
                                return;
                            }
                            sevenZArchiveEntry.setDirectory(false);
                            sevenZArchiveEntry.setAntiItem(false);
                            sevenZArchiveEntry.setHasCrc(bVar.subStreamsInfo.hasCrc.get(i4));
                            sevenZArchiveEntry.setCrcValue(bVar.subStreamsInfo.crcs[i4]);
                            sevenZArchiveEntry.setSize(bVar.subStreamsInfo.unpackSizes[i4]);
                            if (sevenZArchiveEntry.getSize() < 0) {
                                k3.y("broken archive, entry with negative size");
                                return;
                            }
                            i4++;
                        }
                    }
                    i2++;
                }
            } else {
                long uint65 = readUint64(byteBuffer);
                if (unsignedByte != 25) {
                    switch (unsignedByte) {
                        case ErrorCode.INVALID_APP_KEY /* 14 */:
                            bits = readBits(byteBuffer, uint64);
                            break;
                        case ErrorCode.MISSING_APP_KEY /* 15 */:
                            bits2 = readBits(byteBuffer, bits.cardinality());
                            break;
                        case 16:
                            bits3 = readBits(byteBuffer, bits.cardinality());
                            break;
                        case ErrorCode.MISSING_SIGNATURE /* 17 */:
                            getUnsignedByte(byteBuffer);
                            int i5 = (int) (uint65 - 1);
                            byte[] bArr = new byte[i5];
                            get(byteBuffer, bArr);
                            int i6 = 0;
                            int i7 = 0;
                            while (i < i5) {
                                if (bArr[i] == 0 && bArr[i + 1] == 0) {
                                    checkEntryIsInitialized(linkedHashMap, i7);
                                    ((SevenZArchiveEntry) linkedHashMap.get(Integer.valueOf(i7))).setName(new String(bArr, i6, i - i6, StandardCharsets.UTF_16LE));
                                    i7++;
                                    i6 = i + 2;
                                }
                                i += 2;
                            }
                            if (i6 != i5 || i7 != uint64) {
                                k3.y("Error parsing file names");
                                return;
                            }
                            break;
                            break;
                        case ErrorCode.MISSING_TIMESTAMP /* 18 */:
                            BitSet allOrBits = readAllOrBits(byteBuffer, uint64);
                            getUnsignedByte(byteBuffer);
                            while (i < uint64) {
                                checkEntryIsInitialized(linkedHashMap, i);
                                SevenZArchiveEntry sevenZArchiveEntry2 = (SevenZArchiveEntry) linkedHashMap.get(Integer.valueOf(i));
                                sevenZArchiveEntry2.setHasCreationDate(allOrBits.get(i));
                                if (sevenZArchiveEntry2.getHasCreationDate()) {
                                    sevenZArchiveEntry2.setCreationDate(getLong(byteBuffer));
                                }
                                i++;
                            }
                            break;
                        case ErrorCode.INVALID_TIMESTAMP /* 19 */:
                            BitSet allOrBits2 = readAllOrBits(byteBuffer, uint64);
                            getUnsignedByte(byteBuffer);
                            while (i < uint64) {
                                checkEntryIsInitialized(linkedHashMap, i);
                                SevenZArchiveEntry sevenZArchiveEntry3 = (SevenZArchiveEntry) linkedHashMap.get(Integer.valueOf(i));
                                sevenZArchiveEntry3.setHasAccessDate(allOrBits2.get(i));
                                if (sevenZArchiveEntry3.getHasAccessDate()) {
                                    sevenZArchiveEntry3.setAccessDate(getLong(byteBuffer));
                                }
                                i++;
                            }
                            break;
                        case ErrorCode.INVALID_METHOD /* 20 */:
                            BitSet allOrBits3 = readAllOrBits(byteBuffer, uint64);
                            getUnsignedByte(byteBuffer);
                            while (i < uint64) {
                                checkEntryIsInitialized(linkedHashMap, i);
                                SevenZArchiveEntry sevenZArchiveEntry4 = (SevenZArchiveEntry) linkedHashMap.get(Integer.valueOf(i));
                                sevenZArchiveEntry4.setHasLastModifiedDate(allOrBits3.get(i));
                                if (sevenZArchiveEntry4.getHasLastModifiedDate()) {
                                    sevenZArchiveEntry4.setLastModifiedDate(getLong(byteBuffer));
                                }
                                i++;
                            }
                            break;
                        case 21:
                            BitSet allOrBits4 = readAllOrBits(byteBuffer, uint64);
                            getUnsignedByte(byteBuffer);
                            while (i < uint64) {
                                checkEntryIsInitialized(linkedHashMap, i);
                                SevenZArchiveEntry sevenZArchiveEntry5 = (SevenZArchiveEntry) linkedHashMap.get(Integer.valueOf(i));
                                sevenZArchiveEntry5.setHasWindowsAttributes(allOrBits4.get(i));
                                if (sevenZArchiveEntry5.getHasWindowsAttributes()) {
                                    sevenZArchiveEntry5.setWindowsAttributes(getInt(byteBuffer));
                                }
                                i++;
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
    }

    private g readFolder(ByteBuffer byteBuffer) throws IOException {
        long uint64;
        long uint65;
        byte[] bArr;
        g gVar = new g();
        int uint66 = (int) readUint64(byteBuffer);
        d[] dVarArr = new d[uint66];
        long j = 0;
        long j2 = 0;
        for (int i = 0; i < uint66; i++) {
            int unsignedByte = getUnsignedByte(byteBuffer);
            int i2 = unsignedByte & 15;
            boolean z = (unsignedByte & 16) == 0;
            boolean z2 = (unsignedByte & 32) != 0;
            boolean z3 = (unsignedByte & CpioConstants.C_IWUSR) != 0;
            byte[] bArr2 = new byte[i2];
            get(byteBuffer, bArr2);
            if (z) {
                uint64 = 1;
                uint65 = 1;
            } else {
                uint64 = readUint64(byteBuffer);
                uint65 = readUint64(byteBuffer);
            }
            j += uint64;
            j2 += uint65;
            if (z2) {
                bArr = new byte[(int) readUint64(byteBuffer)];
                get(byteBuffer, bArr);
            } else {
                bArr = null;
            }
            byte[] bArr3 = bArr;
            if (z3) {
                k3.y("Alternative methods are unsupported, please report. The reference implementation doesn't support them either.");
                return null;
            }
            dVarArr[i] = new d(bArr2, uint64, uint65, bArr3);
        }
        gVar.coders = dVarArr;
        gVar.totalInputStreams = j;
        gVar.totalOutputStreams = j2;
        long j3 = j2 - 1;
        int i3 = (int) j3;
        org.apache.commons.compress.archivers.sevenz.c[] cVarArr = new org.apache.commons.compress.archivers.sevenz.c[i3];
        int i4 = 0;
        while (i4 < i3) {
            cVarArr[i4] = new org.apache.commons.compress.archivers.sevenz.c(readUint64(byteBuffer), readUint64(byteBuffer));
            i4++;
            j3 = j3;
        }
        gVar.bindPairs = cVarArr;
        long j4 = j - j3;
        int i5 = (int) j4;
        long[] jArr = new long[i5];
        if (j4 == 1) {
            int i6 = 0;
            while (i6 < ((int) j) && gVar.findBindPairForInStream(i6) >= 0) {
                i6++;
            }
            jArr[0] = i6;
        } else {
            for (int i7 = 0; i7 < i5; i7++) {
                jArr[i7] = readUint64(byteBuffer);
            }
        }
        gVar.packedStreams = jArr;
        return gVar;
    }

    private void readFully(ByteBuffer byteBuffer) {
        byteBuffer.rewind();
        IOUtils.readFully(this.channel, byteBuffer);
        byteBuffer.flip();
    }

    private void readHeader(ByteBuffer byteBuffer, org.apache.commons.compress.archivers.sevenz.b bVar) throws IOException {
        int iPosition = byteBuffer.position();
        sanityCheckAndCollectStatistics(byteBuffer).assertValidity(this.maxMemoryLimitKb);
        byteBuffer.position(iPosition);
        int unsignedByte = getUnsignedByte(byteBuffer);
        if (unsignedByte == 2) {
            readArchiveProperties(byteBuffer);
            unsignedByte = getUnsignedByte(byteBuffer);
        }
        if (unsignedByte == 3) {
            k3.y("Additional streams unsupported");
            return;
        }
        if (unsignedByte == 4) {
            readStreamsInfo(byteBuffer, bVar);
            unsignedByte = getUnsignedByte(byteBuffer);
        }
        if (unsignedByte == 5) {
            readFilesInfo(byteBuffer, bVar);
            getUnsignedByte(byteBuffer);
        }
    }

    private org.apache.commons.compress.archivers.sevenz.b readHeaders(byte[] bArr) throws IOException {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(12).order(ByteOrder.LITTLE_ENDIAN);
        readFully(byteBufferOrder);
        byte[] bArr2 = new byte[6];
        byteBufferOrder.get(bArr2);
        if (!Arrays.equals(bArr2, sevenZSignature)) {
            k3.y("Bad 7z signature");
            return null;
        }
        byte b2 = byteBufferOrder.get();
        byte b3 = byteBufferOrder.get();
        if (b2 != 0) {
            throw new IOException(String.format("Unsupported 7z version (%d,%d)", Byte.valueOf(b2), Byte.valueOf(b3)));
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
            k3.y("archive seems to be invalid.\nYou may want to retry and enable the tryToRecoverBrokenArchives if the archive could be a multi volume archive that has been closed prematurely.");
            return null;
        }
        return initializeArchive(readStartHeader(j), bArr, true);
    }

    private void readPackInfo(ByteBuffer byteBuffer, org.apache.commons.compress.archivers.sevenz.b bVar) throws EOFException {
        bVar.packPos = readUint64(byteBuffer);
        int uint64 = (int) readUint64(byteBuffer);
        int unsignedByte = getUnsignedByte(byteBuffer);
        if (unsignedByte == 9) {
            bVar.packSizes = new long[uint64];
            int i = 0;
            while (true) {
                long[] jArr = bVar.packSizes;
                if (i >= jArr.length) {
                    break;
                }
                jArr[i] = readUint64(byteBuffer);
                i++;
            }
            unsignedByte = getUnsignedByte(byteBuffer);
        }
        if (unsignedByte == 10) {
            bVar.packCrcsDefined = readAllOrBits(byteBuffer, uint64);
            bVar.packCrcs = new long[uint64];
            for (int i2 = 0; i2 < uint64; i2++) {
                if (bVar.packCrcsDefined.get(i2)) {
                    bVar.packCrcs[i2] = ((long) getInt(byteBuffer)) & 4294967295L;
                }
            }
            getUnsignedByte(byteBuffer);
        }
    }

    private j readStartHeader(long j) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(new CRC32VerifyingInputStream(new l4(this.channel, 20L), 20L, j));
        try {
            long jReverseBytes = Long.reverseBytes(dataInputStream.readLong());
            if (jReverseBytes < 0 || jReverseBytes + 32 > this.channel.size()) {
                throw new IOException("nextHeaderOffset is out of bounds");
            }
            long jReverseBytes2 = Long.reverseBytes(dataInputStream.readLong());
            long j2 = jReverseBytes + jReverseBytes2;
            if (j2 < jReverseBytes || j2 + 32 > this.channel.size()) {
                throw new IOException("nextHeaderSize is out of bounds");
            }
            j jVar = new j(jReverseBytes, jReverseBytes2, 4294967295L & ((long) Integer.reverseBytes(dataInputStream.readInt())));
            dataInputStream.close();
            return jVar;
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

    private void readStreamsInfo(ByteBuffer byteBuffer, org.apache.commons.compress.archivers.sevenz.b bVar) throws IOException {
        int unsignedByte = getUnsignedByte(byteBuffer);
        if (unsignedByte == 6) {
            readPackInfo(byteBuffer, bVar);
            unsignedByte = getUnsignedByte(byteBuffer);
        }
        if (unsignedByte == 7) {
            readUnpackInfo(byteBuffer, bVar);
            unsignedByte = getUnsignedByte(byteBuffer);
        } else {
            bVar.folders = g.EMPTY_FOLDER_ARRAY;
        }
        if (unsignedByte == 8) {
            readSubStreamsInfo(byteBuffer, bVar);
            getUnsignedByte(byteBuffer);
        }
    }

    private void readSubStreamsInfo(ByteBuffer byteBuffer, org.apache.commons.compress.archivers.sevenz.b bVar) throws IOException {
        for (g gVar : bVar.folders) {
            gVar.numUnpackSubStreams = 1;
        }
        long length = bVar.folders.length;
        int unsignedByte = getUnsignedByte(byteBuffer);
        if (unsignedByte == 13) {
            long j = 0;
            for (g gVar2 : bVar.folders) {
                long uint64 = readUint64(byteBuffer);
                gVar2.numUnpackSubStreams = (int) uint64;
                j += uint64;
            }
            unsignedByte = getUnsignedByte(byteBuffer);
            length = j;
        }
        l lVar = new l((int) length);
        int i = 0;
        for (g gVar3 : bVar.folders) {
            if (gVar3.numUnpackSubStreams != 0) {
                long j2 = 0;
                if (unsignedByte == 9) {
                    int i2 = 0;
                    while (i2 < gVar3.numUnpackSubStreams - 1) {
                        long uint65 = readUint64(byteBuffer);
                        lVar.unpackSizes[i] = uint65;
                        j2 += uint65;
                        i2++;
                        i++;
                    }
                }
                if (j2 > gVar3.getUnpackSize()) {
                    k3.y("sum of unpack sizes of folder exceeds total unpack size");
                    return;
                } else {
                    lVar.unpackSizes[i] = gVar3.getUnpackSize() - j2;
                    i++;
                }
            }
        }
        if (unsignedByte == 9) {
            unsignedByte = getUnsignedByte(byteBuffer);
        }
        int i3 = 0;
        for (g gVar4 : bVar.folders) {
            int i4 = gVar4.numUnpackSubStreams;
            if (i4 != 1 || !gVar4.hasCrc) {
                i3 += i4;
            }
        }
        if (unsignedByte == 10) {
            BitSet allOrBits = readAllOrBits(byteBuffer, i3);
            long[] jArr = new long[i3];
            for (int i5 = 0; i5 < i3; i5++) {
                if (allOrBits.get(i5)) {
                    jArr[i5] = ((long) getInt(byteBuffer)) & 4294967295L;
                }
            }
            int i6 = 0;
            int i7 = 0;
            for (g gVar5 : bVar.folders) {
                if (gVar5.numUnpackSubStreams == 1 && gVar5.hasCrc) {
                    lVar.hasCrc.set(i6, true);
                    lVar.crcs[i6] = gVar5.crc;
                    i6++;
                } else {
                    for (int i8 = 0; i8 < gVar5.numUnpackSubStreams; i8++) {
                        lVar.hasCrc.set(i6, allOrBits.get(i7));
                        lVar.crcs[i6] = jArr[i7];
                        i6++;
                        i7++;
                    }
                }
            }
            getUnsignedByte(byteBuffer);
        }
        bVar.subStreamsInfo = lVar;
    }

    private static long readUint64(ByteBuffer byteBuffer) {
        long unsignedByte = getUnsignedByte(byteBuffer);
        int i = CpioConstants.C_IWUSR;
        long unsignedByte2 = 0;
        for (int i2 = 0; i2 < 8; i2++) {
            if ((((long) i) & unsignedByte) == 0) {
                return ((unsignedByte & ((long) (i - 1))) << (i2 * 8)) | unsignedByte2;
            }
            unsignedByte2 |= ((long) getUnsignedByte(byteBuffer)) << (i2 * 8);
            i >>>= 1;
        }
        return unsignedByte2;
    }

    private void readUnpackInfo(ByteBuffer byteBuffer, org.apache.commons.compress.archivers.sevenz.b bVar) throws IOException {
        getUnsignedByte(byteBuffer);
        int uint64 = (int) readUint64(byteBuffer);
        g[] gVarArr = new g[uint64];
        bVar.folders = gVarArr;
        getUnsignedByte(byteBuffer);
        for (int i = 0; i < uint64; i++) {
            gVarArr[i] = readFolder(byteBuffer);
        }
        getUnsignedByte(byteBuffer);
        for (int i2 = 0; i2 < uint64; i2++) {
            g gVar = gVarArr[i2];
            assertFitsIntoNonNegativeInt("totalOutputStreams", gVar.totalOutputStreams);
            gVar.unpackSizes = new long[(int) gVar.totalOutputStreams];
            for (int i3 = 0; i3 < gVar.totalOutputStreams; i3++) {
                gVar.unpackSizes[i3] = readUint64(byteBuffer);
            }
        }
        if (getUnsignedByte(byteBuffer) == 10) {
            BitSet allOrBits = readAllOrBits(byteBuffer, uint64);
            for (int i4 = 0; i4 < uint64; i4++) {
                if (allOrBits.get(i4)) {
                    g gVar2 = gVarArr[i4];
                    gVar2.hasCrc = true;
                    gVar2.crc = ((long) getInt(byteBuffer)) & 4294967295L;
                } else {
                    gVarArr[i4].hasCrc = false;
                }
            }
            getUnsignedByte(byteBuffer);
        }
    }

    private void reopenFolderInputStream(int i, SevenZArchiveEntry sevenZArchiveEntry) throws IOException {
        this.deferredBlockStreams.clear();
        InputStream inputStream = this.currentFolderInputStream;
        if (inputStream != null) {
            inputStream.close();
            this.currentFolderInputStream = null;
        }
        org.apache.commons.compress.archivers.sevenz.b bVar = this.archive;
        g gVar = bVar.folders[i];
        k kVar = bVar.streamMap;
        int i2 = kVar.folderFirstPackStreamIndex[i];
        this.currentFolderInputStream = buildDecoderStack(gVar, bVar.packPos + 32 + kVar.packStreamOffsets[i2], i2, sevenZArchiveEntry);
    }

    private c sanityCheckAndCollectStatistics(ByteBuffer byteBuffer) throws IOException {
        c cVar = new c(null);
        int unsignedByte = getUnsignedByte(byteBuffer);
        if (unsignedByte == 2) {
            sanityCheckArchiveProperties(byteBuffer);
            unsignedByte = getUnsignedByte(byteBuffer);
        }
        if (unsignedByte == 3) {
            k3.y("Additional streams unsupported");
            return null;
        }
        if (unsignedByte == 4) {
            sanityCheckStreamsInfo(byteBuffer, cVar);
            unsignedByte = getUnsignedByte(byteBuffer);
        }
        if (unsignedByte == 5) {
            sanityCheckFilesInfo(byteBuffer, cVar);
            unsignedByte = getUnsignedByte(byteBuffer);
        }
        if (unsignedByte == 0) {
            return cVar;
        }
        k3.y(a9.a(unsignedByte, "Badly terminated header, found "));
        return null;
    }

    private void sanityCheckArchiveProperties(ByteBuffer byteBuffer) throws IOException {
        int unsignedByte = getUnsignedByte(byteBuffer);
        while (unsignedByte != 0) {
            long jAssertFitsIntoNonNegativeInt = assertFitsIntoNonNegativeInt("propertySize", readUint64(byteBuffer));
            if (skipBytesFully(byteBuffer, jAssertFitsIntoNonNegativeInt) < jAssertFitsIntoNonNegativeInt) {
                k3.y("invalid property size");
                return;
            }
            unsignedByte = getUnsignedByte(byteBuffer);
        }
    }

    private void sanityCheckFilesInfo(ByteBuffer byteBuffer, c cVar) throws IOException {
        cVar.numberOfEntries = assertFitsIntoNonNegativeInt("numFiles", readUint64(byteBuffer));
        int iCardinality = -1;
        while (true) {
            int unsignedByte = getUnsignedByte(byteBuffer);
            if (unsignedByte == 0) {
                cVar.numberOfEntriesWithStream = cVar.numberOfEntries - Math.max(iCardinality, 0);
                return;
            }
            long uint64 = readUint64(byteBuffer);
            switch (unsignedByte) {
                case ErrorCode.INVALID_APP_KEY /* 14 */:
                    iCardinality = readBits(byteBuffer, cVar.numberOfEntries).cardinality();
                    break;
                case ErrorCode.MISSING_APP_KEY /* 15 */:
                    if (iCardinality == -1) {
                        k3.y("Header format error: kEmptyStream must appear before kEmptyFile");
                        return;
                    }
                    readBits(byteBuffer, iCardinality);
                    break;
                case 16:
                    if (iCardinality == -1) {
                        k3.y("Header format error: kEmptyStream must appear before kAnti");
                        return;
                    }
                    readBits(byteBuffer, iCardinality);
                    break;
                case ErrorCode.MISSING_SIGNATURE /* 17 */:
                    if (getUnsignedByte(byteBuffer) != 0) {
                        k3.y("Not implemented");
                        return;
                    }
                    int iAssertFitsIntoNonNegativeInt = assertFitsIntoNonNegativeInt("file names length", uint64 - 1);
                    if ((iAssertFitsIntoNonNegativeInt & 1) != 0) {
                        k3.y("File names length invalid");
                        return;
                    }
                    int i = 0;
                    for (int i2 = 0; i2 < iAssertFitsIntoNonNegativeInt; i2 += 2) {
                        if (getChar(byteBuffer) == 0) {
                            i++;
                        }
                    }
                    if (i != cVar.numberOfEntries) {
                        StringBuilder sbH = a9.h("Invalid number of file names (", i, " instead of ");
                        sbH.append(cVar.numberOfEntries);
                        sbH.append(")");
                        throw new IOException(sbH.toString());
                    }
                    break;
                    break;
                case ErrorCode.MISSING_TIMESTAMP /* 18 */:
                    int iCardinality2 = readAllOrBits(byteBuffer, cVar.numberOfEntries).cardinality();
                    if (getUnsignedByte(byteBuffer) != 0) {
                        k3.y("Not implemented");
                        return;
                    }
                    long j = iCardinality2 * 8;
                    if (skipBytesFully(byteBuffer, j) < j) {
                        k3.y("invalid creation dates size");
                        return;
                    }
                    break;
                    break;
                case ErrorCode.INVALID_TIMESTAMP /* 19 */:
                    int iCardinality3 = readAllOrBits(byteBuffer, cVar.numberOfEntries).cardinality();
                    if (getUnsignedByte(byteBuffer) != 0) {
                        k3.y("Not implemented");
                        return;
                    }
                    long j2 = iCardinality3 * 8;
                    if (skipBytesFully(byteBuffer, j2) < j2) {
                        k3.y("invalid access dates size");
                        return;
                    }
                    break;
                    break;
                case ErrorCode.INVALID_METHOD /* 20 */:
                    int iCardinality4 = readAllOrBits(byteBuffer, cVar.numberOfEntries).cardinality();
                    if (getUnsignedByte(byteBuffer) != 0) {
                        k3.y("Not implemented");
                        return;
                    }
                    long j3 = iCardinality4 * 8;
                    if (skipBytesFully(byteBuffer, j3) < j3) {
                        k3.y("invalid modification dates size");
                        return;
                    }
                    break;
                    break;
                case 21:
                    int iCardinality5 = readAllOrBits(byteBuffer, cVar.numberOfEntries).cardinality();
                    if (getUnsignedByte(byteBuffer) != 0) {
                        k3.y("Not implemented");
                        return;
                    }
                    long j4 = iCardinality5 * 4;
                    if (skipBytesFully(byteBuffer, j4) < j4) {
                        k3.y("invalid windows attributes size");
                        return;
                    }
                    break;
                    break;
                case ErrorCode.MISSING_VERSION /* 22 */:
                case ErrorCode.INVALID_VERSION /* 23 */:
                default:
                    if (skipBytesFully(byteBuffer, uint64) < uint64) {
                        k3.y(a9.a(unsignedByte, "Incomplete property of type "));
                        return;
                    }
                    break;
                    break;
                case ErrorCode.UNSUPPORTED_VERSION /* 24 */:
                    k3.y("kStartPos is unsupported, please report");
                    return;
                case ErrorCode.INVALID_ENCODING /* 25 */:
                    if (skipBytesFully(byteBuffer, uint64) < uint64) {
                        k3.y("Incomplete kDummy property");
                        return;
                    }
                    break;
                    break;
            }
        }
    }

    private int sanityCheckFolder(ByteBuffer byteBuffer, c cVar) throws IOException {
        int iAssertFitsIntoNonNegativeInt = assertFitsIntoNonNegativeInt("numCoders", readUint64(byteBuffer));
        if (iAssertFitsIntoNonNegativeInt == 0) {
            k3.y("Folder without coders");
            return 0;
        }
        c.access$614(cVar, iAssertFitsIntoNonNegativeInt);
        long jAssertFitsIntoNonNegativeInt = 0;
        long j = 0;
        int i = 0;
        while (true) {
            long jAssertFitsIntoNonNegativeInt2 = 1;
            if (i >= iAssertFitsIntoNonNegativeInt) {
                assertFitsIntoNonNegativeInt("totalInStreams", jAssertFitsIntoNonNegativeInt);
                assertFitsIntoNonNegativeInt("totalOutStreams", j);
                c.access$714(cVar, j);
                c.access$814(cVar, jAssertFitsIntoNonNegativeInt);
                if (j == 0) {
                    k3.y("Total output streams can't be 0");
                    return 0;
                }
                int iAssertFitsIntoNonNegativeInt2 = assertFitsIntoNonNegativeInt("numBindPairs", j - 1);
                long j2 = iAssertFitsIntoNonNegativeInt2;
                if (jAssertFitsIntoNonNegativeInt < j2) {
                    k3.y("Total input streams can't be less than the number of bind pairs");
                    return 0;
                }
                BitSet bitSet = new BitSet((int) jAssertFitsIntoNonNegativeInt);
                for (int i2 = 0; i2 < iAssertFitsIntoNonNegativeInt2; i2++) {
                    int iAssertFitsIntoNonNegativeInt3 = assertFitsIntoNonNegativeInt("inIndex", readUint64(byteBuffer));
                    if (jAssertFitsIntoNonNegativeInt <= iAssertFitsIntoNonNegativeInt3) {
                        k3.y("inIndex is bigger than number of inStreams");
                        return 0;
                    }
                    bitSet.set(iAssertFitsIntoNonNegativeInt3);
                    if (j <= assertFitsIntoNonNegativeInt("outIndex", readUint64(byteBuffer))) {
                        k3.y("outIndex is bigger than number of outStreams");
                        return 0;
                    }
                }
                int iAssertFitsIntoNonNegativeInt4 = assertFitsIntoNonNegativeInt("numPackedStreams", jAssertFitsIntoNonNegativeInt - j2);
                if (iAssertFitsIntoNonNegativeInt4 != 1) {
                    for (int i3 = 0; i3 < iAssertFitsIntoNonNegativeInt4; i3++) {
                        if (assertFitsIntoNonNegativeInt("packedStreamIndex", readUint64(byteBuffer)) >= jAssertFitsIntoNonNegativeInt) {
                            k3.y("packedStreamIndex is bigger than number of totalInStreams");
                            return 0;
                        }
                    }
                } else if (bitSet.nextClearBit(0) == -1) {
                    k3.y("Couldn't find stream's bind pair index");
                    return 0;
                }
                return (int) j;
            }
            int unsignedByte = getUnsignedByte(byteBuffer);
            get(byteBuffer, new byte[unsignedByte & 15]);
            boolean z = (unsignedByte & 16) == 0;
            boolean z2 = (unsignedByte & 32) != 0;
            if ((unsignedByte & CpioConstants.C_IWUSR) != 0) {
                k3.y("Alternative methods are unsupported, please report. The reference implementation doesn't support them either.");
                return 0;
            }
            if (z) {
                jAssertFitsIntoNonNegativeInt++;
            } else {
                jAssertFitsIntoNonNegativeInt += (long) assertFitsIntoNonNegativeInt("numInStreams", readUint64(byteBuffer));
                jAssertFitsIntoNonNegativeInt2 = assertFitsIntoNonNegativeInt("numOutStreams", readUint64(byteBuffer));
            }
            j += jAssertFitsIntoNonNegativeInt2;
            if (z2) {
                long jAssertFitsIntoNonNegativeInt3 = assertFitsIntoNonNegativeInt("propertiesSize", readUint64(byteBuffer));
                if (skipBytesFully(byteBuffer, jAssertFitsIntoNonNegativeInt3) < jAssertFitsIntoNonNegativeInt3) {
                    k3.y("invalid propertiesSize in folder");
                    return 0;
                }
            }
            i++;
        }
    }

    private void sanityCheckPackInfo(ByteBuffer byteBuffer, c cVar) throws IOException {
        long uint64 = readUint64(byteBuffer);
        long j = 0;
        if (uint64 >= 0) {
            long j2 = 32 + uint64;
            if (j2 <= this.channel.size() && j2 >= 0) {
                cVar.numberOfPackedStreams = assertFitsIntoNonNegativeInt("numPackStreams", readUint64(byteBuffer));
                int unsignedByte = getUnsignedByte(byteBuffer);
                if (unsignedByte == 9) {
                    int i = 0;
                    long j3 = 0;
                    while (i < cVar.numberOfPackedStreams) {
                        long uint65 = readUint64(byteBuffer);
                        j3 += uint65;
                        long j4 = j2 + j3;
                        if (uint65 < j || j4 > this.channel.size() || j4 < uint64) {
                            throw new IOException("packSize (" + uint65 + ") is out of range");
                        }
                        i++;
                        j = 0;
                    }
                    unsignedByte = getUnsignedByte(byteBuffer);
                }
                if (unsignedByte == 10) {
                    long jCardinality = readAllOrBits(byteBuffer, cVar.numberOfPackedStreams).cardinality() * 4;
                    if (skipBytesFully(byteBuffer, jCardinality) < jCardinality) {
                        k3.y("invalid number of CRCs in PackInfo");
                        return;
                    }
                    unsignedByte = getUnsignedByte(byteBuffer);
                }
                if (unsignedByte == 0) {
                    return;
                }
                k3.y(a9.b("Badly terminated PackInfo (", unsignedByte, ")"));
                return;
            }
        }
        throw new IOException("packPos (" + uint64 + ") is out of range");
    }

    private void sanityCheckStreamsInfo(ByteBuffer byteBuffer, c cVar) throws IOException {
        int unsignedByte = getUnsignedByte(byteBuffer);
        if (unsignedByte == 6) {
            sanityCheckPackInfo(byteBuffer, cVar);
            unsignedByte = getUnsignedByte(byteBuffer);
        }
        if (unsignedByte == 7) {
            sanityCheckUnpackInfo(byteBuffer, cVar);
            unsignedByte = getUnsignedByte(byteBuffer);
        }
        if (unsignedByte == 8) {
            sanityCheckSubStreamsInfo(byteBuffer, cVar);
            unsignedByte = getUnsignedByte(byteBuffer);
        }
        if (unsignedByte == 0) {
            return;
        }
        k3.y("Badly terminated StreamsInfo");
    }

    private void sanityCheckSubStreamsInfo(ByteBuffer byteBuffer, c cVar) throws IOException {
        int iCardinality;
        int unsignedByte = getUnsignedByte(byteBuffer);
        LinkedList linkedList = new LinkedList();
        int i = 0;
        int i2 = 1;
        if (unsignedByte == 13) {
            for (int i3 = 0; i3 < cVar.numberOfFolders; i3++) {
                linkedList.add(Integer.valueOf(assertFitsIntoNonNegativeInt("numStreams", readUint64(byteBuffer))));
            }
            cVar.numberOfUnpackSubStreams = linkedList.stream().mapToLong(new d4(i2)).sum();
            unsignedByte = getUnsignedByte(byteBuffer);
        } else {
            cVar.numberOfUnpackSubStreams = cVar.numberOfFolders;
        }
        assertFitsIntoNonNegativeInt("totalUnpackStreams", cVar.numberOfUnpackSubStreams);
        if (unsignedByte == 9) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (iIntValue != 0) {
                    for (int i4 = 0; i4 < iIntValue - 1; i4++) {
                        if (readUint64(byteBuffer) < 0) {
                            k3.y("negative unpackSize");
                            return;
                        }
                    }
                }
            }
            unsignedByte = getUnsignedByte(byteBuffer);
        }
        if (linkedList.isEmpty()) {
            iCardinality = cVar.folderHasCrc == null ? cVar.numberOfFolders : cVar.numberOfFolders - cVar.folderHasCrc.cardinality();
        } else {
            Iterator it2 = linkedList.iterator();
            int i5 = 0;
            while (it2.hasNext()) {
                int iIntValue2 = ((Integer) it2.next()).intValue();
                if (iIntValue2 == 1 && cVar.folderHasCrc != null) {
                    int i6 = i5 + 1;
                    if (cVar.folderHasCrc.get(i5)) {
                        i5 = i6;
                    } else {
                        i5 = i6;
                    }
                }
                i += iIntValue2;
            }
            iCardinality = i;
        }
        if (unsignedByte == 10) {
            assertFitsIntoNonNegativeInt("numDigests", iCardinality);
            long jCardinality = readAllOrBits(byteBuffer, iCardinality).cardinality() * 4;
            if (skipBytesFully(byteBuffer, jCardinality) < jCardinality) {
                k3.y("invalid number of missing CRCs in SubStreamInfo");
                return;
            }
            unsignedByte = getUnsignedByte(byteBuffer);
        }
        if (unsignedByte == 0) {
            return;
        }
        k3.y("Badly terminated SubStreamsInfo");
    }

    private void sanityCheckUnpackInfo(ByteBuffer byteBuffer, c cVar) throws IOException {
        int unsignedByte = getUnsignedByte(byteBuffer);
        if (unsignedByte != 11) {
            k3.y(a9.a(unsignedByte, "Expected kFolder, got "));
            return;
        }
        cVar.numberOfFolders = assertFitsIntoNonNegativeInt("numFolders", readUint64(byteBuffer));
        if (getUnsignedByte(byteBuffer) != 0) {
            k3.y("External unsupported");
            return;
        }
        LinkedList linkedList = new LinkedList();
        for (int i = 0; i < cVar.numberOfFolders; i++) {
            linkedList.add(Integer.valueOf(sanityCheckFolder(byteBuffer, cVar)));
        }
        if (cVar.numberOfInStreams - (cVar.numberOfOutStreams - ((long) cVar.numberOfFolders)) < cVar.numberOfPackedStreams) {
            k3.y("archive doesn't contain enough packed streams");
            return;
        }
        int unsignedByte2 = getUnsignedByte(byteBuffer);
        if (unsignedByte2 != 12) {
            k3.y(a9.a(unsignedByte2, "Expected kCodersUnpackSize, got "));
            return;
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            for (int i2 = 0; i2 < iIntValue; i2++) {
                if (readUint64(byteBuffer) < 0) {
                    k3.w("negative unpackSize");
                    return;
                }
            }
        }
        int unsignedByte3 = getUnsignedByte(byteBuffer);
        if (unsignedByte3 == 10) {
            cVar.folderHasCrc = readAllOrBits(byteBuffer, cVar.numberOfFolders);
            long jCardinality = cVar.folderHasCrc.cardinality() * 4;
            if (skipBytesFully(byteBuffer, jCardinality) < jCardinality) {
                k3.y("invalid number of CRCs in UnpackInfo");
                return;
            }
            unsignedByte3 = getUnsignedByte(byteBuffer);
        }
        if (unsignedByte3 == 0) {
            return;
        }
        k3.y("Badly terminated UnpackInfo");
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

    private boolean skipEntriesWhenNeeded(int i, boolean z, int i2) throws IOException {
        SevenZArchiveEntry sevenZArchiveEntry = this.archive.files[i];
        if (this.currentEntryIndex == i && !hasCurrentEntryBeenRead()) {
            return false;
        }
        int i3 = this.archive.streamMap.folderFirstFileIndex[this.currentFolderIndex];
        if (z) {
            int i4 = this.currentEntryIndex;
            if (i4 < i) {
                i3 = i4 + 1;
            } else {
                reopenFolderInputStream(i2, sevenZArchiveEntry);
            }
        }
        while (i3 < i) {
            SevenZArchiveEntry sevenZArchiveEntry2 = this.archive.files[i3];
            InputStream boundedInputStream = new BoundedInputStream(this.currentFolderInputStream, sevenZArchiveEntry2.getSize());
            if (sevenZArchiveEntry2.getHasCrc()) {
                boundedInputStream = new CRC32VerifyingInputStream(boundedInputStream, sevenZArchiveEntry2.getSize(), sevenZArchiveEntry2.getCrcValue());
            }
            this.deferredBlockStreams.add(boundedInputStream);
            sevenZArchiveEntry2.setContentMethods(sevenZArchiveEntry.getContentMethods());
            i3++;
        }
        return true;
    }

    private org.apache.commons.compress.archivers.sevenz.b tryToLocateEndHeader(byte[] bArr) throws IOException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(1);
        long jPosition = this.channel.position() + 20;
        long jPosition2 = this.channel.position() + 1048576;
        long size = this.channel.size();
        SeekableByteChannel seekableByteChannel = this.channel;
        long jPosition3 = jPosition2 > size ? seekableByteChannel.position() : seekableByteChannel.size() - 1048576;
        long size2 = this.channel.size() - 1;
        while (size2 > jPosition3) {
            size2--;
            this.channel.position(size2);
            byteBufferAllocate.rewind();
            if (this.channel.read(byteBufferAllocate) < 1) {
                k3.d();
                return null;
            }
            byte b2 = byteBufferAllocate.array()[0];
            if (b2 == 23 || b2 == 1) {
                try {
                    try {
                        org.apache.commons.compress.archivers.sevenz.b bVarInitializeArchive = initializeArchive(new j(size2 - jPosition, this.channel.size() - size2, 0L), bArr, false);
                        if (bVarInitializeArchive.packSizes.length > 0 && bVarInitializeArchive.files.length > 0) {
                            return bVarInitializeArchive;
                        }
                    } catch (Exception unused) {
                        continue;
                    }
                } catch (Exception unused2) {
                }
            }
        }
        k3.y("Start header corrupt and unable to guess end header");
        return null;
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
        int i = 0;
        while (true) {
            SevenZArchiveEntry[] sevenZArchiveEntryArr = this.archive.files;
            if (i >= sevenZArchiveEntryArr.length) {
                i = -1;
                break;
            }
            if (sevenZArchiveEntry == sevenZArchiveEntryArr[i]) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            buildDecodingStream(i, true);
            this.currentEntryIndex = i;
            this.currentFolderIndex = this.archive.streamMap.fileFolderIndex[i];
            return getCurrentStream();
        }
        throw new IllegalArgumentException("Can not find " + sevenZArchiveEntry.getName() + " in " + this.fileName);
    }

    public SevenZArchiveEntry getNextEntry() throws IOException {
        int i = this.currentEntryIndex;
        SevenZArchiveEntry[] sevenZArchiveEntryArr = this.archive.files;
        if (i >= sevenZArchiveEntryArr.length - 1) {
            return null;
        }
        int i2 = i + 1;
        this.currentEntryIndex = i2;
        SevenZArchiveEntry sevenZArchiveEntry = sevenZArchiveEntryArr[i2];
        if (sevenZArchiveEntry.getName() == null && this.useDefaultNameForUnnamedEntries) {
            sevenZArchiveEntry.setName(getDefaultName());
        }
        buildDecodingStream(this.currentEntryIndex, false);
        this.compressedBytesReadFromCurrentEntry = 0L;
        this.uncompressedBytesReadFromCurrentEntry = 0L;
        return sevenZArchiveEntry;
    }

    public InputStreamStatistics getStatisticsForCurrentEntry() {
        return new b();
    }

    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        int i3 = getCurrentStream().read(bArr, i, i2);
        if (i3 > 0) {
            this.uncompressedBytesReadFromCurrentEntry += (long) i3;
        }
        return i3;
    }

    public String toString() {
        return this.archive.toString();
    }

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public static final class c {
        private BitSet folderHasCrc;
        private long numberOfCoders;
        private int numberOfEntries;
        private int numberOfEntriesWithStream;
        private int numberOfFolders;
        private long numberOfInStreams;
        private long numberOfOutStreams;
        private int numberOfPackedStreams;
        private long numberOfUnpackSubStreams;

        private c() {
        }

        public static /* synthetic */ long access$614(c cVar, long j) {
            long j2 = cVar.numberOfCoders + j;
            cVar.numberOfCoders = j2;
            return j2;
        }

        public static /* synthetic */ long access$714(c cVar, long j) {
            long j2 = cVar.numberOfOutStreams + j;
            cVar.numberOfOutStreams = j2;
            return j2;
        }

        public static /* synthetic */ long access$814(c cVar, long j) {
            long j2 = cVar.numberOfInStreams + j;
            cVar.numberOfInStreams = j2;
            return j2;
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

        public void assertValidity(int i) throws IOException {
            int i2 = this.numberOfEntriesWithStream;
            if (i2 > 0 && this.numberOfFolders == 0) {
                k3.y("archive with entries but no folders");
            } else {
                if (i2 > this.numberOfUnpackSubStreams) {
                    k3.y("archive doesn't contain enough substreams for entries");
                    return;
                }
                long jEstimateSize = estimateSize() / 1024;
                if (i < jEstimateSize) {
                    throw new MemoryLimitException(jEstimateSize, i);
                }
            }
        }

        public long estimateSize() {
            int i = this.numberOfPackedStreams;
            long jBindPairSize = ((this.numberOfOutStreams - ((long) this.numberOfFolders)) * bindPairSize()) + (this.numberOfCoders * coderSize()) + (((long) this.numberOfFolders) * folderSize()) + (((long) i) * 16) + ((long) (i / 8));
            long j = this.numberOfInStreams;
            long j2 = this.numberOfOutStreams;
            return ((((long) this.numberOfEntries) * entrySize()) + (j2 * 8) + (((j - j2) + ((long) this.numberOfFolders)) * 8) + jBindPairSize + streamMapSize()) * 2;
        }

        public String toString() {
            return "Archive with " + this.numberOfEntries + " entries in " + this.numberOfFolders + " folders. Estimated size " + (estimateSize() / 1024) + " kB.";
        }

        public /* synthetic */ c(a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public class a extends FilterInputStream {
        public a(InputStream inputStream) {
            super(inputStream);
        }

        private void count(int i) {
            SevenZFile.access$114(SevenZFile.this, i);
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            if (i2 == 0) {
                return 0;
            }
            int i3 = ((FilterInputStream) this).in.read(bArr, i, i2);
            if (i3 >= 0) {
                count(i3);
            }
            return i3;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] bArr) {
            return read(bArr, 0, bArr.length);
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() throws IOException {
            int i = ((FilterInputStream) this).in.read();
            if (i >= 0) {
                count(1);
            }
            return i;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public static class Builder extends z {
        static final int MEMORY_LIMIT_IN_KB = Integer.MAX_VALUE;
        static final boolean TRY_TO_RECOVER_BROKEN_ARCHIVES = false;
        static final boolean USE_DEFAULTNAME_FOR_UNNAMED_ENTRIES = false;
        private byte[] password;
        private SeekableByteChannel seekableByteChannel;
        private String defaultName = SevenZFile.DEFAULT_FILE_NAME;
        private int maxMemoryLimitKb = MEMORY_LIMIT_IN_KB;
        private boolean useDefaultNameForUnnamedEntries = false;
        private boolean tryToRecoverBrokenArchives = false;

        public Supplier asSupplier() {
            b8 b8Var = new b8();
            b8Var.a = this;
            VarHandle.storeStoreFence();
            return b8Var;
        }

        @Override // defpackage.a0
        public SevenZFile get() throws IOException {
            String string;
            SeekableByteChannel seekableByteChannelNewByteChannel = this.seekableByteChannel;
            if (seekableByteChannelNewByteChannel != null) {
                string = this.defaultName;
            } else if (checkOrigin() instanceof m) {
                seekableByteChannelNewByteChannel = new SeekableInMemoryByteChannel(checkOrigin().a());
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
            return new SevenZFile(seekableByteChannelNewByteChannel, string, this.password, this.seekableByteChannel != null, this.maxMemoryLimitKb, this.useDefaultNameForUnnamedEntries, this.tryToRecoverBrokenArchives, null);
        }

        public Builder setDefaultName(String str) {
            this.defaultName = str;
            return this;
        }

        public Builder setMaxMemoryLimitKb(int i) {
            this.maxMemoryLimitKb = i;
            return this;
        }

        public Builder setPassword(char[] cArr) {
            this.password = cArr != null ? org.apache.commons.compress.archivers.sevenz.a.utf16Decode((char[]) cArr.clone()) : null;
            return this;
        }

        public Builder setSeekableByteChannel(SeekableByteChannel seekableByteChannel) {
            this.seekableByteChannel = seekableByteChannel;
            return this;
        }

        public Builder setTryToRecoverBrokenArchives(boolean z) {
            this.tryToRecoverBrokenArchives = z;
            return this;
        }

        public Builder setUseDefaultNameForUnnamedEntries(boolean z) {
            this.useDefaultNameForUnnamedEntries = z;
            return this;
        }

        public Builder setPassword(byte[] bArr) {
            this.password = bArr != null ? (byte[]) bArr.clone() : null;
            return this;
        }

        public Builder setPassword(String str) {
            this.password = str != null ? org.apache.commons.compress.archivers.sevenz.a.utf16Decode(str.toCharArray()) : null;
            return this;
        }
    }

    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    public int read() throws IOException {
        int i = getCurrentStream().read();
        if (i >= 0) {
            this.uncompressedBytesReadFromCurrentEntry++;
        }
        return i;
    }

    @Deprecated
    public SevenZFile(File file) {
        this(file, SevenZFileOptions.DEFAULT);
    }

    @Deprecated
    public SevenZFile(File file, byte[] bArr) {
        this(newByteChannel(file), file.getAbsolutePath(), bArr, true, SevenZFileOptions.DEFAULT);
    }

    @Deprecated
    public SevenZFile(File file, char[] cArr) {
        this(file, cArr, SevenZFileOptions.DEFAULT);
    }

    @Deprecated
    public SevenZFile(File file, char[] cArr, SevenZFileOptions sevenZFileOptions) {
        this(newByteChannel(file), file.getAbsolutePath(), org.apache.commons.compress.archivers.sevenz.a.utf16Decode(cArr), true, sevenZFileOptions);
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

    public /* synthetic */ SevenZFile(SeekableByteChannel seekableByteChannel, String str, byte[] bArr, boolean z, int i, boolean z2, boolean z3, a aVar) {
        this(seekableByteChannel, str, bArr, z, i, z2, z3);
    }

    @Deprecated
    private SevenZFile(SeekableByteChannel seekableByteChannel, String str, byte[] bArr, boolean z, SevenZFileOptions sevenZFileOptions) {
        this(seekableByteChannel, str, bArr, z, sevenZFileOptions.getMaxMemoryLimitInKb(), sevenZFileOptions.getUseDefaultNameForUnnamedEntries(), sevenZFileOptions.getTryToRecoverBrokenArchives());
    }

    @Deprecated
    public SevenZFile(SeekableByteChannel seekableByteChannel, String str, char[] cArr) {
        this(seekableByteChannel, str, cArr, SevenZFileOptions.DEFAULT);
    }

    @Deprecated
    public SevenZFile(SeekableByteChannel seekableByteChannel, String str, char[] cArr, SevenZFileOptions sevenZFileOptions) {
        this(seekableByteChannel, str, org.apache.commons.compress.archivers.sevenz.a.utf16Decode(cArr), false, sevenZFileOptions);
    }

    @Deprecated
    public SevenZFile(SeekableByteChannel seekableByteChannel, String str, SevenZFileOptions sevenZFileOptions) {
        this(seekableByteChannel, str, null, false, sevenZFileOptions);
    }
}
