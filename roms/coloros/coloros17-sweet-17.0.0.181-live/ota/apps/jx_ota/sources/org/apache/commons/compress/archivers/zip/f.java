package org.apache.commons.compress.archivers.zip;

import java.util.Arrays;
import java.util.zip.ZipException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ZipShort f12291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f12292b;

    public f(ZipShort zipShort) {
        this.f12291a = zipShort;
    }

    public final void a(int i9, int i10) throws ZipException {
        if (i10 >= i9) {
            return;
        }
        throw new ZipException(getClass().getName() + " is too short, only " + i10 + " bytes, expected at least " + i9);
    }

    @Override // org.apache.commons.compress.archivers.zip.u
    public final ZipShort getHeaderId() {
        return this.f12291a;
    }

    @Override // org.apache.commons.compress.archivers.zip.u
    public void parseFromCentralDirectoryData(byte[] bArr, int i9, int i10) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i9, i10 + i9);
        w.a(bArrCopyOfRange);
        if (this.f12292b == null) {
            this.f12292b = w.a(bArrCopyOfRange);
        }
    }

    @Override // org.apache.commons.compress.archivers.zip.u
    public void parseFromLocalFileData(byte[] bArr, int i9, int i10) {
        this.f12292b = w.a(Arrays.copyOfRange(bArr, i9, i10 + i9));
    }
}
