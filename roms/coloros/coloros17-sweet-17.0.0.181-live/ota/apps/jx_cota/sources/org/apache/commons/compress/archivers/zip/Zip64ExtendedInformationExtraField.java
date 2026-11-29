package org.apache.commons.compress.archivers.zip;

import java.util.zip.ZipException;
import org.apache.commons.compress.utils.ByteUtils;

/* JADX INFO: loaded from: classes.dex */
public class Zip64ExtendedInformationExtraField implements ZipExtraField {
    static final ZipShort HEADER_ID = new ZipShort(1);
    private static final String LFH_MUST_HAVE_BOTH_SIZES_MSG = "Zip64 extended information must contain both size values in the local file header.";
    private ZipEightByteInteger compressedSize;
    private ZipLong diskStart;
    private byte[] rawCentralDirectoryData;
    private ZipEightByteInteger relativeHeaderOffset;
    private ZipEightByteInteger size;

    public Zip64ExtendedInformationExtraField() {
    }

    private int addSizes(byte[] bArr) {
        int i7;
        ZipEightByteInteger zipEightByteInteger = this.size;
        if (zipEightByteInteger != null) {
            System.arraycopy(zipEightByteInteger.getBytes(), 0, bArr, 0, 8);
            i7 = 8;
        } else {
            i7 = 0;
        }
        ZipEightByteInteger zipEightByteInteger2 = this.compressedSize;
        if (zipEightByteInteger2 == null) {
            return i7;
        }
        System.arraycopy(zipEightByteInteger2.getBytes(), 0, bArr, i7, 8);
        return i7 + 8;
    }

    @Override // org.apache.commons.compress.archivers.zip.ZipExtraField
    public byte[] getCentralDirectoryData() {
        byte[] bArr = new byte[getCentralDirectoryLength().getValue()];
        int iAddSizes = addSizes(bArr);
        ZipEightByteInteger zipEightByteInteger = this.relativeHeaderOffset;
        if (zipEightByteInteger != null) {
            System.arraycopy(zipEightByteInteger.getBytes(), 0, bArr, iAddSizes, 8);
            iAddSizes += 8;
        }
        ZipLong zipLong = this.diskStart;
        if (zipLong != null) {
            System.arraycopy(zipLong.getBytes(), 0, bArr, iAddSizes, 4);
        }
        return bArr;
    }

    @Override // org.apache.commons.compress.archivers.zip.ZipExtraField
    public ZipShort getCentralDirectoryLength() {
        return new ZipShort((this.size != null ? 8 : 0) + (this.compressedSize != null ? 8 : 0) + (this.relativeHeaderOffset == null ? 0 : 8) + (this.diskStart != null ? 4 : 0));
    }

    public ZipEightByteInteger getCompressedSize() {
        return this.compressedSize;
    }

    public ZipLong getDiskStartNumber() {
        return this.diskStart;
    }

    @Override // org.apache.commons.compress.archivers.zip.ZipExtraField
    public ZipShort getHeaderId() {
        return HEADER_ID;
    }

    @Override // org.apache.commons.compress.archivers.zip.ZipExtraField
    public byte[] getLocalFileDataData() {
        ZipEightByteInteger zipEightByteInteger = this.size;
        if (zipEightByteInteger == null && this.compressedSize == null) {
            return ByteUtils.EMPTY_BYTE_ARRAY;
        }
        if (zipEightByteInteger == null || this.compressedSize == null) {
            throw new IllegalArgumentException(LFH_MUST_HAVE_BOTH_SIZES_MSG);
        }
        byte[] bArr = new byte[16];
        addSizes(bArr);
        return bArr;
    }

    @Override // org.apache.commons.compress.archivers.zip.ZipExtraField
    public ZipShort getLocalFileDataLength() {
        return new ZipShort(this.size != null ? 16 : 0);
    }

    public ZipEightByteInteger getRelativeHeaderOffset() {
        return this.relativeHeaderOffset;
    }

    public ZipEightByteInteger getSize() {
        return this.size;
    }

