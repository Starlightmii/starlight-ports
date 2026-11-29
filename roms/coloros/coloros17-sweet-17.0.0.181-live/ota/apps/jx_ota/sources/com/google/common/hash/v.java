package com.google.common.hash;

import com.google.common.base.e0;

/* JADX INFO: loaded from: classes.dex */
public abstract class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e0 f6616a;

    static {
        e0 uVar;
        try {
            new LongAdder();
            uVar = new t();
        } catch (Throwable unused) {
            uVar = new u();
        }
        f6616a = uVar;
    }
}
