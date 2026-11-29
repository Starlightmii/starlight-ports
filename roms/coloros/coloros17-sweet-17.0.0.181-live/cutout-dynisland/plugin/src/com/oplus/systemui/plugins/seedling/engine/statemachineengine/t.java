package com.oplus.systemui.plugins.seedling.engine.statemachineengine;

import java.util.function.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t implements Consumer {
    public final /* synthetic */ int a;
    public final /* synthetic */ B b;

    public /* synthetic */ t(B b, int i) {
        this.a = i;
        this.b = b;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                Consumer it = (Consumer) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                com.heytap.log.core.bean.b.g("StateMachineHandler", new s(it, 1));
                it.accept(this.b);
                break;
            default:
                C0822a it2 = (C0822a) obj;
                Intrinsics.checkNotNullParameter(it2, "it");
                B b = this.b;
                b.getClass();
                b.e(EventResult.d);
                it2.getClass();
                com.oplus.systemui.plugins.seedling.engine.utils.d dVar = b.g;
                if (dVar != null) {
                    dVar.c(new v(it2, b, 1));
                }
                break;
        }
    }
}
