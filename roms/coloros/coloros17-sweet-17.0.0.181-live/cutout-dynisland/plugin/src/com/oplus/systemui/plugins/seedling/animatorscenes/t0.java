package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.content.Context;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainer;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleView;
import com.oplus.systemui.plugins.seedling.card.animation.C0818h;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.C0822a;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0829c;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0832f;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0833g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes2.dex */
public final class t0 extends AbstractC0775n {
    public final boolean k;
    public final AnimatorSceneType l;
    public com.oplus.systemui.plugins.seedling.common.transition.w m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(Context context, boolean z) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.k = z;
        this.l = AnimatorSceneType.MULTI_CAPSULE_TO_APP;
    }

    public static com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o t(com.oplus.systemui.plugins.seedling.statemachine.fluid.Q q) {
        if (q instanceof C0829c) {
            return ((C0829c) q).e;
        }
        return null;
    }

    public static final void u(Ref.IntRef intRef, t0 t0Var, com.oplus.systemui.plugins.seedling.statemachine.event.b bVar, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q q, v0 v0Var) {
        int i = intRef.element - 1;
        intRef.element = i;
        if (i == 0) {
            super.p(bVar, q, v0Var);
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h c(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event) {
        com.oplus.systemui.plugins.seedling.capsule.h hVar;
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o oVarT = t(event);
        if (oVarT != null && (hVar = this.j) != null) {
            CapsuleContainer capsuleContainerL = hVar.l();
            CapsuleView capsuleViewF = capsuleContainerL.f(capsuleContainerL.l);
            CapsuleView capsuleViewF2 = capsuleContainerL.f(oVarT.z().b);
            if (capsuleViewF == null || capsuleViewF2 == null) {
                com.oplus.systemui.plugins.common.util.o.B("Capsule", "MultiCapsuleToAppSceneBuilder", "createAnimationScene: wrong! oldCapsuleView=" + capsuleViewF + " newCapsuleView=" + capsuleViewF2, 8);
                return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
            }
            com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVarK = new com.oplus.systemui.plugins.seedling.capsule.animation.H(capsuleContainerL, capsuleViewF, capsuleViewF2, oVarT.z().b(), oVarT.f, this.k, new MultiCapsuleToAppSceneBuilder$createAnimationScene$seizeAnimator$1(1, this, t0.class, "shouldAnimationContinuity", "shouldAnimationContinuity(Lcom/oplus/systemui/plugins/seedling/engine/statemachineengine/Event;)Z", 0), new C0753c(8, seedlingContext, this)).k();
            com.oplus.systemui.plugins.seedling.common.transition.w windowData = this.m;
            if (windowData == null) {
                return hVarK;
            }
            Intrinsics.checkNotNull(windowData);
            Intrinsics.checkNotNullParameter(windowData, "windowData");
            com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar2 = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
            hVar2.t(new C0818h(windowData));
            com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar3 = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
            hVar3.t(hVar2).R(hVarK);
            return hVar3;
        }
        return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final AnimatorSceneType f() {
        return this.l;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final int k() {
        return 1;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void m(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        com.oplus.systemui.plugins.seedling.capsule.h hVar;
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o oVarT = t(event);
        if (oVarT != null && (hVar = this.j) != null) {
            hVar.z(oVarT.z(), false);
        }
        com.oplus.systemui.plugins.seedling.common.transition.w wVar = this.m;
        if (wVar != null) {
            wVar.g.b();
        }
        super.m(seedlingContext, event, finish);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.AbstractC0775n, com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void n(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, v0 finish) {
        com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o oVarT;
        com.oplus.systemui.plugins.seedling.capsule.h hVar;
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        C0822a c0822a = seedlingContext.g;
        if (!(c0822a instanceof C0829c) && !(c0822a instanceof C0832f) && !(c0822a instanceof C0833g) && ((!AbstractC0751b.a() || (!(c0822a instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.y) && !(c0822a instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.N))) && (oVarT = t(event)) != null && (hVar = this.j) != null)) {
            hVar.s(oVarT.z().b);
        }
        super.n(seedlingContext, event, finish);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.AbstractC0775n, com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void o(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, v0 finish) {
        com.oplus.systemui.plugins.seedling.capsule.h hVar;
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o oVarT = t(event);
        if (oVarT != null && (hVar = this.j) != null) {
            hVar.s(oVarT.z().b);
        }
        super.o(seedlingContext, event, finish);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.AbstractC0775n, com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void p(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 1;
        v0 v0Var = (v0) finish;
        com.oplus.systemui.plugins.seedling.common.transition.r.j.t().h(new C0783r0(0, this, v0Var, seedlingContext, event, intRef));
        com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o oVarT = t(event);
        if (oVarT != null) {
            com.oplus.systemui.plugins.seedling.capsule.h hVarS = s(oVarT.f);
            this.j = hVarS;
            if (hVarS != null) {
                AnimatorSceneType animatorSceneType = this.l;
                hVarS.v(animatorSceneType);
                hVarS.y(true, false);
                hVarS.l().setAlpha(1.0f);
                hVarS.z(oVarT.z(), true);
                intRef.element++;
                hVarS.p(animatorSceneType.name(), new s0(0, this, v0Var, seedlingContext, event, intRef));
            }
        }
    }
}
