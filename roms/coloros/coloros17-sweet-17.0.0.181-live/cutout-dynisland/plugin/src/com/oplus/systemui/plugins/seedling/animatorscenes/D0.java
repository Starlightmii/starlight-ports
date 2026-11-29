package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.content.Context;
import com.oplus.systemui.plugins.seedling.card.animation.C0818h;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.C0822a;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0829c;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0832f;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0833g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes2.dex */
public final class D0 extends AbstractC0775n {
    public final Context k;
    public final AnimatorSceneType l;
    public com.oplus.systemui.plugins.seedling.common.transition.w m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D0(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.k = context;
        this.l = AnimatorSceneType.SINGLE_CAPSULE_TO_APP;
    }

    public static final void t(Ref.IntRef intRef, D0 d0, com.oplus.systemui.plugins.seedling.statemachine.event.b bVar, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q q, v0 v0Var) {
        int i = intRef.element - 1;
        intRef.element = i;
        if (i == 0) {
            super.p(bVar, q, v0Var);
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h c(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        com.oplus.systemui.plugins.common.util.o.d("Capsule", "SingleCapsuleToAppSceneBuilder", "createAnimationScene, windowData=" + this.m + ", event=" + event, null, 8);
        if (!(event instanceof C0829c)) {
            return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
        }
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVarK = new com.oplus.systemui.plugins.seedling.capsule.animation.A(this.k, ((C0829c) event).e.f, false, false, null, false, 60).k();
        com.oplus.systemui.plugins.seedling.common.transition.w windowData = this.m;
        if (windowData == null) {
            return hVarK;
        }
        Intrinsics.checkNotNull(windowData);
        Intrinsics.checkNotNullParameter(windowData, "windowData");
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
        hVar.t(new C0818h(windowData));
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar2 = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
        hVar2.t(hVar).R(hVarK);
        return hVar2;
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
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        com.oplus.systemui.plugins.common.util.o.d("Capsule", "SingleCapsuleToAppSceneBuilder", "onAfterAnimation, event=" + event, null, 8);
        if (event instanceof C0829c) {
            com.oplus.systemui.plugins.seedling.capsule.h hVar = this.j;
            if (hVar != null) {
                hVar.z(((C0829c) event).e.z(), false);
            }
            com.oplus.systemui.plugins.seedling.common.transition.w wVar = this.m;
            if (wVar != null) {
                wVar.g.b();
            }
        }
        super.m(seedlingContext, event, finish);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.AbstractC0775n, com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void n(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, v0 finish) {
        com.oplus.systemui.plugins.seedling.capsule.h hVar;
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        C0822a c0822a = seedlingContext.g;
        if (!(c0822a instanceof C0829c) && !(c0822a instanceof C0832f) && !(c0822a instanceof C0833g) && ((!AbstractC0751b.a() || (!(c0822a instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.y) && !(c0822a instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.N))) && (hVar = this.j) != null)) {
            hVar.t();
        }
        super.n(seedlingContext, event, finish);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.AbstractC0775n, com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void p(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 1;
        v0 v0Var = (v0) finish;
        com.oplus.systemui.plugins.seedling.common.transition.r.j.t().h(new C0783r0(1, this, v0Var, seedlingContext, event, intRef));
        com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o oVar = event instanceof C0829c ? ((C0829c) event).e : null;
        if (oVar != null) {
            com.oplus.systemui.plugins.seedling.capsule.h hVarS = s(oVar.f);
            this.j = hVarS;
            if (hVarS != null) {
                intRef.element++;
                hVarS.p(this.l.name(), new s0(1, this, v0Var, seedlingContext, event, intRef));
            }
        }
    }
}
