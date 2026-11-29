package com.oplus.systemui.plugins.seedling.animatorscenes;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.animatorscenes.i0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0766i0 implements Function0 {
    public final /* synthetic */ int b;
    public final /* synthetic */ Ref.IntRef c;
    public final /* synthetic */ v0 d;

    public /* synthetic */ C0766i0(Ref.IntRef intRef, v0 v0Var, int i) {
        this.b = i;
        this.c = intRef;
        this.d = v0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                Ref.IntRef intRef = this.c;
                v0 v0Var = this.d;
                int i = intRef.element - 1;
                intRef.element = i;
                if (i == 0) {
                    v0Var.invoke();
                }
                break;
            default:
                Ref.IntRef intRef2 = this.c;
                v0 v0Var2 = this.d;
                int i2 = intRef2.element - 1;
                intRef2.element = i2;
                if (i2 == 0) {
                    v0Var2.invoke();
                }
                break;
        }
        return Unit.a;
    }
}
