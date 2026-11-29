package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.content.Context;
import android.view.View;
import com.oplus.systemui.plugins.seedling.capsule.animation.C0800i;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardContainer;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardView;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0837k;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes2.dex */
public final class N extends J {
    public final Context l;
    public final AnimatorSceneType m;
    public boolean n;
    public boolean o;
    public com.oplus.systemui.plugins.seedling.common.transition.w p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.l = context;
        this.m = AnimatorSceneType.CARD_TO_APP_WITH_CAPSULE;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h c(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        com.oplus.systemui.plugins.seedling.card.ui.view.e eVar = this.j.g;
        CardContainer cardContainer = eVar != null ? eVar.getCardContainer() : null;
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(this.m.name(), true);
        if (cardContainer != null) {
            List<CardView> cardViews = cardContainer.getCardViews();
            if (!cardViews.isEmpty()) {
                com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVarK = new C0800i(this.l, false, false, new C0753c(this, seedlingContext, 3), 12).k();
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
                com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "CardToAppWithCapsuleSceneBuilder", " cardList size " + cardViews.size() + " currentCard = " + cardView2.getContentView() + " ");
                com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVarK2 = new com.heytap.log.appender.a(cardViews, cardView2, this.p).k();
                hVarK2.f(new M(cardContainer, this, seedlingContext, 0));
                hVar.t(hVarK2).R(hVarK);
            }
        }
        return hVar;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final AnimatorSceneType f() {
        return this.m;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final int k() {
        return 3;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.J, com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void m(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        com.oplus.systemui.plugins.seedling.capsule.n nVar = com.oplus.systemui.plugins.seedling.capsule.i.e.u(this.l).c;
        if (nVar != null) {
            nVar.u(false, false);
        }
        u(1.0f);
        v();
        com.oplus.systemui.plugins.seedling.common.transition.w wVar = this.p;
        if (wVar != null) {
            wVar.g.b();
        }
        super.m(seedlingContext, event, finish);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void n(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, v0 finish) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        com.oplus.systemui.plugins.seedling.capsule.n nVar = com.oplus.systemui.plugins.seedling.capsule.i.e.u(this.l).c;
        if (nVar != null) {
            nVar.t();
        }
        super.n(seedlingContext, event, finish);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void p(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        com.oplus.systemui.plugins.seedling.capsule.n nVar = com.oplus.systemui.plugins.seedling.capsule.i.e.u(this.l).c;
        if (nVar == null) {
            super.p(seedlingContext, event, finish);
            return;
        }
        AnimatorSceneType animatorSceneType = this.m;
        nVar.v(animatorSceneType);
        nVar.y(true, false);
        nVar.x();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        C0781q c0781q = new C0781q(booleanRef, booleanRef2, (v0) finish, 1);
        nVar.p(animatorSceneType.name(), new C0753c(4, booleanRef, c0781q));
        com.oplus.systemui.plugins.seedling.common.transition.r.j.t().h(new L(this, booleanRef2, c0781q, 0));
    }
}
