package com.oplus.systemui.plugins.seedling.engine.statemachineengine;

import kotlin.Unit;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ B c;

    public /* synthetic */ u(B b, int i) {
        this.b = i;
        this.c = b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objRemove;
        int i = 0;
        int i2 = this.b;
        B b = this.c;
        switch (i2) {
            case 0:
                com.oplus.systemui.plugins.seedling.engine.queueengine.e eVar = b.d;
                synchronized (eVar) {
                    if (!eVar.c.isEmpty()) {
                        objRemove = eVar.c.remove(0);
                        eVar.d.add(objRemove);
                    } else {
                        objRemove = null;
                    }
                    break;
                }
                C0822a c0822a = (C0822a) objRemove;
                if (c0822a != null) {
                    b.e.set(c0822a);
                    com.oplus.systemui.plugins.seedling.engine.utils.d dVar = b.f;
                    if (dVar != null) {
                        dVar.c(new v(c0822a, b, i));
                    }
                    EventResult eventResultM = b.a.m(c0822a);
                    if (eventResultM != EventResult.b) {
                        synchronized (b.c) {
                            b.a(c0822a, eventResultM);
                            Unit unit = Unit.a;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 1:
                synchronized (b.c) {
                    Unit unit2 = Unit.a;
                }
                return;
            default:
                synchronized (b.c) {
                    try {
                        com.heytap.log.core.bean.b.g("StateMachineHandler", new com.oplus.systemui.livealert.classic.origin.a(18, b));
                        com.oplus.systemui.plugins.seedling.engine.utils.d dVar2 = b.h;
                        if (dVar2 != null) {
                            dVar2.c(new t(b, i));
                        }
                        Unit unit3 = Unit.a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
        }
    }
}
