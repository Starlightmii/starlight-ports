package org.apache.commons.compress.archivers;

import defpackage.fb;
import defpackage.v4;
import java.io.FilterInputStream;
import java.io.InputStream;
import java.nio.charset.Charset;
import org.apache.commons.compress.archivers.ArchiveEntry;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ArchiveInputStream<E extends ArchiveEntry> extends FilterInputStream {
    private static final int BYTE_MASK = 255;
    private long bytesRead;
    private Charset charset;
    private final byte[] single;

    private ArchiveInputStream(InputStream inputStream, Charset charset) {
        super(inputStream);
        this.single = new byte[1];
        int i = v4.a;
        this.charset = charset == null ? Charset.defaultCharset() : charset;
    }

    public boolean canReadEntryData(ArchiveEntry archiveEntry) {
        return true;
    }

    public void count(long j) {
        if (j != -1) {
            this.bytesRead += j;
        }
    }

    public long getBytesRead() {
        return this.bytesRead;
    }

    public Charset getCharset() {
        return this.charset;
    }

    @Deprecated
    public int getCount() {
        return (int) this.bytesRead;
    }

    public abstract E getNextEntry();

    public void pushedBackBytes(long j) {
        this.bytesRead -= j;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() {
        if (read(this.single, 0, 1) == -1) {
            return -1;
        }
        return this.single[0] & 255;
    }

    public void count(int i) {
        count(i);
    }

    public ArchiveInputStream() {
        this(fb.f, Charset.defaultCharset());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ArchiveInputStream(InputStream inputStream, String str) {
        this(inputStream, str != null ? Charset.forName(str) : Charset.defaultCharset());
        int i = v4.a;
    }
}
