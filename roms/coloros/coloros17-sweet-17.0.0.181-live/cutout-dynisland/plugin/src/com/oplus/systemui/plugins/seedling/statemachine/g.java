package com.oplus.systemui.plugins.seedling.statemachine;

import com.oplus.systemui.plugins.seedling.card.ui.model.n;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C;

/* JADX INFO: loaded from: classes.dex */
public final class g implements C {
    public final boolean a;
    public final int b;
    public final boolean c;
    public final boolean d;
    public final Enum e;
    public final int f;
    public final int g;
    public final int h;
    public final boolean i;
    public final int j;
    public final boolean k;
    public final boolean l;

    public g(C c) {
        this.a = c.b();
        this.b = c.a();
        this.c = c.r();
        this.d = c.n();
        this.e = c.w();
        this.f = c.l();
        this.g = c.v();
        this.h = c.j();
        this.i = c.q();
        this.j = c.x();
        this.k = c.m();
        this.l = c.k();
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.C
    public final int a() {
        return this.b;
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
    public final /* bridge */ /* synthetic */ n i() {
        return null;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.C
    public final int j() {
        return this.h;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.C
    public final boolean k() {
        return this.l;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.C
    public final int l() {
        return this.f;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.C
    public final boolean m() {
        return this.k;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.C
    public final boolean n() {
        return this.d;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.C
    public final boolean q() {
        return this.i;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.C
    public final boolean r() {
        return this.c;
    }

    public final String toString() {
        return "INSTANT_EVENT_DATA: supApp=" + this.a + ", liveSize=" + this.b + ", hasAlwaysReminder=" + this.c + ", expandable=" + this.d + ", instantCardModel=" + this.e + ", instantLevel=" + this.f + ", instantCardSize=" + this.g + ", isManualAction=" + this.i + " serviceFrom=" + this.j + ", canBlankTransition=" + this.k + ", isPanelExpand=" + this.l;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.C
    public final int v() {
        return this.g;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.C
    public final Enum w() {
        return this.e;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.C
    public final int x() {
        return this.j;
    }
}
