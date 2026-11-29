package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.content.Context;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.C0822a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.animatorscenes.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0775n extends C0 {
    public final Context i;
    public com.oplus.systemui.plugins.seedling.capsule.h j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC0775n(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = context;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public void n(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, v0 finish) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        boolean zH = com.heytap.log.core.bean.b.H(seedlingContext.g);
        com.oplus.systemui.plugins.seedling.capsule.h hVar = this.j;
        if (hVar != null) {
            hVar.u(true, zH);
        }
        super.n(seedlingContext, event, finish);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public void o(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, v0 finish) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        com.oplus.systemui.plugins.seedling.capsule.h hVar = this.j;
        if (hVar != null) {
            hVar.u(false, false);
        }
        super.o(seedlingContext, event, finish);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public void p(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        if (this.j == null) {
            this.j = s(false);
        }
        com.oplus.systemui.plugins.seedling.capsule.h hVar = this.j;
        if (hVar != null) {
            hVar.v(f());
        }
        super.p(seedlingContext, event, finish);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final boolean r(C0822a c0822a) {
        return com.heytap.log.core.bean.b.H(c0822a);
    }

    public final com.oplus.systemui.plugins.seedling.capsule.h s(boolean z) {
        return com.oplus.systemui.plugins.seedling.capsule.i.e.u(this.i).i(z);
    }
}
