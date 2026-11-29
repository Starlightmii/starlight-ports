package org.apache.commons.compress.archivers.sevenz;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class j {
    final long nextHeaderCrc;
    final long nextHeaderOffset;
    final long nextHeaderSize;

    public j(long j, long j2, long j3) {
        this.nextHeaderOffset = j;
        this.nextHeaderSize = j2;
        this.nextHeaderCrc = j3;
    }
}
