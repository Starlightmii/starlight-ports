package org.apache.commons.compress.archivers.zip;

import java.util.zip.ZipException;

/* JADX INFO: loaded from: classes2.dex */
public final class n extends f {
    public static final ZipShort c = new ZipShort(21);

    @Override // org.apache.commons.compress.archivers.zip.f, org.apache.commons.compress.archivers.zip.u
    public final void parseFromCentralDirectoryData(byte[] bArr, int i9, int i10) throws ZipException {
        a(4, i10);
        super.parseFromCentralDirectoryData(bArr, i9, i10);
        ZipShort.getValue(bArr, i9);
        PKWareExtraHeader$HashAlgorithm.getAlgorithmByCode(ZipShort.getValue(bArr, i9 + 2));
    }
}
