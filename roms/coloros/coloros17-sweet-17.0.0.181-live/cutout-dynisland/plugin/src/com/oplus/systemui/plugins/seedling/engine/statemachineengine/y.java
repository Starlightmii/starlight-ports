package com.oplus.systemui.plugins.seedling.engine.statemachineengine;

import com.oplus.systemui.plugins.seedling.engine.queueengine.EnqueueResult;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class y implements z {
    public static final y b = new y(0);
    public static final y c = new y(1);
    public final /* synthetic */ int a;

    public /* synthetic */ y(int i) {
        this.a = i;
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.queueengine.c
    public final EnqueueResult a(C0822a element, com.oplus.systemui.plugins.baseservice.common.d operator) {
        switch (this.a) {
            case 0:
                Intrinsics.checkNotNullParameter(element, "element");
                Intrinsics.checkNotNullParameter(operator, "operator");
                com.oplus.systemui.plugins.seedling.engine.queueengine.e eVar = (com.oplus.systemui.plugins.seedling.engine.queueengine.e) operator.c;
                if (!eVar.c.isEmpty()) {
                    while (true) {
                        ArrayList arrayList = eVar.c;
                        if (arrayList.isEmpty()) {
                            eVar.c();
                        } else {
                            Object objRemove = arrayList.remove(0);
                            com.oplus.systemui.plugins.seedling.engine.utils.d dVar = ((com.oplus.systemui.plugins.seedling.engine.queueengine.e) operator.c).h;
                            if (dVar != null) {
                                dVar.c(new com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.f(3, objRemove));
                            }
                        }
                    }
                }
                return EnqueueResult.b;
            default:
                Intrinsics.checkNotNullParameter(element, "element");
                Intrinsics.checkNotNullParameter(operator, "operator");
                return EnqueueResult.d;
        }
    }
}
