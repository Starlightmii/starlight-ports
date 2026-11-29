package org.apache.commons.compress.archivers.zip;

import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.FileSystem;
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

/* JADX INFO: loaded from: classes.dex */
final class ZipSplitOutputStream extends RandomAccessOutputStream {
    private static final long ZIP_SEGMENT_MAX_SIZE = 4294967295L;
    private static final long ZIP_SEGMENT_MIN_SIZE = 65536;
    private FileChannel currentChannel;
    private long currentSplitSegmentBytesWritten;
    private int currentSplitSegmentIndex;
    private final List<Long> diskToPosition;
    private boolean finished;
    private FileRandomAccessOutputStream outputStream;
    private final TreeMap<Long, Path> positionToFiles;
    private final byte[] singleByte;
    private final long splitSize;
    private long totalPosition;
    private Path zipFile;

    public ZipSplitOutputStream(File file, long j) {
        this(file.toPath(), j);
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
            throw new IOException("This archive has already been finished");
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
        FileSystem fileSystem = this.zipFile.getFileSystem();
        StringBuilder sbA = n.f.a(baseName);
        sbA.append(sb.toString());
        return fileSystem.getPath(string, sbA.toString());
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
        FileRandomAccessOutputStream fileRandomAccessOutputStream = new FileRandomAccessOutputStream(pathCreateNewSplitSegmentFile2);
        this.outputStream = fileRandomAccessOutputStream;
        this.currentChannel = fileRandomAccessOutputStream.channel();
        this.currentSplitSegmentBytesWritten = 0L;
        this.zipFile = pathCreateNewSplitSegmentFile2;
        this.currentSplitSegmentIndex++;
        this.diskToPosition.add(Long.valueOf(this.totalPosition));
        this.positionToFiles.put(Long.valueOf(this.totalPosition), pathCreateNewSplitSegmentFile2);
    }

    private void writeToSegment(Path path, long j, byte[] bArr, int i7, int i10) throws IOException {
        FileChannel fileChannelOpen = FileChannel.open(path, StandardOpenOption.WRITE);
        try {
            ZipIoUtil.writeFullyAt(fileChannelOpen, ByteBuffer.wrap(bArr, i7, i10), j);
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
        FileRandomAccessOutputStream fileRandomAccessOutputStream = this.outputStream;
        byte[] bArr = ZipArchiveOutputStream.DD_SIG;
        fileRandomAccessOutputStream.write(bArr);
        this.currentSplitSegmentBytesWritten += (long) bArr.length;
        this.totalPosition += (long) bArr.length;
    }

    public long calculateDiskPosition(long j, long j3) throws IOException {
        if (j < 2147483647L) {
            return this.diskToPosition.get((int) j).longValue() + j3;
        }
        throw new IOException(okio.a.j("Disk number exceeded internal limits: limit=2147483647 requested=", j));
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

    @Override // org.apache.commons.compress.archivers.zip.RandomAccessOutputStream
    public long position() {
        return this.totalPosition;
    }

    public void prepareToWriteUnsplittableContent(long j) throws IOException {
        long j3 = this.splitSize;
        if (j > j3) {
            throw new IllegalArgumentException("The unsplittable content size is bigger than the split segment size");
        }
        if (j3 - this.currentSplitSegmentBytesWritten < j) {
            openNewSplitSegment();
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // org.apache.commons.compress.archivers.zip.RandomAccessOutputStream
    public void writeFully(byte[] bArr, int i7, int i10, long j) throws IOException {
        ZipSplitOutputStream zipSplitOutputStream;
        byte[] bArr2;
        int i11 = i7;
        int i12 = i10;
        while (i12 > 0) {
            Map.Entry<Long, Path> entryFloorEntry = this.positionToFiles.floorEntry(Long.valueOf(j));
            Long lHigherKey = this.positionToFiles.higherKey(Long.valueOf(j));
            if (lHigherKey == null) {
                ZipIoUtil.writeFullyAt(this.currentChannel, ByteBuffer.wrap(bArr, i11, i12), j - entryFloorEntry.getKey().longValue());
                j += (long) i12;
                i11 += i12;
                zipSplitOutputStream = this;
                bArr2 = bArr;
                i12 = 0;
            } else {
                long j3 = j + ((long) i12);
                if (j3 <= lHigherKey.longValue()) {
                    zipSplitOutputStream = this;
                    bArr2 = bArr;
                    zipSplitOutputStream.writeToSegment(entryFloorEntry.getValue(), j - entryFloorEntry.getKey().longValue(), bArr2, i11, i12);
                    i11 += i12;
                    i12 = 0;
                    j = j3;
                } else {
                    zipSplitOutputStream = this;
                    bArr2 = bArr;
                    int i13 = i12;
                    int intExact = Math.toIntExact(lHigherKey.longValue() - j);
                    zipSplitOutputStream.writeToSegment(entryFloorEntry.getValue(), j - entryFloorEntry.getKey().longValue(), bArr2, i11, intExact);
                    j += (long) intExact;
                    i11 += intExact;
                    i12 = i13 - intExact;
                }
            }
            this = zipSplitOutputStream;
            bArr = bArr2;
        }
    }

    public ZipSplitOutputStream(Path path, long j) throws IOException {
        this.singleByte = new byte[1];
        ArrayList arrayList = new ArrayList();
        this.diskToPosition = arrayList;
        TreeMap<Long, Path> treeMap = new TreeMap<>();
        this.positionToFiles = treeMap;
        if (j < ZIP_SEGMENT_MIN_SIZE || j > ZIP_SEGMENT_MAX_SIZE) {
            throw new IllegalArgumentException("Zip split segment size should between 64K and 4,294,967,295");
        }
        this.zipFile = path;
        this.splitSize = j;
        FileRandomAccessOutputStream fileRandomAccessOutputStream = new FileRandomAccessOutputStream(path);
        this.outputStream = fileRandomAccessOutputStream;
        this.currentChannel = fileRandomAccessOutputStream.channel();
        treeMap.put(0L, this.zipFile);
        arrayList.add(0L);
        writeZipSplitSignature();
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i7, int i10) throws IOException {
        if (i10 <= 0) {
            return;
        }
        long j = this.currentSplitSegmentBytesWritten;
        long j3 = this.splitSize;
        if (j >= j3) {
            openNewSplitSegment();
            write(bArr, i7, i10);
            return;
        }
        long j4 = i10;
        if (j + j4 <= j3) {
            this.outputStream.write(bArr, i7, i10);
            this.currentSplitSegmentBytesWritten += j4;
            this.totalPosition += j4;
        } else {
            int i11 = ((int) j3) - ((int) j);
            write(bArr, i7, i11);
            openNewSplitSegment();
            write(bArr, i7 + i11, i10 - i11);
        }
    }

    @Override // org.apache.commons.compress.archivers.zip.RandomAccessOutputStream, java.io.OutputStream
    public void write(int i7) throws IOException {
        byte[] bArr = this.singleByte;
        bArr[0] = (byte) (i7 & 255);
        write(bArr);
    }
}
