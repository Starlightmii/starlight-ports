package com.oplus.systemui.plugins.seedling.animatorscenes;

import com.oplus.systemui.plugins.seedling.statemachine.event.AnimatorStatus;
import java.util.function.BiConsumer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y0 implements BiConsumer {
    public final /* synthetic */ int a;
    public final /* synthetic */ C0 b;
    public final /* synthetic */ com.oplus.systemui.plugins.seedling.statemachine.event.b c;
    public final /* synthetic */ com.oplus.systemui.plugins.seedling.statemachine.fluid.Q d;

    public /* synthetic */ y0(C0 c0, com.oplus.systemui.plugins.seedling.statemachine.event.b bVar, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q q, int i) {
        this.a = i;
        this.b = c0;
        this.c = bVar;
        this.d = q;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        com.oplus.systemui.plugins.seedling.engine.statemachineengine.r rVar = (com.oplus.systemui.plugins.seedling.engine.statemachineengine.r) obj;
        com.oplus.systemui.plugins.seedling.engine.taskengine.f token = (com.oplus.systemui.plugins.seedling.engine.taskengine.f) obj2;
        switch (this.a) {
            case 0:
                Intrinsics.checkNotNullParameter(rVar, "<unused var>");
                Intrinsics.checkNotNullParameter(token, "token");
                C0 c0 = this.b;
                c0.d();
                String name = c0.getName();
                com.oplus.systemui.plugins.seedling.statemachine.event.b bVar = this.c;
                com.oplus.systemui.plugins.common.util.o.t("StatusBar", "SimpleSceneBuilder", "afterAction " + name + ", statue: " + bVar.n);
                AnimatorStatus animatorStatus = bVar.n;
                AnimatorStatus animatorStatus2 = AnimatorStatus.d;
                com.oplus.systemui.plugins.seedling.statemachine.fluid.Q q = this.d;
                if (animatorStatus == animatorStatus2) {
                    c0.n(bVar, q, new v0(1, token));
                } else {
                    c0.o(bVar, q, new v0(2, token));
                }
                com.oplus.systemui.plugins.common.util.o.t("StatusBar", "SimpleSceneBuilder", "afterAction end animatorSceneType " + c0.getName());
                if (c0.e) {
                    c0.b.post(new A0(c0, 1));
                }
                break;
            default:
                Intrinsics.checkNotNullParameter(rVar, "<unused var>");
                Intrinsics.checkNotNullParameter(token, "token");
                C0 c1 = this.b;
                com.oplus.systemui.plugins.common.util.o.t("StatusBar", "SimpleSceneBuilder", "preAction " + c1.getName());
                boolean zG = c1.g();
                com.oplus.systemui.plugins.seedling.statemachine.event.b bVar2 = this.c;
                bVar2.m = zG;
                c1.p(bVar2, this.d, new v0(0, token));
                break;
        }
    }
}
