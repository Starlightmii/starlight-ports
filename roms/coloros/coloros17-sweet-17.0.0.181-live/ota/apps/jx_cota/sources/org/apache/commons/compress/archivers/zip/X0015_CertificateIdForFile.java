package org.apache.commons.compress.archivers.zip;

import java.util.zip.ZipException;

/* JADX INFO: loaded from: classes.dex */
public class X0015_CertificateIdForFile extends PKWareExtraHeader {
    static final ZipShort HEADER_ID = new ZipShort(21);
    private PKWareExtraHeader.HashAlgorithm hashAlg;
    private int rcount;

    public X0015_CertificateIdForFile() {
        super(HEADER_ID);
    }

    public PKWareExtraHeader.HashAlgorithm getHashAlgorithm() {
        return this.hashAlg;
    }

    public int getRecordCount() {
        return this.rcount;
    }

    @Override // org.apache.commons.compress.archivers.zip.PKWareExtraHeader, org.apache.commons.compress.archivers.zip.ZipExtraField
    public void parseFromCentralDirectoryData(byte[] bArr, int i7, int i10) throws ZipException {
        assertMinimalLength(4, i10);
        super.parseFromCentralDirectoryData(bArr, i7, i10);
        this.rcount = ZipShort.getValue(bArr, i7);
        this.hashAlg = PKWareExtraHeader.HashAlgorithm.getAlgorithmByCode(ZipShort.getValue(bArr, i7 + 2));
    }
}
