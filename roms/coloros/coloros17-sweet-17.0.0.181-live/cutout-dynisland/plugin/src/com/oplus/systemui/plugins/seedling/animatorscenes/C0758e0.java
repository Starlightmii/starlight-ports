package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.content.Context;
import android.view.View;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardContainer;
import com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.C0822a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.animatorscenes.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0758e0 extends C0 {
    public final AnimatorSceneType i;
    public final com.oplus.systemui.plugins.seedling.card.window.i j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0758e0(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = AnimatorSceneType.LARGE_INSTANT_CARD_APPEAR;
        this.j = com.oplus.systemui.plugins.seedling.card.window.i.o.s(context, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, android.view.View] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [T, com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v6 */
    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h c(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event) {
        ?? r3;
        InstantContainer instantContainer;
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(this.i.name(), true);
        if (event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.z) {
            com.oplus.systemui.plugins.seedling.card.window.f fVar = this.j.h;
            View instantView = null;
            if (fVar != null) {
                instantContainer = fVar.r;
            } else {
                r3 = 0;
            }
            if (r3 != 0) {
                r3 = instantContainer;
                instantView = r3.getInstantView();
            }
            r3 = instantContainer;
            com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "LargeInstantCardAppearSceneBuilder", "getAnimationScene, instantContainer: " + ((Object) r3) + ", instantView: " + instantView);
            if (instantView != null) {
                hVar = new com.oplus.systemui.plugins.seedling.card.animation.z(r3, false, r3.getInstantView()).k();
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = r3;
                ?? instantView2 = r3.getInstantView();
                if (instantView2 != 0) {
                    objectRef.element = instantView2;
                }
                hVar.f(new C0756d0(r3, objectRef));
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
        return 300L;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void m(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        if (!r(seedlingContext.g)) {
            this.j.h();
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
            com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "LargeInstantCardAppearSceneBuilder", "onPreAnimation animatorSceneType:" + this.i + " , eventData.uiState:" + zVar.e.i());
            com.oplus.systemui.plugins.seedling.card.window.i iVar = this.j;
            com.oplus.systemui.plugins.seedling.card.window.f fVar = iVar.h;
            if (fVar != null) {
                com.oplus.systemui.plugins.seedling.card.window.f.o(fVar, zVar.e.i(), 6);
                com.oplus.systemui.plugins.seedling.card.ui.view.e eVar = iVar.g;
                if (eVar != null && (cardContainer = eVar.getCardContainer()) != null) {
                    cardContainer.setVisibility(8);
                }
                fVar.r.setVisibility(0);
                fVar.m();
                iVar.b(false);
                fVar.k(new C0755d((v0) finish, 15));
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
