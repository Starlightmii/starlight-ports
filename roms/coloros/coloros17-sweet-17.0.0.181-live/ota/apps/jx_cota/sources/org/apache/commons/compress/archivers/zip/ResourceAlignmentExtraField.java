package org.apache.commons.compress.archivers.zip;

import java.util.zip.ZipException;

/* JADX INFO: loaded from: classes.dex */
public class ResourceAlignmentExtraField implements ZipExtraField {
    private static final int ALLOW_METHOD_MESSAGE_CHANGE_FLAG = 32768;
    public static final int BASE_SIZE = 2;
    public static final ZipShort ID = new ZipShort(41246);
    private short alignment;
    private boolean allowMethodChange;
    private int padding;

    public ResourceAlignmentExtraField() {
    }

    public boolean allowMethodChange() {
        return this.allowMethodChange;
    }

    public short getAlignment() {
        return this.alignment;
    }

    @Override // org.apache.commons.compress.archivers.zip.ZipExtraField
    public byte[] getCentralDirectoryData() {
        return ZipShort.getBytes((this.allowMethodChange ? Short.MIN_VALUE : (short) 0) | this.alignment);
    }

    @Override // org.apache.commons.compress.archivers.zip.ZipExtraField
    public ZipShort getCentralDirectoryLength() {
        return new ZipShort(2);
    }

    @Override // org.apache.commons.compress.archivers.zip.ZipExtraField
    public ZipShort getHeaderId() {
        return ID;
    }

    @Override // org.apache.commons.compress.archivers.zip.ZipExtraField
    public byte[] getLocalFileDataData() {
        byte[] bArr = new byte[this.padding + 2];
        ZipShort.putShort((this.allowMethodChange ? Short.MIN_VALUE : (short) 0) | this.alignment, bArr, 0);
        return bArr;
    }

    @Override // org.apache.commons.compress.archivers.zip.ZipExtraField
    public ZipShort getLocalFileDataLength() {
        return new ZipShort(this.padding + 2);
    }

    @Override // org.apache.commons.compress.archivers.zip.ZipExtraField
    public void parseFromCentralDirectoryData(byte[] bArr, int i7, int i10) throws ZipException {
        if (i10 < 2) {
            throw new ZipException(okio.a.f(i10, "Too short content for ResourceAlignmentExtraField (0xa11e): "));
        }
        int value = ZipShort.getValue(bArr, i7);
        this.alignment = (short) (value & 32767);
        this.allowMethodChange = (value & 32768) != 0;
    }

    @Override // org.apache.commons.compress.archivers.zip.ZipExtraField
    public void parseFromLocalFileData(byte[] bArr, int i7, int i10) throws ZipException {
        parseFromCentralDirectoryData(bArr, i7, i10);
        this.padding = i10 - 2;
    }

    public ResourceAlignmentExtraField(int i7) {
        this(i7, false);
    }

    public ResourceAlignmentExtraField(int i7, boolean z10) {
        this(i7, z10, 0);
    }

    public ResourceAlignmentExtraField(int i7, boolean z10, int i10) {
        if (i7 < 0 || i7 > 32767) {
            throw new IllegalArgumentException(okio.a.f(i7, "Alignment must be between 0 and 0x7fff, was: "));
        }
        if (i10 >= 0) {
            this.alignment = (short) i7;
            this.allowMethodChange = z10;
            this.padding = i10;
            return;
        }
        throw new IllegalArgumentException(okio.a.f(i10, "Padding must not be negative, was: "));
    }
}
