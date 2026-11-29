package org.apache.commons.compress.archivers.sevenz;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    final byte[] decompressionMethodId;
    final long numInStreams;
    final long numOutStreams;
    final byte[] properties;

    public d(byte[] bArr, long j, long j2, byte[] bArr2) {
        this.decompressionMethodId = bArr;
        this.numInStreams = j;
        this.numOutStreams = j2;
        this.properties = bArr2;
    }
}
