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
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes2.dex */
public final class N0 extends C0 {
    public final AnimatorSceneType i;
    public final com.oplus.systemui.plugins.seedling.card.window.i j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N0(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = AnimatorSceneType.SMALL_INSTANT_TO_LARGE_INSTANT;
        this.j = com.oplus.systemui.plugins.seedling.card.window.i.o.s(context, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [T, android.widget.FrameLayout, com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r6v1, types: [T, android.view.View] */
    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h c(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event) {
        InstantContainer instantContainer;
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        if (!(event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.z)) {
            com.oplus.systemui.plugins.common.util.o.B("CapsuleCard", "SmallToLargeInstantCardDoo", "buildScene failed: wrong event!", 8);
            return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
        }
        com.oplus.systemui.plugins.seedling.card.window.i iVar = this.j;
        com.oplus.systemui.plugins.seedling.card.window.f fVar = iVar.h;
        View oldInstantView = null;
        ?? r10 = fVar != null ? fVar.r : 0;
        View instantView = r10 != 0 ? r10.getInstantView() : null;
        if (instantView == null) {
            return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
        }
        com.oplus.systemui.plugins.seedling.statemachine.fluid.z zVar = (com.oplus.systemui.plugins.seedling.statemachine.fluid.z) event;
        com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "SmallToLargeInstantCardDoo", "createAnimationScene, animatorSceneType: " + this.i + ", instantContainer: " + ((Object) r10) + ", instantView: " + instantView + ", event.data.uiState: " + zVar.e.i());
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
        com.oplus.systemui.plugins.seedling.card.window.f fVar2 = iVar.h;
        if (fVar2 != null && (instantContainer = fVar2.r) != null) {
            oldInstantView = instantContainer.getOldInstantView();
        }
        com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "SmallToLargeInstantCardDoo", "buildScene SMALL_INSTANT_TO_LARGE_INSTANT. oldInstantView:" + oldInstantView + ", newInstantView:" + instantView);
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVarK = new C0555t1(2, r10.getOldUiState(), oldInstantView).k();
        hVarK.f(new C0762g0(r10, 2));
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVarK2 = new com.oplus.systemui.plugins.seedling.card.animation.z(r10, true, instantView).k();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = r10;
        ?? instantView2 = r10.getInstantView();
        if (instantView2 != 0) {
            objectRef.element = instantView2;
        }
        hVarK2.f(new M0(r10, objectRef));
        long[] jArr = {300, 600};
        R0 r0 = new R0(r10, hVar.b, new P0(StatusBarAnimationType.SHRINK_IN, jArr, F2.V(jArr)), com.oplus.systemui.plugins.seedling.statemachine.event.b.b(), 0, zVar.e.i());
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
        return 300L;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void m(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        if (event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.z) {
            com.oplus.systemui.plugins.seedling.statemachine.fluid.z zVar = (com.oplus.systemui.plugins.seedling.statemachine.fluid.z) event;
            com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "SmallToLargeInstantCardDoo", "onAfterAnimation animatorSceneType:" + this.i + " , eventData.uiState:" + zVar.e.i());
            if (!r(seedlingContext.g)) {
                com.oplus.systemui.plugins.seedling.card.window.i iVar = this.j;
                iVar.h();
                com.oplus.systemui.plugins.seedling.card.window.f fVar = iVar.h;
                if (fVar != null) {
                    com.oplus.systemui.plugins.seedling.card.window.f.o(fVar, zVar.e.i(), 6);
                }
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
            com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "SmallToLargeInstantCardDoo", "onPreAnimation animatorSceneType:" + this.i + " , eventData.uiState:" + zVar.e.i());
            com.oplus.systemui.plugins.seedling.card.window.f fVar = this.j.h;
            if (fVar != null) {
                fVar.n(zVar.e.i(), true, false);
                fVar.r.setVisibility(0);
                fVar.k(new C0755d((v0) finish, 27));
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
