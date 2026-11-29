package com.oplus.systemui.plugins.seedling.card.ui.viewmodel;

import com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.z;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0839m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class f implements InterfaceC0839m {
    public final boolean a;
    public final /* synthetic */ h b;
    public final /* synthetic */ com.oplus.systemui.plugins.seedling.card.ui.model.o c;

    public f(boolean z, h hVar, com.oplus.systemui.plugins.seedling.card.ui.model.o oVar) {
        this.b = hVar;
        this.c = oVar;
        this.a = z;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0839m
    public final boolean b() {
        return this.a;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0839m
    public final int c() {
        return this.b.d.size();
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Iterable, java.lang.Object] */
    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0839m
    public final int d() {
        ?? r4 = this.b.e;
        ArrayList arrayList = new ArrayList();
        for (Object obj : r4) {
            com.oplus.systemui.plugins.seedling.card.data.model.a aVar = (com.oplus.systemui.plugins.seedling.card.data.model.a) obj;
            if (aVar.c && !aVar.d) {
                arrayList.add(obj);
            }
        }
        return arrayList.size();
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Iterable, java.lang.Object, java.util.Collection] */
    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0839m
    public final boolean e() {
        ?? r1 = this.b.e;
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

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.List] */
    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0839m
    public final int o() {
        return this.b.e.size();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Iterable, java.lang.Object] */
    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0839m
    public final int p() {
        h hVar = this.b;
        if (hVar.e.isEmpty()) {
            return -1;
        }
        Iterator it = hVar.e.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        int i = ((com.oplus.systemui.plugins.seedling.card.data.model.a) it.next()).m;
        while (it.hasNext()) {
            int i2 = ((com.oplus.systemui.plugins.seedling.card.data.model.a) it.next()).m;
            if (i > i2) {
                i = i2;
            }
        }
        return i;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0839m
    public final boolean s() {
        return false;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0839m
    public final com.oplus.systemui.plugins.seedling.card.ui.model.o t() {
        return this.c;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0839m
    public final int u() {
        return z.O.w(this.b.c).m.size();
    }
}
