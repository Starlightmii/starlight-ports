package org.apache.commons.compress.archivers.zip;

import java.util.zip.ZipException;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ZipShort f12293a = new ZipShort(41246);

    @Override // org.apache.commons.compress.archivers.zip.u
    public final ZipShort getHeaderId() {
        return f12293a;
    }

    @Override // org.apache.commons.compress.archivers.zip.u
    public final void parseFromCentralDirectoryData(byte[] bArr, int i9, int i10) throws ZipException {
        if (i10 < 2) {
            throw new ZipException(androidx.view.e.f(i10, "Too short content for ResourceAlignmentExtraField (0xa11e): "));
        }
        ZipShort.getValue(bArr, i9);
    }

    @Override // org.apache.commons.compress.archivers.zip.u
    public final void parseFromLocalFileData(byte[] bArr, int i9, int i10) throws ZipException {
        parseFromCentralDirectoryData(bArr, i9, i10);
    }
}
