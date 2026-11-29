package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.content.Context;
import android.view.View;
import com.oplus.systemui.plugins.r8.C0555t1;
import com.oplus.systemui.plugins.r8.F2;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.seedling.capsule.animation.C0800i;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainer;
import com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.C0822a;
import com.oplus.systemui.plugins.seedling.plugin.process.StatusBarAnimationType;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0829c;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0832f;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0833g;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes2.dex */
public final class H0 extends C0 {
    public final Context i;
    public final AnimatorSceneType j;
    public final com.oplus.systemui.plugins.seedling.card.window.i k;
    public boolean l;
    public boolean m;
    public com.oplus.systemui.plugins.seedling.common.transition.w n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H0(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = context;
        this.j = AnimatorSceneType.SMALL_INSTANT_TO_APP;
        this.k = com.oplus.systemui.plugins.seedling.card.window.i.o.s(context, null);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h c(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event) {
        InterfaceC0750a0 aVar;
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        if (!(event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.z) && !(event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.G)) {
            return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
        }
        com.oplus.systemui.plugins.seedling.statemachine.fluid.x xVarH = event.h();
        Intrinsics.checkNotNull(xVarH, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.InstantCardEventData");
        com.oplus.systemui.plugins.seedling.statemachine.fluid.C c = (com.oplus.systemui.plugins.seedling.statemachine.fluid.C) xVarH;
        com.oplus.systemui.plugins.seedling.card.window.f fVar = this.k.h;
        InstantContainer instantContainer = fVar != null ? fVar.r : null;
        com.oplus.systemui.plugins.seedling.capsule.n nVar = com.oplus.systemui.plugins.seedling.capsule.i.e.u(this.i).c;
        CapsuleContainer capsuleContainerL = nVar != null ? nVar.l() : null;
        View instantView = instantContainer != null ? instantContainer.getInstantView() : null;
        if (instantContainer == null || instantView == null || capsuleContainerL == null) {
            com.oplus.systemui.plugins.common.util.o.B("CapsuleCard", "SmallInstantCardToCapsuleAndApp", "buildScene failed: instantContainer=" + instantContainer + ", instantView=" + instantView + ",capsuleContainer=" + capsuleContainerL + " windowData=" + this.n, 8);
            return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
        }
        StringBuilder sb = new StringBuilder("createAnimationScene, animatorSceneType: ");
        AnimatorSceneType animatorSceneType = this.j;
        sb.append(animatorSceneType);
        sb.append(", instantContainer: ");
        sb.append(instantContainer);
        sb.append(", instantView: ");
        sb.append(instantView);
        com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "SmallInstantCardToCapsuleAndApp", sb.toString());
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(animatorSceneType.name(), true);
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVarK = new C0800i(this.i, false, false, new C0753c(this, seedlingContext, 10), 12).k();
        List listR0 = L6.r0(hVarK.o);
        Boolean boolValueOf = listR0 != null ? Boolean.valueOf(!listR0.isEmpty()) : null;
        boolean z = boolValueOf != null && boolValueOf.booleanValue();
        com.oplus.systemui.plugins.seedling.common.transition.w wVar = this.n;
        if (wVar == null) {
            com.oplus.systemui.plugins.seedling.card.ui.model.n nVarI = c.i();
            com.oplus.systemui.plugins.seedling.card.ui.model.n nVarI2 = c.i();
            aVar = new C0555t1(2, nVarI, nVarI2 != null ? nVarI2.c : null);
        } else {
            Intrinsics.checkNotNull(wVar);
            com.oplus.systemui.plugins.seedling.card.ui.model.n nVarI3 = c.i();
            com.oplus.systemui.plugins.seedling.card.ui.model.n nVarI4 = c.i();
            aVar = new com.heytap.log.appender.a(wVar, nVarI3, nVarI4 != null ? nVarI4.c : null);
        }
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVarK2 = aVar.k();
        hVarK2.f(new M(this, instantContainer, seedlingContext, 3));
        long[] jArr = z ? new long[]{200, 350, 500} : new long[]{350, 600};
        R0 r0 = new R0(capsuleContainerL, hVar.b, new P0(z ? StatusBarAnimationType.SHRINK_IN_EXPAND_OUT : StatusBarAnimationType.SHRINK_IN, jArr, F2.V(jArr)), com.oplus.systemui.plugins.seedling.statemachine.event.b.b(), capsuleContainerL.getMeasuredWidth(), null);
        com.heytap.log.collect.auto.d dVarT = hVar.t(hVarK2);
        dVarT.R(r0);
        dVarT.S(hVarK, 200L);
        return hVar;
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
        if ((event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.z) || (event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.G)) {
            com.oplus.systemui.plugins.seedling.card.window.i iVar = this.k;
            com.oplus.systemui.plugins.seedling.card.window.f fVar = iVar.h;
            if (fVar != null) {
                fVar.r.o();
                fVar.j();
                iVar.e();
                com.oplus.systemui.plugins.common.util.o.t("StatusBar", "SmallInstantCardToCapsuleAndApp", "onAfterAnimation, remove view. ");
            }
            com.oplus.systemui.plugins.seedling.common.transition.w wVar = this.n;
            if (wVar != null) {
                wVar.g.b();
            }
        }
        super.m(seedlingContext, event, finish);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void n(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, v0 finish) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        boolean zR = r(seedlingContext.g);
        com.oplus.systemui.plugins.seedling.capsule.n nVar = com.oplus.systemui.plugins.seedling.capsule.i.e.u(this.i).c;
        if (nVar != null) {
            nVar.u(true, zR);
        }
        super.n(seedlingContext, event, finish);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void o(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, v0 finish) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        com.oplus.systemui.plugins.seedling.capsule.n nVar = com.oplus.systemui.plugins.seedling.capsule.i.e.u(this.i).c;
        if (nVar != null) {
            nVar.u(false, false);
        }
        super.o(seedlingContext, event, finish);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void p(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        StringBuilder sb = new StringBuilder("onPreAnimation: SceneType=");
        AnimatorSceneType animatorSceneType = this.j;
        sb.append(animatorSceneType);
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "SmallInstantCardToCapsuleAndApp", sb.toString(), null, 8);
        if (!(event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.z) && !(event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.G)) {
            super.p(seedlingContext, event, finish);
            return;
        }
        com.oplus.systemui.plugins.seedling.capsule.n nVar = com.oplus.systemui.plugins.seedling.capsule.i.e.u(this.i).c;
        if (nVar == null) {
            com.oplus.systemui.plugins.common.util.o.B("CapsuleCard", "SmallInstantCardToCapsuleAndApp", "onPreAnimation failed: capsuleContainerController is null", 8);
            super.p(seedlingContext, event, finish);
            return;
        }
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 2;
        nVar.l().setVisibility(0);
        nVar.x();
        nVar.v(animatorSceneType);
        v0 v0Var = (v0) finish;
        nVar.p(animatorSceneType.name(), new C0766i0(intRef, v0Var, 1));
        com.oplus.systemui.plugins.seedling.common.transition.r.j.t().h(new L(this, intRef, v0Var, 2));
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final boolean r(C0822a c0822a) {
        if ((c0822a instanceof C0829c) || (c0822a instanceof C0832f) || (c0822a instanceof C0833g)) {
            return true;
        }
        if (AbstractC0751b.a()) {
            return (c0822a instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.y) || (c0822a instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.N);
        }
        return false;
    }
}
