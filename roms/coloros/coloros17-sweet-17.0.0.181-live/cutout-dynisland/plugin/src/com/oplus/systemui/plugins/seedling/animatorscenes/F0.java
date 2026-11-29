package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.content.Context;
import android.view.View;
import com.oplus.systemui.plugins.r8.F2;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardContainer;
import com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer;
import com.oplus.systemui.plugins.seedling.plugin.process.StatusBarAnimationType;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class F0 extends C0 {
    public final AnimatorSceneType i;
    public final com.oplus.systemui.plugins.seedling.card.window.i j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F0(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = AnimatorSceneType.SMALL_INSTANT_CARD_APPEAR;
        this.j = com.oplus.systemui.plugins.seedling.card.window.i.o.s(context, null);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h c(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event) {
        com.oplus.systemui.plugins.seedling.statemachine.fluid.C cY;
        com.oplus.systemui.plugins.seedling.card.ui.model.n nVarI;
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(this.i.name(), true);
        boolean z = event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.z;
        if (z || (event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.N)) {
            if (z) {
                cY = ((com.oplus.systemui.plugins.seedling.statemachine.fluid.z) event).e;
            } else {
                cY = event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.N ? ((com.oplus.systemui.plugins.seedling.statemachine.fluid.N) event).e.y() : null;
            }
            if (cY != null && (!AbstractC0751b.a() || !z || !cY.k())) {
                com.oplus.systemui.plugins.seedling.card.window.f fVar = this.j.h;
                InstantContainer instantContainer = fVar != null ? fVar.r : null;
                View instantView = instantContainer != null ? instantContainer.getInstantView() : null;
                com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "SmallInstantCardAppearSceneBuilder", "getAnimationScene, instantContainer: " + instantContainer + ", instantView: " + instantView);
                if (instantView != null && (nVarI = cY.i()) != null) {
                    com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVarK = new com.oplus.systemui.plugins.seedling.card.animation.E(instantContainer, nVarI, nVarI.c, 16).k();
                    hVarK.f(new C0762g0(instantContainer, 1));
                    long[] jArr = {350, 600};
                    hVar.t(hVarK).R(new R0(instantContainer, hVar.b, new P0(StatusBarAnimationType.EXPAND_OUT, jArr, F2.V(jArr)), com.oplus.systemui.plugins.seedling.statemachine.event.b.b(), instantView.getMeasuredWidth(), cY.i()));
                }
            }
        }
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

    /* JADX WARN: Code duplicated, block: B:12:0x0078  */
    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void p(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        boolean z;
        CardContainer cardContainer;
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        boolean z2 = event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.z;
        com.oplus.systemui.plugins.seedling.card.window.i iVar = this.j;
        if (z2) {
            com.oplus.systemui.plugins.seedling.statemachine.fluid.z zVar = (com.oplus.systemui.plugins.seedling.statemachine.fluid.z) event;
            com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "SmallInstantCardAppearSceneBuilder", "onPreAnimation animatorSceneType:" + this.i + " , eventData.uiState:" + zVar.e.i());
            com.oplus.systemui.plugins.seedling.card.window.f fVar = iVar.h;
            if (fVar != null) {
                com.oplus.systemui.plugins.seedling.card.window.f.o(fVar, zVar.e.i(), 6);
                com.oplus.systemui.plugins.seedling.card.ui.view.e eVar = iVar.g;
                if (eVar != null && (cardContainer = eVar.getCardContainer()) != null) {
                    cardContainer.setVisibility(8);
                }
                InstantContainer instantContainer = fVar.r;
                z = false;
                instantContainer.setVisibility(0);
                fVar.m();
                instantContainer.t();
                iVar.b(false);
                fVar.k(new C0755d((v0) finish, 21));
            } else {
                z = true;
            }
        } else {
            z = true;
        }
        if (event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.N) {
            iVar.j(true);
            com.oplus.systemui.plugins.seedling.card.window.f fVar2 = iVar.h;
            if (fVar2 != null) {
                InstantContainer instantContainer2 = fVar2.r;
                instantContainer2.g();
                instantContainer2.s();
            }
        }
        if (z) {
            super.p(seedlingContext, event, finish);
        }
    }
}
