package com.google.common.collect;

import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final class z3 extends o3 {
    public final Comparator c;
    public Object[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f6558e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6559f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f6560g;

    public z3(Comparator comparator) {
        this.f6442b = false;
        this.f6441a = null;
        comparator.getClass();
        this.c = comparator;
        this.d = new Object[4];
        this.f6558e = new int[4];
    }

    @Override // com.google.common.collect.o3, com.google.common.collect.x2
    public final x2 a(Object obj) {
        h(1, obj);
        return this;
    }

    @Override // com.google.common.collect.o3
    /* JADX INFO: renamed from: d */
    public final o3 a(Object obj) {
        h(1, obj);
        return this;
    }

    @Override // com.google.common.collect.o3
    public final o3 e(Object[] objArr) {
        for (Object obj : objArr) {
            h(1, obj);
        }
        return this;
    }

    @Override // com.google.common.collect.o3
    public final /* bridge */ /* synthetic */ o3 f(int i9, Object obj) {
        h(i9, obj);
        return this;
    }

    public final void h(int i9, Object obj) {
        obj.getClass();
        u6.o(i9, "occurrences");
        if (i9 == 0) {
            return;
        }
        int i10 = this.f6559f;
        Object[] objArr = this.d;
        if (i10 == objArr.length) {
            j(true);
        } else if (this.f6560g) {
            this.d = Arrays.copyOf(objArr, objArr.length);
        }
        this.f6560g = false;
        Object[] objArr2 = this.d;
        int i11 = this.f6559f;
        objArr2[i11] = obj;
        this.f6558e[i11] = i9;
        this.f6559f = i11 + 1;
    }

    @Override // com.google.common.collect.o3
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final ImmutableSortedMultiset b() {
        int i9;
        j(false);
        int i10 = 0;
        int i11 = 0;
        while (true) {
            i9 = this.f6559f;
            if (i10 >= i9) {
                break;
            }
            int[] iArr = this.f6558e;
            int i12 = iArr[i10];
            if (i12 > 0) {
                Object[] objArr = this.d;
                objArr[i11] = objArr[i10];
                iArr[i11] = i12;
                i11++;
            }
            i10++;
        }
        Arrays.fill(this.d, i11, i9, (Object) null);
        Arrays.fill(this.f6558e, i11, this.f6559f, 0);
        this.f6559f = i11;
        Comparator comparator = this.c;
        if (i11 == 0) {
            return ImmutableSortedMultiset.emptyMultiset(comparator);
        }
        RegularImmutableSortedSet regularImmutableSortedSet = (RegularImmutableSortedSet) ImmutableSortedSet.construct(comparator, i11, this.d);
        long[] jArr = new long[this.f6559f + 1];
        int i13 = 0;
        while (i13 < this.f6559f) {
            int i14 = i13 + 1;
            jArr[i14] = jArr[i13] + ((long) this.f6558e[i13]);
            i13 = i14;
        }
        this.f6560g = true;
        return new RegularImmutableSortedMultiset(regularImmutableSortedSet, jArr, 0, this.f6559f);
    }

    public final void j(boolean z10) {
        int i9 = this.f6559f;
        if (i9 == 0) {
            return;
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.d, i9);
        Comparator comparator = this.c;
        Arrays.sort(objArrCopyOf, comparator);
        int i10 = 1;
        for (int i11 = 1; i11 < objArrCopyOf.length; i11++) {
            if (comparator.compare(objArrCopyOf[i10 - 1], objArrCopyOf[i11]) < 0) {
                objArrCopyOf[i10] = objArrCopyOf[i11];
                i10++;
            }
        }
        Arrays.fill(objArrCopyOf, i10, this.f6559f, (Object) null);
        if (z10) {
            int i12 = i10 * 4;
            int i13 = this.f6559f;
            if (i12 > i13 * 3) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, e9.a.W(((long) i13) + ((long) ((i13 / 2) + 1))));
            }
        }
        int[] iArr = new int[objArrCopyOf.length];
        for (int i14 = 0; i14 < this.f6559f; i14++) {
            int iBinarySearch = Arrays.binarySearch(objArrCopyOf, 0, i10, this.d[i14], comparator);
            int i15 = this.f6558e[i14];
            if (i15 >= 0) {
                iArr[iBinarySearch] = iArr[iBinarySearch] + i15;
            } else {
                iArr[iBinarySearch] = ~i15;
            }
        }
        this.d = objArrCopyOf;
        this.f6558e = iArr;
        this.f6559f = i10;
    }
}
