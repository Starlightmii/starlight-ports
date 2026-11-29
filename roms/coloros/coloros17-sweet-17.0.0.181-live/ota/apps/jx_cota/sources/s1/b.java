package s1;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a implements List, Cloneable, RandomAccess, Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f8777i;
    public transient Object j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public transient Class f8778k;

    public b() {
        this.f8777i = new ArrayList();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        return this.f8777i.add(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        return this.f8777i.addAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.f8777i.clear();
    }

    public final Object clone() {
        return new b(new ArrayList(this.f8777i));
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f8777i.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return this.f8777i.containsAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        boolean z10 = obj instanceof b;
        List list = this.f8777i;
        return z10 ? list.equals(((b) obj).f8777i) : list.equals(obj);
    }

    @Override // java.util.List
    public final Object get(int i7) {
        return this.f8777i.get(i7);
    }

    @Override // java.util.List, java.util.Collection
    public final int hashCode() {
        return this.f8777i.hashCode();
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return this.f8777i.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f8777i.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return this.f8777i.iterator();
    }

    public final e k(int i7) {
        Object obj = this.f8777i.get(i7);
        if (obj instanceof e) {
            return (e) obj;
        }
        return obj instanceof Map ? new e((Map) obj) : (e) a.g(obj, x1.k0.f10289h);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        return this.f8777i.lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return this.f8777i.listIterator();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        return this.f8777i.remove(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        return this.f8777i.removeAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        return this.f8777i.retainAll(collection);
    }

    @Override // java.util.List
    public final Object set(int i7, Object obj) {
        List list = this.f8777i;
        if (i7 == -1) {
            list.add(obj);
            return null;
        }
        if (list.size() > i7) {
            return list.set(i7, obj);
        }
        for (int size = list.size(); size < i7; size++) {
            list.add(null);
        }
        list.add(obj);
        return null;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f8777i.size();
    }

    @Override // java.util.List
    public final List subList(int i7, int i10) {
        return this.f8777i.subList(i7, i10);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return this.f8777i.toArray();
    }

    @Override // java.util.List
    public final void add(int i7, Object obj) {
        this.f8777i.add(i7, obj);
    }

    @Override // java.util.List
    public final boolean addAll(int i7, Collection collection) {
        return this.f8777i.addAll(i7, collection);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i7) {
        return this.f8777i.listIterator(i7);
    }

    @Override // java.util.List
    public final Object remove(int i7) {
        return this.f8777i.remove(i7);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return this.f8777i.toArray(objArr);
    }

    public b(int i7) {
        this.f8777i = new ArrayList(i7);
    }

    public b(List list) {
        if (list != null) {
            this.f8777i = list;
            return;
        }
        throw new IllegalArgumentException("list is null.");
    }
}
