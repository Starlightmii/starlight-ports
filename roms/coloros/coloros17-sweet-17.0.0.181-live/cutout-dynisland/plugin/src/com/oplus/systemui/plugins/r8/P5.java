package com.oplus.systemui.plugins.r8;

import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes.dex */
public final class P5 implements InterfaceC0172f8 {
    public static final P5 b = new P5();
    public static final CoroutineContext c = CoroutineContext.Element.DefaultImpls.plus(new Um(), (kotlinx.coroutines.f) com.pantanal.fundation.internal.thread.a.a.getValue()).plus(new O5(Z7.b));

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0172f8
    public final CoroutineContext d() {
        return c;
    }
}
