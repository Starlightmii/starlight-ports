package org.apache.commons.compress.archivers.zip;

import java.util.zip.ZipException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements u {
    @Override // org.apache.commons.compress.archivers.zip.u
    public final void parseFromCentralDirectoryData(byte[] bArr, int i9, int i10) throws ZipException {
        parseFromLocalFileData(bArr, i9, i10);
    }

    @Override // org.apache.commons.compress.archivers.zip.u
    public final void parseFromLocalFileData(byte[] bArr, int i9, int i10) throws ZipException {
        if (i10 < 5) {
            throw new ZipException("UniCode path extra data must have at least 5 bytes.");
        }
        byte b4 = bArr[i9];
        if (b4 != 1) {
            throw new ZipException(androidx.view.e.h(b4, "Unsupported version [", "] for UniCode path extra data."));
        }
        ZipLong.getValue(bArr, i9 + 1);
        int i11 = i10 - 5;
        System.arraycopy(bArr, i9 + 5, new byte[i11], 0, i11);
    }
}
