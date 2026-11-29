package com.oplus.systemui.plugins.seedling.animatorscenes;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class O implements Function0 {
    public final /* synthetic */ int b;
    public final /* synthetic */ P c;
    public final /* synthetic */ com.oplus.systemui.plugins.seedling.statemachine.event.b d;

    public /* synthetic */ O(P p, com.oplus.systemui.plugins.seedling.statemachine.event.b bVar, int i) {
        this.b = i;
        this.c = p;
        this.d = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                P p = this.c;
                p.p = true;
                p.x(this.d);
                break;
            default:
                P p2 = this.c;
                p2.p = true;
                p2.x(this.d);
                break;
        }
        return Unit.a;
    }
}
