package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.content.Context;
import android.view.View;
import com.oplus.systemui.plugins.r8.F2;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardContainer;
import com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.C0822a;
import com.oplus.systemui.plugins.seedling.plugin.process.StatusBarAnimationType;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.animatorscenes.q0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0782q0 extends C0 {
    public final AnimatorSceneType i;
    public final com.oplus.systemui.plugins.seedling.card.window.i j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0782q0(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = AnimatorSceneType.LARGE_INSTANT_TO_SMALL_INSTANT;
        this.j = com.oplus.systemui.plugins.seedling.card.window.i.o.s(context, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [T, android.view.View] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [T, android.widget.FrameLayout, com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v2 */
    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h c(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        int i = 8;
        boolean z = true;
        if (!(event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.z)) {
            com.oplus.systemui.plugins.common.util.o.B("CapsuleCard", "LargeToSmallInstantCardDoo", "buildScene failed: wrong event!", 8);
            return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
        }
        if (AbstractC0751b.a() && ((com.oplus.systemui.plugins.seedling.statemachine.fluid.z) event).e.k()) {
            com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "LargeToSmallInstantCardDoo", "panel is expand, no animator", null, 8);
            return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
        }
        com.oplus.systemui.plugins.seedling.card.window.f fVar = this.j.h;
        ?? r9 = fVar != null ? fVar.r : 0;
        View instantView = r9 != 0 ? r9.getInstantView() : null;
        if (instantView == null) {
            return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
        }
        com.oplus.systemui.plugins.seedling.statemachine.fluid.z zVar = (com.oplus.systemui.plugins.seedling.statemachine.fluid.z) event;
        com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "LargeToSmallInstantCardDoo", "createAnimationScene, animatorSceneType: " + this.i + ", instantContainer: " + ((Object) r9) + ", instantView: " + instantView + ", event.data.uiState: " + zVar.e.i());
        View oldInstantView = r9.getOldInstantView();
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
        if (oldInstantView == null) {
            return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
        }
        com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "LargeToSmallInstantCardDoo", "buildScene LARGE_INSTANT_TO_SMALL_INSTANT.");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = r9;
        ?? instantView2 = r9.getInstantView();
        if (instantView2 != 0) {
            objectRef.element = instantView2;
        }
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVarK = new com.oplus.systemui.plugins.seedling.card.animation.A((InstantContainer) r9, z, oldInstantView, i).k();
        hVarK.f(new C0780p0(r9, objectRef));
        com.oplus.systemui.plugins.seedling.statemachine.fluid.C c = zVar.e;
        com.oplus.systemui.plugins.seedling.card.ui.model.n nVarI = c.i();
        com.oplus.systemui.plugins.seedling.card.ui.model.n nVarI2 = c.i();
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVarK2 = new com.oplus.systemui.plugins.seedling.card.animation.E(r9, nVarI, nVarI2 != null ? nVarI2.c : null, 24).k();
        long[] jArr = {300, 600};
        R0 r0 = new R0(r9, hVar.b, new P0(StatusBarAnimationType.EXPAND_OUT, jArr, F2.V(jArr)), com.oplus.systemui.plugins.seedling.statemachine.event.b.b(), instantView.getMeasuredWidth(), c.i());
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
    public final int j() {
        return 4;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final int k() {
        return 4;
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
        if (event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.z) {
            com.oplus.systemui.plugins.seedling.statemachine.fluid.z zVar = (com.oplus.systemui.plugins.seedling.statemachine.fluid.z) event;
            com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "LargeToSmallInstantCardDoo", "onAfterAnimation animatorSceneType:" + this.i + " , eventData.uiState:" + zVar.e.i() + "  interruptEvent=" + seedlingContext.g);
            com.oplus.systemui.plugins.seedling.card.window.f fVar = this.j.h;
            if (fVar != null && !r(seedlingContext.g)) {
                fVar.r.i();
                com.oplus.systemui.plugins.seedling.card.window.f.o(fVar, zVar.e.i(), 6);
            }
        }
        super.m(seedlingContext, event, finish);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void p(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        CardContainer cardContainer;
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        if (event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.z) {
            com.oplus.systemui.plugins.seedling.statemachine.fluid.z zVar = (com.oplus.systemui.plugins.seedling.statemachine.fluid.z) event;
            com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "LargeToSmallInstantCardDoo", "onPreAnimation animatorSceneType:" + this.i + " , eventData.uiState:" + zVar.e.i());
            com.oplus.systemui.plugins.seedling.card.window.i iVar = this.j;
            com.oplus.systemui.plugins.seedling.card.window.f fVar = iVar.h;
            if (fVar != null) {
                fVar.n(zVar.e.i(), true, false);
                fVar.r.setVisibility(0);
                com.oplus.systemui.plugins.seedling.card.ui.view.e eVar = iVar.g;
                if (eVar != null && (cardContainer = eVar.getCardContainer()) != null) {
                    cardContainer.setVisibility(8);
                }
                iVar.i(false);
                fVar.k(new C0755d((v0) finish, 20));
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
