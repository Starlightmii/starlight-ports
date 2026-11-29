package com.oplus.systemui.plugins.seedling.statemachine;

import com.oplus.systemui.plugins.seedling.statemachine.fluid.O;

/* JADX INFO: loaded from: classes.dex */
public final class h implements O {
    public final int a;
    public final boolean b;
    public final int c;

    public h(O o) {
        this.a = o.a();
        this.b = o.e();
        this.c = o.d();
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.O
    public final int a() {
        return this.a;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.O
    public final int d() {
        return this.c;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.O
    public final boolean e() {
        return this.b;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.x
    public final int h() {
        return 0;
    }

    public final String toString() {
        return "SYSTEM_EVENT_DATA: liveSize=" + this.a + ", alwaysReminder=" + this.b + ", transientReminderSize=" + this.c;
    }
}
