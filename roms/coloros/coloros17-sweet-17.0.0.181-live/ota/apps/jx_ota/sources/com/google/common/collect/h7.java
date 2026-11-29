package com.google.common.collect;

import java.util.AbstractMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class h7 extends j7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicInteger f6377a = new AtomicInteger(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractMap f6378b;

    public h7() {
        z4 z4Var = new z4();
        z4Var.d(MapMakerInternalMap.Strength.WEAK);
        this.f6378b = (AbstractMap) z4Var.c();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.AbstractMap, java.util.Map, java.util.concurrent.ConcurrentMap] */
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        if (obj == obj2) {
            return 0;
        }
        if (obj == null) {
            return -1;
        }
        if (obj2 == null) {
            return 1;
        }
        int iIdentityHashCode = System.identityHashCode(obj);
        int iIdentityHashCode2 = System.identityHashCode(obj2);
        if (iIdentityHashCode != iIdentityHashCode2) {
            return iIdentityHashCode < iIdentityHashCode2 ? -1 : 1;
        }
        ?? r0 = this.f6378b;
        Integer numValueOf = (Integer) r0.get(obj);
        AtomicInteger atomicInteger = this.f6377a;
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(atomicInteger.getAndIncrement());
            Integer num = (Integer) r0.putIfAbsent(obj, numValueOf);
            if (num != null) {
                numValueOf = num;
            }
        }
        Integer numValueOf2 = (Integer) r0.get(obj2);
        if (numValueOf2 == null) {
            numValueOf2 = Integer.valueOf(atomicInteger.getAndIncrement());
            Integer num2 = (Integer) r0.putIfAbsent(obj2, numValueOf2);
            if (num2 != null) {
                numValueOf2 = num2;
            }
        }
        int iCompareTo = numValueOf.compareTo(numValueOf2);
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        throw new AssertionError();
    }

    public final String toString() {
        return "Ordering.arbitrary()";
    }
}
