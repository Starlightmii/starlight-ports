package org.apache.commons.compress.archivers.zip;

import java.util.zip.ZipException;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ZipShort f12290a = new ZipShort(51966);

    static {
        new ZipShort(0);
    }

    @Override // org.apache.commons.compress.archivers.zip.u
    public final ZipShort getHeaderId() {
        return f12290a;
    }

    @Override // org.apache.commons.compress.archivers.zip.u
    public final void parseFromCentralDirectoryData(byte[] bArr, int i9, int i10) throws ZipException {
        parseFromLocalFileData(bArr, i9, i10);
    }

    @Override // org.apache.commons.compress.archivers.zip.u
    public final void parseFromLocalFileData(byte[] bArr, int i9, int i10) throws ZipException {
        if (i10 != 0) {
            throw new ZipException("JarMarker doesn't expect any data");
        }
    }
}
