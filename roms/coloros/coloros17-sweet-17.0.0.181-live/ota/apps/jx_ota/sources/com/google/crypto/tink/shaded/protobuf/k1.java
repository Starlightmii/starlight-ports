package com.google.crypto.tink.shaded.protobuf;

import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class k1 extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j1 f6832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ByteString.LeafByteString f6833b;
    public int c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6834e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6835f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ RopeByteString f6836g;

    public k1(RopeByteString ropeByteString) {
        this.f6836g = ropeByteString;
        j1 j1Var = new j1(ropeByteString);
        this.f6832a = j1Var;
        ByteString.LeafByteString leafByteStringA = j1Var.next();
        this.f6833b = leafByteStringA;
        this.c = leafByteStringA.size();
        this.d = 0;
        this.f6834e = 0;
    }

    public final void a() {
        if (this.f6833b != null) {
            int i9 = this.d;
            int i10 = this.c;
            if (i9 == i10) {
                this.f6834e += i10;
                this.d = 0;
                if (!this.f6832a.hasNext()) {
                    this.f6833b = null;
                    this.c = 0;
                } else {
                    ByteString.LeafByteString leafByteStringA = this.f6832a.next();
                    this.f6833b = leafByteStringA;
                    this.c = leafByteStringA.size();
                }
            }
        }
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.f6836g.size() - (this.f6834e + this.d);
    }

    public final int b(int i9, byte[] bArr, int i10) {
        int i11 = i10;
        while (i11 > 0) {
            a();
            if (this.f6833b == null) {
                break;
            }
            int iMin = Math.min(this.c - this.d, i11);
            if (bArr != null) {
                this.f6833b.copyTo(bArr, this.d, i9, iMin);
                i9 += iMin;
            }
            this.d += iMin;
            i11 -= iMin;
        }
        return i10 - i11;
    }

    @Override // java.io.InputStream
    public final void mark(int i9) {
        this.f6835f = this.f6834e + this.d;
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i9, int i10) {
        bArr.getClass();
        if (i9 < 0 || i10 < 0 || i10 > bArr.length - i9) {
            throw new IndexOutOfBoundsException();
        }
        int iB = b(i9, bArr, i10);
        if (iB == 0) {
            return -1;
        }
        return iB;
    }

    @Override // java.io.InputStream
    public final synchronized void reset() {
        j1 j1Var = new j1(this.f6836g);
        this.f6832a = j1Var;
        ByteString.LeafByteString leafByteStringA = j1Var.next();
        this.f6833b = leafByteStringA;
        this.c = leafByteStringA.size();
        this.d = 0;
        this.f6834e = 0;
        b(0, null, this.f6835f);
    }

    @Override // java.io.InputStream
    public final long skip(long j2) {
        if (j2 < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (j2 > 2147483647L) {
            j2 = 2147483647L;
        }
        return b(0, null, (int) j2);
    }

    @Override // java.io.InputStream
    public final int read() {
        a();
        ByteString.LeafByteString leafByteString = this.f6833b;
        if (leafByteString == null) {
            return -1;
        }
        int i9 = this.d;
        this.d = i9 + 1;
        return leafByteString.byteAt(i9) & 255;
    }
}
