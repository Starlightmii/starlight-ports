package com.oplus.systemui.plugins.r8;

import java.util.function.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class N7 implements Function {
    public final /* synthetic */ int a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ N7(int i, Function1 function1) {
        this.a = i;
        this.b = function1;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.a) {
            case 0:
                Function1 tmp0 = this.b;
                Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
                return (M7) tmp0.invoke(obj);
            case 1:
                Function1 tmp1 = this.b;
                Intrinsics.checkNotNullParameter(tmp1, "$tmp0");
                return (M5) tmp1.invoke(obj);
            case 2:
                Function1 tmp2 = this.b;
                Intrinsics.checkNotNullParameter(tmp2, "$tmp0");
                return (C0687xl) tmp2.invoke(obj);
            default:
                Function1 tmp3 = this.b;
                Intrinsics.checkNotNullParameter(tmp3, "$tmp0");
                return (I5) tmp3.invoke(obj);
        }
    }
}
