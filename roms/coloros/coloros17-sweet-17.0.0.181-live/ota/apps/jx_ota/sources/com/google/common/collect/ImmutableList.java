package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import java.util.RandomAccess;
import java.util.stream.Collector;

/* JADX INFO: loaded from: classes.dex */
public abstract class ImmutableList<E> extends ImmutableCollection<E> implements List<E>, RandomAccess {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q0 f6198b = new q0(RegularImmutableList.EMPTY, 0);
    private static final long serialVersionUID = -889275714;

    public static final class ReverseImmutableList<E> extends ImmutableList<E> {
        public final transient ImmutableList c;

        public ReverseImmutableList(ImmutableList<E> immutableList) {
            this.c = immutableList;
        }

        @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.c.contains(obj);
        }

        @Override // java.util.List
        public E get(int i9) {
            com.google.common.base.y.k(i9, size());
            return this.c.get((size() - 1) - i9);
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public int indexOf(Object obj) {
            int iLastIndexOf = this.c.lastIndexOf(obj);
            if (iLastIndexOf >= 0) {
                return (size() - 1) - iLastIndexOf;
            }
            return -1;
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return this.c.isPartialView();
        }

        @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public int lastIndexOf(Object obj) {
            int iIndexOf = this.c.indexOf(obj);
            if (iIndexOf >= 0) {
                return (size() - 1) - iIndexOf;
            }
            return -1;
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // com.google.common.collect.ImmutableList
        public ImmutableList<E> reverse() {
            return this.c;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.c.size();
        }

        @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return super.writeReplace();
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int i9) {
            return super.listIterator(i9);
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public ImmutableList<E> subList(int i9, int i10) {
            com.google.common.base.y.n(i9, i10, size());
            return this.c.subList(size() - i10, size() - i9).reverse();
        }
    }

    public static final class SerializedForm implements Serializable {
        private static final long serialVersionUID = 0;
        final Object[] elements;

        public SerializedForm(Object[] objArr) {
            this.elements = objArr;
        }

        public Object readResolve() {
            return ImmutableList.copyOf(this.elements);
        }
    }

    public final class SubList extends ImmutableList<E> {
        final transient int length;
        final transient int offset;

        public SubList(int i9, int i10) {
            this.offset = i9;
            this.length = i10;
        }

        @Override // java.util.List
        public E get(int i9) {
            com.google.common.base.y.k(i9, this.length);
            return ImmutableList.this.get(i9 + this.offset);
        }

        @Override // com.google.common.collect.ImmutableCollection
        public Object[] internalArray() {
            return ImmutableList.this.internalArray();
        }

        @Override // com.google.common.collect.ImmutableCollection
        public int internalArrayEnd() {
            return ImmutableList.this.internalArrayStart() + this.offset + this.length;
        }

        @Override // com.google.common.collect.ImmutableCollection
        public int internalArrayStart() {
            return ImmutableList.this.internalArrayStart() + this.offset;
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return true;
        }

        @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.length;
        }

        @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return super.writeReplace();
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int i9) {
            return super.listIterator(i9);
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public ImmutableList<E> subList(int i9, int i10) {
            com.google.common.base.y.n(i9, i10, this.length);
            ImmutableList immutableList = ImmutableList.this;
            int i11 = this.offset;
            return immutableList.subList(i9 + i11, i10 + i11);
        }
    }

    public static <E> ImmutableList<E> asImmutableList(Object[] objArr) {
        return asImmutableList(objArr, objArr.length);
    }

    public static <E> a3 builder() {
        return new a3(4);
    }

    public static <E> a3 builderWithExpectedSize(int i9) {
        u6.o(i9, "expectedSize");
        return new a3(i9);
    }

    public static <E> ImmutableList<E> copyOf(Collection<? extends E> collection) {
        if (collection instanceof ImmutableCollection) {
            ImmutableList<E> immutableListAsList = ((ImmutableCollection) collection).asList();
            return immutableListAsList.isPartialView() ? asImmutableList(immutableListAsList.toArray()) : immutableListAsList;
        }
        Object[] array = collection.toArray();
        u6.m(array.length, array);
        return asImmutableList(array);
    }

