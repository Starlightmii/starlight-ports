package com.oplus.systemui.plugins.r8;

import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes.dex */
public final class W7 implements InterfaceC0172f8 {
    public final CoroutineContext b;

    public W7(CoroutineContext coroutineContext) {
        this.b = coroutineContext;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0172f8
    public final CoroutineContext d() {
        return this.b;
    }

    public final String toString() {
        return "CoroutineScope(coroutineContext=" + this.b + ')';
    }
}
