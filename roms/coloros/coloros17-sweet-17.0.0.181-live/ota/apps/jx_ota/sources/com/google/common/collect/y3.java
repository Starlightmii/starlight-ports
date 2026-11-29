package com.google.common.collect;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class y3 extends e3 {
    public transient Object[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient Object[] f6547e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Comparator f6548f;

    public y3(Comparator comparator) {
        super(4);
        comparator.getClass();
        this.f6548f = comparator;
        this.d = new Object[4];
        this.f6547e = new Object[4];
    }

    @Override // com.google.common.collect.e3
    public final ImmutableMap a() {
        return d();
    }

    @Override // com.google.common.collect.e3
    public final ImmutableMap c() {
        throw new UnsupportedOperationException("ImmutableSortedMap.Builder does not yet implement buildKeepingLast()");
    }

    @Override // com.google.common.collect.e3
    public final e3 g(Object obj, Object obj2) {
        int i9 = this.f6321b + 1;
        Object[] objArr = this.d;
        if (i9 > objArr.length) {
            int iC = x2.c(objArr.length, i9);
            this.d = Arrays.copyOf(this.d, iC);
            this.f6547e = Arrays.copyOf(this.f6547e, iC);
        }
        u6.n(obj, obj2);
        Object[] objArr2 = this.d;
        int i10 = this.f6321b;
        objArr2[i10] = obj;
        this.f6547e[i10] = obj2;
        this.f6321b = i10 + 1;
        return this;
    }

    @Override // com.google.common.collect.e3
    public final e3 h(Iterable iterable) {
        super.h(iterable);
        return this;
    }

    @Override // com.google.common.collect.e3
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public final ImmutableSortedMap d() {
        int i9 = this.f6321b;
        Comparator comparator = this.f6548f;
        if (i9 == 0) {
            return ImmutableSortedMap.emptyMap(comparator);
        }
        if (i9 == 1) {
            Object obj = this.d[0];
            Objects.requireNonNull(obj);
            Object obj2 = this.f6547e[0];
            Objects.requireNonNull(obj2);
            return ImmutableSortedMap.e(comparator, obj, obj2);
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.d, i9);
        Arrays.sort(objArrCopyOf, comparator);
        Object[] objArr = new Object[this.f6321b];
        for (int i10 = 0; i10 < this.f6321b; i10++) {
            if (i10 > 0) {
                int i11 = i10 - 1;
                if (comparator.compare(objArrCopyOf[i11], objArrCopyOf[i10]) == 0) {
                    throw new IllegalArgumentException("keys required to be distinct but compared as equal: " + objArrCopyOf[i11] + " and " + objArrCopyOf[i10]);
                }
            }
            Object obj3 = this.d[i10];
            Objects.requireNonNull(obj3);
            int iBinarySearch = Arrays.binarySearch(objArrCopyOf, obj3, comparator);
            Object obj4 = this.f6547e[i10];
            Objects.requireNonNull(obj4);
            objArr[iBinarySearch] = obj4;
        }
        return new ImmutableSortedMap(new RegularImmutableSortedSet(ImmutableList.asImmutableList(objArrCopyOf), comparator), ImmutableList.asImmutableList(objArr));
    }
}
