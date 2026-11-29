package com.google.common.collect;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class r1 extends d0 {
    public final /* synthetic */ ConcurrentHashMultiset d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(ConcurrentHashMultiset concurrentHashMultiset) {
        super(concurrentHashMultiset, 0);
        this.d = concurrentHashMultiset;
    }

    @Override // com.google.common.collect.d0, com.google.common.collect.j6
    public final a7 b() {
        return this.d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final Object[] toArray() {
        e0 e0Var = (e0) this.c;
        int iDistinctElements = e0Var.distinctElements();
        u6.o(iDistinctElements, "arraySize");
        ArrayList arrayList = new ArrayList(e9.a.W(((long) iDistinctElements) + 5 + ((long) (iDistinctElements / 10))));
        u6.h(arrayList, e0Var.entryIterator());
        return arrayList.toArray();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        e0 e0Var = (e0) this.c;
        int iDistinctElements = e0Var.distinctElements();
        u6.o(iDistinctElements, "arraySize");
        ArrayList arrayList = new ArrayList(e9.a.W(((long) iDistinctElements) + 5 + ((long) (iDistinctElements / 10))));
        u6.h(arrayList, e0Var.entryIterator());
        return arrayList.toArray(objArr);
    }
}
