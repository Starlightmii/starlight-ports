package com.oplus.systemui.plugins.r8;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.df, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0124df extends AbstractC0096cf {
    public final long b;
    public final long c;
    public boolean d;
    public long e;

    public C0124df(long j, long j2, long j3) {
        this.b = j3;
        this.c = j2;
        boolean z = false;
        if (j3 <= 0 ? j >= j2 : j <= j2) {
            z = true;
        }
        this.d = z;
        this.e = z ? j : j2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.d;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0096cf
    public final long nextLong() {
        long j = this.e;
        if (j != this.c) {
            this.e = this.b + j;
            return j;
        }
        if (!this.d) {
            throw new NoSuchElementException();
        }
        this.d = false;
        return j;
    }
}
