package org.apache.commons.compress.archivers.zip;

import java.util.zip.ZipException;

/* JADX INFO: loaded from: classes2.dex */
public final class r implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ZipShort f12304a = new ZipShort(1);

    @Override // org.apache.commons.compress.archivers.zip.u
    public final ZipShort getHeaderId() {
        return f12304a;
    }

    @Override // org.apache.commons.compress.archivers.zip.u
    public final void parseFromCentralDirectoryData(byte[] bArr, int i9, int i10) throws ZipException {
        System.arraycopy(bArr, i9, new byte[i10], 0, i10);
        if (i10 >= 28) {
            parseFromLocalFileData(bArr, i9, i10);
            return;
        }
        if (i10 == 24) {
            new ZipEightByteInteger(bArr, i9);
            new ZipEightByteInteger(bArr, i9 + 8);
            new ZipEightByteInteger(bArr, i9 + 16);
        } else if (i10 % 8 == 4) {
            new ZipLong(bArr, (i9 + i10) - 4);
        }
    }

    @Override // org.apache.commons.compress.archivers.zip.u
    public final void parseFromLocalFileData(byte[] bArr, int i9, int i10) throws ZipException {
        if (i10 == 0) {
            return;
        }
        if (i10 < 16) {
            throw new ZipException("Zip64 extended information must contain both size values in the local file header.");
        }
        new ZipEightByteInteger(bArr, i9);
        new ZipEightByteInteger(bArr, i9 + 8);
        int i11 = i9 + 16;
        int i12 = i10 - 16;
        if (i12 >= 8) {
            new ZipEightByteInteger(bArr, i11);
            i11 = i9 + 24;
            i12 = i10 - 24;
        }
        if (i12 >= 4) {
            new ZipLong(bArr, i11);
        }
    }
}
