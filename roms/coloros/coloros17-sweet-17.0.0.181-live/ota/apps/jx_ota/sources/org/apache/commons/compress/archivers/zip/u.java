package org.apache.commons.compress.archivers.zip;

/* JADX INFO: loaded from: classes2.dex */
public interface u {
    ZipShort getHeaderId();

    void parseFromCentralDirectoryData(byte[] bArr, int i9, int i10);

    void parseFromLocalFileData(byte[] bArr, int i9, int i10);
}
