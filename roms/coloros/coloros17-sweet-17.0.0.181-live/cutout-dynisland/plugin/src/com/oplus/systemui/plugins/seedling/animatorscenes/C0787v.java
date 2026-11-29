package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.content.Context;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardContainer;
import com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.C0822a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.animatorscenes.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0787v extends C0 {
    public final Context i;
    public final AnimatorSceneType j;
    public final com.oplus.systemui.plugins.seedling.card.window.i k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0787v(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = context;
        this.j = AnimatorSceneType.CAPSULE_TO_LARGE_INSTANT_CARD;
        this.k = com.oplus.systemui.plugins.seedling.card.window.i.o.s(context, null);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, android.view.View] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [T, com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer] */
    /* JADX WARN: Type inference failed for: r3v3 */
    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h c(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event) {
        InstantContainer instantContainer;
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        if (!(event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.z)) {
            return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
        }
        ?? r3 = 0;
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CapsuleToLargeInstantCard", "createAnimationScene animatorSceneType " + this.j + " ", null, 8);
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h("CapsuleToLargeInstantCard", true);
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVarK = new com.oplus.systemui.plugins.seedling.capsule.animation.A(this.i, false, false, false, null, false, 60).k();
        com.oplus.systemui.plugins.seedling.card.ui.view.e eVar = com.oplus.systemui.plugins.seedling.card.window.i.o.s(this.i, null).g;
        if (eVar != null) {
            instantContainer = eVar.getInstantContainer();
        }
        if (r3 != 0) {
            com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVarK2 = new com.oplus.systemui.plugins.seedling.card.animation.z(r3, false, r3.getInstantView()).k();
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = r3;
            ?? instantView = r3.getInstantView();
            if (instantView != 0) {
                r3 = instantContainer;
                objectRef.element = instantView;
            }
            r3 = instantContainer;
            hVarK2.f(new C0786u(r3, objectRef));
            hVar.t(hVarK).R(hVarK2);
        }
        r3 = instantContainer;
        return hVar;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final AnimatorSceneType f() {
        return this.j;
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
        return 300L;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void m(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        com.oplus.systemui.plugins.seedling.capsule.n nVar = com.oplus.systemui.plugins.seedling.capsule.i.e.u(this.i).c;
        if (!r(seedlingContext.g)) {
            this.k.h();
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
            com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "CapsuleToLargeInstantCard", "onPreAnimation animatorSceneType:" + animatorSceneType + " , eventData.uiState:" + zVar.e.i());
            com.oplus.systemui.plugins.seedling.card.window.i iVar = this.k;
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
                fVar.k(new C0755d((v0) finish, 8));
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
