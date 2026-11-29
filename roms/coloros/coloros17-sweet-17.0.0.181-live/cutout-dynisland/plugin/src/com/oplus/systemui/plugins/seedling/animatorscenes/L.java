package com.oplus.systemui.plugins.seedling.animatorscenes;

import java.io.Serializable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class L implements Function1 {
    public final /* synthetic */ int b;
    public final /* synthetic */ C0 c;
    public final /* synthetic */ Serializable d;
    public final /* synthetic */ Function0 e;

    public /* synthetic */ L(C0 c0, Serializable serializable, Function0 function0, int i) {
        this.b = i;
        this.c = c0;
        this.d = serializable;
        this.e = function0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        com.oplus.systemui.plugins.seedling.common.transition.w wVar = (com.oplus.systemui.plugins.seedling.common.transition.w) obj;
        switch (this.b) {
            case 0:
                N n = (N) this.c;
                n.j.i(false);
                n.p = wVar;
                ((Ref.BooleanRef) this.d).element = true;
                com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "CardToAppWithCapsuleSceneBuilder", " isCondition2Met ");
                ((C0781q) this.e).invoke();
                break;
            case 1:
                com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "LargeInstantCardToCapsuleAndApp", "onPreAnimation, windowData=" + wVar, null, 8);
                C0768j0 c0768j0 = (C0768j0) this.c;
                c0768j0.k.i(false);
                c0768j0.n = wVar;
                Ref.IntRef intRef = (Ref.IntRef) this.d;
                v0 v0Var = (v0) this.e;
                int i = intRef.element - 1;
                intRef.element = i;
                if (i == 0) {
                    v0Var.invoke();
                }
                break;
            default:
                com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "SmallInstantCardToCapsuleAndApp", "onPreAnimation, windowData=" + wVar, null, 8);
                ((H0) this.c).n = wVar;
                Ref.IntRef intRef2 = (Ref.IntRef) this.d;
                v0 v0Var2 = (v0) this.e;
                int i2 = intRef2.element - 1;
                intRef2.element = i2;
                if (i2 == 0) {
                    v0Var2.invoke();
                }
                break;
        }
        return Boolean.TRUE;
    }
}
