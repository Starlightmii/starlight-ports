package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.content.Context;
import com.oplus.systemui.plugins.seedling.card.animation.C0812b;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardContainer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class S extends J {
    public final Context l;
    public final AnimatorSceneType m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.l = context;
        this.m = AnimatorSceneType.CARD_TO_CAPSULE_WITHOUT_ANIM;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h c(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(this.m.name(), true);
        if (this.k) {
            hVar.t(s());
            return hVar;
        }
        com.oplus.systemui.plugins.seedling.capsule.n nVar = com.oplus.systemui.plugins.seedling.capsule.i.e.u(this.l).c;
        if (nVar != null) {
            hVar.t(new C0812b(nVar.l(), 0.0f, 0.0f, 100L, 0, (byte) 0));
        }
        return hVar;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final AnimatorSceneType f() {
        return this.m;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final int i() {
        return 0;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final int k() {
        return 0;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.J, com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void m(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        com.oplus.systemui.plugins.seedling.capsule.n nVar = com.oplus.systemui.plugins.seedling.capsule.i.e.u(this.l).c;
        if (nVar != null) {
            nVar.l().setAlpha(1.0f);
            nVar.u(false, false);
        }
        if (this.k) {
            u(1.0f);
            com.oplus.systemui.plugins.seedling.card.window.i iVar = this.j;
            com.oplus.systemui.plugins.seedling.card.window.d dVar = iVar.l;
            if (dVar != null) {
                dVar.l();
            }
            iVar.e();
        }
        super.m(seedlingContext, event, finish);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void p(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        CardContainer cardContainer;
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        if (!this.k) {
            com.oplus.systemui.plugins.seedling.card.window.i iVar = this.j;
            com.oplus.systemui.plugins.seedling.card.window.d dVar = iVar.l;
            if (dVar != null && (cardContainer = dVar.s) != null) {
                cardContainer.setVisibility(4);
            }
            u(1.0f);
            com.oplus.systemui.plugins.seedling.card.window.d dVar2 = iVar.l;
            if (dVar2 != null) {
                dVar2.l();
            }
            iVar.e();
        }
        com.oplus.systemui.plugins.seedling.capsule.n nVar = com.oplus.systemui.plugins.seedling.capsule.i.e.u(this.l).c;
        if (nVar == null) {
            super.p(seedlingContext, event, finish);
            return;
        }
        AnimatorSceneType animatorSceneType = this.m;
        nVar.v(animatorSceneType);
        nVar.y(true, false);
        nVar.l().setAlpha(0.0f);
        nVar.t();
        nVar.p(animatorSceneType.name(), finish);
    }
}
