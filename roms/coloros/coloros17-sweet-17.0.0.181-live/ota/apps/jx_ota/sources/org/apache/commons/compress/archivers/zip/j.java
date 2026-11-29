package org.apache.commons.compress.archivers.zip;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class j implements u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ZipShort f12296b = new ZipShort(44225);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f12297a;

    @Override // org.apache.commons.compress.archivers.zip.u
    public final ZipShort getHeaderId() {
        return f12296b;
    }

    @Override // org.apache.commons.compress.archivers.zip.u
    public final void parseFromCentralDirectoryData(byte[] bArr, int i9, int i10) {
        Arrays.copyOfRange(bArr, i9, i9 + i10);
        if (this.f12297a == null) {
            parseFromLocalFileData(bArr, i9, i10);
        }
    }

    @Override // org.apache.commons.compress.archivers.zip.u
    public final void parseFromLocalFileData(byte[] bArr, int i9, int i10) {
        this.f12297a = Arrays.copyOfRange(bArr, i9, i10 + i9);
    }
}
