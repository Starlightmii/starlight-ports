package com.oplus.systemui.plugins.shared.template.page.viewmodel;

import com.oplus.systemui.plugins.r8.Qa;
import com.oplus.systemui.plugins.r8.Ra;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: loaded from: classes.dex */
public final class s implements Qa {
    public final /* synthetic */ int b;
    public final /* synthetic */ kotlinx.coroutines.flow.p c;

    public /* synthetic */ s(kotlinx.coroutines.flow.p pVar, int i) {
        this.b = i;
        this.c = pVar;
    }

    @Override // com.oplus.systemui.plugins.r8.Qa
    public final Object l(Ra ra, Continuation continuation) {
        switch (this.b) {
            case 0:
                Object objL = this.c.l(new r(ra), continuation);
                return objL == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL : Unit.a;
            case 1:
                Object objL2 = this.c.l(new com.oplus.systemui.plugins.shared.template.wrapper.impl.b(ra), continuation);
                return objL2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL2 : Unit.a;
            case 2:
                Object objL3 = this.c.l(new com.oplus.systemui.plugins.shared.template.wrapper.impl.f(ra), continuation);
                return objL3 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL3 : Unit.a;
            case 3:
                Object objL4 = this.c.l(new com.oplus.systemui.plugins.shared.template.wrapper.impl.i(ra), continuation);
                return objL4 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL4 : Unit.a;
            case 4:
                Object objL5 = this.c.l(new com.oplus.systemui.plugins.shared.template.wrapper.impl.m(ra), continuation);
                return objL5 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL5 : Unit.a;
            default:
                Object objL6 = this.c.l(new com.oplus.systemui.plugins.shared.template.wrapper.impl.n(ra), continuation);
                return objL6 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL6 : Unit.a;
        }
    }
}
