package org.apache.commons.compress.archivers.sevenz;

/* JADX INFO: loaded from: classes.dex */
final class StartHeader {
    final long nextHeaderCrc;
    final long nextHeaderOffset;
    final long nextHeaderSize;

    public StartHeader(long j, long j3, long j4) {
        this.nextHeaderOffset = j;
        this.nextHeaderSize = j3;
        this.nextHeaderCrc = j4;
    }
}
