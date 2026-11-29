package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.content.Context;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainer;
import com.oplus.systemui.plugins.seedling.card.animation.C0821k;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardContainer;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardView;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.C0822a;
import com.oplus.systemui.plugins.seedling.plugin.process.StatusBarAnimationType;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0829c;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0832f;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0833g;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class P extends J {
    public final Context l;
    public final AnimatorSceneType m;
    public boolean n;
    public boolean o;
    public boolean p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.l = context;
        this.m = AnimatorSceneType.CARD_TO_CAPSULE_BY_INTERRUPT;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h c(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event) {
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h cardScene;
        boolean z = false;
        int i = 1;
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        com.oplus.systemui.plugins.seedling.card.ui.view.e eVar = this.j.g;
        com.oplus.systemui.plugins.seedling.capsule.animation.N n = null;
        CardContainer cardContainer = eVar != null ? eVar.getCardContainer() : null;
        boolean z2 = this.n;
        Context context = this.l;
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h capsuleScene = z2 ? new com.heytap.log.collect.auto.d(context, new O(this, seedlingContext, 0)).k() : new com.heytap.log.collect.auto.d(context, (Function0) new O(this, seedlingContext, 1)).k();
        if (cardContainer == null) {
            return capsuleScene;
        }
        List<CardView> cardViews = cardContainer.getCardViews();
        ArrayList arrayList = new ArrayList();
        for (Object obj : cardViews) {
            if (((CardView) obj).getScaleX() > 0.0f) {
                arrayList.add(obj);
            }
        }
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardToCapsuleByInterruptSceneBuilder", " cardList " + arrayList.size() + " toggle=" + this.n, null, 8);
        if (this.n) {
            cardScene = new com.oplus.systemui.plugins.seedling.card.animation.m(arrayList, cardContainer, z, 20).k();
            cardScene.f(new M((J) this, cardContainer, seedlingContext, i));
        } else {
            cardScene = new C0821k(arrayList, cardContainer).k();
            cardScene.f(new M((J) this, cardContainer, seedlingContext, i));
        }
        boolean z3 = this.n;
        AnimatorSceneType animatorSceneType = this.m;
        if (!z3) {
            com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(animatorSceneType.name(), true);
            hVar.t(cardScene).R(capsuleScene);
            return hVar;
        }
        com.oplus.systemui.plugins.seedling.capsule.n nVar = com.oplus.systemui.plugins.seedling.capsule.i.e.u(context).c;
        CapsuleContainer container = nVar != null ? nVar.l() : null;
        String sceneName = animatorSceneType.name();
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        Intrinsics.checkNotNullParameter(capsuleScene, "capsuleScene");
        Intrinsics.checkNotNullParameter(cardScene, "cardScene");
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar2 = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(sceneName, true);
        if (container != null) {
            boolean zB = com.oplus.systemui.plugins.seedling.statemachine.event.b.b();
            Intrinsics.checkNotNullParameter(container, "container");
            n = new com.oplus.systemui.plugins.seedling.capsule.animation.N(container, hVar2.b, new com.oplus.systemui.plugins.seedling.capsule.animation.K(StatusBarAnimationType.EXPAND_OUT, new long[]{200, 400}, 600L, 0L), zB, 0);
        }
        com.heytap.log.collect.auto.d dVarT = hVar2.t(capsuleScene);
        dVarT.R(cardScene);
        dVarT.U(n);
        return hVar2;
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
        if (AbstractC0751b.a() && (seedlingContext.g instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.y)) {
            super.m(seedlingContext, event, finish);
        } else {
            if (seedlingContext.g instanceof C0832f) {
                super.m(seedlingContext, event, finish);
                return;
            }
            u(1.0f);
            v();
            super.m(seedlingContext, event, finish);
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void n(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, v0 finish) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        boolean zR = r(seedlingContext.g);
        com.oplus.systemui.plugins.seedling.capsule.n nVar = com.oplus.systemui.plugins.seedling.capsule.i.e.u(this.l).c;
        if (nVar != null) {
            nVar.u(true, zR);
            if (!zR) {
                nVar.l().o();
            }
        }
        super.n(seedlingContext, event, finish);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void o(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, v0 finish) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        com.oplus.systemui.plugins.seedling.capsule.n nVar = com.oplus.systemui.plugins.seedling.capsule.i.e.u(this.l).c;
        if (nVar != null) {
            nVar.u(false, false);
        }
        super.o(seedlingContext, event, finish);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void p(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        com.oplus.systemui.plugins.seedling.statemachine.fluid.x xVarH = event.h();
        com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o oVar = xVarH instanceof com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o ? (com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) xVarH : null;
        this.n = oVar != null && oVar.k && seedlingContext.k == AnimatorSceneType.CAPSULE_TO_CARD;
        this.o = false;
        this.p = false;
        com.oplus.systemui.plugins.seedling.capsule.n nVar = com.oplus.systemui.plugins.seedling.capsule.i.e.u(this.l).c;
        if (nVar == null) {
            super.p(seedlingContext, event, finish);
            return;
        }
        this.j.i(false);
        AnimatorSceneType animatorSceneType = this.m;
        nVar.v(animatorSceneType);
        nVar.y(true, false);
        nVar.l().setAlpha(1.0f);
        nVar.p(animatorSceneType.name(), finish);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final boolean r(C0822a c0822a) {
        if ((c0822a instanceof C0829c) || (c0822a instanceof C0832f) || (c0822a instanceof C0833g)) {
            return true;
        }
        if (AbstractC0751b.a()) {
            return (c0822a instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.y) || (c0822a instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.N);
        }
        return false;
    }

    public final void x(com.oplus.systemui.plugins.seedling.statemachine.event.b bVar) {
        if (this.o && this.p) {
            bVar.f(this.m);
        }
    }
}
