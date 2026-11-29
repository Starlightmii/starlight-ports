package org.apache.commons.compress.archivers.sevenz;

/* JADX INFO: loaded from: classes.dex */
final class StreamMap {
    final int[] fileFolderIndex;
    final int[] folderFirstFileIndex;
    final int[] folderFirstPackStreamIndex;
    final long[] packStreamOffsets;

    public StreamMap(int[] iArr, long[] jArr, int[] iArr2, int[] iArr3) {
        this.folderFirstPackStreamIndex = iArr;
        this.packStreamOffsets = jArr;
        this.folderFirstFileIndex = iArr2;
        this.fileFolderIndex = iArr3;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("StreamMap with indices of ");
        sb.append(this.folderFirstPackStreamIndex.length);
        sb.append(" folders, offsets of ");
        sb.append(this.packStreamOffsets.length);
        sb.append(" packed streams, first files of ");
        sb.append(this.folderFirstFileIndex.length);
        sb.append(" folders and folder indices for ");
        return okio.a.l(sb, this.fileFolderIndex.length, " files");
    }
}
