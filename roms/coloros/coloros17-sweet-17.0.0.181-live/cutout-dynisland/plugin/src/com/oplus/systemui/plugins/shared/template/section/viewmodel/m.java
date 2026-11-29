package com.oplus.systemui.plugins.shared.template.section.viewmodel;

import com.oplus.systemui.plugins.r8.Lm;
import com.oplus.systemui.plugins.r8.Qa;
import com.oplus.systemui.plugins.r8.Ra;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: loaded from: classes.dex */
public final class m implements Qa {
    public final /* synthetic */ int b;
    public final /* synthetic */ Lm c;

    public /* synthetic */ m(Lm lm, int i) {
        this.b = i;
        this.c = lm;
    }

    @Override // com.oplus.systemui.plugins.r8.Qa
    public final Object l(Ra ra, Continuation continuation) {
        switch (this.b) {
            case 0:
                Object objL = this.c.l(new l(ra), continuation);
                return objL == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL : Unit.a;
            case 1:
                Object objL2 = this.c.l(new n(ra), continuation);
                return objL2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL2 : Unit.a;
            default:
                Object objL3 = this.c.l(new o(ra), continuation);
                return objL3 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL3 : Unit.a;
        }
    }
}
