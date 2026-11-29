package com.google.common.collect;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
final class CompoundOrdering<T> extends j7 implements Serializable {
    private static final long serialVersionUID = 0;
    final Comparator<? super T>[] comparators;

    public CompoundOrdering(Comparator<? super T> comparator, Comparator<? super T> comparator2) {
        this.comparators = new Comparator[]{comparator, comparator2};
    }

    @Override // java.util.Comparator
    public int compare(T t4, T t6) {
        int i9 = 0;
        while (true) {
            Comparator<? super T>[] comparatorArr = this.comparators;
            if (i9 >= comparatorArr.length) {
                return 0;
            }
            int iCompare = comparatorArr[i9].compare(t4, t6);
            if (iCompare != 0) {
                return iCompare;
            }
            i9++;
        }
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CompoundOrdering) {
            return Arrays.equals(this.comparators, ((CompoundOrdering) obj).comparators);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.comparators);
    }

    public String toString() {
        return androidx.view.e.p(new StringBuilder("Ordering.compound("), Arrays.toString(this.comparators), ")");
    }

    public CompoundOrdering(Iterable<? extends Comparator<? super T>> iterable) {
        Collection collectionL;
        Comparator[] comparatorArr = new Comparator[0];
        if (iterable instanceof Collection) {
            collectionL = (Collection) iterable;
        } else {
            collectionL = u6.L(iterable.iterator());
        }
        this.comparators = (Comparator[]) collectionL.toArray(comparatorArr);
    }
}
