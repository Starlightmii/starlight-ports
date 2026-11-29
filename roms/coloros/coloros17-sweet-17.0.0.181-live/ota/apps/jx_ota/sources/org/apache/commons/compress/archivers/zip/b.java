package org.apache.commons.compress.archivers.zip;

import java.nio.charset.Charset;
import java.util.zip.CRC32;
import java.util.zip.ZipException;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements u, Cloneable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ZipShort f12284e = new ZipShort(30062);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f12286b;
    public boolean c;
    public CRC32 d;

    public final int b(int i9) {
        int i10;
        if (this.f12286b.isEmpty()) {
            i10 = (this.c && this.f12286b.isEmpty()) ? 16384 : 32768;
        } else {
            i10 = 40960;
        }
        return i10 | (i9 & 4095);
    }

    public final Object clone() {
        try {
            b bVar = (b) super.clone();
            bVar.d = new CRC32();
            return bVar;
        } catch (CloneNotSupportedException e3) {
            throw new UnsupportedOperationException(e3);
        }
    }

    @Override // org.apache.commons.compress.archivers.zip.u
    public final ZipShort getHeaderId() {
        return f12284e;
    }

    @Override // org.apache.commons.compress.archivers.zip.u
    public final void parseFromCentralDirectoryData(byte[] bArr, int i9, int i10) throws ZipException {
        parseFromLocalFileData(bArr, i9, i10);
    }

    @Override // org.apache.commons.compress.archivers.zip.u
    public final void parseFromLocalFileData(byte[] bArr, int i9, int i10) throws ZipException {
        if (i10 < 14) {
            throw new ZipException(androidx.view.e.h(i10, "The length is too short, only ", " bytes, expected at least 14"));
        }
        long value = ZipLong.getValue(bArr, i9);
        int i11 = i10 - 4;
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i9 + 4, bArr2, 0, i11);
        this.d.reset();
        this.d.update(bArr2);
        long value2 = this.d.getValue();
        if (value != value2) {
            throw new ZipException("Bad CRC checksum, expected " + Long.toHexString(value) + " instead of " + Long.toHexString(value2));
        }
        int value3 = ZipShort.getValue(bArr2, 0);
        int value4 = (int) ZipLong.getValue(bArr2, 2);
        if (value4 < 0 || value4 > i10 - 14) {
            throw new ZipException(androidx.view.e.h(value4, "Bad symbolic link name length ", " in ASI extra field"));
        }
        ZipShort.getValue(bArr2, 6);
        ZipShort.getValue(bArr2, 8);
        if (value4 == 0) {
            this.f12286b = "";
        } else {
            byte[] bArr3 = new byte[value4];
            System.arraycopy(bArr2, 10, bArr3, 0, value4);
            this.f12286b = new String(bArr3, Charset.defaultCharset());
        }
        this.c = (value3 & 16384) != 0;
        this.f12285a = b(this.f12285a);
        this.f12285a = b(value3);
    }
}
