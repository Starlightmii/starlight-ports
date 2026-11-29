package com.google.common.collect;

import java.util.AbstractMap;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class d8 extends f {
    public final /* synthetic */ int c;
    public Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Iterator f6310e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f6311f;

    public d8(h3 h3Var, Comparator comparator) {
        this.c = 1;
        this.f6310e = h3Var;
        this.f6311f = comparator;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.common.collect.f
    public final Object a() {
        Object next;
        Object obj;
        switch (this.c) {
            case 0:
                while (true) {
                    if (((Iterator) this.f6311f).hasNext()) {
                        Map.Entry entry = (Map.Entry) ((Iterator) this.f6311f).next();
                        Object key = entry.getKey();
                        Map map = (Map) this.d;
                        if (!map.containsKey(key)) {
                            map.put(entry.getKey(), entry.getValue());
                            return entry.getKey();
                        }
                    } else {
                        Iterator it = this.f6310e;
                        if (!it.hasNext()) {
                            this.f6332a = AbstractIterator$State.DONE;
                            return null;
                        }
                        this.f6311f = ((Map) it.next()).entrySet().iterator();
                    }
                }
                break;
            case 1:
                do {
                    h3 h3Var = (h3) this.f6310e;
                    if (!h3Var.hasNext()) {
                        this.d = null;
                        this.f6332a = AbstractIterator$State.DONE;
                        return null;
                    }
                    next = h3Var.next();
                    obj = this.d;
                    if (obj != null) {
                    }
                    this.d = next;
                    return next;
                } while (((Comparator) this.f6311f).compare(next, obj) == 0);
                this.d = next;
                return next;
            default:
                Iterator it2 = this.f6310e;
                if (!it2.hasNext()) {
                    this.f6332a = AbstractIterator$State.DONE;
                    return null;
                }
                Range range = (Range) it2.next();
                if (((Cut) this.d).isLessThan(range.lowerBound)) {
                    this.f6332a = AbstractIterator$State.DONE;
                    return null;
                }
                Range rangeIntersection = range.intersection(((g9) this.f6311f).f6369b);
                return new AbstractMap.SimpleImmutableEntry(rangeIntersection.lowerBound, rangeIntersection);
        }
    }

    public d8(StandardTable standardTable) {
        this.c = 0;
        this.d = (Map) standardTable.factory.get();
        this.f6310e = standardTable.backingMap.values().iterator();
        this.f6311f = i4.d;
    }

    public d8(g9 g9Var, Iterator it, Cut cut) {
        this.c = 2;
        this.f6310e = it;
        this.d = cut;
        this.f6311f = g9Var;
    }
}
