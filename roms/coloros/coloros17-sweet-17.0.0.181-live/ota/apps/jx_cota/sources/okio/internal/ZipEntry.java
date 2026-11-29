package okio.internal;

import java.util.ArrayList;
import java.util.List;
import ka.f;
import ka.i;
import okio.Path;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: loaded from: classes.dex */
public final class ZipEntry {
    private final Path canonicalPath;
    private final List<Path> children;
    private final String comment;
    private final long compressedSize;
    private final int compressionMethod;
    private final long crc;
    private final boolean isDirectory;
    private final Long lastModifiedAtMillis;
    private final long offset;
    private final long size;

    public ZipEntry(Path path, boolean z10, String str, long j, long j3, long j4, int i7, Long l2, long j6) {
        i.e(path, "canonicalPath");
        i.e(str, "comment");
        this.canonicalPath = path;
        this.isDirectory = z10;
        this.comment = str;
        this.crc = j;
        this.compressedSize = j3;
        this.size = j4;
        this.compressionMethod = i7;
        this.lastModifiedAtMillis = l2;
        this.offset = j6;
        this.children = new ArrayList();
    }

    public final Path getCanonicalPath() {
        return this.canonicalPath;
    }

    public final List<Path> getChildren() {
        return this.children;
    }

    public final String getComment() {
        return this.comment;
    }

    public final long getCompressedSize() {
        return this.compressedSize;
    }

    public final int getCompressionMethod() {
        return this.compressionMethod;
    }

    public final long getCrc() {
        return this.crc;
    }

    public final Long getLastModifiedAtMillis() {
        return this.lastModifiedAtMillis;
    }

    public final long getOffset() {
        return this.offset;
    }

    public final long getSize() {
        return this.size;
    }

    public final boolean isDirectory() {
        return this.isDirectory;
    }

    public /* synthetic */ ZipEntry(Path path, boolean z10, String str, long j, long j3, long j4, int i7, Long l2, long j6, int i10, f fVar) {
        this(path, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? "" : str, (i10 & 8) != 0 ? -1L : j, (i10 & 16) != 0 ? -1L : j3, (i10 & 32) != 0 ? -1L : j4, (i10 & 64) != 0 ? -1 : i7, (i10 & 128) != 0 ? null : l2, (i10 & CpioConstants.C_IRUSR) != 0 ? -1L : j6);
    }
}
