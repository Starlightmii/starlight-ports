package com.oplus.systemui.plugins.seedling.engine.queueengine;

import com.oplus.systemui.plugins.seedling.engine.statemachineengine.w;
import java.util.function.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Consumer {
    public final /* synthetic */ int a;
    public final /* synthetic */ e b;

    public /* synthetic */ d(e eVar, int i) {
        this.a = i;
        this.b = eVar;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        w it = (w) obj;
        switch (this.a) {
            case 0:
                Intrinsics.checkNotNullParameter(it, "it");
                it.accept(this.b);
                break;
            default:
                Intrinsics.checkNotNullParameter(it, "it");
                it.accept(this.b);
                break;
        }
    }
}
