package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.content.Context;
import com.oplus.systemui.plugins.r8.C0555t1;
import com.oplus.systemui.plugins.seedling.capsule.animation.C0792a;
import com.oplus.systemui.plugins.seedling.capsule.data.model.ContentState;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainer;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleView;
import com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class G0 extends C0 {
    public final Context i;
    public final boolean j;
    public final boolean k;
    public final AnimatorSceneType l;
    public final com.oplus.systemui.plugins.seedling.card.window.i m;
    public boolean n;

    public /* synthetic */ G0(Context context, int i) {
        this(context, (i & 2) == 0, true);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0050  */
    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h c(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event) {
        com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o oVar;
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVarK;
        com.oplus.systemui.plugins.seedling.card.ui.model.n oldUiState;
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = new StringBuilder("createAnimationScene, animatorSceneType ");
        AnimatorSceneType animatorSceneType = this.l;
        sb.append(animatorSceneType);
        sb.append(".");
        com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "SmallInstantCardCapsuleDisappearByInterruptSceneBuilder", sb.toString());
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(animatorSceneType.name(), true);
        if (!(event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.y)) {
            return hVar;
        }
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVarK2 = null;
        hVarK2 = null;
        hVarK2 = null;
        if (event == null) {
            oVar = null;
        } else {
            com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.q qVar = ((com.oplus.systemui.plugins.seedling.statemachine.fluid.y) event).e;
            if (qVar == null) {
                qVar = null;
            }
            oVar = qVar != null ? qVar.c : null;
            if (oVar == null) {
                oVar = null;
            }
        }
        boolean z = oVar != null ? oVar.f : false;
        com.oplus.systemui.plugins.seedling.capsule.h hVarI = com.oplus.systemui.plugins.seedling.capsule.i.e.u(this.i).i(z);
        CapsuleContainer capsuleContainerL = hVarI != null ? hVarI.l() : null;
        if (capsuleContainerL == null || capsuleContainerL.getAlpha() == 0.0f) {
            hVarK = null;
        } else {
            if (!capsuleContainerL.j()) {
                if (capsuleContainerL.m == ContentState.b) {
                    CapsuleView capsuleViewF = capsuleContainerL.f(capsuleContainerL.l);
                    if (capsuleViewF != null) {
                        boolValueOf = Boolean.valueOf(Math.abs(capsuleViewF.getRight() - capsuleViewF.getLeft()) != 0);
                    } else {
                        boolValueOf = null;
                    }
                    if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                    }
                }
                hVarK = null;
            }
            Intrinsics.checkNotNullParameter(event, "event");
            hVarK = new com.oplus.systemui.plugins.seedling.capsule.animation.A(this.i, z, true, false, event != null ? new C0792a() : null, false, 40).k();
            if (!this.j) {
                s();
                hVar.t(hVarK);
                return hVar;
            }
        }
        com.oplus.systemui.plugins.seedling.card.ui.viewmodel.q qVarY = event != null ? ((com.oplus.systemui.plugins.seedling.statemachine.fluid.y) event).e.y() : null;
        com.oplus.systemui.plugins.seedling.card.window.f fVar = this.m.h;
        InstantContainer instantContainer = fVar != null ? fVar.r : null;
        if (qVarY == null) {
            oldUiState = instantContainer != null ? instantContainer.getOldUiState() : null;
        } else {
            oldUiState = qVarY.i.e;
        }
        if (instantContainer != null && instantContainer.isAttachedToWindow() && instantContainer.getAlpha() != 0.0f) {
            hVarK2 = new C0555t1(2, oldUiState, oldUiState != null ? oldUiState.c : null).k();
        }
        if (hVarK2 != null) {
            hVar.t(hVarK2).U(hVarK);
            return hVar;
        }
        if (hVarK != null) {
            s();
            hVar.t(hVarK);
            return hVar;
        }
        com.oplus.systemui.plugins.common.util.o.B("CapsuleCard", "SmallInstantCardCapsuleDisappearByInterruptSceneBuilder", "build scene failed! instantData=" + qVarY + " instantContainer=" + instantContainer + " eventData=" + oVar + " capsuleContainer=" + capsuleContainerL, 8);
        Unit unit = Unit.a;
        return hVar;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final AnimatorSceneType f() {
        return this.l;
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
        s();
        com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o oVar = null;
        if (event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.y) {
            com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.q qVar = ((com.oplus.systemui.plugins.seedling.statemachine.fluid.y) event).e;
            if (qVar == null) {
                qVar = null;
            }
            com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o oVar2 = qVar != null ? qVar.c : null;
            if (oVar2 != null) {
                oVar = oVar2;
            }
        }
        com.oplus.systemui.plugins.seedling.capsule.h hVarI = com.oplus.systemui.plugins.seedling.capsule.i.e.u(this.i).i(oVar != null ? oVar.f : false);
        if (hVarI != null) {
            hVarI.y(false, false);
            hVarI.u(false, false);
        }
        super.m(seedlingContext, event, finish);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void p(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        com.oplus.systemui.plugins.seedling.capsule.n nVar;
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        if (!(event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.y) || (nVar = com.oplus.systemui.plugins.seedling.capsule.i.e.u(this.i).c) == null) {
            super.p(seedlingContext, event, finish);
            return;
        }
        AnimatorSceneType animatorSceneType = this.l;
        nVar.v(animatorSceneType);
        nVar.p(animatorSceneType.name(), new C0755d((v0) finish, 22));
    }

    public final void s() {
        if (this.n) {
            return;
        }
        boolean z = this.k;
        com.oplus.systemui.plugins.seedling.card.window.i iVar = this.m;
        if (z) {
            com.oplus.systemui.plugins.seedling.card.window.f fVar = iVar.h;
            if (fVar != null) {
                InstantContainer instantContainer = fVar.r;
                instantContainer.setAlpha(0.0f);
                instantContainer.j();
                iVar.j(false);
            }
        } else {
            com.oplus.systemui.plugins.seedling.card.window.f fVar2 = iVar.h;
            if (fVar2 != null) {
                fVar2.r.o();
                fVar2.j();
                com.oplus.systemui.plugins.seedling.card.window.i.o.s(this.i, null).e();
            }
        }
        this.n = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G0(Context context, boolean z, boolean z2) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = context;
        this.j = z;
        this.k = z2;
        this.l = AnimatorSceneType.SMALL_INSTANT_CARD_CAPSULE_DISAPPEAR_BY_INTERRUPT;
        this.m = com.oplus.systemui.plugins.seedling.card.window.i.o.s(context, null);
    }
}
