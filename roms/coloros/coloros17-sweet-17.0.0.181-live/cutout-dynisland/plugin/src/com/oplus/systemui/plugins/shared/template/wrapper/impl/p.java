package com.oplus.systemui.plugins.shared.template.wrapper.impl;

import com.oplus.systemui.plugins.r8.Qa;
import com.oplus.systemui.plugins.r8.Ra;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: loaded from: classes.dex */
public final class p implements Qa {
    public final /* synthetic */ int b;
    public final /* synthetic */ kotlinx.coroutines.flow.p c;
    public final /* synthetic */ h d;

    public /* synthetic */ p(kotlinx.coroutines.flow.p pVar, h hVar, int i) {
        this.b = i;
        this.c = pVar;
        this.d = hVar;
    }

    @Override // com.oplus.systemui.plugins.r8.Qa
    public final Object l(Ra ra, Continuation continuation) {
        switch (this.b) {
            case 0:
                Object objL = this.c.l(new o(ra, this.d), continuation);
                return objL == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL : Unit.a;
            default:
                Object objL2 = this.c.l(new q(ra, this.d), continuation);
                return objL2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL2 : Unit.a;
        }
    }
}
