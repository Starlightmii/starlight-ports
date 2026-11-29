package com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class i implements com.oplus.systemui.plugins.seedling.base.a {
    public final /* synthetic */ u a;

    public /* synthetic */ i(u uVar) {
        this.a = uVar;
    }

    @Override // com.oplus.systemui.plugins.seedling.base.a
    public void a(Object obj) {
        String item = (String) obj;
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // com.oplus.systemui.plugins.seedling.base.a
    public void d(Object obj) {
        Object obj2;
        String item = (String) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        String strConcat = "onSuccess: item=".concat(item);
        u uVar = this.a;
        uVar.x(strConcat);
        ArrayList arrayList = uVar.m;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            obj2 = arrayList.get(i);
            i++;
            if (Intrinsics.areEqual(((com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj2).a, item)) {
                com.heytap.log.strategy.f.P(new com.oplus.systemui.plugins.seedling.statemachine.event.c("EVENT_CAPSULE_CLICK", u.m(this.a, null, false, false, null, null, 254), new h(uVar, item, (com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj2, 0)));
            }
        }
        obj2 = null;
        com.heytap.log.strategy.f.P(new com.oplus.systemui.plugins.seedling.statemachine.event.c("EVENT_CAPSULE_CLICK", u.m(this.a, null, false, false, null, null, 254), new h(uVar, item, (com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj2, 0)));
    }
}
