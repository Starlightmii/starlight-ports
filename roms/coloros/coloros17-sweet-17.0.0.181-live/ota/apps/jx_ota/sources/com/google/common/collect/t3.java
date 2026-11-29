package com.google.common.collect;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class t3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f6497a = new ArrayList();

    public final ImmutableRangeSet a() {
        ArrayList arrayList = this.f6497a;
        int size = arrayList.size();
        u6.o(size, "initialCapacity");
        Object[] objArrCopyOf = new Object[size];
        Collections.sort(arrayList, Range.rangeLexOrdering());
        l4 l4VarO = u6.O(arrayList.iterator());
        int i9 = 0;
        while (l4VarO.hasNext()) {
            Range rangeSpan = (Range) l4VarO.next();
            while (l4VarO.hasNext()) {
                Range range = (Range) l4VarO.a();
                if (!rangeSpan.isConnected(range)) {
                    break;
                }
                com.google.common.base.y.j(rangeSpan.intersection(range).isEmpty(), "Overlapping ranges not permitted but found %s overlapping %s", rangeSpan, range);
                rangeSpan = rangeSpan.span((Range) l4VarO.next());
            }
            rangeSpan.getClass();
            int i10 = i9 + 1;
            int iC = x2.c(objArrCopyOf.length, i10);
            if (iC > objArrCopyOf.length) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iC);
            }
            objArrCopyOf[i9] = rangeSpan;
            i9 = i10;
        }
        ImmutableList immutableListAsImmutableList = ImmutableList.asImmutableList(objArrCopyOf, i9);
        if (immutableListAsImmutableList.isEmpty()) {
            return ImmutableRangeSet.of();
        }
        return (immutableListAsImmutableList.size() == 1 && ((Range) u6.C(immutableListAsImmutableList)).equals(Range.all())) ? ImmutableRangeSet.all() : new ImmutableRangeSet(immutableListAsImmutableList);
    }
}
