package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.content.Context;
import android.graphics.Rect;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.C0299jo;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainer;
import com.oplus.systemui.plugins.seedling.card.animation.C0819i;
import com.oplus.systemui.plugins.seedling.card.animation.C0820j;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardContainer;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardView;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.C0822a;
import com.oplus.systemui.plugins.seedling.plugin.process.StatusBarAnimationType;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0829c;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0832f;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0841o;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.animatorscenes.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0785t extends J {
    public final Context l;
    public final boolean m;
    public boolean n;
    public final AnimatorSceneType o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0785t(Context context, boolean z) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.l = context;
        this.m = z;
        this.o = AnimatorSceneType.CAPSULE_TO_CARD;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h c(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event) {
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h cardScene;
        int i = 0;
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        com.oplus.systemui.plugins.seedling.card.window.i iVar = this.j;
        com.oplus.systemui.plugins.seedling.card.ui.view.e eVar = iVar.g;
        com.oplus.systemui.plugins.seedling.capsule.animation.N n = null;
        CardContainer cardContainer = eVar != null ? eVar.getCardContainer() : null;
        boolean z = !this.n;
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h capsuleScene = new com.oplus.systemui.plugins.seedling.capsule.animation.A(this.l, false, this.m, z, null, z, 16).k();
        capsuleScene.f(new C0299jo(1, seedlingContext, this));
        if (cardContainer == null) {
            return capsuleScene;
        }
        List<CardView> cardViews = cardContainer.getCardViews();
        float alpha = cardContainer.getAlpha();
        int size = cardViews.size();
        com.oplus.systemui.plugins.seedling.card.ui.view.e eVar2 = iVar.g;
        Integer numValueOf = eVar2 != null ? Integer.valueOf(eVar2.getVisibility()) : null;
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CapsuleToCardSceneBuilder", " cardContainer alpha = " + alpha + " size = " + size + "  root visibility " + numValueOf + ", isInterrupted: " + this.m + ", isToggleMode:" + this.n, null, 8);
        cardContainer.setAlpha(1.0f);
        if (this.n) {
            cardScene = new C0820j(cardViews, cardContainer).k();
            cardScene.f(new r(cardViews, 0));
        } else {
            cardScene = new com.oplus.systemui.plugins.seedling.card.animation.l(cardViews, cardContainer, !com.oplus.systemui.plugins.common.util.a.a() ? new C0819i() : null, 4).k();
            cardScene.f(new C0784s(i, cardViews));
        }
        boolean z2 = this.n;
        AnimatorSceneType animatorSceneType = this.o;
        if (!z2) {
            com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(animatorSceneType.name(), true);
            hVar.t(capsuleScene).R(cardScene);
            return hVar;
        }
        com.oplus.systemui.plugins.seedling.capsule.n nVar = com.oplus.systemui.plugins.seedling.capsule.i.e.u(this.l).c;
        CapsuleContainer container = nVar != null ? nVar.l() : null;
        String sceneName = animatorSceneType.name();
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        Intrinsics.checkNotNullParameter(capsuleScene, "capsuleScene");
        Intrinsics.checkNotNullParameter(cardScene, "cardScene");
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar2 = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(sceneName, true);
        if (container != null) {
            Intrinsics.checkNotNullParameter(container, "container");
            n = new com.oplus.systemui.plugins.seedling.capsule.animation.N(container, hVar2.b, new com.oplus.systemui.plugins.seedling.capsule.animation.K(StatusBarAnimationType.SHRINK_IN, new long[]{300, 500}, 800L, 0L), false, 0);
        }
        com.heytap.log.collect.auto.d dVarT = hVar2.t(capsuleScene);
        dVarT.R(cardScene);
        dVarT.U(n);
        return hVar2;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final AnimatorSceneType f() {
        return this.o;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final int j() {
        return 2;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final int k() {
        return 3;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final long l() {
        return 300L;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void n(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, v0 finish) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        boolean zR = r(seedlingContext.g);
        com.oplus.systemui.plugins.seedling.capsule.n nVar = com.oplus.systemui.plugins.seedling.capsule.i.e.u(this.l).c;
        if (nVar != null) {
            if (!zR) {
                nVar.y(false, false);
            }
            C0822a c0822a = seedlingContext.g;
            if (!(c0822a instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.y) && (!(c0822a instanceof C0829c) || !((C0829c) c0822a).e.k)) {
                nVar.t();
            }
            nVar.u(true, zR);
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
            nVar.y(false, false);
            nVar.u(false, false);
        }
        super.o(seedlingContext, event, finish);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void p(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        boolean z;
        CardContainer cardContainer;
        com.oplus.systemui.plugins.seedling.capsule.n nVar;
        CapsuleContainer container;
        AnimatorSceneType animatorSceneType;
        CardContainer cardContainer2;
        List<CardView> cardViews;
        int i = 0;
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        com.oplus.systemui.plugins.seedling.card.window.i iVar = this.j;
        com.oplus.systemui.plugins.seedling.card.ui.view.e eVar = iVar.g;
        if (eVar == null || (cardContainer2 = eVar.getCardContainer()) == null || (cardViews = cardContainer2.getCardViews()) == null) {
            z = true;
        } else {
            if (!cardViews.isEmpty()) {
                Iterator<T> it = cardViews.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((CardView) it.next()).getAnimatorState() == null) {
                            z = true;
                        }
                    }
                }
            }
            z = false;
        }
        com.oplus.systemui.plugins.seedling.statemachine.fluid.x xVarH = event.h();
        com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o oVar = xVarH instanceof com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o ? (com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) xVarH : null;
        boolean z2 = oVar != null && oVar.k && !z && ((animatorSceneType = seedlingContext.k) == AnimatorSceneType.CARD_TO_CAPSULE_BY_INTERRUPT || animatorSceneType == AnimatorSceneType.CARD_TO_CAPSULE);
        this.n = z2;
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CapsuleToCardSceneBuilder", "onPreAnimation isInterrupted: " + this.m + ", last: " + seedlingContext.k + ", isToggleMode: " + z2 + ", " + event.h(), null, 8);
        boolean z3 = event instanceof C0832f;
        com.heytap.log.core.bean.c cVar = com.oplus.systemui.plugins.seedling.capsule.i.e;
        Context context = this.l;
        if (z3 && (nVar = cVar.u(context).c) != null && (container = nVar.l()) != null) {
            boolean z4 = com.oplus.systemui.plugins.seedling.capsule.j.a;
            Intrinsics.checkNotNullParameter(container, "container");
            if (com.oplus.systemui.plugins.seedling.capsule.j.a) {
                int left = container.getLeft();
                int top = container.getTop();
                int measuredWidth = container.getMeasuredWidth();
                int measuredHeight = container.getMeasuredHeight();
                if (measuredWidth <= 0 || measuredHeight <= 0) {
                    com.oplus.systemui.plugins.common.util.o.B("Capsule", "CapsuleHotAreaHelper", AbstractC0517rj.g(measuredWidth, measuredHeight, "saveFromView: invalid size width=", " height="), 8);
                } else {
                    Rect rect = new Rect(left, top, measuredWidth + left, measuredHeight + top);
                    com.oplus.systemui.plugins.seedling.capsule.j.b = rect;
                    com.oplus.systemui.plugins.common.util.o.t("Capsule", "CapsuleHotAreaHelper", "saveFromView: hotArea=" + rect);
                }
            }
        }
        com.oplus.systemui.plugins.seedling.capsule.n nVar2 = cVar.u(context).c;
        if (nVar2 != null) {
            nVar2.v(this.o);
        }
        com.oplus.systemui.plugins.seedling.card.window.d dVar = iVar.l;
        if (dVar != null) {
            dVar.m();
            iVar.c();
            dVar.j(new C0781q(this, dVar, (v0) finish, i));
        } else {
            i = 1;
        }
        com.oplus.systemui.plugins.seedling.card.ui.view.e eVar2 = iVar.g;
        if (eVar2 != null && (cardContainer = eVar2.getCardContainer()) != null) {
            cardContainer.setOverScrollEnable(true);
        }
        if (i != 0) {
            super.p(seedlingContext, event, finish);
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final boolean r(C0822a c0822a) {
        if (((c0822a instanceof C0829c) && ((C0829c) c0822a).e.k) || (c0822a instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.t) || (c0822a instanceof C0841o) || (c0822a instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.u)) {
            return true;
        }
        return AbstractC0751b.a() && (c0822a instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.y);
    }
}
