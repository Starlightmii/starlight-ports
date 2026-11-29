package com.google.common.collect;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;

/* JADX INFO: loaded from: classes.dex */
public final class e9 extends g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NavigableMap f6330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f9 f6331b;
    public final Range c;

    public e9(NavigableMap navigableMap, Range range) {
        this.f6330a = navigableMap;
        this.f6331b = new f9(navigableMap);
        this.c = range;
    }

    @Override // com.google.common.collect.l6
    public final Iterator a() {
        Collection collectionValues;
        Cut cutBelowAll;
        Range range = this.c;
        boolean zHasLowerBound = range.hasLowerBound();
        f9 f9Var = this.f6331b;
        if (zHasLowerBound) {
            collectionValues = f9Var.tailMap((Cut) range.lowerEndpoint(), range.lowerBoundType() == BoundType.CLOSED).values();
        } else {
            collectionValues = f9Var.values();
        }
        l4 l4VarO = u6.O(collectionValues.iterator());
        if (range.contains(Cut.belowAll()) && (!l4VarO.hasNext() || ((Range) l4VarO.a()).lowerBound != Cut.belowAll())) {
            cutBelowAll = Cut.belowAll();
        } else {
            if (!l4VarO.hasNext()) {
                return i4.d;
            }
            cutBelowAll = ((Range) l4VarO.next()).upperBound;
        }
        return new d9(this, cutBelowAll, l4VarO, 0);
    }

    @Override // com.google.common.collect.g0
    public final Iterator b() {
        Object obj;
        Range range = this.c;
        l4 l4VarO = u6.O(this.f6331b.headMap(range.hasUpperBound() ? (Cut) range.upperEndpoint() : Cut.aboveAll(), range.hasUpperBound() && range.upperBoundType() == BoundType.CLOSED).descendingMap().values().iterator());
        boolean zHasNext = l4VarO.hasNext();
        NavigableMap navigableMap = this.f6330a;
        if (zHasNext) {
            obj = ((Range) l4VarO.a()).upperBound == Cut.aboveAll() ? ((Range) l4VarO.next()).lowerBound : (Cut) navigableMap.higherKey(((Range) l4VarO.a()).upperBound);
        } else {
            if (!range.contains(Cut.belowAll()) || navigableMap.containsKey(Cut.belowAll())) {
                return i4.d;
            }
            obj = (Cut) navigableMap.higherKey(Cut.belowAll());
        }
        return new d9(this, (Cut) com.google.common.base.y.w(obj, Cut.aboveAll()), l4VarO, 1);
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final Range get(Object obj) {
        if (obj instanceof Cut) {
            try {
                Cut cut = (Cut) obj;
                Map.Entry entryFirstEntry = d(Range.downTo(cut, BoundType.forBoolean(true))).firstEntry();
                if (entryFirstEntry != null && ((Cut) entryFirstEntry.getKey()).equals(cut)) {
                    return (Range) entryFirstEntry.getValue();
                }
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return j7.natural();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    public final NavigableMap d(Range range) {
        Range range2 = this.c;
        if (!range2.isConnected(range)) {
            return ImmutableSortedMap.of();
        }
        return new e9(this.f6330a, range.intersection(range2));
    }

    @Override // java.util.NavigableMap
    public final NavigableMap headMap(Object obj, boolean z10) {
        return d(Range.upTo((Cut) obj, BoundType.forBoolean(z10)));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return u6.a0(a());
    }

    @Override // java.util.NavigableMap
    public final NavigableMap subMap(Object obj, boolean z10, Object obj2, boolean z11) {
        return d(Range.range((Cut) obj, BoundType.forBoolean(z10), (Cut) obj2, BoundType.forBoolean(z11)));
    }

    @Override // java.util.NavigableMap
    public final NavigableMap tailMap(Object obj, boolean z10) {
        return d(Range.downTo((Cut) obj, BoundType.forBoolean(z10)));
    }
}
