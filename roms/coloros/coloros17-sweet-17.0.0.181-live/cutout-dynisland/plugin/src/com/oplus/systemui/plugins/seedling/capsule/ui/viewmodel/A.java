package com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel;

/* JADX INFO: loaded from: classes.dex */
public final class A implements com.oplus.systemui.plugins.seedling.statemachine.fluid.x {
    public final int a;
    public final /* synthetic */ B b;
    public final /* synthetic */ com.oplus.systemui.plugins.seedling.capsule.data.model.c c;

    public A(B b, com.oplus.systemui.plugins.seedling.capsule.data.model.c cVar) {
        this.b = b;
        this.c = cVar;
        com.oplus.systemui.plugins.seedling.capsule.data.model.a aVar = b.b;
        this.a = aVar != null ? aVar.z : 0;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.x
    public final int h() {
        return this.a;
    }
}
