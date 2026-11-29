package com.google.common.cache;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class u0 {
    private static final Unsafe UNSAFE;
    private static final long VALUE_OFFSET;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    volatile long f6128p0;
    volatile long p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    volatile long f6129p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    volatile long f6130p3;

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    volatile long f6131p4;

    /* JADX INFO: renamed from: p5, reason: collision with root package name */
    volatile long f6132p5;
    volatile long p6;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    volatile long f6133q0;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    volatile long f6134q1;

    /* JADX INFO: renamed from: q2, reason: collision with root package name */
    volatile long f6135q2;

    /* JADX INFO: renamed from: q3, reason: collision with root package name */
    volatile long f6136q3;

    /* JADX INFO: renamed from: q4, reason: collision with root package name */
    volatile long f6137q4;

    /* JADX INFO: renamed from: q5, reason: collision with root package name */
    volatile long f6138q5;
    volatile long q6;
    volatile long value;

    static {
        try {
            Unsafe unsafeA = Striped64.a();
            UNSAFE = unsafeA;
            VALUE_OFFSET = unsafeA.objectFieldOffset(u0.class.getDeclaredField("value"));
        } catch (Exception e3) {
            throw new Error(e3);
        }
    }

    public u0(long j2) {
        this.value = j2;
    }

    public final boolean a(long j2, long j3) {
        return UNSAFE.compareAndSwapLong(this, VALUE_OFFSET, j2, j3);
    }
}
