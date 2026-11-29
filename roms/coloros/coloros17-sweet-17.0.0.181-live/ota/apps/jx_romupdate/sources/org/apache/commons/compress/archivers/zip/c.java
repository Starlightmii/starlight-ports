package org.apache.commons.compress.archivers.zip;

import defpackage.a9;
import defpackage.fc;
import defpackage.k3;
import defpackage.ph;
import defpackage.x6;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.apache.commons.compress.utils.FileNameUtils;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class c extends fc {
    private static final long ZIP_SEGMENT_MAX_SIZE = 4294967295L;
    private static final long ZIP_SEGMENT_MIN_SIZE = 65536;
    private FileChannel currentChannel;
    private long currentSplitSegmentBytesWritten;
    private int currentSplitSegmentIndex;
    private final List<Long> diskToPosition;
    private boolean finished;
    private x6 outputStream;
    private final TreeMap<Long, Path> positionToFiles;
    private final byte[] singleByte;
    private final long splitSize;
    private long totalPosition;
    private Path zipFile;

    public c(Path path, long j) throws IOException {
        this.singleByte = new byte[1];
        ArrayList arrayList = new ArrayList();
        this.diskToPosition = arrayList;
        TreeMap<Long, Path> treeMap = new TreeMap<>();
        this.positionToFiles = treeMap;
        if (j < ZIP_SEGMENT_MIN_SIZE || j > ZIP_SEGMENT_MAX_SIZE) {
            k3.w("Zip split segment size should between 64K and 4,294,967,295");
            throw null;
        }
        this.zipFile = path;
        this.splitSize = j;
        x6 x6Var = new x6(path);
        this.outputStream = x6Var;
        this.currentChannel = x6Var.channel();
        treeMap.put(0L, this.zipFile);
        arrayList.add(0L);
        writeZipSplitSignature();
    }

    private Path createNewSplitSegmentFile(Integer num) throws IOException {
        Path splitSegmentFileName = getSplitSegmentFileName(num);
        if (!Files.exists(splitSegmentFileName, new LinkOption[0])) {
            return splitSegmentFileName;
        }
        throw new IOException("split ZIP segment " + splitSegmentFileName + " already exists");
    }

    private void finish() throws IOException {
        if (this.finished) {
            k3.y("This archive has already been finished");
            return;
        }
        String baseName = FileNameUtils.getBaseName(this.zipFile);
        this.outputStream.close();
        Path path = this.zipFile;
        Files.move(path, path.resolveSibling(baseName + ".zip"), StandardCopyOption.ATOMIC_MOVE);
        this.finished = true;
    }

    private Path getSplitSegmentFileName(Integer num) {
        int iIntValue = num == null ? this.currentSplitSegmentIndex + 2 : num.intValue();
        String baseName = FileNameUtils.getBaseName(this.zipFile);
        StringBuilder sb = new StringBuilder(".z");
        if (iIntValue <= 9) {
            sb.append("0");
            sb.append(iIntValue);
        } else {
            sb.append(iIntValue);
        }
        Path parent = this.zipFile.getParent();
        String string = parent != null ? parent.toAbsolutePath().toString() : ".";
        return this.zipFile.getFileSystem().getPath(string, baseName + sb.toString());
    }

    private void openNewSplitSegment() throws IOException {
        if (this.currentSplitSegmentIndex == 0) {
            this.outputStream.close();
            Path pathCreateNewSplitSegmentFile = createNewSplitSegmentFile(1);
            Files.move(this.zipFile, pathCreateNewSplitSegmentFile, StandardCopyOption.ATOMIC_MOVE);
            this.positionToFiles.put(0L, pathCreateNewSplitSegmentFile);
        }
        Path pathCreateNewSplitSegmentFile2 = createNewSplitSegmentFile(null);
        this.outputStream.close();
        x6 x6Var = new x6(pathCreateNewSplitSegmentFile2);
        this.outputStream = x6Var;
        this.currentChannel = x6Var.channel();
        this.currentSplitSegmentBytesWritten = 0L;
        this.zipFile = pathCreateNewSplitSegmentFile2;
        this.currentSplitSegmentIndex++;
        this.diskToPosition.add(Long.valueOf(this.totalPosition));
        this.positionToFiles.put(Long.valueOf(this.totalPosition), pathCreateNewSplitSegmentFile2);
    }

    private void writeToSegment(Path path, long j, byte[] bArr, int i, int i2) throws IOException {
        FileChannel fileChannelOpen = FileChannel.open(path, StandardOpenOption.WRITE);
        try {
            ph.writeFullyAt(fileChannelOpen, ByteBuffer.wrap(bArr, i, i2), j);
            if (fileChannelOpen != null) {
                fileChannelOpen.close();
            }
        } catch (Throwable th) {
            if (fileChannelOpen != null) {
                try {
                    fileChannelOpen.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    private void writeZipSplitSignature() throws IOException {
        x6 x6Var = this.outputStream;
        byte[] bArr = ZipArchiveOutputStream.DD_SIG;
        x6Var.write(bArr);
        this.currentSplitSegmentBytesWritten += (long) bArr.length;
        this.totalPosition += (long) bArr.length;
    }

    public long calculateDiskPosition(long j, long j2) {
        if (j < 2147483647L) {
            return this.diskToPosition.get((int) j).longValue() + j2;
        }
        k3.y(a9.c("Disk number exceeded internal limits: limit=2147483647 requested=", j));
        return 0L;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.finished) {
            return;
        }
        finish();
    }

    public long getCurrentSplitSegmentBytesWritten() {
        return this.currentSplitSegmentBytesWritten;
    }

    public int getCurrentSplitSegmentIndex() {
        return this.currentSplitSegmentIndex;
    }

    @Override // defpackage.fc
    public long position() {
        return this.totalPosition;
    }

    public void prepareToWriteUnsplittableContent(long j) {
        long j2 = this.splitSize;
        if (j > j2) {
            k3.w("The unsplittable content size is bigger than the split segment size");
        } else if (j2 - this.currentSplitSegmentBytesWritten < j) {
            openNewSplitSegment();
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        if (i2 <= 0) {
            return;
        }
        long j = this.currentSplitSegmentBytesWritten;
        long j2 = this.splitSize;
        if (j >= j2) {
            openNewSplitSegment();
            write(bArr, i, i2);
            return;
        }
        long j3 = i2;
        if (j + j3 <= j2) {
            this.outputStream.write(bArr, i, i2);
            this.currentSplitSegmentBytesWritten += j3;
            this.totalPosition += j3;
        } else {
            int i3 = ((int) j2) - ((int) j);
            write(bArr, i, i3);
            openNewSplitSegment();
            write(bArr, i + i3, i2 - i3);
        }
    }

    @Override // defpackage.fc
    public void writeFully(byte[] bArr, int i, int i2, long j) throws IOException {
        c cVar;
        byte[] bArr2;
        int i3 = i;
        int i4 = i2;
        while (i4 > 0) {
            Map.Entry<Long, Path> entryFloorEntry = this.positionToFiles.floorEntry(Long.valueOf(j));
            Long lHigherKey = this.positionToFiles.higherKey(Long.valueOf(j));
            if (lHigherKey == null) {
                ph.writeFullyAt(this.currentChannel, ByteBuffer.wrap(bArr, i3, i4), j - entryFloorEntry.getKey().longValue());
                j += (long) i4;
                i3 += i4;
                cVar = this;
                bArr2 = bArr;
                i4 = 0;
            } else {
                long j2 = j + ((long) i4);
                if (j2 <= lHigherKey.longValue()) {
                    cVar = this;
                    bArr2 = bArr;
                    cVar.writeToSegment(entryFloorEntry.getValue(), j - entryFloorEntry.getKey().longValue(), bArr2, i3, i4);
                    i3 += i4;
                    i4 = 0;
                    j = j2;
                } else {
                    cVar = this;
                    bArr2 = bArr;
                    int i5 = i4;
                    int intExact = Math.toIntExact(lHigherKey.longValue() - j);
                    cVar.writeToSegment(entryFloorEntry.getValue(), j - entryFloorEntry.getKey().longValue(), bArr2, i3, intExact);
                    j += (long) intExact;
                    i3 += intExact;
                    i4 = i5 - intExact;
                }
            }
            this = cVar;
            bArr = bArr2;
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // defpackage.fc, java.io.OutputStream
    public void write(int i) throws IOException {
        byte[] bArr = this.singleByte;
        bArr[0] = (byte) (i & 255);
        write(bArr);
    }

    public c(File file, long j) {
        this(file.toPath(), j);
    }
}
