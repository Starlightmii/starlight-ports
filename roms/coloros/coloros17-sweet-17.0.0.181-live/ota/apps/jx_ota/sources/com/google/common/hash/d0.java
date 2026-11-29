package com.google.common.hash;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Unsafe f6607b;
    public static final long c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile long f6608a;

    static {
        try {
            Unsafe unsafeA = Striped64.a();
            f6607b = unsafeA;
            c = unsafeA.objectFieldOffset(d0.class.getDeclaredField("a"));
        } catch (Exception e3) {
            throw new Error(e3);
        }
    }

    public d0(long j2) {
        this.f6608a = j2;
    }

    public final boolean a(long j2, long j3) {
        return f6607b.compareAndSwapLong(this, c, j2, j3);
    }
}
