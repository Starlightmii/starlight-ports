package com.oplus.systemui.plugins.r8;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.jj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0294jj implements Lm, Qa, InterfaceC0733zb {
    public final /* synthetic */ Lg b;

    public C0294jj(Lg lg) {
        this.b = lg;
    }

    @Override // com.oplus.systemui.plugins.r8.Lm
    public final Object getValue() {
        return ((kotlinx.coroutines.flow.p) this.b).getValue();
    }

    @Override // com.oplus.systemui.plugins.r8.Qa
    public final Object l(Ra ra, Continuation continuation) {
        return ((kotlinx.coroutines.flow.p) this.b).l(ra, continuation);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0733zb
    public final Qa v(CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow) {
        return ((((i < 0 || i >= 2) && i != -2) || bufferOverflow != BufferOverflow.c) && !((i == 0 || i == -3) && bufferOverflow == BufferOverflow.b)) ? new C0198g6(this, coroutineContext, i, bufferOverflow) : this;
    }
}
