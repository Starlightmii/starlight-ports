package com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel;

import android.content.Context;
import com.oplus.systemui.plugins.seedling.animatorscenes.AbstractC0751b;
import com.oplus.systemui.plugins.seedling.plugin.process.CallHandler;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class t implements com.oplus.systemui.plugins.seedling.state.f {
    public final /* synthetic */ u a;
    public final /* synthetic */ Context b;

    public t(u uVar, Context context) {
        this.a = uVar;
        this.b = context;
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
    public final void d(com.oplus.systemui.plugins.seedling.state.v windowState) {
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

    public final void onQSExpandedChanged(boolean z) {
        if (AbstractC0751b.a()) {
            CallHandler.Companion.getInstance().disallowStatusBarIconScale(false);
            String strB = com.oplus.systemui.plugins.seedling.statemachine.i.b();
            u uVar = this.a;
            if (z) {
                uVar.getClass();
                if (u.s() && Intrinsics.areEqual(strB, "INSTANT_CARD_STATE")) {
                    uVar.B();
                    return;
                }
                return;
            }
            com.oplus.systemui.plugins.seedling.card.window.i.o.s(this.b, null).j(true);
            if (Intrinsics.areEqual(strB, "CARD_STATE_AUTO") || Intrinsics.areEqual(strB, "INSTANT_CARD_STATE")) {
                uVar.C();
            }
        }
    }

    public final void onSuperPowerModeChanged(boolean z) {
        com.oplus.systemui.plugins.common.util.n.a(new com.oplus.systemui.livealert.classic.origin.h(z, this.a, 2));
    }
}
