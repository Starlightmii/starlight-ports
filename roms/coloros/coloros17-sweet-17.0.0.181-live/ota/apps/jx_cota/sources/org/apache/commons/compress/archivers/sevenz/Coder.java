package org.apache.commons.compress.archivers.sevenz;

/* JADX INFO: loaded from: classes.dex */
final class Coder {
    final byte[] decompressionMethodId;
    final long numInStreams;
    final long numOutStreams;
    final byte[] properties;

    public Coder(byte[] bArr, long j, long j3, byte[] bArr2) {
        this.decompressionMethodId = bArr;
        this.numInStreams = j;
        this.numOutStreams = j3;
        this.properties = bArr2;
    }
}