    public static <E> ImmutableList<E> of() {
        return (ImmutableList<E>) RegularImmutableList.EMPTY;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <E extends Comparable<? super E>> ImmutableList<E> sortedCopyOf(Iterable<? extends E> iterable) {
        Comparable[] comparableArr = (Comparable[]) (iterable instanceof Collection ? (Collection) iterable : u6.L(iterable.iterator())).toArray(new Comparable[0]);
        u6.m(comparableArr.length, comparableArr);
        Arrays.sort(comparableArr);
        return asImmutableList(comparableArr);
    }

    public static <E> Collector<E, ?, ImmutableList<E>> toImmutableList() {
        return h1.f6371a;
    }

    @Override // java.util.List
    @Deprecated
    public final void add(int i9, E e3) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final boolean addAll(int i9, Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableCollection
    @Deprecated
    public final ImmutableList<E> asList() {
        return this;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // com.google.common.collect.ImmutableCollection
    public int copyIntoArray(Object[] objArr, int i9) {
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            objArr[i9 + i10] = get(i10);
        }
        return i9 + size;
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            int size = size();
            if (size == list.size()) {
                if (list instanceof RandomAccess) {
                    for (int i9 = 0; i9 < size; i9++) {
                        if (Objects.equals(get(i9), list.get(i9))) {
                        }
                    }
                    return true;
                }
                Iterator<E> it = iterator();
                Iterator<E> it2 = list.iterator();
                while (it.hasNext()) {
                    if (it2.hasNext() && Objects.equals(it.next(), it2.next())) {
                    }
                }
                return !it2.hasNext();
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        int size = size();
        int i9 = 1;
        for (int i10 = 0; i10 < size; i10++) {
            i9 = ~(~(get(i10).hashCode() + (i9 * 31)));
        }
        return i9;
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i9 = 0; i9 < size; i9++) {
            if (obj.equals(get(i9))) {
                return i9;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    @Override // java.util.List
    @Deprecated
    public final E remove(int i9) {
        throw new UnsupportedOperationException();
    }

    public ImmutableList<E> reverse() {
        return size() <= 1 ? this : new ReverseImmutableList(this);
    }

    @Override // java.util.List
    @Deprecated
    public final E set(int i9, E e3) {
        throw new UnsupportedOperationException();
    }

    public ImmutableList<E> subListUnchecked(int i9, int i10) {
        return new SubList(i9, i10 - i9);
    }

    @Override // com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        return new SerializedForm(toArray());
    }

    public static <E> ImmutableList<E> asImmutableList(Object[] objArr, int i9) {
        return i9 == 0 ? of() : new RegularImmutableList(objArr, i9);
    }

    public static <E> ImmutableList<E> of(E e3) {
        Object[] objArr = {e3};
        u6.m(1, objArr);
        return asImmutableList(objArr);
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public h9 iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public ImmutableList<E> subList(int i9, int i10) {
        com.google.common.base.y.n(i9, i10, size());
        int i11 = i10 - i9;
        if (i11 == size()) {
            return this;
        }
        return i11 == 0 ? of() : subListUnchecked(i9, i10);
    }

    @Override // java.util.List
    public i9 listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public i9 listIterator(int i9) {
        com.google.common.base.y.m(i9, size());
        if (isEmpty()) {
            return f6198b;
        }
        return new q0(this, i9);
    }

    public static <E> ImmutableList<E> of(E e3, E e10) {
        Object[] objArr = {e3, e10};
        u6.m(2, objArr);
        return asImmutableList(objArr);
    }

    public static <E> ImmutableList<E> copyOf(Iterator<? extends E> it) {
        if (!it.hasNext()) {
            return of();
        }
        E next = it.next();
        if (!it.hasNext()) {
            return of((Object) next);
        }
        a3 a3Var = new a3(4);
        a3Var.d(next);
        while (it.hasNext()) {
            a3Var.a(it.next());
        }
        return a3Var.b();
    }

    public static <E> ImmutableList<E> of(E e3, E e10, E e11) {
        Object[] objArr = {e3, e10, e11};
        u6.m(3, objArr);
        return asImmutableList(objArr);
    }

    public static <E> ImmutableList<E> sortedCopyOf(Comparator<? super E> comparator, Iterable<? extends E> iterable) {
        Collection collectionL;
        comparator.getClass();
        if (iterable instanceof Collection) {
            collectionL = (Collection) iterable;
        } else {
            collectionL = u6.L(iterable.iterator());
        }
        Object[] array = collectionL.toArray();
        u6.m(array.length, array);
        Arrays.sort(array, comparator);
        return asImmutableList(array);
    }

    public static <E> ImmutableList<E> of(E e3, E e10, E e11, E e12) {
        Object[] objArr = {e3, e10, e11, e12};
        u6.m(4, objArr);
        return asImmutableList(objArr);
    }

    public static <E> ImmutableList<E> of(E e3, E e10, E e11, E e12, E e13) {
        Object[] objArr = {e3, e10, e11, e12, e13};
        u6.m(5, objArr);
        return asImmutableList(objArr);
    }

    public static <E> ImmutableList<E> of(E e3, E e10, E e11, E e12, E e13, E e14) {
        Object[] objArr = {e3, e10, e11, e12, e13, e14};
        u6.m(6, objArr);
        return asImmutableList(objArr);
    }

    public static <E> ImmutableList<E> copyOf(E[] eArr) {
        if (eArr.length == 0) {
            return of();
        }
        Object[] objArr = (Object[]) eArr.clone();
        u6.m(objArr.length, objArr);
        return asImmutableList(objArr);
    }

    public static <E> ImmutableList<E> of(E e3, E e10, E e11, E e12, E e13, E e14, E e15) {
        Object[] objArr = {e3, e10, e11, e12, e13, e14, e15};
        u6.m(7, objArr);
        return asImmutableList(objArr);
    }

    public static <E> ImmutableList<E> copyOf(Iterable<? extends E> iterable) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            return copyOf((Collection) iterable);
        }
        return copyOf(iterable.iterator());
    }

    public static <E> ImmutableList<E> of(E e3, E e10, E e11, E e12, E e13, E e14, E e15, E e16) {
        Object[] objArr = {e3, e10, e11, e12, e13, e14, e15, e16};
        u6.m(8, objArr);
        return asImmutableList(objArr);
    }

    public static <E> ImmutableList<E> of(E e3, E e10, E e11, E e12, E e13, E e14, E e15, E e16, E e17) {
        Object[] objArr = {e3, e10, e11, e12, e13, e14, e15, e16, e17};
        u6.m(9, objArr);
        return asImmutableList(objArr);
    }

    public static <E> ImmutableList<E> of(E e3, E e10, E e11, E e12, E e13, E e14, E e15, E e16, E e17, E e18) {
        Object[] objArr = {e3, e10, e11, e12, e13, e14, e15, e16, e17, e18};
        u6.m(10, objArr);
        return asImmutableList(objArr);
    }

    public static <E> ImmutableList<E> of(E e3, E e10, E e11, E e12, E e13, E e14, E e15, E e16, E e17, E e18, E e19) {
        Object[] objArr = {e3, e10, e11, e12, e13, e14, e15, e16, e17, e18, e19};
        u6.m(11, objArr);
        return asImmutableList(objArr);
    }

    @SafeVarargs
    public static <E> ImmutableList<E> of(E e3, E e10, E e11, E e12, E e13, E e14, E e15, E e16, E e17, E e18, E e19, E e20, E... eArr) {
        com.google.common.base.y.f("the total number of elements must fit in an int", eArr.length <= 2147483635);
        int length = eArr.length + 12;
        Object[] objArr = new Object[length];
        objArr[0] = e3;
        objArr[1] = e10;
        objArr[2] = e11;
        objArr[3] = e12;
        objArr[4] = e13;
        objArr[5] = e14;
        objArr[6] = e15;
        objArr[7] = e16;
        objArr[8] = e17;
        objArr[9] = e18;
        objArr[10] = e19;
        objArr[11] = e20;
        System.arraycopy(eArr, 0, objArr, 12, eArr.length);
        u6.m(length, objArr);
        return asImmutableList(objArr);
    }
}
