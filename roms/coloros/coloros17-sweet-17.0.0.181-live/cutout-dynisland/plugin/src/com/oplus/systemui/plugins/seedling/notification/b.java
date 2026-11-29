package com.oplus.systemui.plugins.seedling.notification;

import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.seedling.state.v;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b implements com.oplus.systemui.plugins.seedling.state.f {
    public final /* synthetic */ c a;

    public b(c cVar) {
        this.a = cVar;
    }

    @Override // com.oplus.systemui.plugins.seedling.state.f
    public final void a() {
    }

    @Override // com.oplus.systemui.plugins.seedling.state.f
    public final void b(int i) {
        String str;
        com.oplus.systemui.plugins.seedling.notification.surface.e eVarA;
        c cVar = this.a;
        o.t("Notification", "ImmersiveStateController", "[onAodDisplayModeChanged] isImmersive=" + cVar.b() + ", aodState=" + i + ", currentItem=" + cVar.c);
        if (!cVar.b() || (str = cVar.c) == null || (eVarA = cVar.a(str)) == null) {
            return;
        }
        eVarA.e(str, i == 1);
    }

    @Override // com.oplus.systemui.plugins.seedling.state.f
    public final void c(int i, boolean z) {
    }

    @Override // com.oplus.systemui.plugins.seedling.state.f
    public final void d(v windowState) {
        Intrinsics.checkNotNullParameter(windowState, "windowState");
    }

    @Override // com.oplus.systemui.plugins.seedling.state.f
    public final void e(int i) {
    }

    @Override // com.oplus.systemui.plugins.seedling.state.f
    public final void f() {
    }

    @Override // com.oplus.systemui.plugins.seedling.state.f
    public final void g(boolean z) {
    }
}
