package org.apache.commons.compress.archivers.sevenz;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class k {
    final int[] fileFolderIndex;
    final int[] folderFirstFileIndex;
    final int[] folderFirstPackStreamIndex;
    final long[] packStreamOffsets;

    public k(int[] iArr, long[] jArr, int[] iArr2, int[] iArr3) {
        this.folderFirstPackStreamIndex = iArr;
        this.packStreamOffsets = jArr;
        this.folderFirstFileIndex = iArr2;
        this.fileFolderIndex = iArr3;
    }

    public String toString() {
        return "StreamMap with indices of " + this.folderFirstPackStreamIndex.length + " folders, offsets of " + this.packStreamOffsets.length + " packed streams, first files of " + this.folderFirstFileIndex.length + " folders and folder indices for " + this.fileFolderIndex.length + " files";
    }
}
