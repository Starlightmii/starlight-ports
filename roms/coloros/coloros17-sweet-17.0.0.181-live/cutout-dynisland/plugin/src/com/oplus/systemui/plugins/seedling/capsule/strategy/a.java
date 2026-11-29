package com.oplus.systemui.plugins.seedling.capsule.strategy;

import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.B;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.q;
import com.oplus.systemui.plugins.seedling.statemachine.i;
import java.util.function.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Consumer {
    public final /* synthetic */ int a;
    public final /* synthetic */ d b;

    public /* synthetic */ a(d dVar, int i) {
        this.a = i;
        this.b = dVar;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        d dVar = this.b;
        B it = (B) obj;
        switch (this.a) {
            case 0:
                o.d("Capsule", "CapsuleBubbleEx", "onStable:close bubble switch", null, 8);
                q qVar = i.a;
                i.c(new b(dVar, 0));
                break;
            case 1:
                Intrinsics.checkNotNullParameter(it, "it");
                if (dVar.i()) {
                    dVar.l(true);
                }
                dVar.p();
                break;
            default:
                Intrinsics.checkNotNullParameter(it, "it");
                q qVar2 = i.a;
                i.h(dVar.k);
                break;
        }
    }
}
