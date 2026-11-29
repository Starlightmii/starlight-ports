package com.oplus.systemui.plugins.seedling.animatorscenes;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.animatorscenes.r0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0783r0 implements Function1 {
    public final /* synthetic */ int b;
    public final /* synthetic */ Ref.IntRef c;
    public final /* synthetic */ com.oplus.systemui.plugins.seedling.statemachine.event.b d;
    public final /* synthetic */ com.oplus.systemui.plugins.seedling.statemachine.fluid.Q e;
    public final /* synthetic */ v0 f;
    public final /* synthetic */ AbstractC0775n g;

    public /* synthetic */ C0783r0(int i, AbstractC0775n abstractC0775n, v0 v0Var, com.oplus.systemui.plugins.seedling.statemachine.event.b bVar, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q q, Ref.IntRef intRef) {
        this.b = i;
        this.g = abstractC0775n;
        this.c = intRef;
        this.d = bVar;
        this.e = q;
        this.f = v0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        com.oplus.systemui.plugins.seedling.common.transition.w wVar = (com.oplus.systemui.plugins.seedling.common.transition.w) obj;
        switch (this.b) {
            case 0:
                com.oplus.systemui.plugins.common.util.o.d("Capsule", "MultiCapsuleToAppSceneBuilder", "onPreAnimation, windowData=" + wVar, null, 8);
                t0 t0Var = (t0) this.g;
                t0Var.m = wVar;
                t0.u(this.c, t0Var, this.d, this.e, this.f);
                break;
            default:
                com.oplus.systemui.plugins.common.util.o.d("Capsule", "SingleCapsuleToAppSceneBuilder", "onPreAnimation, windowData=" + wVar, null, 8);
                D0 d0 = (D0) this.g;
                d0.m = wVar;
                D0.t(this.c, d0, this.d, this.e, this.f);
                break;
        }
        return Boolean.TRUE;
    }
}
