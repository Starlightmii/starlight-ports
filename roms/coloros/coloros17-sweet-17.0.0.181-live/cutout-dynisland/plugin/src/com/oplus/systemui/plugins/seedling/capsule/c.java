package com.oplus.systemui.plugins.seedling.capsule;

import android.graphics.Rect;
import com.oplus.systemui.plugins.seedling.state.v;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class c implements com.oplus.systemui.plugins.seedling.state.f {
    public final /* synthetic */ h a;

    public c(h hVar) {
        this.a = hVar;
    }

    @Override // com.oplus.systemui.plugins.seedling.state.f
    public final void a() {
    }

    @Override // com.oplus.systemui.plugins.seedling.state.f
    public final void b(int i) {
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

    public final void onOneHandedModeChanged(boolean z) {
        super.onOneHandedModeChanged(z);
        com.heytap.log.a.u("isOneHandedMode ", "Capsule", "CapsuleContainerViewController", z);
        h hVar = this.a;
        hVar.x = z;
        Rect rectM = hVar.m(z);
        Rect rect = hVar.D;
        if (Intrinsics.areEqual(rectM, rect) && hVar.G) {
            return;
        }
        rect.set(rectM);
        hVar.D();
    }
}
