package org.apache.commons.compress.archivers.zip;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class k implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ZipShort f12298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f12299b;

    @Override // org.apache.commons.compress.archivers.zip.u
    public final ZipShort getHeaderId() {
        return this.f12298a;
    }

    @Override // org.apache.commons.compress.archivers.zip.u
    public final void parseFromCentralDirectoryData(byte[] bArr, int i9, int i10) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i9, i10 + i9);
        w.a(bArrCopyOfRange);
        if (this.f12299b == null) {
            this.f12299b = w.a(bArrCopyOfRange);
        }
    }

    @Override // org.apache.commons.compress.archivers.zip.u
    public final void parseFromLocalFileData(byte[] bArr, int i9, int i10) {
        this.f12299b = w.a(Arrays.copyOfRange(bArr, i9, i10 + i9));
    }
}
