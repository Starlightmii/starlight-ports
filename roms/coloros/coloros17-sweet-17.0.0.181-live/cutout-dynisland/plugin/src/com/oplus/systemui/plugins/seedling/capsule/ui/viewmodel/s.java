package com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel;

import com.oplus.systemui.plugins.seedling.plugin.process.CallHandler;

/* JADX INFO: loaded from: classes.dex */
public final class s implements com.oplus.systemui.plugins.seedling.statemachine.event.a {
    public final /* synthetic */ u a;

    public s(u uVar) {
        this.a = uVar;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.event.a
    public final void a() {
        if (this.a.o) {
            Object obj = com.oplus.systemui.plugins.seedling.capsule.m.c;
            com.oplus.systemui.plugins.seedling.capsule.m mVarY = com.heytap.log.strategy.f.y();
            if (mVarY != null) {
                mVarY.a(false);
            }
            CallHandler.Companion.getInstance().disallowStatusBarIconScale(true);
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.event.a
    public final void b() {
        if (this.a.o) {
            Object obj = com.oplus.systemui.plugins.seedling.capsule.m.c;
            com.oplus.systemui.plugins.seedling.capsule.m mVarY = com.heytap.log.strategy.f.y();
            if (mVarY != null) {
                mVarY.a(false);
            }
            CallHandler.Companion.getInstance().disallowStatusBarIconScale(true);
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.event.a
    public final void onStart() {
    }
}
