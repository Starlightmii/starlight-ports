package com.google.common.collect;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class q3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f6464a = new ArrayList();

    public final ImmutableRangeMap a() {
        ArrayList arrayList = this.f6464a;
        Collections.sort(arrayList, Range.rangeLexOrdering().onKeys());
        int size = arrayList.size();
        u6.o(size, "initialCapacity");
        Object[] objArrCopyOf = new Object[size];
        int size2 = arrayList.size();
        u6.o(size2, "initialCapacity");
        Object[] objArrCopyOf2 = new Object[size2];
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (i9 < arrayList.size()) {
            Range range = (Range) ((Map.Entry) arrayList.get(i9)).getKey();
            if (i9 > 0) {
                Range range2 = (Range) ((Map.Entry) arrayList.get(i9 - 1)).getKey();
                if (range.isConnected(range2) && !range.intersection(range2).isEmpty()) {
                    throw new IllegalArgumentException("Overlapping ranges: range " + range2 + " overlaps with entry " + range);
                }
            }
            range.getClass();
            int i12 = i10 + 1;
            int iC = x2.c(objArrCopyOf.length, i12);
            if (iC > objArrCopyOf.length) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iC);
            }
            objArrCopyOf[i10] = range;
            Object value = ((Map.Entry) arrayList.get(i9)).getValue();
            value.getClass();
            int i13 = i11 + 1;
            int iC2 = x2.c(objArrCopyOf2.length, i13);
            if (iC2 > objArrCopyOf2.length) {
                objArrCopyOf2 = Arrays.copyOf(objArrCopyOf2, iC2);
            }
            objArrCopyOf2[i11] = value;
            i9++;
            i11 = i13;
            i10 = i12;
        }
        return new ImmutableRangeMap(ImmutableList.asImmutableList(objArrCopyOf, i10), ImmutableList.asImmutableList(objArrCopyOf2, i11));
    }

    public final void b(Range range, Object obj) {
        range.getClass();
        obj.getClass();
        com.google.common.base.y.i(!range.isEmpty(), "Range must not be empty, but was %s", range);
        this.f6464a.add(new AbstractMap.SimpleImmutableEntry(range, obj));
    }
}
