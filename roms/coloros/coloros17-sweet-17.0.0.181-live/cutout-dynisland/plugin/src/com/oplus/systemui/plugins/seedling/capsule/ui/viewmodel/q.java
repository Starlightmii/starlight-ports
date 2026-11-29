package com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel;

import com.oplus.systemui.plugins.seedling.statemachine.fluid.O;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class q implements O {
    public final /* synthetic */ u a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ o c;

    public q(u uVar, List list, o oVar) {
        this.a = uVar;
        this.b = list;
        this.c = oVar;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.O
    public final int a() {
        return this.a.m.size();
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Iterable, java.lang.Object] */
    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.O
    public final int d() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.b) {
            com.oplus.systemui.plugins.seedling.card.data.model.a aVar = (com.oplus.systemui.plugins.seedling.card.data.model.a) obj;
            if (aVar.c && !aVar.d) {
                arrayList.add(obj);
            }
        }
        return arrayList.size();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Iterable, java.lang.Object, java.util.Collection] */
    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.O
    public final boolean e() {
        ?? r1 = this.b;
        if (r1 != 0 && r1.isEmpty()) {
            return false;
        }
        Iterator it = r1.iterator();
        while (it.hasNext()) {
            if (((com.oplus.systemui.plugins.seedling.card.data.model.a) it.next()).d) {
                return true;
            }
        }
        return false;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.x
    public final int h() {
        return 0;
    }

    public final com.oplus.systemui.plugins.seedling.card.ui.viewmodel.q y() {
        com.oplus.systemui.plugins.seedling.card.ui.viewmodel.s sVarR = com.oplus.systemui.plugins.seedling.card.ui.viewmodel.s.o.r(this.a.a);
        com.oplus.systemui.plugins.seedling.card.data.model.a aVar = sVarR.f;
        if (aVar != null) {
            return com.oplus.systemui.plugins.seedling.card.ui.viewmodel.s.i(sVarR, aVar, 0, false, 13);
        }
        return null;
    }
}
