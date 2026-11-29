package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.function.ToIntFunction;
import java.util.stream.Collector;

/* JADX INFO: loaded from: classes.dex */
public abstract class ImmutableMultiset<E> extends ImmutableCollection<E> implements a7 {
    public static final /* synthetic */ int d = 0;
    private static final long serialVersionUID = 912559;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient ImmutableList f6203b;
    public transient ImmutableSet c;

    public final class EntrySet extends IndexedImmutableSet<z6> {
        private static final long serialVersionUID = 0;

        public EntrySet(n3 n3Var) {
        }

        private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("Use EntrySetSerializedForm");
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof z6)) {
                return false;
            }
            z6 z6Var = (z6) obj;
            return z6Var.getCount() > 0 && ImmutableMultiset.this.count(z6Var.getElement()) == z6Var.getCount();
        }

        @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return ImmutableMultiset.this.hashCode();
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return ImmutableMultiset.this.isPartialView();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return ImmutableMultiset.this.elementSet().size();
        }

        @Override // com.google.common.collect.IndexedImmutableSet, com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return new EntrySetSerializedForm(ImmutableMultiset.this);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.common.collect.IndexedImmutableSet
        public z6 get(int i9) {
            return ImmutableMultiset.this.getEntry(i9);
        }
    }

    public static final class EntrySetSerializedForm<E> implements Serializable {
        final ImmutableMultiset<E> multiset;

        public EntrySetSerializedForm(ImmutableMultiset<E> immutableMultiset) {
            this.multiset = immutableMultiset;
        }

        public Object readResolve() {
            return this.multiset.entrySet();
        }
    }

    public static ImmutableMultiset a(Object... objArr) {
        o3 o3Var = new o3(4);
        o3Var.e(objArr);
        return o3Var.b();
    }

    public static <E> o3 builder() {
        return new o3(4);
    }

    public static <E> ImmutableMultiset<E> copyFromEntries(Collection<? extends z6> collection) {
        f7 f7Var = new f7(collection.size(), 0);
        for (z6 z6Var : collection) {
            Object element = z6Var.getElement();
            int count = z6Var.getCount();
            if (count != 0) {
                element.getClass();
                f7Var.l(f7Var.d(element) + count, element);
            }
        }
        return f7Var.c == 0 ? of() : new RegularImmutableMultiset(f7Var);
    }

    public static <E> ImmutableMultiset<E> copyOf(E[] eArr) {
        return a(eArr);
    }

    public static <E> ImmutableMultiset<E> of() {
        return RegularImmutableMultiset.EMPTY;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <E> Collector<E, ?, ImmutableMultiset<E>> toImmutableMultiset() {
        return h1.a(Function.identity(), new m3(0));
    }

    @Override // com.google.common.collect.a7
    @Deprecated
    public final int add(E e3, int i9) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableCollection
    public ImmutableList<E> asList() {
        ImmutableList<E> immutableList = this.f6203b;
        if (immutableList != null) {
            return immutableList;
        }
        ImmutableList<E> immutableListAsList = super.asList();
        this.f6203b = immutableListAsList;
        return immutableListAsList;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return count(obj) > 0;
    }

    @Override // com.google.common.collect.ImmutableCollection
    public int copyIntoArray(Object[] objArr, int i9) {
        h9 it = entrySet().iterator();
        while (it.hasNext()) {
            z6 z6Var = (z6) it.next();
            Arrays.fill(objArr, i9, z6Var.getCount() + i9, z6Var.getElement());
            i9 += z6Var.getCount();
        }
        return i9;
    }

    public abstract /* synthetic */ int count(Object obj);

    @Override // com.google.common.collect.a7
    public abstract ImmutableSet<E> elementSet();

    @Override // java.util.Collection, com.google.common.collect.a7
    public boolean equals(Object obj) {
        return u6.x(this, obj);
    }

    public abstract z6 getEntry(int i9);

    @Override // java.util.Collection, com.google.common.collect.a7
    public int hashCode() {
        return u6.E(entrySet());
    }

    @Override // com.google.common.collect.a7
    @Deprecated
    public final int remove(Object obj, int i9) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.a7
    @Deprecated
    public final int setCount(E e3, int i9) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return entrySet().toString();
    }

    @Override // com.google.common.collect.ImmutableCollection
    public abstract Object writeReplace();

    public static <E> ImmutableMultiset<E> copyOf(Iterable<? extends E> iterable) {
        if (iterable instanceof ImmutableMultiset) {
            ImmutableMultiset<E> immutableMultiset = (ImmutableMultiset) iterable;
            if (!immutableMultiset.isPartialView()) {
                return immutableMultiset;
            }
        }
        boolean z10 = iterable instanceof a7;
        o3 o3Var = new o3(z10 ? ((a7) iterable).elementSet().size() : 11);
        Objects.requireNonNull(o3Var.f6441a);
        if (z10) {
            a7 a7Var = (a7) iterable;
            f7 f7Var = a7Var instanceof RegularImmutableMultiset ? ((RegularImmutableMultiset) a7Var).contents : a7Var instanceof AbstractMapBasedMultiset ? ((AbstractMapBasedMultiset) a7Var).backingMap : null;
            if (f7Var != null) {
                f7 f7Var2 = o3Var.f6441a;
                f7Var2.b(Math.max(f7Var2.c, f7Var.c));
                for (int iC = f7Var.c(); iC >= 0; iC = f7Var.j(iC)) {
                    com.google.common.base.y.k(iC, f7Var.c);
                    o3Var.f(f7Var.e(iC), f7Var.f6347a[iC]);
                }
            } else {
                Set setEntrySet = a7Var.entrySet();
                f7 f7Var3 = o3Var.f6441a;
                f7Var3.b(Math.max(f7Var3.c, setEntrySet.size()));
                for (z6 z6Var : a7Var.entrySet()) {
                    o3Var.f(z6Var.getCount(), z6Var.getElement());
                }
            }
        } else {
            Iterator<? extends E> it = iterable.iterator();
            while (it.hasNext()) {
                o3Var.a(it.next());
            }
        }
        return o3Var.b();
    }

    public static <E> ImmutableMultiset<E> of(E e3) {
        return a(e3);
    }

    public static <T, E> Collector<T, ?, ImmutableMultiset<E>> toImmutableMultiset(Function<? super T, ? extends E> function, ToIntFunction<? super T> toIntFunction) {
        return h1.a(function, toIntFunction);
    }

    @Override // com.google.common.collect.a7
    public ImmutableSet<z6> entrySet() {
        ImmutableSet<z6> immutableSetOf = this.c;
        if (immutableSetOf == null) {
            immutableSetOf = isEmpty() ? ImmutableSet.of() : new EntrySet(null);
            this.c = immutableSetOf;
        }
        return immutableSetOf;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public h9 iterator() {
        return new n3(entrySet().iterator());
    }

    @Override // com.google.common.collect.a7
    @Deprecated
    public final boolean setCount(E e3, int i9, int i10) {
        throw new UnsupportedOperationException();
    }

    public static <E> ImmutableMultiset<E> of(E e3, E e10) {
        return a(e3, e10);
    }

    public static <E> ImmutableMultiset<E> of(E e3, E e10, E e11) {
        return a(e3, e10, e11);
    }

    public static <E> ImmutableMultiset<E> of(E e3, E e10, E e11, E e12) {
        return a(e3, e10, e11, e12);
    }

    public static <E> ImmutableMultiset<E> of(E e3, E e10, E e11, E e12, E e13) {
        return a(e3, e10, e11, e12, e13);
    }

    public static <E> ImmutableMultiset<E> of(E e3, E e10, E e11, E e12, E e13, E e14, E... eArr) {
        o3 o3Var = new o3(4);
        o3Var.f(1, e3);
        o3Var.f(1, e10);
        return o3Var.a(e11).a(e12).a(e13).a(e14).e(eArr).b();
    }

    public static <E> ImmutableMultiset<E> copyOf(Iterator<? extends E> it) {
        o3 o3Var = new o3(4);
        while (it.hasNext()) {
            o3Var.a(it.next());
        }
        return o3Var.b();
    }
}
