package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.content.Context;
import com.oplus.systemui.plugins.seedling.capsule.animation.C0792a;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainer;
import com.oplus.systemui.plugins.seedling.card.animation.C0812b;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.C0822a;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0829c;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0830d;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0832f;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0833g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.animatorscenes.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0769k extends AbstractC0775n {
    public final Context k;
    public final boolean l;
    public final AnimatorSceneType m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0769k(Context context, boolean z) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.k = context;
        this.l = z;
        this.m = AnimatorSceneType.CAPSULE_DISAPPEAR;
    }

    public static com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o t(com.oplus.systemui.plugins.seedling.statemachine.fluid.Q q) {
        if ((q instanceof C0830d) || (q instanceof C0833g)) {
            com.oplus.systemui.plugins.seedling.statemachine.fluid.x xVarH = q.h();
            if (xVarH instanceof com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) {
                return (com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) xVarH;
            }
        } else if (q instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.y) {
            com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.q qVar = ((com.oplus.systemui.plugins.seedling.statemachine.fluid.y) q).e;
            if (qVar == null) {
                qVar = null;
            }
            com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o oVar = qVar != null ? qVar.c : null;
            if (oVar != null) {
                return oVar;
            }
        }
        return null;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h c(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o oVarT = t(event);
        if (oVarT != null) {
            boolean zA = AbstractC0751b.a();
            com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.u uVar = oVarT.g;
            if (zA && !(event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.y) && uVar.t()) {
                return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
            }
            if (!AbstractC0751b.a() && uVar.t()) {
                return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
            }
            Intrinsics.checkNotNullParameter(event, "event");
            return new com.oplus.systemui.plugins.seedling.capsule.animation.A(this.k, oVarT.f, this.l, false, event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.y ? new C0792a() : null, false, 40).k();
        }
        if (event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.M) {
            com.oplus.systemui.plugins.seedling.statemachine.fluid.O o = ((com.oplus.systemui.plugins.seedling.statemachine.fluid.M) event).e;
            if ((o instanceof com.oplus.systemui.plugins.seedling.card.ui.viewmodel.n) && !((com.oplus.systemui.plugins.seedling.card.ui.viewmodel.n) o).c) {
                com.oplus.systemui.plugins.seedling.capsule.n nVar = com.oplus.systemui.plugins.seedling.capsule.i.e.u(this.k).c;
                CapsuleContainer capsuleContainerL = nVar != null ? nVar.l() : null;
                if (capsuleContainerL != null) {
                    com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(this.m.name(), true);
                    hVar.t(new C0812b(capsuleContainerL, capsuleContainerL.getAlpha(), capsuleContainerL.getAlpha(), 50L, 0, (byte) 0));
                    return hVar;
                }
            }
        }
        return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final AnimatorSceneType f() {
        return this.m;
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
        com.oplus.systemui.plugins.seedling.capsule.h hVar;
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        com.oplus.systemui.plugins.common.util.o.d("Capsule", "CapsuleDisappearSceneBuilder", "onAfterAnimationCancelledevent=" + event + " interruptEvent=" + seedlingContext.g, null, 8);
        C0822a c0822a = seedlingContext.g;
        if (!(c0822a instanceof C0829c) && !(c0822a instanceof C0832f) && !(c0822a instanceof C0833g) && (!AbstractC0751b.a() || (!(c0822a instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.y) && !(c0822a instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.N)))) {
            com.oplus.systemui.plugins.seedling.capsule.h hVar2 = this.j;
            if (hVar2 != null) {
                hVar2.t();
            }
            if (Intrinsics.areEqual(com.oplus.systemui.plugins.seedling.statemachine.i.b(), "START_STATE") && (hVar = this.j) != null) {
                hVar.y(false, false);
            }
        }
        super.n(seedlingContext, event, finish);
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
                AnimatorSceneType animatorSceneType = this.m;
                hVarS.v(animatorSceneType);
                hVarS.p(animatorSceneType.name(), new C0755d((v0) finish, 5));
                return;
            }
        }
        super.p(seedlingContext, event, finish);
    }
}
