package com.oplus.systemui.plugins.seedling.statemachine;

import com.oplus.systemui.plugins.seedling.card.ui.model.o;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0839m;

/* JADX INFO: loaded from: classes.dex */
public final class f implements InterfaceC0839m {
    public final boolean a;
    public final int b;
    public final int c;
    public final int d;
    public final boolean e;
    public final int f;
    public final int g;
    public final boolean h;
    public final o i;

    public f(InterfaceC0839m interfaceC0839m) {
        this.a = interfaceC0839m.b();
        this.b = interfaceC0839m.c();
        this.c = interfaceC0839m.u();
        this.d = interfaceC0839m.o();
        this.e = interfaceC0839m.e();
        this.f = interfaceC0839m.p();
        this.g = interfaceC0839m.d();
        this.h = interfaceC0839m.s();
        this.i = interfaceC0839m.t();
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0839m
    public final boolean b() {
        return this.a;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0839m
    public final int c() {
        return this.b;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0839m
    public final int d() {
        return this.g;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0839m
    public final boolean e() {
        return this.e;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.x
    public final int h() {
        return 0;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0839m
    public final int o() {
        return this.d;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0839m
    public final int p() {
        return this.f;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0839m
    public final boolean s() {
        return this.h;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0839m
    public final o t() {
        return this.i;
    }

    public final String toString() {
        return "CARD_EVENT_DATA: supApp=" + this.a + ", cardLiveSize=" + this.b + ", capsuleLiveSize=" + this.c + ", showSize=" + this.d + ", alwaysReminder=" + this.e + ", cardsLevel=" + this.f + ", transientReminderSize=" + this.g + ", popupMenuShow=" + this.h;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0839m
    public final int u() {
        return this.c;
    }
}
