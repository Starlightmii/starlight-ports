package com.oplus.systemui.plugins.r8;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.ol, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0436ol implements Ra {
    public final InterfaceC0408nl b;

    public C0436ol(InterfaceC0408nl interfaceC0408nl) {
        this.b = interfaceC0408nl;
    }

    @Override // com.oplus.systemui.plugins.r8.Ra
    public final Object a(Object obj, Continuation continuation) {
        Object objH = this.b.h(obj, continuation);
        return objH == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objH : Unit.a;
    }
}
