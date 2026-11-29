package com.oplus.systemui.plugins.r8;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.g6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0198g6 extends kotlinx.coroutines.flow.internal.a {
    @Override // com.oplus.systemui.plugins.r8.AbstractC0170f6
    public final AbstractC0170f6 a(CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow) {
        return new C0198g6(this.e, coroutineContext, i, bufferOverflow);
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0170f6
    public final Qa b() {
        return this.e;
    }

    @Override // kotlinx.coroutines.flow.internal.a
    public final Object c(Ra ra, Continuation continuation) {
        Object objL = this.e.l(ra, continuation);
        return objL == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL : Unit.a;
    }
}
