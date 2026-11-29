package com.google.common.collect;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class q extends AbstractCollection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f6459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Collection f6460b;
    public final q c;
    public final Collection d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AbstractMapBasedMultimap f6461e;

    public q(AbstractMapBasedMultimap abstractMapBasedMultimap, Object obj, Collection collection, q qVar) {
        this.f6461e = abstractMapBasedMultimap;
        this.f6459a = obj;
        this.f6460b = collection;
        this.c = qVar;
        this.d = qVar == null ? null : qVar.f6460b;
    }

    public final void a() {
        q qVar = this.c;
        if (qVar != null) {
            qVar.a();
        } else {
            this.f6461e.f6157f.put(this.f6459a, this.f6460b);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        b();
        boolean zIsEmpty = this.f6460b.isEmpty();
        boolean zAdd = this.f6460b.add(obj);
        if (zAdd) {
            AbstractMapBasedMultimap.access$208(this.f6461e);
            if (zIsEmpty) {
                a();
            }
        }
        return zAdd;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = this.f6460b.addAll(collection);
        if (zAddAll) {
            AbstractMapBasedMultimap.access$212(this.f6461e, this.f6460b.size() - size);
            if (size == 0) {
                a();
            }
        }
        return zAddAll;
    }

    public final void b() {
        Collection collection;
        q qVar = this.c;
        if (qVar != null) {
            qVar.b();
            if (qVar.f6460b != this.d) {
                throw new ConcurrentModificationException();
            }
        } else {
            if (!this.f6460b.isEmpty() || (collection = (Collection) this.f6461e.f6157f.get(this.f6459a)) == null) {
                return;
            }
            this.f6460b = collection;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        int size = size();
        if (size == 0) {
            return;
        }
        this.f6460b.clear();
        AbstractMapBasedMultimap.access$220(this.f6461e, size);
        h();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        b();
        return this.f6460b.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean containsAll(Collection collection) {
        b();
        return this.f6460b.containsAll(collection);
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        b();
        return this.f6460b.equals(obj);
    }

    public final void h() {
        q qVar = this.c;
        if (qVar != null) {
            qVar.h();
        } else if (this.f6460b.isEmpty()) {
            this.f6461e.f6157f.remove(this.f6459a);
        }
    }

    @Override // java.util.Collection
    public final int hashCode() {
        b();
        return this.f6460b.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        b();
        return new i(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        b();
        boolean zRemove = this.f6460b.remove(obj);
        if (zRemove) {
            AbstractMapBasedMultimap.access$210(this.f6461e);
            h();
        }
        return zRemove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zRemoveAll = this.f6460b.removeAll(collection);
        if (zRemoveAll) {
            AbstractMapBasedMultimap.access$212(this.f6461e, this.f6460b.size() - size);
            h();
        }
        return zRemoveAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        int size = size();
        boolean zRetainAll = this.f6460b.retainAll(collection);
        if (zRetainAll) {
            AbstractMapBasedMultimap.access$212(this.f6461e, this.f6460b.size() - size);
            h();
        }
        return zRetainAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        b();
        return this.f6460b.size();
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        b();
        return this.f6460b.toString();
    }
}
