package com.google.common.collect;

import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes.dex */
public final class h3 extends h9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6373a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f6374b;

    public h3(ImmutableMapValues immutableMapValues) {
        this.f6374b = immutableMapValues.map.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f6373a) {
            case 0:
                return ((h9) this.f6374b).hasNext();
            default:
                return !((PriorityQueue) this.f6374b).isEmpty();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f6373a) {
            case 0:
                return ((Map.Entry) ((h9) this.f6374b).next()).getValue();
            default:
                PriorityQueue priorityQueue = (PriorityQueue) this.f6374b;
                k4 k4Var = (k4) priorityQueue.remove();
                l4 l4Var = k4Var.f6407a;
                Object next = l4Var.next();
                if (l4Var.hasNext()) {
                    priorityQueue.add(k4Var);
                }
                return next;
        }
    }

    public h3(c4 c4Var, Comparator comparator) {
        this.f6374b = new PriorityQueue(2, new x3(comparator, 1));
        Iterator it = c4Var.iterator();
        int i9 = 0;
        while (true) {
            u8 u8Var = (u8) it;
            if (!u8Var.f6506a.hasNext()) {
                return;
            }
            Iterator it2 = (Iterator) u8Var.next();
            if (it2.hasNext()) {
                ((PriorityQueue) this.f6374b).add(new k4(u6.O(it2), i9));
                i9++;
            }
        }
    }
}
