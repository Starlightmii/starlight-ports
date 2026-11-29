package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.content.Context;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0830d;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0831e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.animatorscenes.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0791z extends AbstractC0775n {
    public final AnimatorSceneType k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0791z(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.k = AnimatorSceneType.CAPSULE_UPDATE_DATA_WITHOUT_ANIM;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h c(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final AnimatorSceneType f() {
        return this.k;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final int k() {
        return 0;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.AbstractC0775n, com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void p(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        if (event instanceof C0830d) {
            C0830d c0830d = (C0830d) event;
            InterfaceC0831e interfaceC0831e = c0830d.e;
            if (interfaceC0831e instanceof com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) {
                com.oplus.systemui.plugins.seedling.capsule.h hVarS = s(((com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) interfaceC0831e).f);
                this.j = hVarS;
                if (hVarS != null) {
                    hVarS.z(((com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) c0830d.e).z(), false);
                    hVarS.t();
                }
            }
        }
        super.p(seedlingContext, event, finish);
    }
}
