package com.oplus.systemui.plugins.r8;

import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes.dex */
public final class Xo extends kotlinx.coroutines.c {
    public static final Xo c = new Xo();

    @Override // kotlinx.coroutines.c
    public final void A(CoroutineContext coroutineContext, Runnable runnable) {
        A8 a8 = A8.d;
        a8.c.b(runnable, AbstractC0466pn.h, false);
    }

    @Override // kotlinx.coroutines.c
    public final void B(CoroutineContext coroutineContext, Runnable runnable) {
        A8 a8 = A8.d;
        a8.c.b(runnable, AbstractC0466pn.h, true);
    }
}
