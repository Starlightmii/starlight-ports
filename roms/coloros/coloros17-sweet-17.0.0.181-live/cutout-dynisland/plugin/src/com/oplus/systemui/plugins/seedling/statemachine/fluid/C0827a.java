package com.oplus.systemui.plugins.seedling.statemachine.fluid;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.statemachine.fluid.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0827a extends com.oplus.systemui.plugins.seedling.engine.taskengine.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0827a(String name) {
        super(name);
        Intrinsics.checkNotNullParameter(name, "name");
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.taskengine.a
    public final void p(Object obj) {
        com.oplus.systemui.plugins.seedling.engine.statemachineengine.r arg = (com.oplus.systemui.plugins.seedling.engine.statemachineengine.r) obj;
        Intrinsics.checkNotNullParameter(arg, "arg");
        com.oplus.systemui.plugins.common.util.o.d("StateMachine", "FluidAction", "run action " + this.i, null, 8);
        j();
    }
}
