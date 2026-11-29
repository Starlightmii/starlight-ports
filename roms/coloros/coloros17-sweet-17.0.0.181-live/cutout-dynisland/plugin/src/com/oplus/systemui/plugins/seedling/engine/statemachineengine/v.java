package com.oplus.systemui.plugins.seedling.engine.statemachineengine;

import java.util.function.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v implements Consumer {
    public final /* synthetic */ int a;
    public final /* synthetic */ C0822a b;
    public final /* synthetic */ B c;

    public /* synthetic */ v(C0822a c0822a, B b, int i) {
        this.a = i;
        this.b = c0822a;
        this.c = b;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                com.oplus.systemui.plugins.seedling.statemachine.a it = (com.oplus.systemui.plugins.seedling.statemachine.a) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                it.getClass();
                C0822a event = this.b;
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(this.c, "<unused var>");
                q qVar = com.oplus.systemui.plugins.seedling.statemachine.i.a;
                AbstractC0825d abstractC0825dC = qVar.a.c();
                String str = abstractC0825dC != null ? abstractC0825dC.i : null;
                String str2 = qVar.f().i;
                StringBuilder sb = new StringBuilder("BeforeEvent:");
                com.heytap.log.a.z(sb, event.d, " PreState:", str, " CurState:");
                sb.append(str2);
                com.oplus.systemui.plugins.common.util.o.d("StateMachine", "SeedlingStateMachine", sb.toString(), null, 8);
                com.oplus.systemui.plugins.seedling.statemachine.event.a aVar = (com.oplus.systemui.plugins.seedling.statemachine.event.a) com.oplus.systemui.plugins.seedling.statemachine.i.c.get(event);
                if (aVar != null) {
                    aVar.onStart();
                }
                break;
            default:
                com.oplus.systemui.plugins.seedling.statemachine.c it2 = (com.oplus.systemui.plugins.seedling.statemachine.c) obj;
                Intrinsics.checkNotNullParameter(it2, "it");
                EventResult eventResult = EventResult.d;
                it2.getClass();
                com.oplus.systemui.plugins.seedling.statemachine.c.a(this.b, eventResult, this.c);
                break;
        }
    }
}
