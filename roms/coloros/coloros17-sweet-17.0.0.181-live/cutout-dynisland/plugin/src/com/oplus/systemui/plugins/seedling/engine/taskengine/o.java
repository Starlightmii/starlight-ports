package com.oplus.systemui.plugins.seedling.engine.taskengine;

import com.oplus.systemui.plugins.seedling.animatorscenes.C0753c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class o extends r implements com.oplus.systemui.plugins.seedling.engine.utils.b {
    public final PriorityParallelTask$InterruptStrategy p;
    public final ArrayList q;
    public final ConcurrentHashMap r;
    public final AtomicInteger s;
    public com.heytap.log.collect.auto.d t;
    public int u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(String name) {
        super(name);
        PriorityParallelTask$InterruptStrategy interruptStrategy = PriorityParallelTask$InterruptStrategy.b;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(interruptStrategy, "interruptStrategy");
        this.p = interruptStrategy;
        this.q = new ArrayList();
        this.r = new ConcurrentHashMap();
        this.s = new AtomicInteger();
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.utils.b
    public final int a() {
        return this.u;
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.taskengine.k
    public final InterruptResult q(Object obj) {
        ConcurrentHashMap concurrentHashMap = this.r;
        ArrayList arrayList = new ArrayList(concurrentHashMap.size());
        Iterator it = concurrentHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add((h) ((Map.Entry) it.next()).getKey());
        }
        com.heytap.log.core.bean.b.g("PriorityParallelTask", new C0753c(14, this, arrayList));
        int i = 0;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            boolean z = false;
            int i2 = 0;
            while (i2 < size) {
                Object obj2 = arrayList.get(i2);
                i2++;
                h hVar = (h) obj2;
                if (hVar instanceof i) {
                    i iVar = (i) hVar;
                    if (iVar.e() && ((k) iVar).p(obj) == InterruptResult.e) {
                        z = true;
                    }
                }
            }
            if (z) {
                return InterruptResult.e;
            }
        }
        ArrayList arrayList2 = this.q;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj3 = arrayList2.get(i);
            i++;
            Runnable runnable = (Runnable) obj3;
            com.heytap.log.collect.auto.d dVar = this.t;
            if (dVar != null) {
                Intrinsics.checkNotNullParameter(runnable, "runnable");
                ((PriorityBlockingQueue) dVar.d).remove(runnable);
            }
        }
        return InterruptResult.b;
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.taskengine.k
    public final void s(Object obj) {
        if (this.t == null) {
            throw new IllegalArgumentException("schedule should not be null!");
        }
        ArrayList arrayList = this.o;
        if (arrayList.size() <= 0) {
            j();
            return;
        }
        this.s.set(arrayList.size());
        this.r.clear();
        l lVar = new l(this);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            n nVar = new n(this, (h) obj2, obj, lVar);
            this.q.add(nVar);
            com.heytap.log.collect.auto.d dVar = this.t;
            if (dVar != null) {
                dVar.g(nVar);
            }
        }
    }
}