    @Override // org.apache.commons.compress.archivers.zip.ZipExtraField
    public void parseFromCentralDirectoryData(byte[] bArr, int i7, int i10) throws ZipException {
        byte[] bArr2 = new byte[i10];
        this.rawCentralDirectoryData = bArr2;
        System.arraycopy(bArr, i7, bArr2, 0, i10);
        if (i10 >= 28) {
            parseFromLocalFileData(bArr, i7, i10);
            return;
        }
        if (i10 == 24) {
            this.size = new ZipEightByteInteger(bArr, i7);
            this.compressedSize = new ZipEightByteInteger(bArr, i7 + 8);
            this.relativeHeaderOffset = new ZipEightByteInteger(bArr, i7 + 16);
        } else if (i10 % 8 == 4) {
            this.diskStart = new ZipLong(bArr, (i7 + i10) - 4);
        }
    }

    @Override // org.apache.commons.compress.archivers.zip.ZipExtraField
    public void parseFromLocalFileData(byte[] bArr, int i7, int i10) throws ZipException {
        if (i10 == 0) {
            return;
        }
        if (i10 < 16) {
            throw new ZipException(LFH_MUST_HAVE_BOTH_SIZES_MSG);
        }
        this.size = new ZipEightByteInteger(bArr, i7);
        this.compressedSize = new ZipEightByteInteger(bArr, i7 + 8);
        int i11 = i7 + 16;
        int i12 = i10 - 16;
        if (i12 >= 8) {
            this.relativeHeaderOffset = new ZipEightByteInteger(bArr, i11);
            i11 = i7 + 24;
            i12 = i10 - 24;
        }
        if (i12 >= 4) {
            this.diskStart = new ZipLong(bArr, i11);
        }
    }

    public void reparseCentralDirectoryData(boolean z10, boolean z11, boolean z12, boolean z13) {
        byte[] bArr = this.rawCentralDirectoryData;
        if (bArr != null) {
            int i7 = 0;
            int i10 = (z10 ? 8 : 0) + (z11 ? 8 : 0) + (z12 ? 8 : 0) + (z13 ? 4 : 0);
            if (bArr.length < i10) {
                StringBuilder sbS = a0.c.s("Central directory zip64 extended information extra field's length doesn't match central directory data.  Expected length ", i10, " but is ");
                sbS.append(this.rawCentralDirectoryData.length);
                throw new ZipException(sbS.toString());
            }
            if (z10) {
                this.size = new ZipEightByteInteger(this.rawCentralDirectoryData, 0);
                i7 = 8;
            }
            if (z11) {
                this.compressedSize = new ZipEightByteInteger(this.rawCentralDirectoryData, i7);
                i7 += 8;
            }
            if (z12) {
                this.relativeHeaderOffset = new ZipEightByteInteger(this.rawCentralDirectoryData, i7);
                i7 += 8;
            }
            if (z13) {
                this.diskStart = new ZipLong(this.rawCentralDirectoryData, i7);
            }
        }
    }

    public void setCompressedSize(ZipEightByteInteger zipEightByteInteger) {
        this.compressedSize = zipEightByteInteger;
    }

    public void setDiskStartNumber(ZipLong zipLong) {
        this.diskStart = zipLong;
    }

    public void setRelativeHeaderOffset(ZipEightByteInteger zipEightByteInteger) {
        this.relativeHeaderOffset = zipEightByteInteger;
    }

    public void setSize(ZipEightByteInteger zipEightByteInteger) {
        this.size = zipEightByteInteger;
    }

    public Zip64ExtendedInformationExtraField(ZipEightByteInteger zipEightByteInteger, ZipEightByteInteger zipEightByteInteger2) {
        this(zipEightByteInteger, zipEightByteInteger2, null, null);
    }

    public Zip64ExtendedInformationExtraField(ZipEightByteInteger zipEightByteInteger, ZipEightByteInteger zipEightByteInteger2, ZipEightByteInteger zipEightByteInteger3, ZipLong zipLong) {
        this.size = zipEightByteInteger;
        this.compressedSize = zipEightByteInteger2;
        this.relativeHeaderOffset = zipEightByteInteger3;
        this.diskStart = zipLong;
    }
}
