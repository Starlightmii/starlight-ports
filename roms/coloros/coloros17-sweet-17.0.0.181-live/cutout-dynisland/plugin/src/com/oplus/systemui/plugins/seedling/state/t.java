package com.oplus.systemui.plugins.seedling.state;

import android.content.Context;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.AbstractC0825d;
import com.oplus.systemui.plugins.seedling.plugin.ContextHandler;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class t implements com.oplus.systemui.plugins.seedling.engine.statemachineengine.f {
    public final /* synthetic */ u a;

    public t(u uVar) {
        this.a = uVar;
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.statemachineengine.f
    public final void a(AbstractC0825d curState, com.oplus.systemui.plugins.seedling.engine.statemachineengine.r arg) {
        Intrinsics.checkNotNullParameter(curState, "curState");
        Intrinsics.checkNotNullParameter(arg, "arg");
        com.oplus.systemui.plugins.common.util.o.t("Base", "WindowController", "window controller curState: " + curState);
        u.b(this.a, curState, arg);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.systemui.plugins.seedling.engine.statemachineengine.f
    public final void b(AbstractC0825d curState, com.oplus.systemui.plugins.seedling.engine.statemachineengine.r arg) {
        Context pluginCtx;
        Intrinsics.checkNotNullParameter(curState, "curState");
        Intrinsics.checkNotNullParameter(arg, "arg");
        u uVar = this.a;
        u.a(uVar);
        if (uVar.c(uVar.b.optInt("curState", -1))) {
            uVar.f();
        }
        if (!Intrinsics.areEqual(curState.i, "CAPSULE_STATE") || (pluginCtx = ContextHandler.Companion.getInstance().getPluginCtx()) == null) {
            return;
        }
        com.oplus.systemui.plugins.seedling.capsule.n nVar = com.oplus.systemui.plugins.seedling.capsule.i.e.u(pluginCtx).c;
        boolean zJ = nVar != null ? nVar.j() : 1;
        com.heytap.log.a.u("doo state after: ", "Base", "WindowController", zJ);
        if (uVar.e(!zJ)) {
            uVar.f();
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.statemachineengine.f
    public final void c(AbstractC0825d curState, com.oplus.systemui.plugins.seedling.engine.statemachineengine.r arg) {
        Intrinsics.checkNotNullParameter(curState, "curState");
        Intrinsics.checkNotNullParameter(arg, "arg");
    }
}
