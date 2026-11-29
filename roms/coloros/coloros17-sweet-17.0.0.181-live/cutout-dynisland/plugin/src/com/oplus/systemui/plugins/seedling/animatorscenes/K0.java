package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.content.Context;
import com.oplus.systemui.plugins.livealert.lib.ViewStatus;
import com.oplus.systemui.plugins.r8.F2;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardContainer;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardView;
import com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.C0822a;
import com.oplus.systemui.plugins.seedling.plugin.process.StatusBarAnimationType;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0838l;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class K0 extends J {
    public final AnimatorSceneType l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K0(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.l = AnimatorSceneType.SMALL_INSTANT_CARD_TO_CARD;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h c(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(this.l.name(), true);
        com.oplus.systemui.plugins.seedling.card.window.i iVar = this.j;
        com.oplus.systemui.plugins.seedling.card.ui.view.e eVar = iVar.g;
        CardContainer cardContainer = eVar != null ? eVar.getCardContainer() : null;
        if (cardContainer != null) {
            List<CardView> cardViews = cardContainer.getCardViews();
            com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "SmallInstantCardToCard", com.heytap.log.a.e(cardViews.size(), " cardList size ", " "), null, 8);
            cardContainer.setAlpha(1.0f);
            com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVarK = new com.oplus.systemui.plugins.seedling.card.animation.l(cardViews, cardContainer, null, 8).k();
            hVarK.f(new r(cardViews, 4));
            com.oplus.systemui.plugins.seedling.card.ui.view.e eVar2 = iVar.g;
            InstantContainer instantContainer = eVar2 != null ? eVar2.getInstantContainer() : null;
            if (instantContainer != null) {
                com.oplus.systemui.plugins.seedling.card.ui.model.n uiState = instantContainer.getUiState();
                if (uiState != null) {
                    com.oplus.systemui.plugins.seedling.card.data.repo.d dVar = uiState.e;
                    com.oplus.systemui.plugins.seedling.card.ui.model.n uiState2 = instantContainer.getUiState();
                    dVar.e(uiState2 != null ? uiState2.c : null, ViewStatus.c);
                }
                long[] jArr = {300, 600};
                hVar.t(hVarK).R(new R0(instantContainer, hVar.b, new P0(StatusBarAnimationType.SHRINK_IN, jArr, F2.V(jArr)), com.oplus.systemui.plugins.seedling.statemachine.event.b.b(), 0, null));
            }
        }
        return hVar;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final AnimatorSceneType f() {
        return this.l;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final int j() {
        return 2;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final int k() {
        return 6;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final long l() {
        return 300L;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.J, com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void m(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        com.oplus.systemui.plugins.seedling.card.window.f fVar;
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        if (!r(seedlingContext.g) && (fVar = this.j.h) != null) {
            InstantContainer instantContainer = fVar.r;
            if (instantContainer != null) {
                instantContainer.o();
            }
            fVar.j();
            com.oplus.systemui.plugins.common.util.o.B("CapsuleCard", "SmallInstantCardToCard", "onAfterAnimation, remove view. ", 8);
        }
        super.m(seedlingContext, event, finish);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void p(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        com.oplus.systemui.plugins.seedling.card.window.i iVar;
        com.oplus.systemui.plugins.seedling.card.window.d dVar;
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        if ((!(event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.z) && !(event instanceof C0838l)) || (dVar = (iVar = this.j).l) == null) {
            super.p(seedlingContext, event, finish);
            return;
        }
        dVar.m();
        iVar.c();
        dVar.j(new C0755d((v0) finish, 25));
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final boolean r(C0822a c0822a) {
        return AbstractC0751b.a() && (c0822a instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.y);
    }
}
