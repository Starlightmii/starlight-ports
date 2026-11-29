package com.oplus.systemui.plugins.seedling.capsule;

import android.os.Handler;
import com.oplus.systemui.livealert.seedling.origin.x;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class l {
    public static final Object e = kotlin.a.a(LazyThreadSafetyMode.b, new com.oplus.systemui.livealert.classic.common.a(22));
    public boolean c;
    public final CopyOnWriteArrayList a = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public final x d = new x(18, this);

    public l() {
        com.oplus.systemui.plugins.seedling.state.c cVarZ = com.oplus.systemui.plugins.seedling.state.c.g.z();
        com.oplus.systemui.plugins.baseservice.common.d controller = new com.oplus.systemui.plugins.baseservice.common.d(8, this);
        Intrinsics.checkNotNullParameter(controller, "controller");
        cVarZ.d = controller;
        com.oplus.systemui.plugins.baseservice.launcher.a aVar = (com.oplus.systemui.plugins.baseservice.launcher.a) com.heytap.log.strategy.f.r(com.oplus.systemui.plugins.baseservice.launcher.a.class);
        k listener = new k(this);
        com.oplus.systemui.plugins.baseservice.launcher.c cVar = (com.oplus.systemui.plugins.baseservice.launcher.c) aVar;
        cVar.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (cVar.a) {
            try {
                if (cVar.a.contains(listener)) {
                    cVar.a.remove(listener);
                    cVar.a.add(listener);
                } else {
                    cVar.a.add(listener);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void a(l lVar) {
        lVar.getClass();
        Object obj = com.oplus.systemui.plugins.seedling.util.b.c;
        Handler handlerA = com.heytap.log.core.bean.b.q().a();
        x xVar = lVar.d;
        handlerA.removeCallbacks(xVar);
        com.heytap.log.core.bean.b.q().a().postDelayed(xVar, 0L);
    }
}
