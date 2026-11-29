package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.content.Context;
import android.view.View;
import com.oplus.systemui.plugins.r8.C0299jo;
import com.oplus.systemui.plugins.seedling.capsule.animation.C0800i;
import com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.C0822a;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0829c;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0832f;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0833g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.animatorscenes.k0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0770k0 extends C0 {
    public final Context i;
    public final AnimatorSceneType j;
    public final com.oplus.systemui.plugins.seedling.card.window.i k;
    public boolean l;
    public boolean m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0770k0(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = context;
        this.j = AnimatorSceneType.LARGE_INSTANT_CARD_TO_CAPSULE;
        this.k = com.oplus.systemui.plugins.seedling.card.window.i.o.s(context, null);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h c(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        if (!(event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.z) && !(event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.G)) {
            return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
        }
        com.oplus.systemui.plugins.seedling.card.window.f fVar = this.k.h;
        View view = null;
        InstantContainer instantContainer = fVar != null ? fVar.r : null;
        View instantView = instantContainer != null ? instantContainer.getInstantView() : null;
        StringBuilder sb = new StringBuilder("createAnimationScene, animatorSceneType: ");
        AnimatorSceneType animatorSceneType = this.j;
        sb.append(animatorSceneType);
        sb.append(", instantContainer: ");
        sb.append(instantContainer);
        sb.append(", instantView: ");
        sb.append(instantView);
        com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "LargeInstantCardToCapsule", sb.toString());
        if (instantView != null) {
            com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(animatorSceneType.name(), true);
            if (instantContainer != null) {
                com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVarK = new C0800i(this.i, false, false, new C0753c(this, seedlingContext, 7), 12).k();
                com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVarK2 = new com.oplus.systemui.plugins.seedling.card.animation.A(instantContainer, false, view, 12).k();
                hVarK2.f(new C0299jo(4, this, seedlingContext));
                hVar.t(hVarK2).R(hVarK);
                return hVar;
            }
        }
        return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final AnimatorSceneType f() {
        return this.j;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final boolean g() {
        return false;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final int k() {
        return 5;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void m(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        com.oplus.systemui.plugins.seedling.card.window.i iVar;
        com.oplus.systemui.plugins.seedling.card.window.f fVar;
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        com.oplus.systemui.plugins.seedling.capsule.n nVar = com.oplus.systemui.plugins.seedling.capsule.i.e.u(this.i).c;
        if (nVar != null) {
            nVar.l().setAlpha(1.0f);
            nVar.t();
            nVar.u(false, false);
        }
        if (((event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.z) || (event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.G)) && (fVar = (iVar = this.k).h) != null) {
            InstantContainer instantContainer = fVar.r;
            if (instantContainer != null) {
                instantContainer.o();
            }
            fVar.j();
            iVar.e();
            com.oplus.systemui.plugins.common.util.o.t("StatusBar", "LargeInstantCardToCapsule", "onAfterAnimation, remove view. ");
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
            if (!zR) {
                nVar.l().o();
            }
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
        if ((event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.z) || (event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.G)) {
            StringBuilder sb = new StringBuilder("onPreAnimation animatorSceneType  = ");
            AnimatorSceneType animatorSceneType = this.j;
            sb.append(animatorSceneType);
            sb.append(" ");
            com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "LargeInstantCardToCapsule", sb.toString());
            com.oplus.systemui.plugins.seedling.capsule.n nVar = com.oplus.systemui.plugins.seedling.capsule.i.e.u(this.i).c;
            if (nVar != null) {
                this.k.i(false);
                nVar.v(animatorSceneType);
                nVar.y(true, false);
                nVar.x();
                nVar.p(animatorSceneType.name(), new C0755d((v0) finish, 17));
                return;
            }
        }
        super.p(seedlingContext, event, finish);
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
