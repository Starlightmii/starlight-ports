package com.oplus.systemui.plugins.seedling.statemachine;

import com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0831e;

/* JADX INFO: loaded from: classes.dex */
public final class e implements InterfaceC0831e {
    public final boolean a;
    public final int b;
    public final boolean c;
    public final boolean d;
    public final int e;

    public e(InterfaceC0831e interfaceC0831e) {
        this.a = interfaceC0831e.b();
        this.b = interfaceC0831e.a();
        this.c = interfaceC0831e.f();
        this.d = interfaceC0831e.g();
        this.e = interfaceC0831e.c();
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0831e
    public final int a() {
        return this.b;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0831e
    public final boolean b() {
        return this.a;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0831e
    public final int c() {
        return this.e;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0831e
    public final boolean f() {
        return this.c;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0831e
    public final boolean g() {
        return this.d;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.x
    public final int h() {
        return 0;
    }

    public final String toString() {
        return "CAPSULE_EVENT_DATA: supApp=" + this.a + ", liveSize=" + this.b + ", supCard=" + this.c + ", forceReminder=" + this.d + ", cardLiveSize=" + this.e;
    }
}
