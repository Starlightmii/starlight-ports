package org.apache.commons.compress.archivers.dump;

import defpackage.a9;
import defpackage.b6;
import defpackage.j4;
import defpackage.k3;
import defpackage.k6;
import defpackage.w4;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Stack;
import org.apache.commons.compress.archivers.ArchiveException;
import org.apache.commons.compress.archivers.ArchiveInputStream;
import org.apache.commons.compress.archivers.zip.ZipEncoding;
import org.apache.commons.compress.archivers.zip.ZipEncodingHelper;
import org.apache.commons.compress.utils.IOUtils;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class DumpArchiveInputStream extends ArchiveInputStream<DumpArchiveEntry> {
    private static final String CURRENT_PATH_SEGMENT = ".";
    private static final String PARENT_PATH_SEGMENT = "..";
    private DumpArchiveEntry active;
    private byte[] blockBuffer;
    private long entryOffset;
    private long entrySize;
    private long filepos;
    private boolean hasHitEOF;
    private boolean isClosed;
    private final Map<Integer, b6> names;
    private final Map<Integer, DumpArchiveEntry> pending;
    private final Queue<DumpArchiveEntry> queue;
    protected b raw;
    private final byte[] readBuf;
    private int readIdx;
    private int recordOffset;
    private final DumpArchiveSummary summary;
    private final ZipEncoding zipEncoding;

    public DumpArchiveInputStream(InputStream inputStream, String str) throws ArchiveException {
        super(inputStream, str);
        this.readBuf = new byte[1024];
        HashMap map = new HashMap();
        this.names = map;
        this.pending = new HashMap();
        this.raw = new b(inputStream);
        this.hasHitEOF = false;
        ZipEncoding zipEncoding = ZipEncodingHelper.getZipEncoding(str);
        this.zipEncoding = zipEncoding;
        try {
            byte[] record = this.raw.readRecord();
            if (!k6.verify(record)) {
                throw new UnrecognizedFormatException();
            }
            DumpArchiveSummary dumpArchiveSummary = new DumpArchiveSummary(record, zipEncoding);
            this.summary = dumpArchiveSummary;
            this.raw.resetBlockSize(dumpArchiveSummary.getNTRec(), dumpArchiveSummary.isCompressed());
            this.blockBuffer = new byte[4096];
            readCLRI();
            readBITS();
            map.put(2, new b6(2, 2, 4, CURRENT_PATH_SEGMENT));
            this.queue = new PriorityQueue(10, new w4(2));
        } catch (IOException e) {
            throw new ArchiveException(e.getMessage(), e);
        }
    }

    private String getPath(DumpArchiveEntry dumpArchiveEntry) throws DumpArchiveException {
        Stack stack = new Stack();
        BitSet bitSet = new BitSet();
        int ino = dumpArchiveEntry.getIno();
        while (true) {
            if (!this.names.containsKey(Integer.valueOf(ino))) {
                stack.clear();
                break;
            }
            if (bitSet.get(ino)) {
                throw new DumpArchiveException(a9.a(ino, "Duplicate node "));
            }
            b6 b6Var = this.names.get(Integer.valueOf(ino));
            bitSet.set(ino);
            stack.push(b6Var.getName());
            if (b6Var.getIno() == b6Var.getParentIno()) {
                break;
            }
            ino = b6Var.getParentIno();
        }
        if (stack.isEmpty()) {
            this.pending.put(Integer.valueOf(dumpArchiveEntry.getIno()), dumpArchiveEntry);
            return null;
        }
        StringBuilder sb = new StringBuilder((String) stack.pop());
        while (!stack.isEmpty()) {
            sb.append('/');
            sb.append((String) stack.pop());
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$new$0(DumpArchiveEntry dumpArchiveEntry, DumpArchiveEntry dumpArchiveEntry2) {
        if (dumpArchiveEntry.getOriginalName() == null || dumpArchiveEntry2.getOriginalName() == null) {
            return Integer.MAX_VALUE;
        }
        return dumpArchiveEntry.getOriginalName().compareTo(dumpArchiveEntry2.getOriginalName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$readDirectoryEntry$1(DumpArchiveEntry dumpArchiveEntry) {
        this.pending.remove(Integer.valueOf(dumpArchiveEntry.getIno()));
    }

    public static boolean matches(byte[] bArr, int i) {
        if (i < 32) {
            return false;
        }
        if (i >= 1024) {
            return k6.verify(bArr);
        }
        return 60012 == k6.convert32(bArr, 24);
    }

    private void readBITS() throws InvalidFormatException, EOFException {
        byte[] record = this.raw.readRecord();
        if (!k6.verify(record)) {
            throw new InvalidFormatException();
        }
        DumpArchiveEntry dumpArchiveEntry = DumpArchiveEntry.parse(record);
        this.active = dumpArchiveEntry;
        if (DumpArchiveConstants.SEGMENT_TYPE.BITS != dumpArchiveEntry.getHeaderType()) {
            throw new InvalidFormatException();
        }
        if (this.raw.skip(((long) this.active.getHeaderCount()) * 1024) != -1) {
            this.readIdx = this.active.getHeaderCount();
        } else {
            k3.d();
        }
    }

    private void readCLRI() throws InvalidFormatException, EOFException {
        byte[] record = this.raw.readRecord();
        if (!k6.verify(record)) {
            throw new InvalidFormatException();
        }
        DumpArchiveEntry dumpArchiveEntry = DumpArchiveEntry.parse(record);
        this.active = dumpArchiveEntry;
        if (DumpArchiveConstants.SEGMENT_TYPE.CLRI != dumpArchiveEntry.getHeaderType()) {
            throw new InvalidFormatException();
        }
        if (this.raw.skip(((long) this.active.getHeaderCount()) * 1024) != -1) {
            this.readIdx = this.active.getHeaderCount();
        } else {
            k3.d();
        }
    }

    private void readDirectoryEntry(DumpArchiveEntry dumpArchiveEntry) throws DumpArchiveException, EOFException {
        long entrySize = dumpArchiveEntry.getEntrySize();
        boolean z = true;
        while (true) {
            if (!z && DumpArchiveConstants.SEGMENT_TYPE.ADDR != dumpArchiveEntry.getHeaderType()) {
                return;
            }
            if (!z) {
                this.raw.readRecord();
            }
            if (!this.names.containsKey(Integer.valueOf(dumpArchiveEntry.getIno())) && DumpArchiveConstants.SEGMENT_TYPE.INODE == dumpArchiveEntry.getHeaderType()) {
                this.pending.put(Integer.valueOf(dumpArchiveEntry.getIno()), dumpArchiveEntry);
            }
            int headerCount = dumpArchiveEntry.getHeaderCount() * 1024;
            byte[] bArr = this.blockBuffer;
            int length = bArr.length;
            b bVar = this.raw;
            if (length < headerCount) {
                byte[] range = IOUtils.readRange(bVar, headerCount);
                this.blockBuffer = range;
                if (range.length != headerCount) {
                    k3.d();
                    return;
                }
            } else if (bVar.read(bArr, 0, headerCount) != headerCount) {
                k3.d();
                return;
            }
            int i = 0;
            while (i < headerCount - 8 && i < entrySize - 8) {
                int iConvert32 = k6.convert32(this.blockBuffer, i);
                int iConvert16 = k6.convert16(this.blockBuffer, i + 4);
                if (iConvert16 == 0) {
                    throw new DumpArchiveException("reclen cannot be 0");
                }
                byte[] bArr2 = this.blockBuffer;
                byte b = bArr2[i + 6];
                String strDecode = k6.decode(this.zipEncoding, bArr2, i + 8, bArr2[i + 7]);
                if (!CURRENT_PATH_SEGMENT.equals(strDecode) && !PARENT_PATH_SEGMENT.equals(strDecode)) {
                    this.names.put(Integer.valueOf(iConvert32), new b6(iConvert32, dumpArchiveEntry.getIno(), b, strDecode));
                    for (Map.Entry<Integer, DumpArchiveEntry> entry : this.pending.entrySet()) {
                        DumpArchiveEntry value = entry.getValue();
                        String path = getPath(value);
                        if (path != null) {
                            value.setName(path);
                            value.setSimpleName(this.names.get(entry.getKey()).getName());
                            this.queue.add(value);
                        }
                    }
                    Queue<DumpArchiveEntry> queue = this.queue;
                    j4 j4Var = new j4(4);
                    j4Var.b = this;
                    VarHandle.storeStoreFence();
                    queue.forEach(j4Var);
                }
                i += iConvert16;
            }
            byte[] bArrPeek = this.raw.peek();
            if (!k6.verify(bArrPeek)) {
                throw new InvalidFormatException();
            }
            dumpArchiveEntry = DumpArchiveEntry.parse(bArrPeek);
            entrySize -= 1024;
            z = false;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.isClosed) {
            return;
        }
        this.isClosed = true;
        this.raw.close();
    }

    @Override // org.apache.commons.compress.archivers.ArchiveInputStream
    public long getBytesRead() {
        return this.raw.getBytesRead();
    }

    @Override // org.apache.commons.compress.archivers.ArchiveInputStream
    @Deprecated
    public int getCount() {
        return (int) getBytesRead();
    }

    @Deprecated
    public DumpArchiveEntry getNextDumpEntry() {
        return getNextEntry();
    }

    @Override // org.apache.commons.compress.archivers.ArchiveInputStream
    public DumpArchiveEntry getNextEntry() throws DumpArchiveException, EOFException {
        if (!this.queue.isEmpty()) {
            return this.queue.remove();
        }
        DumpArchiveEntry dumpArchiveEntry = null;
        String str = null;
        while (dumpArchiveEntry == null) {
            if (this.hasHitEOF) {
                return null;
            }
            while (this.readIdx < this.active.getHeaderCount()) {
                DumpArchiveEntry dumpArchiveEntry2 = this.active;
                int i = this.readIdx;
                this.readIdx = i + 1;
                if (!dumpArchiveEntry2.isSparseRecord(i) && this.raw.skip(1024L) == -1) {
                    k3.d();
                    return null;
                }
            }
            this.readIdx = 0;
            this.filepos = this.raw.getBytesRead();
            byte[] record = this.raw.readRecord();
            if (!k6.verify(record)) {
                throw new InvalidFormatException();
            }
            this.active = DumpArchiveEntry.parse(record);
            while (DumpArchiveConstants.SEGMENT_TYPE.ADDR == this.active.getHeaderType()) {
                if (this.raw.skip(((long) (this.active.getHeaderCount() - this.active.getHeaderHoles())) * 1024) == -1) {
                    k3.d();
                    return null;
                }
                this.filepos = this.raw.getBytesRead();
                byte[] record2 = this.raw.readRecord();
                if (!k6.verify(record2)) {
                    throw new InvalidFormatException();
                }
                this.active = DumpArchiveEntry.parse(record2);
            }
            if (DumpArchiveConstants.SEGMENT_TYPE.END == this.active.getHeaderType()) {
                this.hasHitEOF = true;
                return null;
            }
            DumpArchiveEntry dumpArchiveEntry3 = this.active;
            if (dumpArchiveEntry3.isDirectory()) {
                readDirectoryEntry(this.active);
                this.entryOffset = 0L;
                this.entrySize = 0L;
                this.readIdx = this.active.getHeaderCount();
            } else {
                this.entryOffset = 0L;
                this.entrySize = this.active.getEntrySize();
                this.readIdx = 0;
            }
            this.recordOffset = this.readBuf.length;
            String path = getPath(dumpArchiveEntry3);
            if (path == null) {
                dumpArchiveEntry3 = null;
            }
            DumpArchiveEntry dumpArchiveEntry4 = dumpArchiveEntry3;
            str = path;
            dumpArchiveEntry = dumpArchiveEntry4;
        }
        dumpArchiveEntry.setName(str);
        dumpArchiveEntry.setSimpleName(this.names.get(Integer.valueOf(dumpArchiveEntry.getIno())).getName());
        dumpArchiveEntry.setOffset(this.filepos);
        return dumpArchiveEntry;
    }

    public DumpArchiveSummary getSummary() {
        return this.summary;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws InvalidFormatException, EOFException {
        if (i2 == 0) {
            return 0;
        }
        if (this.hasHitEOF || this.isClosed) {
            return -1;
        }
        long j = this.entryOffset;
        long j2 = this.entrySize;
        if (j >= j2) {
            return -1;
        }
        if (this.active == null) {
            k3.k("No current dump entry");
            return 0;
        }
        if (((long) i2) + j > j2) {
            i2 = (int) (j2 - j);
        }
        int i3 = 0;
        while (i2 > 0) {
            int iMin = Math.min(i2, this.readBuf.length - this.recordOffset);
            int i4 = this.recordOffset;
            int i5 = i4 + iMin;
            byte[] bArr2 = this.readBuf;
            if (i5 <= bArr2.length) {
                System.arraycopy(bArr2, i4, bArr, i, iMin);
                i3 += iMin;
                this.recordOffset += iMin;
                i2 -= iMin;
                i += iMin;
            }
            if (i2 > 0) {
                if (this.readIdx >= 512) {
                    byte[] record = this.raw.readRecord();
                    if (!k6.verify(record)) {
                        throw new InvalidFormatException();
                    }
                    this.active = DumpArchiveEntry.parse(record);
                    this.readIdx = 0;
                }
                DumpArchiveEntry dumpArchiveEntry = this.active;
                int i6 = this.readIdx;
                this.readIdx = i6 + 1;
                if (dumpArchiveEntry.isSparseRecord(i6)) {
                    Arrays.fill(this.readBuf, (byte) 0);
                } else {
                    b bVar = this.raw;
                    byte[] bArr3 = this.readBuf;
                    if (bVar.read(bArr3, 0, bArr3.length) != this.readBuf.length) {
                        k3.d();
                        return 0;
                    }
                }
                this.recordOffset = 0;
            }
        }
        this.entryOffset += (long) i3;
        return i3;
    }

    public DumpArchiveInputStream(InputStream inputStream) {
        this(inputStream, null);
    }
}
