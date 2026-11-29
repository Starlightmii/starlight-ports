package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.content.Context;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainer;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleView;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.C0822a;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0829c;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0830d;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0832f;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0833g;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0831e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.animatorscenes.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0773m extends AbstractC0775n {
    public final boolean k;
    public final AnimatorSceneType l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0773m(Context context, boolean z) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.k = z;
        this.l = AnimatorSceneType.CAPSULE_SEIZE;
    }

    public static com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o t(com.oplus.systemui.plugins.seedling.statemachine.fluid.Q q) {
        if (q instanceof C0830d) {
            InterfaceC0831e interfaceC0831e = ((C0830d) q).e;
            if (interfaceC0831e instanceof com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) {
                return (com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) interfaceC0831e;
            }
        }
        if (!(q instanceof C0833g)) {
            return null;
        }
        InterfaceC0831e interfaceC0831e2 = ((C0833g) q).e;
        if (interfaceC0831e2 instanceof com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) {
            return (com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) interfaceC0831e2;
        }
        return null;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h c(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o oVarT = t(event);
        if (oVarT != null) {
            if (oVarT.g.t()) {
                return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
            }
            com.oplus.systemui.plugins.seedling.capsule.h hVar = this.j;
            if (hVar != null) {
                CapsuleContainer capsuleContainerL = hVar.l();
                CapsuleView capsuleViewF = capsuleContainerL.f(capsuleContainerL.l);
                CapsuleView capsuleViewF2 = capsuleContainerL.f(oVarT.z().b);
                if (capsuleViewF != null && capsuleViewF2 != null) {
                    com.oplus.systemui.plugins.seedling.capsule.h hVar2 = this.j;
                    if (hVar2 != null && (capsuleViewF2.getMeasuredWidth() != capsuleViewF2.getWidth() || capsuleViewF2.getMeasuredHeight() != capsuleViewF2.getHeight())) {
                        int measuredWidth = (hVar2.l().getMeasuredWidth() - capsuleViewF2.getMeasuredWidth()) / 2;
                        int measuredHeight = (hVar2.l().getMeasuredHeight() - capsuleViewF2.getMeasuredHeight()) / 2;
                        capsuleViewF2.setLeftTopRightBottom(measuredWidth, measuredHeight, capsuleViewF2.getMeasuredWidth() + measuredWidth, capsuleViewF2.getMeasuredHeight() + measuredHeight);
                    }
                    return new com.oplus.systemui.plugins.seedling.capsule.animation.H(capsuleContainerL, capsuleViewF, capsuleViewF2, oVarT.z().b(), oVarT.f, this.k, new CapsuleSeizeSceneBuilder$createAnimationScene$1$1$1(1, this, C0773m.class, "shouldAnimationContinuity", "shouldAnimationContinuity(Lcom/oplus/systemui/plugins/seedling/engine/statemachineengine/Event;)Z", 0), new C0753c(2, seedlingContext, this)).k();
                }
                com.oplus.systemui.plugins.common.util.o.B("Capsule", "CapsuleSeizeSceneBuilder", "createAnimationScene: wrong! oldCapsuleView=" + capsuleViewF + " newCapsuleView=" + capsuleViewF2, 8);
            }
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
                hVarS.p(animatorSceneType.name(), new C0755d((v0) finish, 6));
                return;
            }
        }
        super.p(seedlingContext, event, finish);
    }
}
