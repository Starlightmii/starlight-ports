package com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel;

import com.oplus.systemui.plugins.seedling.capsule.data.model.ContentState;

/* JADX INFO: loaded from: classes.dex */
public final class k implements com.oplus.systemui.plugins.seedling.statemachine.event.a {
    public final /* synthetic */ int a;
    public final /* synthetic */ u b;
    public final /* synthetic */ com.oplus.systemui.plugins.seedling.capsule.ui.model.f c;

    public /* synthetic */ k(u uVar, com.oplus.systemui.plugins.seedling.capsule.ui.model.f fVar, int i) {
        this.a = i;
        this.b = uVar;
        this.c = fVar;
    }

    private final void c() {
    }

    private final void d() {
    }

    private final void e() {
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.event.a
    public final void a() {
        switch (this.a) {
            case 0:
                break;
            default:
                u uVar = this.b;
                uVar.g = uVar.f;
                uVar.f = this.c;
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.event.a
    public final void b() {
        switch (this.a) {
            case 0:
                break;
            default:
                u uVar = this.b;
                com.oplus.systemui.plugins.seedling.capsule.strategy.d dVar = uVar.t;
                if (dVar != null) {
                    ContentState contentState = uVar.g.c;
                    int i = com.oplus.systemui.plugins.seedling.capsule.strategy.d.m;
                    dVar.n(contentState, false, 0);
                }
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.event.a
    public final void onStart() {
        switch (this.a) {
            case 0:
                u uVar = this.b;
                uVar.G(uVar.v, "", false, false);
                uVar.I();
                uVar.g = this.c;
                break;
        }
    }
}
