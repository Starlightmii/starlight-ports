package com.bumptech.glide.load.data;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: loaded from: classes.dex */
public final class j extends FilterInputStream {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f2961c = {-1, -31, 0, 28, 69, TarConstants.LF_PAX_EXTENDED_HEADER_LC, 105, 102, 0, 0, TarConstants.LF_MULTIVOLUME, TarConstants.LF_MULTIVOLUME, 0, 0, 0, 0, 0, 8, 0, 1, 1, 18, 0, 2, 0, 0, 0, 1, 0};
    public static final int d = 31;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte f2962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2963b;

    public j(InputStream inputStream, int i7) {
        super(inputStream);
        if (i7 < -1 || i7 > 8) {
            throw new IllegalArgumentException(okio.a.f(i7, "Cannot add invalid orientation: "));
        }
        this.f2962a = (byte) i7;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void mark(int i7) {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        int i7;
        int i10;
        int i11 = this.f2963b;
        if (i11 < 2 || i11 > (i10 = d)) {
            i7 = super.read();
        } else {
            i7 = i11 == i10 ? this.f2962a : f2961c[i11 - 2] & 255;
        }
        if (i7 != -1) {
            this.f2963b++;
        }
        return i7;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void reset() {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j) throws IOException {
        long jSkip = super.skip(j);
        if (jSkip > 0) {
            this.f2963b = (int) (((long) this.f2963b) + jSkip);
        }
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i7, int i10) throws IOException {
        int i11;
        int i12 = this.f2963b;
        int i13 = d;
        if (i12 > i13) {
            i11 = super.read(bArr, i7, i10);
        } else if (i12 == i13) {
            bArr[i7] = this.f2962a;
            i11 = 1;
        } else if (i12 < 2) {
            i11 = super.read(bArr, i7, 2 - i12);
        } else {
            int iMin = Math.min(i13 - i12, i10);
            System.arraycopy(f2961c, this.f2963b - 2, bArr, i7, iMin);
            i11 = iMin;
        }
        if (i11 > 0) {
            this.f2963b += i11;
        }
        return i11;
    }
}
