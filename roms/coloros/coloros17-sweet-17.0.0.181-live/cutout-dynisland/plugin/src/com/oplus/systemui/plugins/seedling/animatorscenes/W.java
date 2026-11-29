package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.content.Context;
import android.view.View;
import com.oplus.systemui.plugins.r8.C0299jo;
import com.oplus.systemui.plugins.r8.F2;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardContainer;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardView;
import com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.C0822a;
import com.oplus.systemui.plugins.seedling.plugin.process.StatusBarAnimationType;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class W extends J {
    public final AnimatorSceneType l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.l = AnimatorSceneType.CARD_TO_SMALL_INSTANT_CARD;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h c(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        com.oplus.systemui.plugins.seedling.card.window.i iVar = this.j;
        com.oplus.systemui.plugins.seedling.card.ui.view.e eVar = iVar.g;
        CardContainer cardContainer = eVar != null ? eVar.getCardContainer() : null;
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardToSmallInstantCard", "createAnimationScene cardContainer alpha " + (cardContainer != null ? Float.valueOf(cardContainer.getAlpha()) : null) + " ", null, 8);
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(this.l.name(), true);
        if (event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.z) {
            if (AbstractC0751b.a() && ((com.oplus.systemui.plugins.seedling.statemachine.fluid.z) event).e.k()) {
                com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardToSmallInstantCard", "panel is expand, no animator", null, 8);
                return hVar;
            }
            if (cardContainer != null) {
                List<CardView> cardViews = cardContainer.getCardViews();
                com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardToSmallInstantCard", com.heytap.log.a.e(cardViews.size(), " cardList size ", " "), null, 8);
                com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVarK = new com.oplus.systemui.plugins.seedling.card.animation.m((List) cardViews, cardContainer, (boolean) (0 == true ? 1 : 0), 28).k();
                hVarK.f(new U(1));
                com.oplus.systemui.plugins.seedling.card.ui.view.e eVar2 = iVar.g;
                InstantContainer instantContainer = eVar2 != null ? eVar2.getInstantContainer() : null;
                if (instantContainer != null) {
                    hVarK.f(new C0299jo(2, event, instantContainer));
                    long[] jArr = {300, 600};
                    View instantView = instantContainer.getInstantView();
                    hVar.t(hVarK).R(new R0(instantContainer, hVar.b, new P0(StatusBarAnimationType.EXPAND_OUT, jArr, F2.V(jArr)), com.oplus.systemui.plugins.seedling.statemachine.event.b.b(), instantView != null ? instantView.getMeasuredWidth() : 0, ((com.oplus.systemui.plugins.seedling.statemachine.fluid.z) event).e.i()));
                }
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
        return 4;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final int k() {
        return 6;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final long l() {
        return 250L;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.J, com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void m(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        CardContainer cardContainer;
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        if (!r(seedlingContext.g)) {
            u(1.0f);
            com.oplus.systemui.plugins.seedling.card.ui.view.e eVar = this.j.g;
            if (eVar != null && (cardContainer = eVar.getCardContainer()) != null) {
                cardContainer.setVisibility(8);
            }
        }
        super.m(seedlingContext, event, finish);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void p(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        if (event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.z) {
            com.oplus.systemui.plugins.seedling.statemachine.fluid.z zVar = (com.oplus.systemui.plugins.seedling.statemachine.fluid.z) event;
            com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "CardToSmallInstantCard", "onPreAnimation animatorSceneType:" + this.l + " , eventData.uiState:" + zVar.e.i());
            com.oplus.systemui.plugins.seedling.card.window.i iVar = this.j;
            com.oplus.systemui.plugins.seedling.card.window.f fVar = iVar.h;
            if (fVar != null) {
                com.oplus.systemui.plugins.seedling.card.window.f.o(fVar, zVar.e.i(), 6);
                fVar.r.setVisibility(0);
                fVar.m();
                iVar.i(false);
                fVar.k(new C0755d((v0) finish, 14));
                return;
            }
        }
        super.p(seedlingContext, event, finish);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final boolean r(C0822a c0822a) {
        return AbstractC0751b.a() && (c0822a instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.y);
    }
}
