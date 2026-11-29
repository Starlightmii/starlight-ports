package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.content.Context;
import android.view.View;
import com.oplus.systemui.plugins.r8.F2;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardContainer;
import com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer;
import com.oplus.systemui.plugins.seedling.plugin.process.StatusBarAnimationType;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.animatorscenes.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0788w extends C0 {
    public final Context i;
    public final AnimatorSceneType j;
    public final com.oplus.systemui.plugins.seedling.card.window.i k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0788w(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = context;
        this.j = AnimatorSceneType.CAPSULE_TO_SMALL_INSTANT_CARD;
        this.k = com.oplus.systemui.plugins.seedling.card.window.i.o.s(context, null);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h c(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event) {
        com.oplus.systemui.plugins.seedling.card.ui.model.n nVarI;
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        if (!(event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.z)) {
            return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
        }
        if (AbstractC0751b.a() && ((com.oplus.systemui.plugins.seedling.statemachine.fluid.z) event).e.k()) {
            com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CapsuleToSmallInstantCard", "panel is expand, no animator", null, 8);
            return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
        }
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CapsuleToSmallInstantCard", "createAnimationScene animatorSceneType " + this.j + " ", null, 8);
        com.oplus.systemui.plugins.seedling.statemachine.fluid.z zVar = (com.oplus.systemui.plugins.seedling.statemachine.fluid.z) event;
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h("CapsuleToSmallInstantCard", true);
        com.oplus.systemui.plugins.seedling.card.ui.view.e eVar = this.k.g;
        InstantContainer instantContainer = eVar != null ? eVar.getInstantContainer() : null;
        View instantView = instantContainer != null ? instantContainer.getInstantView() : null;
        if (instantView == null || (nVarI = zVar.e.i()) == null) {
            hVar.t(new com.oplus.systemui.plugins.seedling.capsule.animation.A(this.i, false, false, false, null, false, 60).k());
            return hVar;
        }
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVarK = new com.oplus.systemui.plugins.seedling.capsule.animation.A(this.i, false, false, false, null, false, 20).k();
        List listR0 = L6.r0(hVarK.o);
        Boolean boolValueOf = listR0 != null ? Boolean.valueOf(!listR0.isEmpty()) : null;
        boolean z = boolValueOf != null && boolValueOf.booleanValue();
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVarK2 = new com.oplus.systemui.plugins.seedling.card.animation.E(instantContainer, nVarI, nVarI.c, 2, z ? 250L : 0L).k();
        long[] jArr = z ? new long[]{250, 350, 300} : new long[]{350, 600};
        R0 r0 = new R0(instantContainer, hVar.b, new P0(z ? StatusBarAnimationType.SHRINK_IN_EXPAND_OUT : StatusBarAnimationType.EXPAND_OUT, jArr, F2.V(jArr)), com.oplus.systemui.plugins.seedling.statemachine.event.b.b(), instantView.getMeasuredWidth(), zVar.e.i());
        com.heytap.log.collect.auto.d dVarT = hVar.t(hVarK);
        dVarT.R(hVarK2);
        dVarT.R(r0);
        return hVar;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final AnimatorSceneType f() {
        return this.j;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final long h() {
        return 250L;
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
        if (!AbstractC0751b.a() || !(seedlingContext.g instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.y)) {
            if (nVar != null) {
                nVar.y(false, false);
            }
            if (nVar != null) {
                nVar.u(false, false);
            }
        } else if (nVar != null) {
            nVar.u(true, true);
        }
        super.m(seedlingContext, event, finish);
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
            com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "CapsuleToSmallInstantCard", "onPreAnimation animatorSceneType:" + animatorSceneType + " , eventData.uiState:" + zVar.e.i());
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
                fVar.k(new C0755d((v0) finish, 9));
                return;
            }
        }
        super.p(seedlingContext, event, finish);
    }
}
