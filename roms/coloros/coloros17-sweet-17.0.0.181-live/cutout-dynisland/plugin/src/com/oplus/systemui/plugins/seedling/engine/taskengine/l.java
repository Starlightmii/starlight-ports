package com.oplus.systemui.plugins.seedling.engine.taskengine;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class l implements e, com.oplus.systemui.plugins.seedling.engine.utils.b {
    public final /* synthetic */ o b;

    public l(o oVar) {
        this.b = oVar;
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.utils.b
    public final int a() {
        return 99;
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.taskengine.e
    public final void b(h action, ActionStatus source, ActionStatus target) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        c cVar = (c) action;
        if (cVar.l()) {
            cVar.n(this);
            o oVar = this.b;
            oVar.r.remove(cVar);
            if (oVar.s.decrementAndGet() == 0) {
                c();
            }
        }
    }

    public final void c() {
        o oVar = this.b;
        ArrayList arrayList = oVar.o;
        if (arrayList == null || !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                c cVar = (c) ((h) obj);
                int iOrdinal = cVar.k().ordinal();
                PriorityParallelTask$InterruptStrategy priorityParallelTask$InterruptStrategy = oVar.p;
                if (iOrdinal != 0) {
                    if (iOrdinal != 2 && (iOrdinal != 3 || priorityParallelTask$InterruptStrategy != PriorityParallelTask$InterruptStrategy.c)) {
                        oVar.r();
                        return;
                    }
                } else if (!com.heytap.log.strategy.f.S(cVar) || priorityParallelTask$InterruptStrategy != PriorityParallelTask$InterruptStrategy.c) {
                    oVar.r();
                    return;
                }
            }
        }
        oVar.j();
    }

    public final void d(h action) {
        Intrinsics.checkNotNullParameter(action, "action");
        com.heytap.log.core.bean.b.g("PriorityParallelTask", new com.oplus.systemui.livealert.classic.origin.a(21, action));
        if (this.b.s.decrementAndGet() == 0) {
            c();
        }
    }
}
