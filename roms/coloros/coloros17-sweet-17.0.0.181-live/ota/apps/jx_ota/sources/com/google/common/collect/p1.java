package com.google.common.collect;

import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class p1 extends f {
    public final Iterator c;

    public p1(ConcurrentHashMultiset concurrentHashMultiset) {
        this.c = concurrentHashMultiset.c.entrySet().iterator();
    }

    @Override // com.google.common.collect.f
    public final Object a() {
        Map.Entry entry;
        int i9;
        do {
            Iterator it = this.c;
            if (!it.hasNext()) {
                this.f6332a = AbstractIterator$State.DONE;
                return null;
            }
            entry = (Map.Entry) it.next();
            i9 = ((AtomicInteger) entry.getValue()).get();
        } while (i9 == 0);
        return new Multisets$ImmutableEntry(entry.getKey(), i9);
    }
}
