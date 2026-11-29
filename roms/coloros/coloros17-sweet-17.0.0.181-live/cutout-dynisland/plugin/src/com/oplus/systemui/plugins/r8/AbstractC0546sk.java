package com.oplus.systemui.plugins.r8;

import kotlin.coroutines.CoroutineContext;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.sk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0546sk extends kotlinx.coroutines.f {
    public ExecutorC0144e8 c;

    @Override // kotlinx.coroutines.c
    public final void A(CoroutineContext coroutineContext, Runnable runnable) {
        ExecutorC0144e8.m(this.c, runnable, 6);
    }

    @Override // kotlinx.coroutines.c
    public final void B(CoroutineContext coroutineContext, Runnable runnable) {
        ExecutorC0144e8.m(this.c, runnable, 2);
    }
}
