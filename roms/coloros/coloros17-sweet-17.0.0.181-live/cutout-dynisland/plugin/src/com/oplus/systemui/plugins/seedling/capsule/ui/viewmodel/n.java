package com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel;

import com.oplus.systemui.plugins.seedling.statemachine.fluid.O;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class n implements O {
    public final int a;
    public final /* synthetic */ u b;

    public n(u uVar) {
        this.b = uVar;
        this.a = u.f(uVar, uVar.g);
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.O
    public final int a() {
        return this.b.m.size();
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.O
    public final int d() {
        ArrayList arrayList = this.b.m;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            com.oplus.systemui.plugins.seedling.capsule.data.model.a aVar = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj;
            if (aVar.e && aVar.f > 0) {
                arrayList2.add(obj);
            }
        }
        return arrayList2.size();
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.O
    public final boolean e() {
        ArrayList arrayList = this.b.m;
        if (arrayList == null || !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                com.oplus.systemui.plugins.seedling.capsule.data.model.a aVar = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj;
                if (aVar.e && aVar.f <= 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.x
    public final int h() {
        return this.a;
    }
}
