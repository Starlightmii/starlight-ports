package com.google.common.collect;

import java.util.Comparator;
import java.util.TreeMap;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e1 implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Comparator f6319b;

    public /* synthetic */ e1(Comparator comparator, int i9) {
        this.f6318a = i9;
        this.f6319b = comparator;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        Comparator comparator = this.f6319b;
        switch (this.f6318a) {
            case 0:
                return new TreeMap(comparator);
            case 1:
                return new a4(comparator);
            case 2:
                return new y3(comparator);
            default:
                int i9 = ImmutableSortedMultiset.f6218e;
                return TreeMultiset.create(comparator);
        }
    }
}
