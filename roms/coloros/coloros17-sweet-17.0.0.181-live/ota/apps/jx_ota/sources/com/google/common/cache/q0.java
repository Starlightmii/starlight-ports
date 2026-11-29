package com.google.common.cache;

/* JADX INFO: loaded from: classes.dex */
public abstract class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.common.base.e0 f6114a;

    static {
        com.google.common.base.e0 p0Var;
        try {
            new LongAdder();
            p0Var = new o0();
        } catch (Throwable unused) {
            p0Var = new p0();
        }
        f6114a = p0Var;
    }

    public static n0 a() {
        return (n0) f6114a.get();
    }
}
