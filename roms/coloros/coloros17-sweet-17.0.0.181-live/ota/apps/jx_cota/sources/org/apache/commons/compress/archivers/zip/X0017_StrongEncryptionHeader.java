package org.apache.commons.compress.archivers.zip;

import java.util.Arrays;
import java.util.zip.ZipException;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes.dex */
public class X0017_StrongEncryptionHeader extends PKWareExtraHeader {
    static final ZipShort HEADER_ID = new ZipShort(23);
    private PKWareExtraHeader.EncryptionAlgorithm algId;
    private int bitlen;
    private byte[] erdData;
    private int flags;
    private int format;
    private PKWareExtraHeader.HashAlgorithm hashAlg;
    private int hashSize;
    private byte[] ivData;
    private byte[] keyBlob;
    private long rcount;
    private byte[] recipientKeyHash;
    private byte[] vCRC32;
    private byte[] vData;

    public X0017_StrongEncryptionHeader() {
        super(HEADER_ID);
    }

    private void assertDynamicLengthFits(String str, int i7, int i10, int i11) throws ZipException {
        if (i10 + i7 <= i11) {
            return;
        }
        throw new ZipException("Invalid X0017_StrongEncryptionHeader: " + str + StringUtils.SPACE + i7 + " doesn't fit into " + i11 + " bytes of data at position " + i10);
    }

    public PKWareExtraHeader.EncryptionAlgorithm getEncryptionAlgorithm() {
        return this.algId;
    }

    public PKWareExtraHeader.HashAlgorithm getHashAlgorithm() {
        return this.hashAlg;
    }

    public long getRecordCount() {
        return this.rcount;
    }

    public void parseCentralDirectoryFormat(byte[] bArr, int i7, int i10) throws ZipException {
        assertMinimalLength(12, i10);
        this.format = ZipShort.getValue(bArr, i7);
        this.algId = PKWareExtraHeader.EncryptionAlgorithm.getAlgorithmByCode(ZipShort.getValue(bArr, i7 + 2));
        this.bitlen = ZipShort.getValue(bArr, i7 + 4);
        this.flags = ZipShort.getValue(bArr, i7 + 6);
        long value = ZipLong.getValue(bArr, i7 + 8);
        this.rcount = value;
        if (value > 0) {
            assertMinimalLength(16, i10);
            this.hashAlg = PKWareExtraHeader.HashAlgorithm.getAlgorithmByCode(ZipShort.getValue(bArr, i7 + 12));
            this.hashSize = ZipShort.getValue(bArr, i7 + 14);
        }
    }

    public void parseFileFormat(byte[] bArr, int i7, int i10) throws ZipException {
        assertMinimalLength(4, i10);
        int value = ZipShort.getValue(bArr, i7);
        assertDynamicLengthFits("ivSize", value, 4, i10);
        int i11 = i7 + 4;
        assertMinimalLength(i11, value);
        this.ivData = Arrays.copyOfRange(bArr, i11, value);
        int i12 = value + 16;
        assertMinimalLength(i12, i10);
        int i13 = i7 + value;
        this.format = ZipShort.getValue(bArr, i13 + 6);
        this.algId = PKWareExtraHeader.EncryptionAlgorithm.getAlgorithmByCode(ZipShort.getValue(bArr, i13 + 8));
        this.bitlen = ZipShort.getValue(bArr, i13 + 10);
        this.flags = ZipShort.getValue(bArr, i13 + 12);
        int value2 = ZipShort.getValue(bArr, i13 + 14);
        assertDynamicLengthFits("erdSize", value2, i12, i10);
        int i14 = i13 + 16;
        assertMinimalLength(i14, value2);
        this.erdData = Arrays.copyOfRange(bArr, i14, value2);
        int i15 = value + 20 + value2;
        assertMinimalLength(i15, i10);
        long value3 = ZipLong.getValue(bArr, i14 + value2);
        this.rcount = value3;
        if (value3 == 0) {
            assertMinimalLength(i15 + 2, i10);
            int value4 = ZipShort.getValue(bArr, i13 + 20 + value2);
            assertDynamicLengthFits("vSize", value4, value + 22 + value2, i10);
            if (value4 < 4) {
                throw new ZipException(a0.c.l("Invalid X0017_StrongEncryptionHeader: vSize ", value4, " is too small to hold CRC"));
            }
            int i16 = i13 + 22 + value2;
            int i17 = value4 - 4;
            assertMinimalLength(i16, i17);
            this.vData = Arrays.copyOfRange(bArr, i16, i17);
            int i18 = (i16 + value4) - 4;
            assertMinimalLength(i18, 4);
            this.vCRC32 = Arrays.copyOfRange(bArr, i18, 4);
            return;
        }
        assertMinimalLength(i15 + 6, i10);
        this.hashAlg = PKWareExtraHeader.HashAlgorithm.getAlgorithmByCode(ZipShort.getValue(bArr, i13 + 20 + value2));
        int i19 = i13 + 22 + value2;
        this.hashSize = ZipShort.getValue(bArr, i19);
        int i20 = i13 + 24 + value2;
        int value5 = ZipShort.getValue(bArr, i20);
        if (value5 < this.hashSize) {
            StringBuilder sbS = a0.c.s("Invalid X0017_StrongEncryptionHeader: resize ", value5, " is too small to hold hashSize");
            sbS.append(this.hashSize);
            throw new ZipException(sbS.toString());
        }
        assertDynamicLengthFits("resize", value5, value + 24 + value2, i10);
        this.recipientKeyHash = Arrays.copyOfRange(bArr, i20, this.hashSize);
        int i21 = this.hashSize;
        this.keyBlob = Arrays.copyOfRange(bArr, i20 + i21, value5 - i21);
        assertMinimalLength(value + 26 + value2 + value5 + 2, i10);
        int value6 = ZipShort.getValue(bArr, i13 + 26 + value2 + value5);
        if (value6 < 4) {
            throw new ZipException(a0.c.l("Invalid X0017_StrongEncryptionHeader: vSize ", value6, " is too small to hold CRC"));
        }
        assertDynamicLengthFits("vSize", value6, value + 22 + value2 + value5, i10);
        int i22 = i19 + value5;
        this.vData = Arrays.copyOfRange(bArr, i22, value6 - 4);
        this.vCRC32 = Arrays.copyOfRange(bArr, (i22 + value6) - 4, 4);
    }

    @Override // org.apache.commons.compress.archivers.zip.PKWareExtraHeader, org.apache.commons.compress.archivers.zip.ZipExtraField
    public void parseFromCentralDirectoryData(byte[] bArr, int i7, int i10) throws ZipException {
        super.parseFromCentralDirectoryData(bArr, i7, i10);
        parseCentralDirectoryFormat(bArr, i7, i10);
    }

    @Override // org.apache.commons.compress.archivers.zip.PKWareExtraHeader, org.apache.commons.compress.archivers.zip.ZipExtraField
    public void parseFromLocalFileData(byte[] bArr, int i7, int i10) throws ZipException {
        super.parseFromLocalFileData(bArr, i7, i10);
        parseFileFormat(bArr, i7, i10);
    }
}
