package com.google.common.collect;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class g7 extends f7 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public transient long[] f6364i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public transient int f6365j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public transient int f6366k;

    @Override // com.google.common.collect.f7
    public final void a() {
        super.a();
        this.f6365j = -2;
        this.f6366k = -2;
    }

    @Override // com.google.common.collect.f7
    public final int c() {
        int i9 = this.f6365j;
        if (i9 == -2) {
            return -1;
        }
        return i9;
    }

    @Override // com.google.common.collect.f7
    public final void g(int i9) {
        super.g(i9);
        this.f6365j = -2;
        this.f6366k = -2;
        long[] jArr = new long[i9];
        this.f6364i = jArr;
        Arrays.fill(jArr, -1L);
    }

    @Override // com.google.common.collect.f7
    public final void h(int i9, Object obj, int i10, int i11) {
        super.h(i9, obj, i10, i11);
        q(this.f6366k, i9);
        q(i9, -2);
    }

    @Override // com.google.common.collect.f7
    public final void i(int i9) {
        int i10 = this.c - 1;
        long j2 = this.f6364i[i9];
        q((int) (j2 >>> 32), (int) j2);
        if (i9 < i10) {
            q((int) (this.f6364i[i10] >>> 32), i9);
            q(i9, (int) this.f6364i[i10]);
        }
        super.i(i9);
    }

    @Override // com.google.common.collect.f7
    public final int j(int i9) {
        int i10 = (int) this.f6364i[i9];
        if (i10 == -2) {
            return -1;
        }
        return i10;
    }

    @Override // com.google.common.collect.f7
    public final int k(int i9, int i10) {
        return i9 == this.c ? i10 : i9;
    }

    @Override // com.google.common.collect.f7
    public final void o(int i9) {
        super.o(i9);
        long[] jArr = this.f6364i;
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, i9);
        this.f6364i = jArrCopyOf;
        Arrays.fill(jArrCopyOf, length, i9, -1L);
    }

    public final void q(int i9, int i10) {
        if (i9 == -2) {
            this.f6365j = i10;
        } else {
            long[] jArr = this.f6364i;
            jArr[i9] = (jArr[i9] & (-4294967296L)) | (((long) i10) & 4294967295L);
        }
        if (i10 == -2) {
            this.f6366k = i9;
        } else {
            long[] jArr2 = this.f6364i;
            jArr2[i10] = (4294967295L & jArr2[i10]) | (((long) i9) << 32);
        }
    }
}
