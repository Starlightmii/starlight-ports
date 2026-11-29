package com.oplus.systemui.plugins.seedling.statemachine;

import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.B;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.C0822a;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.EventResult;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c {
    public static void a(C0822a event, EventResult result, B b) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(b, "<unused var>");
        o.d("StateMachine", "SeedlingStateMachine", "AfterEvent:" + event.d + ", Result " + result + ", AfterTransfer:" + i.a.f().i, null, 8);
        EventResult eventResult = EventResult.b;
        ConcurrentHashMap concurrentHashMap = i.c;
        if (result == eventResult) {
            com.oplus.systemui.plugins.seedling.statemachine.event.a aVar = (com.oplus.systemui.plugins.seedling.statemachine.event.a) concurrentHashMap.get(event);
            if (aVar != null) {
                aVar.b();
            }
        } else {
            com.oplus.systemui.plugins.seedling.statemachine.event.a aVar2 = (com.oplus.systemui.plugins.seedling.statemachine.event.a) concurrentHashMap.get(event);
            if (aVar2 != null) {
                aVar2.a();
            }
        }
        concurrentHashMap.remove(event);
    }
}
