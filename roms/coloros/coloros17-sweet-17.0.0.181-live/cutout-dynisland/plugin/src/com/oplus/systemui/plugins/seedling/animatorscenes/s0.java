package com.oplus.systemui.plugins.seedling.animatorscenes;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class s0 implements Function0 {
    public final /* synthetic */ int b;
    public final /* synthetic */ Ref.IntRef c;
    public final /* synthetic */ com.oplus.systemui.plugins.seedling.statemachine.event.b d;
    public final /* synthetic */ com.oplus.systemui.plugins.seedling.statemachine.fluid.Q e;
    public final /* synthetic */ v0 f;
    public final /* synthetic */ AbstractC0775n g;

    public /* synthetic */ s0(int i, AbstractC0775n abstractC0775n, v0 v0Var, com.oplus.systemui.plugins.seedling.statemachine.event.b bVar, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q q, Ref.IntRef intRef) {
        this.b = i;
        this.c = intRef;
        this.g = abstractC0775n;
        this.d = bVar;
        this.e = q;
        this.f = v0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                t0.u(this.c, (t0) this.g, this.d, this.e, this.f);
                break;
            default:
                D0.t(this.c, (D0) this.g, this.d, this.e, this.f);
                break;
        }
        return Unit.a;
    }
}
