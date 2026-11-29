package com.oplus.systemui.plugins.seedling.engine.queueengine;

import com.oplus.systemui.plugins.seedling.engine.statemachineengine.C0822a;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b implements c {
    public final ArrayList a;

    public b(List strategies) {
        Intrinsics.checkNotNullParameter(strategies, "strategies");
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        arrayList.addAll(strategies);
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.queueengine.c
    public final EnqueueResult a(C0822a c0822a, com.oplus.systemui.plugins.baseservice.common.d operator) {
        Intrinsics.checkNotNullParameter(operator, "operator");
        ArrayList arrayList = this.a;
        EnqueueResult enqueueResultA = ((c) arrayList.get(0)).a(c0822a, operator);
        int i = 1;
        while (i < arrayList.size()) {
            int i2 = i + 1;
            EnqueueResult enqueueResultA2 = ((c) arrayList.get(i)).a(c0822a, operator);
            EnqueueResult enqueueResult = EnqueueResult.b;
            enqueueResultA = (enqueueResultA == enqueueResult || enqueueResultA2 == enqueueResult || enqueueResultA == (enqueueResult = EnqueueResult.c) || enqueueResultA2 == enqueueResult) ? enqueueResult : EnqueueResult.d;
            i = i2;
        }
        return enqueueResultA;
    }
}
