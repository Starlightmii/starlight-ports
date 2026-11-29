package com.google.common.collect;

/* JADX INFO: loaded from: classes.dex */
public final class m1 extends o1 {
    @Override // com.google.common.collect.o1
    public final o1 a(int i9, int i10) {
        int iCompare = Integer.compare(i9, i10);
        if (iCompare < 0) {
            return o1.f6438b;
        }
        return iCompare > 0 ? o1.c : o1.f6437a;
    }

    @Override // com.google.common.collect.o1
    public final o1 b(Comparable comparable, Comparable comparable2) {
        int iCompareTo = comparable.compareTo(comparable2);
        if (iCompareTo < 0) {
            return o1.f6438b;
        }
        return iCompareTo > 0 ? o1.c : o1.f6437a;
    }

    @Override // com.google.common.collect.o1
    public final int c() {
        return 0;
    }
}
