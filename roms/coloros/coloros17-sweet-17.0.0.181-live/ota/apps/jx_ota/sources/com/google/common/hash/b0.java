package com.google.common.hash;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class b0 extends c {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f6594l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f6595m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f6596n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f6597o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f6598p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f6599q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f6600r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f6601s;

    public b0(int i9, int i10, long j2, long j3) {
        super(8);
        this.f6600r = 0L;
        this.f6601s = 0L;
        this.f6594l = i9;
        this.f6595m = i10;
        this.f6596n = 8317987319222330741L ^ j2;
        this.f6597o = 7237128888997146477L ^ j3;
        this.f6598p = 7816392313619706465L ^ j2;
        this.f6599q = 8387220255154660723L ^ j3;
    }

    @Override // com.google.common.hash.c
    public final j f0() {
        long j2 = this.f6601s ^ (this.f6600r << 56);
        this.f6601s = j2;
        this.f6599q ^= j2;
        l0(this.f6594l);
        this.f6596n = j2 ^ this.f6596n;
        this.f6598p ^= 255;
        l0(this.f6595m);
        return j.fromLong(((this.f6596n ^ this.f6597o) ^ this.f6598p) ^ this.f6599q);
    }

    @Override // com.google.common.hash.c
    public final void i0(ByteBuffer byteBuffer) {
        this.f6600r += 8;
        long j2 = byteBuffer.getLong();
        this.f6599q ^= j2;
        l0(this.f6594l);
        this.f6596n = j2 ^ this.f6596n;
    }

    @Override // com.google.common.hash.c
    public final void j0(ByteBuffer byteBuffer) {
        this.f6600r += (long) byteBuffer.remaining();
        int i9 = 0;
        while (byteBuffer.hasRemaining()) {
            this.f6601s ^= (((long) byteBuffer.get()) & 255) << i9;
            i9 += 8;
        }
    }

    public final void l0(int i9) {
        for (int i10 = 0; i10 < i9; i10++) {
            long j2 = this.f6596n;
            long j3 = this.f6597o;
            this.f6596n = j2 + j3;
            this.f6598p += this.f6599q;
            this.f6597o = Long.rotateLeft(j3, 13);
            long jRotateLeft = Long.rotateLeft(this.f6599q, 16);
            long j4 = this.f6597o;
            long j10 = this.f6596n;
            this.f6597o = j4 ^ j10;
            this.f6599q = jRotateLeft ^ this.f6598p;
            long jRotateLeft2 = Long.rotateLeft(j10, 32);
            long j11 = this.f6598p;
            long j12 = this.f6597o;
            this.f6598p = j11 + j12;
            this.f6596n = jRotateLeft2 + this.f6599q;
            this.f6597o = Long.rotateLeft(j12, 17);
            long jRotateLeft3 = Long.rotateLeft(this.f6599q, 21);
            long j13 = this.f6597o;
            long j14 = this.f6598p;
            this.f6597o = j13 ^ j14;
            this.f6599q = jRotateLeft3 ^ this.f6596n;
            this.f6598p = Long.rotateLeft(j14, 32);
        }
    }
}
