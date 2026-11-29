package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.content.Context;
import com.oplus.systemui.plugins.seedling.capsule.animation.C0792a;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardContainer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class F extends J {
    public final Context l;
    public final boolean m;
    public final AnimatorSceneType n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(Context context, boolean z) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.l = context;
        this.m = z;
        this.n = AnimatorSceneType.CARD_CAPSULE_DISAPPEAR_BY_INTERRUPT;
    }

    public static com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o x(com.oplus.systemui.plugins.seedling.statemachine.fluid.Q q) {
        if (q instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.y) {
            return ((com.oplus.systemui.plugins.seedling.statemachine.fluid.y) q).e.c;
        }
        return null;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h c(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event) {
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVarT;
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        com.oplus.systemui.plugins.seedling.card.ui.view.e eVar = this.j.g;
        CardContainer cardContainer = eVar != null ? eVar.getCardContainer() : null;
        boolean z = true;
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(this.n.name(), true);
        if (cardContainer == null || !cardContainer.isAttachedToWindow()) {
            hVarT = null;
        } else if (this.m) {
            hVarT = t();
        } else {
            com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVarK = new com.oplus.systemui.plugins.seedling.card.animation.m(cardContainer.getCardViews(), cardContainer, z, 4).k();
            hVarK.f(new E(cardContainer, 0));
            hVarT = hVarK;
        }
        com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o oVarX = x(event);
        boolean z2 = oVarX != null ? oVarX.f : false;
        Intrinsics.checkNotNullParameter(event, "event");
        hVar.t(new com.oplus.systemui.plugins.seedling.capsule.animation.A(this.l, z2, true, false, event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.y ? new C0792a() : null, false, 32).k()).U(hVarT);
        return hVar;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final AnimatorSceneType f() {
        return this.n;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final int k() {
        return 3;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.J, com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void m(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        if (Intrinsics.areEqual(com.oplus.systemui.plugins.seedling.statemachine.i.b(), "CARD_STATE_AUTO")) {
            u(0.0f);
            this.j.j(false);
        } else {
            u(1.0f);
            v();
        }
        com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o oVarX = x(event);
        com.oplus.systemui.plugins.seedling.capsule.h hVarI = com.oplus.systemui.plugins.seedling.capsule.i.e.u(this.l).i(oVarX != null ? oVarX.f : false);
        if (hVarI != null) {
            hVarI.y(false, false);
            hVarI.u(false, false);
        }
        super.m(seedlingContext, event, finish);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void p(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        this.j.i(false);
        com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o oVarX = x(event);
        com.oplus.systemui.plugins.seedling.capsule.h hVarI = com.oplus.systemui.plugins.seedling.capsule.i.e.u(this.l).i(oVarX != null ? oVarX.f : false);
        if (hVarI == null) {
            super.p(seedlingContext, event, finish);
            return;
        }
        AnimatorSceneType animatorSceneType = this.n;
        hVarI.v(animatorSceneType);
        hVarI.p(animatorSceneType.name(), new C0755d((v0) finish, 12));
    }
}
