package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.content.Context;
import com.oplus.systemui.plugins.r8.C0560t6;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainer;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleView;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0835i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class A extends AbstractC0775n {
    public final AnimatorSceneType k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.k = AnimatorSceneType.CAPSULE_WIDTH_CHANGE;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h c(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event) {
        com.oplus.systemui.plugins.seedling.capsule.h hVar;
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        if ((event instanceof C0835i) && (hVar = this.j) != null) {
            CapsuleContainer capsuleContainer = hVar.l();
            CapsuleView capsuleView = capsuleContainer.f(capsuleContainer.l);
            if (capsuleView != null) {
                com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.A a = ((C0835i) event).e;
                com.oplus.systemui.plugins.seedling.capsule.data.model.c animationData = a.c;
                boolean z = a.b.a;
                Intrinsics.checkNotNullParameter(capsuleContainer, "capsuleContainer");
                Intrinsics.checkNotNullParameter(capsuleView, "capsuleView");
                Intrinsics.checkNotNullParameter(animationData, "animationData");
                C0560t6 c0560t6 = new C0560t6();
                c0560t6.c = capsuleContainer;
                c0560t6.d = capsuleView;
                c0560t6.e = animationData;
                c0560t6.b = z;
                return c0560t6.k();
            }
        }
        return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final AnimatorSceneType f() {
        return this.k;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final int k() {
        return 1;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.AbstractC0775n, com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void p(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        if (event instanceof C0835i) {
            com.oplus.systemui.plugins.seedling.capsule.h hVarS = s(((C0835i) event).e.b.a);
            this.j = hVarS;
            if (hVarS != null) {
                AnimatorSceneType animatorSceneType = this.k;
                hVarS.v(animatorSceneType);
                hVarS.p(animatorSceneType.name(), new C0755d((v0) finish, 11));
                return;
            }
        }
        super.p(seedlingContext, event, finish);
    }
}
