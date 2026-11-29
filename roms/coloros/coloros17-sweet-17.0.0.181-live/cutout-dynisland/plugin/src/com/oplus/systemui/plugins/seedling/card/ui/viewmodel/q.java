package com.oplus.systemui.plugins.seedling.card.ui.viewmodel;

import com.oplus.systemui.plugins.seedling.animatorscenes.AbstractC0751b;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainer;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleView;
import com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.z;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents$InstantCardModel;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class q implements C {
    public final boolean a;
    public final boolean b;
    public final FluidEvents$InstantCardModel c;
    public final int d;
    public final int e;
    public final boolean f;
    public final int g;
    public final /* synthetic */ com.oplus.systemui.plugins.seedling.card.data.model.a h;
    public final /* synthetic */ s i;

    public q(boolean z, com.oplus.systemui.plugins.seedling.card.data.model.a aVar, s sVar, int i, boolean z2) {
        this.h = aVar;
        this.i = sVar;
        this.a = z;
        this.b = aVar.f;
        this.c = sVar.k(aVar);
        this.d = aVar.m;
        this.e = i;
        this.f = z2;
        this.g = aVar.C;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.C
    public final int a() {
        boolean z = com.oplus.systemui.plugins.seedling.state.q.i.D().c.b;
        s sVar = this.i;
        return z ? com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.C.H.x(sVar.a).m.size() : z.O.w(sVar.a).m.size();
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.C
    public final boolean b() {
        return this.a;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.x
    public final int h() {
        return 0;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.C
    public final com.oplus.systemui.plugins.seedling.card.ui.model.n i() {
        return this.i.e;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.C
    public final int j() {
        return this.e;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.C
    public final boolean k() {
        return com.oplus.systemui.plugins.seedling.state.q.i.D().c.c;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.C
    public final int l() {
        return this.d;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.C
    public final boolean m() {
        com.oplus.systemui.plugins.seedling.capsule.ui.model.g viewItem;
        s sVar = this.i;
        sVar.getClass();
        if (com.oplus.systemui.plugins.seedling.state.q.i.D().c.b) {
            return false;
        }
        com.oplus.systemui.plugins.seedling.card.data.model.a aVar = this.h;
        if (!AbstractC0751b.b(aVar.C)) {
            return false;
        }
        com.oplus.systemui.plugins.seedling.capsule.n nVar = com.oplus.systemui.plugins.seedling.capsule.i.e.u(sVar.a).c;
        CapsuleContainer capsuleContainerL = nVar != null ? nVar.l() : null;
        CapsuleView capsuleViewF = capsuleContainerL != null ? capsuleContainerL.f(capsuleContainerL.l) : null;
        return (capsuleViewF == null || (viewItem = capsuleViewF.getViewItem()) == null || viewItem.d != aVar.C) ? false : true;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.C
    public final boolean n() {
        return this.b;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.C
    public final boolean q() {
        return this.f;
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Iterable, java.lang.Object, java.util.Collection] */
    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.C
    public final boolean r() {
        ?? r1 = h.r.p(this.i.a).e;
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

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.C
    public final int v() {
        return this.i.d.size();
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.C
    public final Enum w() {
        return this.c;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.C
    public final int x() {
        return this.g;
    }
}
