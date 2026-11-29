package com.oplus.systemui.plugins.seedling.capsule.data.repo;

import com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.z;
import com.oplus.systemui.plugins.seedling.card.ui.viewmodel.o;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.AbstractC0825d;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.C0822a;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.r;
import com.oplus.systemui.plugins.seedling.statemachine.i;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class f implements com.oplus.systemui.plugins.seedling.engine.statemachineengine.f {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.statemachineengine.f
    public final void a(AbstractC0825d curState, r arg) {
        switch (this.a) {
            case 0:
                Intrinsics.checkNotNullParameter(curState, "curState");
                Intrinsics.checkNotNullParameter(arg, "arg");
                break;
            case 1:
                Intrinsics.checkNotNullParameter(curState, "curState");
                Intrinsics.checkNotNullParameter(arg, "arg");
                break;
            default:
                Intrinsics.checkNotNullParameter(curState, "curState");
                Intrinsics.checkNotNullParameter(arg, "arg");
                if (Intrinsics.areEqual(curState.i, "INSTANT_CARD_STATE")) {
                    C0822a c0822a = arg.b;
                    o oVar = (o) this.b;
                    com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "CardRootViewModel", "onStateDooBefore:" + c0822a.d + ", needStroke: " + oVar.m);
                    oVar.d.m(oVar.m);
                }
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.statemachineengine.f
    public final void b(AbstractC0825d curState, r arg) {
        switch (this.a) {
            case 0:
                Intrinsics.checkNotNullParameter(curState, "curState");
                Intrinsics.checkNotNullParameter(arg, "arg");
                h.a((h) this.b, curState);
                break;
            case 1:
                Intrinsics.checkNotNullParameter(curState, "curState");
                Intrinsics.checkNotNullParameter(arg, "arg");
                if (Intrinsics.areEqual(curState.i, "CAPSULE_STATE") && Intrinsics.areEqual(arg.b.d, "EVENT_DATA_CAPSULE")) {
                    z zVar = (z) this.b;
                    zVar.getClass();
                    if (Intrinsics.areEqual(i.b(), "CAPSULE_STATE")) {
                        zVar.s.u();
                    }
                    z.K(zVar);
                    break;
                }
                break;
            default:
                Intrinsics.checkNotNullParameter(curState, "curState");
                Intrinsics.checkNotNullParameter(arg, "arg");
                if (Intrinsics.areEqual(curState.i, "INSTANT_CARD_STATE")) {
                    com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "CardRootViewModel", "onStateDooAfter:" + arg.b.d);
                }
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.statemachineengine.f
    public final void c(AbstractC0825d curState, r arg) {
        switch (this.a) {
            case 0:
                Intrinsics.checkNotNullParameter(curState, "curState");
                Intrinsics.checkNotNullParameter(arg, "arg");
                break;
            case 1:
                Intrinsics.checkNotNullParameter(curState, "curState");
                Intrinsics.checkNotNullParameter(arg, "arg");
                break;
            default:
                Intrinsics.checkNotNullParameter(curState, "curState");
                Intrinsics.checkNotNullParameter(arg, "arg");
                break;
        }
    }
}
