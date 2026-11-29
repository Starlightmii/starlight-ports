package org.apache.commons.compress.compressors.gzip;

import defpackage.a9;
import defpackage.k3;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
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

    public void setBufferSize(int i) {
        if (i > 0) {
            this.bufferSize = i;
        } else {
            k3.w(a9.a(i, "invalid buffer size: "));
        }
    }

    public void setComment(String str) {
        this.comment = str;
    }

    public void setCompressionLevel(int i) {
        if (i < -1 || i > 9) {
            k3.w(a9.a(i, "Invalid gzip compression level: "));
        } else {
            this.compressionLevel = i;
        }
    }

    public void setDeflateStrategy(int i) {
        this.deflateStrategy = i;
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

    public void setOperatingSystem(int i) {
        this.operatingSystem = i;
    }
}
