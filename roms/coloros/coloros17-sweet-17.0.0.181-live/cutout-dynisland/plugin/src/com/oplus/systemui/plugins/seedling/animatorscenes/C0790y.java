package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.content.Context;
import android.view.View;
import com.oplus.systemui.plugins.r8.F2;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainer;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleView;
import com.oplus.systemui.plugins.seedling.card.animation.C0817g;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardContainer;
import com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.C0822a;
import com.oplus.systemui.plugins.seedling.plugin.process.StatusBarAnimationType;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.animatorscenes.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0790y extends C0 {
    public final Context i;
    public final AnimatorSceneType j;
    public final com.oplus.systemui.plugins.seedling.card.window.i k;
    public com.oplus.systemui.livealert.classic.source.d l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0790y(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = context;
        this.j = AnimatorSceneType.CAPSULE_TO_SMALL_INSTANT_CARD_WITH_BLANK;
        this.k = com.oplus.systemui.plugins.seedling.card.window.i.o.s(context, null);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0127  */
    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h c(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event) {
        long j;
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVarK;
        long j2;
        View view;
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        if (!(event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.z)) {
            return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
        }
        if (AbstractC0751b.a() && ((com.oplus.systemui.plugins.seedling.statemachine.fluid.z) event).e.k()) {
            com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CapsuleToSmallInstantCardWithBlank", "panel is expand, no animator", null, 8);
            return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
        }
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CapsuleToSmallInstantCardWithBlank", "createAnimationScene animatorSceneType " + this.j + " ", null, 8);
        com.oplus.systemui.plugins.seedling.card.window.f fVar = this.k.h;
        InstantContainer instantContainer = fVar != null ? fVar.r : null;
        View instantView = instantContainer != null ? instantContainer.getInstantView() : null;
        if (instantView != null) {
            com.oplus.systemui.plugins.seedling.statemachine.fluid.z zVar = (com.oplus.systemui.plugins.seedling.statemachine.fluid.z) event;
            if (zVar.e.i() != null) {
                com.heytap.log.core.bean.c cVar = com.oplus.systemui.plugins.seedling.capsule.i.e;
                Context context = this.i;
                com.oplus.systemui.plugins.seedling.capsule.n nVar = cVar.u(context).c;
                CapsuleContainer capsuleContainerL = nVar != null ? nVar.l() : null;
                CapsuleView capsuleViewF = capsuleContainerL != null ? capsuleContainerL.f(capsuleContainerL.l) : null;
                boolean zJ = capsuleContainerL != null ? capsuleContainerL.j() : false;
                com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVarK2 = new com.heytap.log.nx.obus.a(context, 2).k();
                hVarK2.f(new com.oplus.systemui.plugins.r8.X(3, instantView));
                com.oplus.systemui.plugins.seedling.statemachine.fluid.C c = zVar.e;
                if (zJ) {
                    com.oplus.systemui.plugins.seedling.card.ui.model.n nVarI = c.i();
                    hVarK = nVarI != null ? new com.oplus.systemui.plugins.seedling.card.animation.E(instantContainer, nVarI, nVarI.c, 2, 100L).k() : new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
                    j = 300;
                } else {
                    j = 300;
                    com.oplus.systemui.plugins.seedling.card.ui.model.n nVarI2 = c.i();
                    Intrinsics.checkNotNull(nVarI2);
                    com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVarK3 = new C0817g(instantContainer, nVarI2, instantView).k();
                    hVarK3.f(new C0789x(instantView, this, capsuleContainerL, capsuleViewF, 0));
                    hVarK = hVarK3;
                }
                com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h("CapsuleToSmallInstantCardWithBlank", true);
                com.oplus.systemui.plugins.seedling.card.ui.model.n nVarI3 = c.i();
                if (nVarI3 == null || (view = nVarI3.c) == null) {
                    j2 = 350;
                } else {
                    com.oplus.systemui.plugins.seedling.card.data.repo.d dVar = nVarI3.e;
                    Intrinsics.checkNotNullParameter(view, "view");
                    com.oplus.systemui.plugins.livealert.lib.h hVarF = dVar.a.F(view);
                    if ((hVarF instanceof com.oplus.systemui.plugins.livealert.lib.f ? ((com.oplus.systemui.plugins.livealert.lib.f) hVarF).j("getAnimatorFromWhite") : null) != null) {
                        j2 = 250;
                    } else {
                        j2 = 350;
                    }
                }
                if (zJ) {
                    long[] jArr = {100, j2, j};
                    R0 r0 = new R0(instantContainer, hVar.b, new P0(StatusBarAnimationType.SHRINK_IN_EXPAND_OUT, jArr, F2.V(jArr)), com.oplus.systemui.plugins.seedling.statemachine.event.b.b(), instantView.getMeasuredWidth(), c.i());
                    com.heytap.log.collect.auto.d dVarT = hVar.t(hVarK2);
                    dVarT.R(r0);
                    dVarT.R(hVarK);
                    return hVar;
                }
                long[] jArr2 = {200, j2, j};
                R0 r1 = new R0(instantContainer, hVar.b, new P0(StatusBarAnimationType.SHRINK_IN_EXPAND_OUT, jArr2, F2.V(jArr2)), com.oplus.systemui.plugins.seedling.statemachine.event.b.b(), instantView.getMeasuredWidth(), c.i());
                com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar2 = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h("CapsuleToSmallInstantCardWithBlank", true);
                hVar2.t(r1);
                com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar3 = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h("CapsuleToSmallInstantCardWithBlank", true);
                hVar3.t(hVarK2).P(hVarK);
                ArrayList arrayList = new ArrayList();
                arrayList.add(hVar2);
                arrayList.add(hVar3);
                hVar.v(arrayList);
                return hVar;
            }
        }
        com.oplus.systemui.plugins.common.util.o.B("CapsuleCard", "CapsuleToSmallInstantCardWithBlank", "buildScene failed! " + instantView + " uiState=" + ((com.oplus.systemui.plugins.seedling.statemachine.fluid.z) event).e.i(), 8);
        return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final AnimatorSceneType f() {
        return this.j;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final long h() {
        com.oplus.systemui.plugins.seedling.capsule.n nVar = com.oplus.systemui.plugins.seedling.capsule.i.e.u(this.i).c;
        CapsuleContainer capsuleContainerL = nVar != null ? nVar.l() : null;
        return capsuleContainerL != null ? capsuleContainerL.j() : false ? 100L : 400L;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final int j() {
        return 4;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final int k() {
        return 5;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final long l() {
        return 250L;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void m(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        com.oplus.systemui.plugins.seedling.capsule.n nVar = com.oplus.systemui.plugins.seedling.capsule.i.e.u(this.i).c;
        if (nVar != null) {
            if (r(seedlingContext.g)) {
                nVar.u(true, true);
            } else {
                nVar.t();
                nVar.y(false, false);
                CapsuleContainer capsuleContainerL = nVar.l();
                if (capsuleContainerL != null) {
                    capsuleContainerL.setAlpha(1.0f);
                }
                nVar.u(false, false);
            }
        }
        super.m(seedlingContext, event, finish);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void n(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, v0 finish) {
        View instantView;
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "CapsuleToSmallInstantCardWithBlank", "onAfterAnimationCancelled");
        com.oplus.systemui.plugins.seedling.card.window.f fVar = this.k.h;
        InstantContainer instantContainer = fVar != null ? fVar.r : null;
        if (instantContainer != null && (instantView = instantContainer.getInstantView()) != null) {
            instantView.removeCallbacks(this.l);
        }
        super.n(seedlingContext, event, finish);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void p(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        CardContainer cardContainer;
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        com.oplus.systemui.plugins.seedling.capsule.n nVar = com.oplus.systemui.plugins.seedling.capsule.i.e.u(this.i).c;
        AnimatorSceneType animatorSceneType = this.j;
        if (nVar != null) {
            nVar.v(animatorSceneType);
        }
        if (event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.z) {
            com.oplus.systemui.plugins.seedling.statemachine.fluid.z zVar = (com.oplus.systemui.plugins.seedling.statemachine.fluid.z) event;
            com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "CapsuleToSmallInstantCardWithBlank", "onPreAnimation animatorSceneType:" + animatorSceneType + " , eventData.uiState:" + zVar.e.i());
            com.oplus.systemui.plugins.seedling.card.window.i iVar = this.k;
            com.oplus.systemui.plugins.seedling.card.window.f fVar = iVar.h;
            if (fVar != null) {
                com.oplus.systemui.plugins.seedling.card.window.f.o(fVar, zVar.e.i(), 6);
                com.oplus.systemui.plugins.seedling.card.ui.view.e eVar = iVar.g;
                if (eVar != null && (cardContainer = eVar.getCardContainer()) != null) {
                    cardContainer.setVisibility(8);
                }
                InstantContainer instantContainer = fVar.r;
                instantContainer.setVisibility(0);
                fVar.m();
                instantContainer.t();
                iVar.b(false);
                fVar.k(new C0755d((v0) finish, 10));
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
