package com.oplus.systemui.plugins.seedling.notification;

import com.oplus.systemui.plugins.seedling.state.v;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class i implements com.oplus.systemui.plugins.seedling.state.f {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    private final void h(int i, boolean z) {
    }

    private final void i(int i, boolean z) {
    }

    private final void j() {
    }

    private final void k(boolean z) {
    }

    private final void l(boolean z) {
    }

    private final void m(int i) {
    }

    private final void n(int i) {
    }

    private final void o() {
    }

    private final void p() {
    }

    @Override // com.oplus.systemui.plugins.seedling.state.f
    public final void a() {
        int i = this.a;
    }

    @Override // com.oplus.systemui.plugins.seedling.state.f
    public final void b(int i) {
        switch (this.a) {
            case 0:
                com.oplus.systemui.plugins.common.util.n.a(new e((j) this.b, 2));
                break;
            default:
                ((com.oplus.systemui.plugins.seedling.state.g) this.b).g();
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.state.f
    public final void c(int i, boolean z) {
        int i2 = this.a;
    }

    @Override // com.oplus.systemui.plugins.seedling.state.f
    public final void d(v windowState) {
        switch (this.a) {
            case 0:
                Intrinsics.checkNotNullParameter(windowState, "windowState");
                break;
            default:
                Intrinsics.checkNotNullParameter(windowState, "windowState");
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.state.f
    public final void e(int i) {
        int i2 = this.a;
    }

    @Override // com.oplus.systemui.plugins.seedling.state.f
    public final void f() {
        switch (this.a) {
            case 0:
                break;
            default:
                ((com.oplus.systemui.plugins.seedling.state.g) this.b).g();
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.state.f
    public final void g(boolean z) {
        int i = this.a;
    }

    public final void onSuperPowerModeChanged(boolean z) {
        switch (this.a) {
            case 0:
                com.oplus.systemui.plugins.common.util.n.a(new com.oplus.systemui.livealert.classic.origin.h(z, (j) this.b, 5));
                break;
            default:
                ((com.oplus.systemui.plugins.seedling.state.g) this.b).g();
                break;
        }
    }
}
