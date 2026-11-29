package com.oplus.systemui.plugins.seedling.capsule.strategy;

import android.content.Context;
import android.content.IntentFilter;
import com.oplus.systemui.livealert.seedling.origin.q;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.seedling.capsule.data.model.ContentState;
import com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.C0809b;
import com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.l;
import com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.r;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.B;
import com.oplus.systemui.plugins.seedling.plugin.process.CallHandler;
import com.oplus.systemui.plugins.seedling.statemachine.i;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Function1 {
    public final /* synthetic */ int b;
    public final /* synthetic */ d c;

    public /* synthetic */ b(d dVar, int i) {
        this.b = i;
        this.c = dVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 1;
        switch (this.b) {
            case 0:
                B it = (B) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                d dVar = this.c;
                dVar.p();
                if (dVar.i()) {
                    dVar.l(true);
                }
                return Unit.a;
            default:
                d dVar2 = this.c;
                String it2 = (String) obj;
                Intrinsics.checkNotNullParameter(it2, "it");
                if (dVar2.c.length() != 0) {
                    if (dVar2.g == ContentState.b && dVar2.h) {
                        Context hostContext = CallHandler.Companion.getInstance().getHostContext();
                        if (hostContext != null) {
                            synchronized (dVar2) {
                                if (dVar2.j == null) {
                                    q qVar = new q(5, dVar2);
                                    dVar2.j = qVar;
                                    IntentFilter intentFilter = new IntentFilter();
                                    intentFilter.addAction("android.intent.action.SCREEN_ON");
                                    Unit unit = Unit.a;
                                    hostContext.registerReceiver(qVar, intentFilter, 4);
                                }
                            }
                        }
                        l lVar = dVar2.b;
                        lVar.getClass();
                        o.t("Capsule", "BaseCapsuleContainerViewModel", "capsule To bubble with animation:true");
                        i.m(new C0809b(lVar.a, i), new r(0));
                    }
                    break;
                } else {
                    o.t("Capsule", "CapsuleBubbleEx", "skip capsuleToBubble: serviceId is empty");
                }
                return Unit.a;
        }
    }
}
