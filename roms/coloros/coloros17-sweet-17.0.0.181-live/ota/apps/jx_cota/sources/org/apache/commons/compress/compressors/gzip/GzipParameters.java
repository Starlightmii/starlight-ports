package org.apache.commons.compress.compressors.gzip;

import okio.a;

/* JADX INFO: loaded from: classes.dex */
public class GzipParameters {
    private String comment;
    private String fileName;
    private long modificationTime;
    private int compressionLevel = -1;
    private int operatingSystem = 255;
    private int bufferSize = 512;
    private int deflateStrategy = 0;

    public int getBufferSize() {
        return this.bufferSize;
    }

    public String getComment() {
        return this.comment;
    }

    public int getCompressionLevel() {
        return this.compressionLevel;
    }

    public int getDeflateStrategy() {
        return this.deflateStrategy;
    }

    public String getFileName() {
        return this.fileName;
    }

    @Deprecated
    public String getFilename() {
        return this.fileName;
    }

    public long getModificationTime() {
        return this.modificationTime;
    }

    public int getOperatingSystem() {
        return this.operatingSystem;
    }

    public void setBufferSize(int i7) {
        if (i7 <= 0) {
            throw new IllegalArgumentException(a.f(i7, "invalid buffer size: "));
        }
        this.bufferSize = i7;
    }

    public void setComment(String str) {
        this.comment = str;
    }

    public void setCompressionLevel(int i7) {
        if (i7 < -1 || i7 > 9) {
            throw new IllegalArgumentException(a.f(i7, "Invalid gzip compression level: "));
        }
        this.compressionLevel = i7;
    }

    public void setDeflateStrategy(int i7) {
        this.deflateStrategy = i7;
    }

    public void setFileName(String str) {
        this.fileName = str;
    }

    @Deprecated
    public void setFilename(String str) {
        this.fileName = str;
    }

    public void setModificationTime(long j) {
        this.modificationTime = j;
    }

    public void setOperatingSystem(int i7) {
        this.operatingSystem = i7;
    }
}
