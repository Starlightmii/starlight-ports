package com.google.common.collect;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class e0 extends AbstractCollection implements a7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient Set f6316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient Set f6317b;

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        add(obj, 1);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection<Object> collection) {
        return u6.i(this, collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return count(obj) > 0;
    }

    public Set<Object> createElementSet() {
        return new c0(this);
    }

    public Set<z6> createEntrySet() {
        return new d0(this, 0);
    }

    public abstract int distinctElements();

    public abstract Iterator elementIterator();

    public Set<Object> elementSet() {
        Set<Object> set = this.f6316a;
        if (set != null) {
            return set;
        }
        Set<Object> setCreateElementSet = createElementSet();
        this.f6316a = setCreateElementSet;
        return setCreateElementSet;
    }

    public abstract Iterator entryIterator();

    public Set<z6> entrySet() {
        Set<z6> set = this.f6317b;
        if (set != null) {
            return set;
        }
        Set<z6> setCreateEntrySet = createEntrySet();
        this.f6317b = setCreateEntrySet;
        return setCreateEntrySet;
    }

    @Override // java.util.Collection, com.google.common.collect.a7
    public final boolean equals(Object obj) {
        return u6.x(this, obj);
    }

    @Override // java.util.Collection, com.google.common.collect.a7
    public final int hashCode() {
        return entrySet().hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return entrySet().isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        return remove(obj, 1) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection<?> collection) {
        if (collection instanceof a7) {
            collection = ((a7) collection).elementSet();
        }
        return elementSet().removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection<?> collection) {
        collection.getClass();
        if (collection instanceof a7) {
            collection = ((a7) collection).elementSet();
        }
        return elementSet().retainAll(collection);
    }

    public boolean setCount(Object obj, int i9, int i10) {
        return u6.Z(this, obj, i9, i10);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return entrySet().toString();
    }

    public int add(Object obj, int i9) {
        throw new UnsupportedOperationException();
    }

    public int setCount(Object obj, int i9) {
        u6.o(i9, "count");
        int iCount = count(obj);
        int i10 = i9 - iCount;
        if (i10 > 0) {
            add(obj, i10);
        } else if (i10 < 0) {
            remove(obj, -i10);
        }
        return iCount;
    }
}
