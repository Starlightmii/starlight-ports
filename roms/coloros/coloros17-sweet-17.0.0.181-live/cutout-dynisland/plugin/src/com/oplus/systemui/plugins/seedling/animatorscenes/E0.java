package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.content.Context;
import com.oplus.systemui.plugins.r8.C0555t1;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardContainer;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardView;
import com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class E0 extends C0 {
    public final AnimatorSceneType i;
    public final com.oplus.systemui.plugins.seedling.card.window.i j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E0(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = AnimatorSceneType.SMALL_DISAPPEAR_AND_CARD_SHRINK_FADEOUT_BY_INTERRUPT;
        this.j = com.oplus.systemui.plugins.seedling.card.window.i.o.s(context, null);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h c(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event) {
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVarK;
        CardContainer cardContainer;
        com.oplus.systemui.plugins.seedling.card.ui.model.n nVar;
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(this.i.name(), true);
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVarK2 = null;
        com.oplus.systemui.plugins.seedling.card.ui.viewmodel.q qVarY = event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.y ? ((com.oplus.systemui.plugins.seedling.statemachine.fluid.y) event).e.y() : null;
        com.oplus.systemui.plugins.seedling.card.window.i iVar = this.j;
        com.oplus.systemui.plugins.seedling.card.ui.view.e eVar = iVar.g;
        InstantContainer instantContainer = eVar != null ? eVar.getInstantContainer() : null;
        if (instantContainer == null || !instantContainer.isAttachedToWindow()) {
            hVarK = null;
        } else {
            hVarK = new C0555t1(2, qVarY != null ? qVarY.i.e : null, (qVarY == null || (nVar = qVarY.i.e) == null) ? null : nVar.c).k();
        }
        com.oplus.systemui.plugins.seedling.card.ui.view.e eVar2 = iVar.g;
        if (eVar2 != null && (cardContainer = eVar2.getCardContainer()) != null && cardContainer.isAttachedToWindow()) {
            hVarK2 = new com.oplus.systemui.plugins.seedling.card.animation.m((List) cardContainer.getCardViews(), cardContainer, true, true).k();
        }
        if (hVarK != null) {
            hVar.t(hVarK).U(hVarK2);
            return hVar;
        }
        if (hVarK2 != null) {
            hVar.t(hVarK2);
        }
        return hVar;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final AnimatorSceneType f() {
        return this.i;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final int k() {
        return 6;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void m(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        CardContainer cardContainer;
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        com.oplus.systemui.plugins.seedling.card.window.i iVar = this.j;
        com.oplus.systemui.plugins.seedling.card.ui.view.e eVar = iVar.g;
        CardContainer cardContainer2 = eVar != null ? eVar.getCardContainer() : null;
        if (cardContainer2 != null) {
            cardContainer2.setAlpha(1.0f);
            for (CardView cardView : cardContainer2.getCardViews()) {
                cardView.k();
                cardView.setAlpha(1.0f);
            }
        }
        com.oplus.systemui.plugins.seedling.card.ui.view.e eVar2 = iVar.g;
        if (eVar2 != null && (cardContainer = eVar2.getCardContainer()) != null) {
            cardContainer.setVisibility(8);
        }
        super.m(seedlingContext, event, finish);
    }
}
