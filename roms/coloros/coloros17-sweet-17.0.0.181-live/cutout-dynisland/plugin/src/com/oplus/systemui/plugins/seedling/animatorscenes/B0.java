package com.oplus.systemui.plugins.seedling.animatorscenes;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final class B0 implements Function0 {
    public final /* synthetic */ C0 b;
    public final /* synthetic */ com.oplus.systemui.plugins.seedling.statemachine.event.b c;
    public final /* synthetic */ com.oplus.systemui.plugins.seedling.statemachine.fluid.Q d;

    public B0(C0 c0, com.oplus.systemui.plugins.seedling.statemachine.event.b bVar, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q q) {
        this.b = c0;
        this.c = bVar;
        this.d = q;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        C0 c0 = this.b;
        c0.b.post(new A0(c0, 0));
        com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "SimpleSceneBuilder", "createAnimationScene animatorSceneType " + c0.f() + " ");
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVarC = c0.c(this.c, this.d);
        com.heytap.log.collect.auto.d dVarT = hVar.t(hVarC);
        if (!hVarC.o.isEmpty() && c0.j() != 0) {
            dVarT.R(new Z(c0.l(), c0.h(), 150L, c0.f));
        }
        return hVar;
    }
}
