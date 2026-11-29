package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.content.Context;
import android.view.View;
import com.oplus.systemui.plugins.r8.F2;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainer;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleView;
import com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.C0822a;
import com.oplus.systemui.plugins.seedling.plugin.process.StatusBarAnimationType;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0830d;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0831e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class J0 extends C0 {
    public final Context i;
    public final AnimatorSceneType j;
    public final com.oplus.systemui.plugins.seedling.card.window.i k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J0(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = context;
        this.j = AnimatorSceneType.SMALL_INSTANT_CARD_TO_CAPSULE_WITH_BLANK;
        this.k = com.oplus.systemui.plugins.seedling.card.window.i.o.s(context, null);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h c(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event) {
        com.oplus.systemui.plugins.seedling.capsule.ui.model.g viewItem;
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C0830d) {
            C0830d c0830d = (C0830d) event;
            if (c0830d.e instanceof com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) {
                AnimatorSceneType animatorSceneType = this.j;
                com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", animatorSceneType.name(), "createAnimationScene, animatorSceneType: " + animatorSceneType);
                com.oplus.systemui.plugins.seedling.card.window.f fVar = this.k.h;
                View view = null;
                InstantContainer instantContainer = fVar != null ? fVar.r : null;
                com.oplus.systemui.plugins.seedling.capsule.i iVarU = com.oplus.systemui.plugins.seedling.capsule.i.e.u(this.i);
                InterfaceC0831e interfaceC0831e = c0830d.e;
                com.oplus.systemui.plugins.seedling.capsule.h hVarI = iVarU.i(((com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) interfaceC0831e).f);
                CapsuleContainer capsuleContainerL = hVarI != null ? hVarI.l() : null;
                if (instantContainer == null || capsuleContainerL == null) {
                    com.oplus.systemui.plugins.common.util.o.B("CapsuleCard", animatorSceneType.name(), "createAnimationScene: animateType=" + animatorSceneType + " instantContainer=" + instantContainer + " capsuleContainer=" + capsuleContainerL, 8);
                    return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
                }
                com.oplus.systemui.plugins.seedling.card.ui.model.n uiState = instantContainer.getUiState();
                View instantView = instantContainer.getInstantView();
                com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = (uiState == null || instantView == null) ? new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true) : new com.heytap.log.collect.auto.d(uiState, instantView).k();
                com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o oVar = (com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) interfaceC0831e;
                com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar2 = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
                CapsuleView capsuleViewF = capsuleContainerL.f(capsuleContainerL.l);
                if (capsuleViewF != null && (viewItem = capsuleViewF.getViewItem()) != null) {
                    view = viewItem.b;
                }
                View view2 = view;
                if (capsuleViewF != null && view2 != null) {
                    hVar2.t(new com.oplus.systemui.plugins.seedling.capsule.animation.F(capsuleContainerL, capsuleViewF, view2, 0, oVar.z().b(), 0));
                }
                hVar2.f(new M(this, instantContainer, capsuleContainerL, 5));
                com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar3 = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(animatorSceneType.name(), true);
                hVar3.t(hVar).P(hVar2);
                com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar4 = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
                long[] jArr = {200, 200, 500};
                hVar4.t(hVar3).R(new R0(capsuleContainerL, hVar4.b, new P0(StatusBarAnimationType.SHRINK_IN_EXPAND_OUT, jArr, F2.V(jArr)), com.oplus.systemui.plugins.seedling.statemachine.event.b.b(), capsuleContainerL.getMeasuredWidth(), null));
                return hVar4;
            }
        }
        return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final AnimatorSceneType f() {
        return this.j;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final int k() {
        return 5;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void m(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        if (event instanceof C0830d) {
            C0830d c0830d = (C0830d) event;
            if (c0830d.e instanceof com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) {
                boolean zR = r(seedlingContext.g);
                com.oplus.systemui.plugins.seedling.capsule.h hVarI = com.oplus.systemui.plugins.seedling.capsule.i.e.u(this.i).i(((com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) c0830d.e).f);
                if (hVarI != null) {
                    if (zR) {
                        hVarI.u(true, true);
                    } else {
                        hVarI.u(false, false);
                    }
                }
                com.oplus.systemui.plugins.seedling.card.window.i iVar = this.k;
                com.oplus.systemui.plugins.seedling.card.window.f fVar = iVar.h;
                if (fVar != null && !zR) {
                    InstantContainer instantContainer = fVar.r;
                    if (instantContainer != null) {
                        instantContainer.o();
                    }
                    fVar.j();
                    iVar.e();
                    com.oplus.systemui.plugins.common.util.o.t("StatusBar", this.j.name(), "onAfterAnimation, remove view. ");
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
        if (event instanceof C0830d) {
            C0830d c0830d = (C0830d) event;
            if (c0830d.e instanceof com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) {
                com.oplus.systemui.plugins.seedling.capsule.i iVarU = com.oplus.systemui.plugins.seedling.capsule.i.e.u(this.i);
                InterfaceC0831e interfaceC0831e = c0830d.e;
                com.oplus.systemui.plugins.seedling.capsule.h hVarI = iVarU.i(((com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) interfaceC0831e).f);
                if (hVarI != null) {
                    AnimatorSceneType animatorSceneType = this.j;
                    hVarI.v(animatorSceneType);
                    hVarI.y(true, false);
                    hVarI.z(((com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) interfaceC0831e).z(), false);
                    hVarI.x();
                    hVarI.p(animatorSceneType.name(), new C0755d((v0) finish, 24));
                    return;
                }
            }
        }
        super.p(seedlingContext, event, finish);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final boolean r(C0822a c0822a) {
        return AbstractC0751b.a() && (c0822a instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.y);
    }
}
