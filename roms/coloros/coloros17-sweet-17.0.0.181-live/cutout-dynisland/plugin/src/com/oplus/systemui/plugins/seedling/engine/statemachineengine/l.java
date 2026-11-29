package com.oplus.systemui.plugins.seedling.engine.statemachineengine;

import com.oplus.systemui.plugins.seedling.engine.taskengine.ActionStatus;
import java.util.function.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l implements Consumer {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ l(Object obj, Object obj2, Object obj3, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                r arg = (r) obj;
                Intrinsics.checkNotNullParameter(arg, "arg");
                ((com.oplus.systemui.plugins.seedling.engine.utils.d) this.b).c(new i((AbstractC0825d) this.c, (AbstractC0825d) this.d, arg, 0));
                break;
            case 1:
                com.oplus.systemui.plugins.seedling.statemachine.c it = (com.oplus.systemui.plugins.seedling.statemachine.c) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                C0822a c0822a = (C0822a) this.b;
                it.getClass();
                com.oplus.systemui.plugins.seedling.statemachine.c.a(c0822a, (EventResult) this.c, (B) this.d);
                break;
            default:
                com.oplus.systemui.plugins.seedling.engine.taskengine.e it2 = (com.oplus.systemui.plugins.seedling.engine.taskengine.e) obj;
                Intrinsics.checkNotNullParameter(it2, "it");
                it2.b((com.oplus.systemui.plugins.seedling.engine.taskengine.c) this.b, (ActionStatus) this.c, (ActionStatus) this.d);
                break;
        }
    }
}
