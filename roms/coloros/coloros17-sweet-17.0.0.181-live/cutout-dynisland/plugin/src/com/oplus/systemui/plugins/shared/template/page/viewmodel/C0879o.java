package com.oplus.systemui.plugins.shared.template.page.viewmodel;

import com.oplus.systemui.plugins.r8.Qa;
import com.oplus.systemui.plugins.r8.Ra;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.page.viewmodel.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0879o implements Qa {
    public final /* synthetic */ int b;
    public final /* synthetic */ kotlinx.coroutines.flow.p c;
    public final /* synthetic */ v d;

    public /* synthetic */ C0879o(kotlinx.coroutines.flow.p pVar, v vVar, int i) {
        this.b = i;
        this.c = pVar;
        this.d = vVar;
    }

    @Override // com.oplus.systemui.plugins.r8.Qa
    public final Object l(Ra ra, Continuation continuation) {
        switch (this.b) {
            case 0:
                Object objL = this.c.l(new C0878n(ra, this.d), continuation);
                return objL == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL : Unit.a;
            default:
                Object objL2 = this.c.l(new C0880p(ra, this.d), continuation);
                return objL2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL2 : Unit.a;
        }
    }
}
