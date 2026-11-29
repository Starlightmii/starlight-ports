package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.content.Context;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardContainer;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardView;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class C extends J {
    public final AnimatorSceneType l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.l = AnimatorSceneType.CARD_APPEAR;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h c(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(this.l.name(), true);
        com.oplus.systemui.plugins.seedling.card.ui.view.e eVar = this.j.g;
        CardContainer cardContainer = eVar != null ? eVar.getCardContainer() : null;
        if (cardContainer != null) {
            List<CardView> cardViews = cardContainer.getCardViews();
            com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "CardAppearSceneBuilder", " cardContainer alpha = " + cardContainer.getAlpha() + " size = " + cardViews.size() + " ");
            cardContainer.setAlpha(1.0f);
            com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVarK = new com.oplus.systemui.plugins.seedling.card.animation.l(cardViews, cardContainer, null, 12).k();
            hVarK.f(new r(cardViews, 2));
            hVar.t(hVarK);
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
        return 2;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final long l() {
        return 300L;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void p(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        com.oplus.systemui.plugins.seedling.card.window.i iVar = this.j;
        com.oplus.systemui.plugins.seedling.card.window.d dVar = iVar.l;
        if (dVar == null) {
            super.p(seedlingContext, event, finish);
            return;
        }
        dVar.m();
        iVar.c();
        dVar.j(finish);
    }
}
