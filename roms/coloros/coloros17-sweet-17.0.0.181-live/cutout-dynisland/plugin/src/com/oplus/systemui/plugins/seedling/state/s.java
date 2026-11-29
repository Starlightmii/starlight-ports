package com.oplus.systemui.plugins.seedling.state;

import android.content.Context;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.AbstractC0825d;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.InterfaceC0826e;
import com.oplus.systemui.plugins.seedling.plugin.ContextHandler;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class s implements InterfaceC0826e {
    public final /* synthetic */ u a;

    public s(u uVar) {
        this.a = uVar;
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.statemachineengine.InterfaceC0826e
    public final void a(AbstractC0825d source, AbstractC0825d target, com.oplus.systemui.plugins.seedling.engine.statemachineengine.r arg) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(arg, "arg");
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.statemachineengine.InterfaceC0826e
    public final void b(AbstractC0825d source, AbstractC0825d target, com.oplus.systemui.plugins.seedling.engine.statemachineengine.r arg) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(arg, "arg");
        com.oplus.systemui.plugins.common.util.o.d("Base", "WindowController", "window controller target: " + target, null, 8);
        u.b(this.a, target, arg);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.systemui.plugins.seedling.engine.statemachineengine.InterfaceC0826e
    public final void c(AbstractC0825d source, AbstractC0825d target, com.oplus.systemui.plugins.seedling.engine.statemachineengine.r arg) {
        Context pluginCtx;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(arg, "arg");
        u uVar = this.a;
        u.a(uVar);
        if (uVar.c(uVar.b.optInt("curState", -1))) {
            uVar.f();
        }
        if (!Intrinsics.areEqual(target.i, "CAPSULE_STATE") || (pluginCtx = ContextHandler.Companion.getInstance().getPluginCtx()) == null) {
            return;
        }
        com.oplus.systemui.plugins.seedling.capsule.n nVar = com.oplus.systemui.plugins.seedling.capsule.i.e.u(pluginCtx).c;
        boolean zJ = nVar != null ? nVar.j() : 1;
        if (uVar.e(!zJ)) {
            com.oplus.systemui.plugins.common.util.o.t("Base", "WindowController", "state after: " + zJ);
            uVar.f();
        }
    }
}
