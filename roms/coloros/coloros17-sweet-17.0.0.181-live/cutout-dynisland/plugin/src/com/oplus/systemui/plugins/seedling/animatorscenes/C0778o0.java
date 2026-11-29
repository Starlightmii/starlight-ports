package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.content.Context;
import android.view.View;
import com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.animatorscenes.o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0778o0 extends C0 {
    public final AnimatorSceneType i;
    public final com.oplus.systemui.plugins.seedling.card.window.i j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0778o0(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = AnimatorSceneType.LARGE_INSTANT_TO_LARGE_INSTANT;
        this.j = com.oplus.systemui.plugins.seedling.card.window.i.o.s(context, null);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h c(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event) {
        InstantContainer instantContainer;
        InstantContainer instantContainer2;
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        int i = 8;
        boolean z = true;
        if (!(event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.z)) {
            com.oplus.systemui.plugins.common.util.o.B("CapsuleCard", "LargeToLargeInstantCardDoo", "buildScene failed: wrong event!", 8);
            return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
        }
        com.oplus.systemui.plugins.seedling.card.window.i iVar = this.j;
        com.oplus.systemui.plugins.seedling.card.window.f fVar = iVar.h;
        View instantView = null;
        InstantContainer instantContainer3 = fVar != null ? fVar.r : null;
        View instantView2 = instantContainer3 != null ? instantContainer3.getInstantView() : null;
        if (instantView2 == null) {
            return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
        }
        com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "LargeToLargeInstantCardDoo", "createAnimationScene, animatorSceneType: " + this.i + ", instantContainer: " + instantContainer3 + ", instantView: " + instantView2 + ", event.data.uiState: " + ((com.oplus.systemui.plugins.seedling.statemachine.fluid.z) event).e.i());
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
        com.oplus.systemui.plugins.seedling.card.window.f fVar2 = iVar.h;
        View oldInstantView = (fVar2 == null || (instantContainer2 = fVar2.r) == null) ? null : instantContainer2.getOldInstantView();
        com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "LargeToLargeInstantCardDoo", "buildScene LARGE_INSTANT_TO_LARGE_INSTANT. oldInstantView:" + oldInstantView + ", instantView:" + instantView2);
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVarK = new com.oplus.systemui.plugins.seedling.card.animation.A(instantContainer3, z, oldInstantView, i).k();
        if (fVar2 != null && (instantContainer = fVar2.r) != null) {
            instantView = instantContainer.getInstantView();
        }
        hVarK.f(new C0776n0(instantContainer3, instantView, oldInstantView, 0));
        if (instantView != null) {
            hVar.t(hVarK).P(new com.oplus.systemui.plugins.seedling.card.animation.z(instantContainer3, true, instantView).k());
        }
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
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        if (event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.z) {
            com.oplus.systemui.plugins.seedling.statemachine.fluid.z zVar = (com.oplus.systemui.plugins.seedling.statemachine.fluid.z) event;
            com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "LargeToLargeInstantCardDoo", "onAfterAnimation animatorSceneType:" + this.i + " , eventData.uiState:" + zVar.e.i());
            com.oplus.systemui.plugins.seedling.card.window.f fVar = this.j.h;
            if (fVar != null) {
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
            com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "LargeToLargeInstantCardDoo", "onPreAnimation animatorSceneType:" + this.i + " , eventData.uiState:" + zVar.e.i());
            com.oplus.systemui.plugins.seedling.card.window.f fVar = this.j.h;
            if (fVar != null) {
                fVar.n(zVar.e.i(), true, false);
                fVar.r.setVisibility(0);
                fVar.k(new C0755d((v0) finish, 19));
                return;
            }
        }
        super.p(seedlingContext, event, finish);
    }
}
