package com.oplus.systemui.plugins.seedling.engine.taskengine;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class n implements Runnable, com.oplus.systemui.plugins.seedling.engine.utils.b {
    public final /* synthetic */ o b;
    public final /* synthetic */ h c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ l e;

    public n(o oVar, h hVar, Object obj, l lVar) {
        this.b = oVar;
        this.c = hVar;
        this.d = obj;
        this.e = lVar;
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.utils.b
    public final int a() {
        return this.b.u;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o oVar = this.b;
        boolean z = oVar.k() == ActionStatus.c && !oVar.k.get();
        l lVar = this.e;
        ConcurrentHashMap concurrentHashMap = oVar.r;
        Object obj = this.d;
        h hVar = this.c;
        if (z) {
            c cVar = (c) hVar;
            cVar.h(lVar);
            concurrentHashMap.put(cVar, cVar);
            cVar.b(obj);
            return;
        }
        if (oVar.p != PriorityParallelTask$InterruptStrategy.b) {
            lVar.d(hVar);
            return;
        }
        if (com.heytap.log.strategy.f.S(hVar)) {
            lVar.d(hVar);
            return;
        }
        c cVar2 = (c) hVar;
        cVar2.h(lVar);
        concurrentHashMap.put(cVar2, cVar2);
        cVar2.b(obj);
    }
}
