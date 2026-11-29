package com.google.common.collect;

import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class j7 implements Comparator {
    static final int LEFT_IS_GREATER = 1;
    static final int RIGHT_IS_GREATER = -1;

    public static j7 allEqual() {
        return AllEqualOrdering.INSTANCE;
    }

    public static j7 arbitrary() {
        return i7.f6390a;
    }

    public static <T> j7 explicit(List<T> list) {
        return new ExplicitOrdering(list);
    }

    public static <T> j7 from(Comparator<T> comparator) {
        return comparator instanceof j7 ? (j7) comparator : new ComparatorOrdering(comparator);
    }

    public static <C extends Comparable> j7 natural() {
        return NaturalOrdering.INSTANCE;
    }

    public static j7 usingToString() {
        return UsingToStringOrdering.INSTANCE;
    }

    @Deprecated
    public int binarySearch(List<Object> list, Object obj) {
        return Collections.binarySearch(list, obj, this);
    }

    public <U> j7 compound(Comparator<? super U> comparator) {
        comparator.getClass();
        return new CompoundOrdering(this, comparator);
    }

    public <E> List<E> greatestOf(Iterable<E> iterable, int i9) {
        return reverse().leastOf(iterable, i9);
    }

    public <E> ImmutableList<E> immutableSortedCopy(Iterable<E> iterable) {
        return ImmutableList.sortedCopyOf(this, iterable);
    }

    public boolean isOrdered(Iterable<Object> iterable) {
        Iterator<Object> it = iterable.iterator();
        if (!it.hasNext()) {
            return true;
        }
        Object next = it.next();
        while (it.hasNext()) {
            Object next2 = it.next();
            if (compare(next, next2) > 0) {
                return false;
            }
            next = next2;
        }
        return true;
    }

    public boolean isStrictlyOrdered(Iterable<Object> iterable) {
        Iterator<Object> it = iterable.iterator();
        if (!it.hasNext()) {
            return true;
        }
        Object next = it.next();
        while (it.hasNext()) {
            Object next2 = it.next();
            if (compare(next, next2) >= 0) {
                return false;
            }
            next = next2;
        }
        return true;
    }

    public <E> List<E> leastOf(Iterable<E> iterable, int i9) {
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            if (collection.size() <= ((long) i9) * 2) {
                Object[] array = collection.toArray();
                Arrays.sort(array, this);
                if (array.length > i9) {
                    array = Arrays.copyOf(array, i9);
                }
                return Collections.unmodifiableList(Arrays.asList(array));
            }
        }
        return leastOf(iterable.iterator(), i9);
    }

    public <S> j7 lexicographical() {
        return new LexicographicalOrdering(this);
    }

    public <E> E max(Iterator<E> it) {
        E next = it.next();
        while (it.hasNext()) {
            next = (E) max(next, it.next());
        }
        return next;
    }

    public <E> E min(Iterator<E> it) {
        E next = it.next();
        while (it.hasNext()) {
            next = (E) min(next, it.next());
        }
        return next;
    }

    public <S> j7 nullsFirst() {
        return new NullsFirstOrdering(this);
    }

    public <S> j7 nullsLast() {
        return new NullsLastOrdering(this);
    }

    public <T2> j7 onKeys() {
        return onResultOf(Maps$EntryFunction.KEY);
    }

    public <F> j7 onResultOf(com.google.common.base.o oVar) {
        return new ByFunctionOrdering(oVar, this);
    }

    public <S> j7 reverse() {
        return new ReverseOrdering(this);
    }

    public <E> List<E> sortedCopy(Iterable<E> iterable) {
        Object[] array = (iterable instanceof Collection ? (Collection) iterable : u6.L(iterable.iterator())).toArray();
        Arrays.sort(array, this);
        return new ArrayList(Arrays.asList(array));
    }

    public static <T> j7 explicit(T t4, T... tArr) {
        return explicit(new Lists$OnePlusArrayList(t4, tArr));
    }

    public <E> List<E> greatestOf(Iterator<E> it, int i9) {
        return reverse().leastOf(it, i9);
    }

    public static <T> j7 compound(Iterable<? extends Comparator<? super T>> iterable) {
        return new CompoundOrdering(iterable);
    }

    @Deprecated
    public static <T> j7 from(j7 j7Var) {
        j7Var.getClass();
        return j7Var;
    }

    public <E> E max(Iterable<E> iterable) {
        return (E) max(iterable.iterator());
    }

    public <E> E min(Iterable<E> iterable) {
        return (E) min(iterable.iterator());
    }

    public <E> E max(E e3, E e10) {
        return compare(e3, e10) >= 0 ? e3 : e10;
    }

    public <E> E min(E e3, E e10) {
        return compare(e3, e10) <= 0 ? e3 : e10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <E> E max(E e3, E e10, E e11, E... eArr) {
        E e12 = (E) max(max(e3, e10), e11);
        for (E e13 : eArr) {
            e12 = (E) max(e12, e13);
        }
        return e12;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <E> E min(E e3, E e10, E e11, E... eArr) {
        E e12 = (E) min(min(e3, e10), e11);
        for (E e13 : eArr) {
            e12 = (E) min(e12, e13);
        }
        return e12;
    }

    public <E> List<E> leastOf(Iterator<E> it, int i9) {
        int i10;
        int i11 = i9;
        it.getClass();
        u6.o(i11, "k");
        if (i11 == 0 || !it.hasNext()) {
            return Collections.emptyList();
        }
        if (i11 >= 1073741823) {
            ArrayList arrayListL = u6.L(it);
            Collections.sort(arrayListL, this);
            if (arrayListL.size() > i11) {
                arrayListL.subList(i11, arrayListL.size()).clear();
            }
            arrayListL.trimToSize();
            return Collections.unmodifiableList(arrayListL);
        }
        com.google.common.base.y.e("k (%s) must be >= 0", i11, i11 >= 0);
        com.google.common.base.y.e("k (%s) must be <= Integer.MAX_VALUE / 2", i11, i11 <= 1073741823);
        int iMultiplyExact = Math.multiplyExact(i11, 2);
        Object[] objArr = new Object[iMultiplyExact];
        int i12 = 0;
        Object obj = null;
        while (it.hasNext()) {
            E next = it.next();
            if (i11 != 0) {
                if (i12 == 0) {
                    objArr[0] = next;
                    i12 = 1;
                    obj = next;
                } else {
                    if (i12 < i11) {
                        i10 = i12 + 1;
                        objArr[i12] = next;
                        if (compare(next, obj) > 0) {
                            obj = next;
                        }
                    } else if (compare(next, obj) < 0) {
                        i10 = i12 + 1;
                        objArr[i12] = next;
                        int i13 = i11 * 2;
                        if (i10 == i13) {
                            int i14 = i13 - 1;
                            int iF = a.a.F(i14, RoundingMode.CEILING) * 3;
                            int iMax = 0;
                            int i15 = 0;
                            int i16 = 0;
                            while (iMax < i14) {
                                int i17 = ((iMax + i14) + 1) >>> 1;
                                Object obj2 = objArr[i17];
                                objArr[i17] = objArr[i14];
                                int i18 = iMax;
                                int i19 = i18;
                                while (i18 < i14) {
                                    if (compare(objArr[i18], obj2) < 0) {
                                        Object obj3 = objArr[i19];
                                        objArr[i19] = objArr[i18];
                                        objArr[i18] = obj3;
                                        i19++;
                                    }
                                    i18++;
                                }
                                objArr[i14] = objArr[i19];
                                objArr[i19] = obj2;
                                if (i19 <= i11) {
                                    if (i19 >= i11) {
                                        break;
                                    }
                                    iMax = Math.max(i19, iMax + 1);
                                    i16 = i19;
                                } else {
                                    i14 = i19 - 1;
                                }
                                i15++;
                                if (i15 >= iF) {
                                    Arrays.sort(objArr, iMax, i14 + 1, this);
                                    break;
                                }
                            }
                            Object obj4 = objArr[i16];
                            obj = obj4;
                            for (int i20 = i16 + 1; i20 < i11; i20++) {
                                if (compare(objArr[i20], obj) > 0) {
                                    obj = objArr[i20];
                                }
                            }
                            i12 = i11;
                        }
                    }
                    i12 = i10;
                }
            }
        }
        Arrays.sort(objArr, 0, i12, this);
        if (i12 > i11) {
            Arrays.fill(objArr, i11, iMultiplyExact, (Object) null);
            Object obj5 = objArr[i11 - 1];
        } else {
            i11 = i12;
        }
        return Collections.unmodifiableList(Arrays.asList(Arrays.copyOf(objArr, i11)));
    }
}
