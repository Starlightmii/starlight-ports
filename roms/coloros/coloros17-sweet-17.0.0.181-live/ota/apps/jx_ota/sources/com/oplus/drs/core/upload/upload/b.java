package com.oplus.drs.core.upload.upload;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long[] f7618a = new long[2];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f7619b = new long[2];
    public final AtomicBoolean c = new AtomicBoolean(false);
    public volatile boolean d = false;

    public final void a() {
        this.c.set(false);
    }

    public final void b() {
        long[] jArr = this.f7618a;
        jArr[0] = 0;
        jArr[1] = 0;
        long[] jArr2 = this.f7619b;
        jArr2[0] = 0;
        jArr2[1] = 0;
    }

    public final String c() {
        return String.format("ChannelState{cursor=[%d,%d], hpCursor=[%d,%d], pending=%s, scanActive=%s}", Long.valueOf(this.f7618a[0]), Long.valueOf(this.f7618a[1]), Long.valueOf(this.f7619b[0]), Long.valueOf(this.f7619b[1]), Boolean.valueOf(this.c.get()), Boolean.valueOf(this.d));
    }

    public final String toString() {
        return c();
    }
}
