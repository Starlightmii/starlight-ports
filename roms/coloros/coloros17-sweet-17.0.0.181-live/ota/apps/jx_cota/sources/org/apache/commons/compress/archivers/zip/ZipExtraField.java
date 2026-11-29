package org.apache.commons.compress.archivers.zip;

/* JADX INFO: loaded from: classes.dex */
public interface ZipExtraField {
    public static final int EXTRAFIELD_HEADER_SIZE = 4;

    byte[] getCentralDirectoryData();

    ZipShort getCentralDirectoryLength();

    ZipShort getHeaderId();

    byte[] getLocalFileDataData();

    ZipShort getLocalFileDataLength();

    void parseFromCentralDirectoryData(byte[] bArr, int i7, int i10);

    void parseFromLocalFileData(byte[] bArr, int i7, int i10);
}
