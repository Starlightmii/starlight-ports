package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.content.Context;
import android.view.View;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardContainer;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardView;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0837k;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class K extends J {
    public final AnimatorSceneType l;
    public com.oplus.systemui.plugins.seedling.common.transition.w m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.l = AnimatorSceneType.CARD_TO_APP;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h c(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        com.oplus.systemui.plugins.seedling.card.ui.view.e eVar = this.j.g;
        CardContainer cardContainer = eVar != null ? eVar.getCardContainer() : null;
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(this.l.name(), true);
        if (cardContainer != null) {
            List<CardView> cardViews = cardContainer.getCardViews();
            if (!cardViews.isEmpty()) {
                int i = 0;
                CardView cardView = cardViews.get(0);
                if (event instanceof C0837k) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : cardViews) {
                        View contentView = ((CardView) obj).getContentView();
                        com.oplus.systemui.plugins.seedling.card.ui.model.o oVarT = ((C0837k) event).e.t();
                        if (Intrinsics.areEqual(contentView, oVarT != null ? oVarT.c : null)) {
                            arrayList.add(obj);
                        }
                    }
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj2 = arrayList.get(i);
                        i++;
                        cardView = (CardView) obj2;
                    }
                }
                CardView cardView2 = cardView;
                com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "CardToAppSceneBuilder", " cardList size " + cardViews.size() + " currentCard = " + cardView2.getContentView() + " ");
                com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVarK = new com.heytap.log.appender.a(cardViews, cardView2, this.m).k();
                hVarK.f(new E(cardContainer, 3));
                hVar.t(hVarK);
            }
        }
        return hVar;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final AnimatorSceneType f() {
        return this.l;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final int k() {
        return 2;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.J, com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void m(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        u(1.0f);
        v();
        com.oplus.systemui.plugins.seedling.common.transition.w wVar = this.m;
        if (wVar != null) {
            wVar.g.b();
        }
        super.m(seedlingContext, event, finish);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void p(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        com.oplus.systemui.plugins.seedling.common.transition.r.j.t().h(new com.oplus.systemui.livealert.seedling.origin.z(3, this, (v0) finish));
    }
}
