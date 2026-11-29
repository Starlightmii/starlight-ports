package com.oplus.ota.downloader.util;

import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends RandomAccessFile {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f7963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f7964b;
    public final int c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f7965e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7966f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f7967g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f7968h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f7969i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f7970j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final long f7971p;

    public a(String str) throws IOException {
        super(str, "rws");
        long length = super.length();
        this.f7971p = length;
        this.f7970j = length - 1;
        this.f7967g = super.getFilePointer();
        this.c = 1048576;
        this.f7964b = new byte[1048576];
        this.d = ~(((long) 1048576) - 1);
        this.f7965e = false;
        this.f7963a = false;
        this.f7966f = 0;
        this.f7968h = 0L;
        this.f7969i = -1L;
    }

    public final void a() throws IOException {
        if (this.f7965e) {
            long filePointer = super.getFilePointer();
            long j2 = this.f7968h;
            if (filePointer != j2) {
                seek(j2);
            }
            super.write(this.f7964b, 0, this.f7966f);
            this.f7963a = true;
            this.f7965e = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0038  */
    public final void b(long j2, boolean z10) throws IOException {
        if (j2 < this.f7968h || j2 > this.f7969i) {
            a();
            if (j2 >= 0) {
                long j3 = this.f7970j;
                if (j2 <= j3 && j3 != 0 && !z10) {
                    long j4 = this.d & j2;
                    this.f7968h = j4;
                    seek(j4);
                    this.f7965e = false;
                    byte[] bArr = this.f7964b;
                    this.f7966f = super.read(bArr, 0, bArr.length);
                } else if ((j2 != 0 && this.f7970j == 0) || j2 == this.f7970j + 1 || z10) {
                    this.f7968h = j2;
                    this.f7966f = 0;
                }
            } else if (j2 != 0) {
                this.f7968h = j2;
                this.f7966f = 0;
            } else {
                this.f7968h = j2;
                this.f7966f = 0;
            }
            this.f7969i = (this.f7968h + ((long) this.c)) - 1;
        }
        this.f7967g = j2;
    }

    @Override // java.io.RandomAccessFile, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        a();
        super.close();
    }

    @Override // java.io.RandomAccessFile
    public final long getFilePointer() {
        return this.f7967g;
    }

    @Override // java.io.RandomAccessFile
    public final long length() {
        long j2 = this.f7970j + 1;
        long j3 = this.f7971p;
        return j2 > j3 ? j2 : j3;
    }

    @Override // java.io.RandomAccessFile
    public final int read(byte[] bArr, int i9, int i10) throws IOException {
        long j2 = this.f7967g;
        long j3 = (((long) i10) + j2) - 1;
        if (j3 > this.f7969i || j3 > this.f7970j) {
            if (j3 > this.f7970j) {
                i10 = (int) ((length() - this.f7967g) + 1);
            }
            seek(this.f7967g);
            i10 = super.read(bArr, i9, i10);
            j3 = (this.f7967g + ((long) i10)) - 1;
        } else {
            System.arraycopy(this.f7964b, (int) (j2 - this.f7968h), bArr, i9, i10);
        }
        b(j3 + 1, false);
        return i10;
    }

    @Override // java.io.RandomAccessFile
    public final void setLength(long j2) throws IOException {
        if (j2 > 0) {
            this.f7970j = j2 - 1;
        } else {
            this.f7970j = 0L;
        }
        super.setLength(j2);
    }

    @Override // java.io.RandomAccessFile, java.io.DataOutput
    public final void write(byte[] bArr, int i9, int i10) throws IOException {
        long j2 = this.f7967g;
        long j3 = ((long) i10) + j2;
        long j4 = j3 - 1;
        if (j4 <= this.f7969i) {
            System.arraycopy(bArr, i9, this.f7964b, (int) (j2 - this.f7968h), i10);
            this.f7965e = true;
            this.f7966f = (int) ((j4 - this.f7968h) + 1);
        } else {
            seek(j2);
            super.write(bArr, i9, i10);
            this.f7963a = true;
        }
        if (j4 > this.f7970j) {
            this.f7970j = j4;
        }
        b(j3, false);
    }

    @Override // java.io.RandomAccessFile
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.RandomAccessFile, java.io.DataOutput
    public final void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }
}
