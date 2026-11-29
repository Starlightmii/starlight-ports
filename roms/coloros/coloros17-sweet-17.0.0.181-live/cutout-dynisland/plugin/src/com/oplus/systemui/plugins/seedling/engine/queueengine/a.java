package com.oplus.systemui.plugins.seedling.engine.queueengine;

import com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.f;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.C0822a;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a implements c {
    public final /* synthetic */ int a;

    public /* synthetic */ a(int i) {
        this.a = i;
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.queueengine.c
    public final EnqueueResult a(C0822a c0822a, com.oplus.systemui.plugins.baseservice.common.d operator) {
        switch (this.a) {
            case 0:
                Intrinsics.checkNotNullParameter(operator, "operator");
                e eVar = (e) operator.c;
                if (eVar.c.size() >= Integer.MAX_VALUE) {
                    return EnqueueResult.d;
                }
                eVar.c.add(0, c0822a);
                return EnqueueResult.b;
            case 1:
                Intrinsics.checkNotNullParameter(operator, "operator");
                e eVar2 = (e) operator.c;
                return eVar2.c.size() < Integer.MAX_VALUE ? eVar2.c.add(c0822a) : false ? EnqueueResult.b : EnqueueResult.d;
            default:
                Intrinsics.checkNotNullParameter(operator, "operator");
                e eVar3 = (e) operator.c;
                boolean zIsEmpty = eVar3.c.isEmpty();
                while (true) {
                    ArrayList arrayList = eVar3.c;
                    if (arrayList.isEmpty()) {
                        if (arrayList.add(c0822a)) {
                            return EnqueueResult.b;
                        }
                        if (!zIsEmpty) {
                            eVar3.c();
                        }
                        return EnqueueResult.d;
                    }
                    Object objRemove = arrayList.remove(0);
                    com.oplus.systemui.plugins.seedling.engine.utils.d dVar = ((e) operator.c).h;
                    if (dVar != null) {
                        dVar.c(new f(3, objRemove));
                    }
                }
                break;
        }
    }
}
