package com.oplus.systemui.plugins.seedling.card.ui.viewmodel;

import com.oplus.systemui.plugins.seedling.engine.statemachineengine.AbstractC0825d;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class g implements com.oplus.systemui.plugins.seedling.engine.statemachineengine.f {
    @Override // com.oplus.systemui.plugins.seedling.engine.statemachineengine.f
    public final void a(AbstractC0825d curState, com.oplus.systemui.plugins.seedling.engine.statemachineengine.r arg) {
        Intrinsics.checkNotNullParameter(curState, "curState");
        Intrinsics.checkNotNullParameter(arg, "arg");
        if (Intrinsics.areEqual(curState.i, "CARD_STATE")) {
            com.oplus.systemui.plugins.common.util.o.d("Capsule", "CardContainerViewModel", "onStateDooBefore:" + arg.b.d, null, 8);
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.statemachineengine.f
    public final void b(AbstractC0825d curState, com.oplus.systemui.plugins.seedling.engine.statemachineengine.r arg) {
        Intrinsics.checkNotNullParameter(curState, "curState");
        Intrinsics.checkNotNullParameter(arg, "arg");
        if (Intrinsics.areEqual(curState.i, "CARD_STATE")) {
            com.oplus.systemui.plugins.common.util.o.d("Capsule", "CardContainerViewModel", "onStateDooAfter:" + arg.b.d, null, 8);
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.statemachineengine.f
    public final void c(AbstractC0825d curState, com.oplus.systemui.plugins.seedling.engine.statemachineengine.r arg) {
        Intrinsics.checkNotNullParameter(curState, "curState");
        Intrinsics.checkNotNullParameter(arg, "arg");
    }
}
