package org.apache.commons.compress.archivers.arj;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    int archiverVersionNumber;
    int arjFlags;
    String comment;
    long compressedSize;
    int dateTimeAccessed;
    int dateTimeCreated;
    int dateTimeModified;
    int extendedFilePosition;
    byte[][] extendedHeaders;
    int fileAccessMode;
    int fileSpecPosition;
    int fileType;
    int firstChapter;
    int hostOS;
    int lastChapter;
    int method;
    int minVersionToExtract;
    String name;
    long originalCrc32;
    long originalSize;
    int originalSizeEvenForVolumes;
    int reserved;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            if (this.archiverVersionNumber == aVar.archiverVersionNumber && this.minVersionToExtract == aVar.minVersionToExtract && this.hostOS == aVar.hostOS && this.arjFlags == aVar.arjFlags && this.method == aVar.method && this.fileType == aVar.fileType && this.reserved == aVar.reserved && this.dateTimeModified == aVar.dateTimeModified && this.compressedSize == aVar.compressedSize && this.originalSize == aVar.originalSize && this.originalCrc32 == aVar.originalCrc32 && this.fileSpecPosition == aVar.fileSpecPosition && this.fileAccessMode == aVar.fileAccessMode && this.firstChapter == aVar.firstChapter && this.lastChapter == aVar.lastChapter && this.extendedFilePosition == aVar.extendedFilePosition && this.dateTimeAccessed == aVar.dateTimeAccessed && this.dateTimeCreated == aVar.dateTimeCreated && this.originalSizeEvenForVolumes == aVar.originalSizeEvenForVolumes && Objects.equals(this.name, aVar.name) && Objects.equals(this.comment, aVar.comment) && Arrays.deepEquals(this.extendedHeaders, aVar.extendedHeaders)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.name;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return "LocalFileHeader [archiverVersionNumber=" + this.archiverVersionNumber + ", minVersionToExtract=" + this.minVersionToExtract + ", hostOS=" + this.hostOS + ", arjFlags=" + this.arjFlags + ", method=" + this.method + ", fileType=" + this.fileType + ", reserved=" + this.reserved + ", dateTimeModified=" + this.dateTimeModified + ", compressedSize=" + this.compressedSize + ", originalSize=" + this.originalSize + ", originalCrc32=" + this.originalCrc32 + ", fileSpecPosition=" + this.fileSpecPosition + ", fileAccessMode=" + this.fileAccessMode + ", firstChapter=" + this.firstChapter + ", lastChapter=" + this.lastChapter + ", extendedFilePosition=" + this.extendedFilePosition + ", dateTimeAccessed=" + this.dateTimeAccessed + ", dateTimeCreated=" + this.dateTimeCreated + ", originalSizeEvenForVolumes=" + this.originalSizeEvenForVolumes + ", name=" + this.name + ", comment=" + this.comment + ", extendedHeaders=" + Arrays.toString(this.extendedHeaders) + "]";
    }
}
