package com.oplus.systemui.plugins.seedling.engine.statemachineengine;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class A implements C {
    public final /* synthetic */ com.oplus.systemui.livealert.classic.origin.a a;
    public final /* synthetic */ B b;

    public A(com.oplus.systemui.livealert.classic.origin.a aVar, B b) {
        this.a = aVar;
        this.b = b;
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.statemachineengine.C
    public final void a(StateMachineListener$Action action, r arg) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(arg, "arg");
        this.a.invoke();
        q qVar = this.b.a;
        Intrinsics.checkNotNullParameter(this, "listener");
        com.oplus.systemui.plugins.seedling.engine.utils.d dVar = qVar.l;
        if (dVar != null) {
            dVar.f(this);
        }
    }
}
