package org.apache.commons.compress.archivers.zip;

import java.util.Arrays;
import java.util.zip.ZipException;

/* JADX INFO: loaded from: classes2.dex */
public final class p extends f {
    public static final ZipShort d = new ZipShort(23);
    public int c;

    public static void b(String str, int i9, int i10, int i11) throws ZipException {
        if (i10 + i9 <= i11) {
            return;
        }
        throw new ZipException("Invalid X0017_StrongEncryptionHeader: " + str + " " + i9 + " doesn't fit into " + i11 + " bytes of data at position " + i10);
    }

    @Override // org.apache.commons.compress.archivers.zip.f, org.apache.commons.compress.archivers.zip.u
    public final void parseFromCentralDirectoryData(byte[] bArr, int i9, int i10) throws ZipException {
        super.parseFromCentralDirectoryData(bArr, i9, i10);
        a(12, i10);
        ZipShort.getValue(bArr, i9);
        PKWareExtraHeader$EncryptionAlgorithm.getAlgorithmByCode(ZipShort.getValue(bArr, i9 + 2));
        ZipShort.getValue(bArr, i9 + 4);
        ZipShort.getValue(bArr, i9 + 6);
        if (ZipLong.getValue(bArr, i9 + 8) > 0) {
            a(16, i10);
            PKWareExtraHeader$HashAlgorithm.getAlgorithmByCode(ZipShort.getValue(bArr, i9 + 12));
            this.c = ZipShort.getValue(bArr, i9 + 14);
        }
    }

    @Override // org.apache.commons.compress.archivers.zip.f, org.apache.commons.compress.archivers.zip.u
    public final void parseFromLocalFileData(byte[] bArr, int i9, int i10) throws ZipException {
        super.parseFromLocalFileData(bArr, i9, i10);
        a(4, i10);
        int value = ZipShort.getValue(bArr, i9);
        b("ivSize", value, 4, i10);
        int i11 = i9 + 4;
        a(i11, value);
        Arrays.copyOfRange(bArr, i11, value);
        int i12 = value + 16;
        a(i12, i10);
        int i13 = i9 + value;
        ZipShort.getValue(bArr, i13 + 6);
        PKWareExtraHeader$EncryptionAlgorithm.getAlgorithmByCode(ZipShort.getValue(bArr, i13 + 8));
        ZipShort.getValue(bArr, i13 + 10);
        ZipShort.getValue(bArr, i13 + 12);
        int value2 = ZipShort.getValue(bArr, i13 + 14);
        b("erdSize", value2, i12, i10);
        int i14 = i13 + 16;
        a(i14, value2);
        Arrays.copyOfRange(bArr, i14, value2);
        int i15 = value + 20 + value2;
        a(i15, i10);
        if (ZipLong.getValue(bArr, i14 + value2) == 0) {
            a(i15 + 2, i10);
            int value3 = ZipShort.getValue(bArr, i13 + 20 + value2);
            b("vSize", value3, value + 22 + value2, i10);
            if (value3 < 4) {
                throw new ZipException(androidx.view.e.h(value3, "Invalid X0017_StrongEncryptionHeader: vSize ", " is too small to hold CRC"));
            }
            int i16 = i13 + 22 + value2;
            int i17 = value3 - 4;
            a(i16, i17);
            Arrays.copyOfRange(bArr, i16, i17);
            int i18 = (i16 + value3) - 4;
            a(i18, 4);
            Arrays.copyOfRange(bArr, i18, 4);
            return;
        }
        a(i15 + 6, i10);
        PKWareExtraHeader$HashAlgorithm.getAlgorithmByCode(ZipShort.getValue(bArr, i13 + 20 + value2));
        int i19 = i13 + 22 + value2;
        this.c = ZipShort.getValue(bArr, i19);
        int i20 = i13 + 24 + value2;
        int value4 = ZipShort.getValue(bArr, i20);
        if (value4 < this.c) {
            StringBuilder sbR = androidx.view.e.r(value4, "Invalid X0017_StrongEncryptionHeader: resize ", " is too small to hold hashSize");
            sbR.append(this.c);
            throw new ZipException(sbR.toString());
        }
        b("resize", value4, value + 24 + value2, i10);
        Arrays.copyOfRange(bArr, i20, this.c);
        int i21 = this.c;
        Arrays.copyOfRange(bArr, i20 + i21, value4 - i21);
        a(value + 26 + value2 + value4 + 2, i10);
        int value5 = ZipShort.getValue(bArr, i13 + 26 + value2 + value4);
        if (value5 < 4) {
            throw new ZipException(androidx.view.e.h(value5, "Invalid X0017_StrongEncryptionHeader: vSize ", " is too small to hold CRC"));
        }
        b("vSize", value5, value + 22 + value2 + value4, i10);
        int i22 = i19 + value4;
        Arrays.copyOfRange(bArr, i22, value5 - 4);
        Arrays.copyOfRange(bArr, (i22 + value5) - 4, 4);
    }
}
