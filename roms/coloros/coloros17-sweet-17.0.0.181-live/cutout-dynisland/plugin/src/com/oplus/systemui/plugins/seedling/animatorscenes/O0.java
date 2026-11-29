package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.content.Context;
import android.view.View;
import com.oplus.systemui.plugins.r8.C0555t1;
import com.oplus.systemui.plugins.r8.F2;
import com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.C0822a;
import com.oplus.systemui.plugins.seedling.plugin.process.StatusBarAnimationType;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class O0 extends C0 {
    public final AnimatorSceneType i;
    public final com.oplus.systemui.plugins.seedling.card.window.i j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O0(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = AnimatorSceneType.SMALL_INSTANT_TO_SMALL_INSTANT;
        this.j = com.oplus.systemui.plugins.seedling.card.window.i.o.s(context, null);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h c(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        if (!(event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.z)) {
            com.oplus.systemui.plugins.common.util.o.B("CapsuleCard", "SmallToSmallInstantCardDoo", "buildScene failed: wrong event!", 8);
            return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
        }
        if (AbstractC0751b.a() && ((com.oplus.systemui.plugins.seedling.statemachine.fluid.z) event).e.k()) {
            com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "SmallToSmallInstantCardDoo", "panel is expand, no animator", null, 8);
            return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
        }
        com.oplus.systemui.plugins.seedling.card.window.f fVar = this.j.h;
        InstantContainer instantContainer = fVar != null ? fVar.r : null;
        View instantView = instantContainer != null ? instantContainer.getInstantView() : null;
        View oldInstantView = instantContainer != null ? instantContainer.getOldInstantView() : null;
        if (instantView == null) {
            return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
        }
        com.oplus.systemui.plugins.seedling.statemachine.fluid.z zVar = (com.oplus.systemui.plugins.seedling.statemachine.fluid.z) event;
        com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "SmallToSmallInstantCardDoo", "createAnimationScene, animatorSceneType: " + this.i + ", newInstantView: " + instantView + ", oldInstantView: " + oldInstantView + ", event.data.uiState: " + zVar.e.i());
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
        com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "SmallToSmallInstantCardDoo", "buildScene SMALL_INSTANT_TO_SMALL_INSTANT.");
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVarK = new C0555t1(2, instantContainer.getOldUiState(), oldInstantView).k();
        hVarK.f(new C0776n0(instantContainer, instantView, oldInstantView, 1));
        com.oplus.systemui.plugins.seedling.statemachine.fluid.C c = zVar.e;
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVarK2 = new com.oplus.systemui.plugins.seedling.card.animation.E(instantContainer, c.i(), instantView, 2, 250L).k();
        long[] jArr = {250, 250, 300};
        R0 r0 = new R0(instantContainer, hVar.b, new P0(StatusBarAnimationType.SHRINK_IN_EXPAND_OUT, jArr, F2.V(jArr)), com.oplus.systemui.plugins.seedling.statemachine.event.b.b(), instantView.getMeasuredWidth(), c.i());
        com.heytap.log.collect.auto.d dVarT = hVar.t(hVarK);
        dVarT.R(hVarK2);
        dVarT.R(r0);
        return hVar;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final AnimatorSceneType f() {
        return this.i;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final int k() {
        return 4;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void m(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        com.oplus.systemui.plugins.seedling.card.window.f fVar;
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        if (event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.z) {
            com.oplus.systemui.plugins.seedling.statemachine.fluid.z zVar = (com.oplus.systemui.plugins.seedling.statemachine.fluid.z) event;
            com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "SmallToSmallInstantCardDoo", "onAfterAnimation animatorSceneType:" + this.i + " , eventData.uiState:" + zVar.e.i());
            if (!r(seedlingContext.g) && (fVar = this.j.h) != null) {
                com.oplus.systemui.plugins.seedling.card.window.f.o(fVar, zVar.e.i(), 6);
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
            com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "SmallToSmallInstantCardDoo", "onPreAnimation animatorSceneType:" + this.i + " , eventData.uiState:" + zVar.e.i());
            com.oplus.systemui.plugins.seedling.card.window.f fVar = this.j.h;
            if (fVar != null) {
                fVar.n(zVar.e.i(), true, false);
                fVar.r.setVisibility(0);
                fVar.k(new C0755d((v0) finish, 28));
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
