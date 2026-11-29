package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.content.Context;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0830d;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0831e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.animatorscenes.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0779p extends C0 {
    public final Context i;
    public final AnimatorSceneType j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0779p(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = context;
        this.j = AnimatorSceneType.CAPSULE_TIPS_APPEAR_OR_DISAPPEAR;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h c(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C0830d) {
            InterfaceC0831e interfaceC0831e = ((C0830d) event).e;
            if (interfaceC0831e instanceof com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) {
                com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o oVar = (com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) interfaceC0831e;
                return new com.oplus.systemui.plugins.seedling.capsule.animation.u(this.i, oVar.f, oVar.z().b()).k();
            }
        }
        return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final AnimatorSceneType f() {
        return this.j;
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
        if (event instanceof C0830d) {
            C0830d c0830d = (C0830d) event;
            if (c0830d.e instanceof com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) {
                com.oplus.systemui.plugins.seedling.capsule.i iVarU = com.oplus.systemui.plugins.seedling.capsule.i.e.u(this.i);
                InterfaceC0831e interfaceC0831e = c0830d.e;
                com.oplus.systemui.plugins.seedling.capsule.h hVarI = iVarU.i(((com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) interfaceC0831e).f);
                if (hVarI != null) {
                    hVarI.z(((com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) interfaceC0831e).z(), false);
                }
            }
        }
        super.m(seedlingContext, event, finish);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void p(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        if (event instanceof C0830d) {
            C0830d c0830d = (C0830d) event;
            if (c0830d.e instanceof com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) {
                com.oplus.systemui.plugins.seedling.capsule.i iVarU = com.oplus.systemui.plugins.seedling.capsule.i.e.u(this.i);
                InterfaceC0831e interfaceC0831e = c0830d.e;
                com.oplus.systemui.plugins.seedling.capsule.h hVarI = iVarU.i(((com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) interfaceC0831e).f);
                if (hVarI != null && hVarI.l().getVisibility() != 0 && ((com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) interfaceC0831e).z().b()) {
                    hVarI.l().setMoonViewShown(true);
                    hVarI.p(this.j.name(), new C0755d((v0) finish, 7));
                    return;
                }
            }
        }
        super.p(seedlingContext, event, finish);
    }
}
