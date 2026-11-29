package com.oplus.systemui.plugins.seedling.data.config;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Function1 {
    public final /* synthetic */ int b;
    public final /* synthetic */ g c;

    public /* synthetic */ f(g gVar, int i) {
        this.b = i;
        this.c = gVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Map it = (Map) obj;
        switch (this.b) {
            case 0:
                Intrinsics.checkNotNullParameter(it, "it");
                this.c.b(it);
                break;
            case 1:
                Intrinsics.checkNotNullParameter(it, "valueMap");
                this.c.b(it);
                break;
            default:
                Intrinsics.checkNotNullParameter(it, "valueMap");
                this.c.b(it);
                break;
        }
        return Unit.a;
    }
}
