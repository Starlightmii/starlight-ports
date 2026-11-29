package com.oplus.systemui.plugins.shared.template.page.viewmodel;

import com.oplus.systemui.plugins.r8.Qa;
import com.oplus.systemui.plugins.r8.Ra;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: loaded from: classes.dex */
public final class u implements Qa {
    public final /* synthetic */ int b;
    public final /* synthetic */ kotlinx.coroutines.flow.k c;

    public /* synthetic */ u(kotlinx.coroutines.flow.k kVar, int i) {
        this.b = i;
        this.c = kVar;
    }

    @Override // com.oplus.systemui.plugins.r8.Qa
    public final Object l(Ra ra, Continuation continuation) {
        switch (this.b) {
            case 0:
                Object objL = this.c.l(new t(ra), continuation);
                return objL == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL : Unit.a;
            default:
                Object objL2 = this.c.l(new com.oplus.systemui.plugins.shared.template.section.media.E(ra), continuation);
                return objL2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL2 : Unit.a;
        }
    }
}
