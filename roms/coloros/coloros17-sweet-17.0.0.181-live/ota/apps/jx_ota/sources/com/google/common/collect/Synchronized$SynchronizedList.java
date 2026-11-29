package com.google.common.collect;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
class Synchronized$SynchronizedList<E> extends Synchronized$SynchronizedCollection<E> implements List<E> {
    private static final long serialVersionUID = 0;

    public Synchronized$SynchronizedList(List<E> list, Object obj) {
        super(list, obj, null);
    }

    @Override // java.util.List
    public void add(int i9, E e3) {
        synchronized (this.mutex) {
            delegate().add(i9, e3);
        }
    }

    @Override // java.util.List
    public boolean addAll(int i9, Collection<? extends E> collection) {
        boolean zAddAll;
        synchronized (this.mutex) {
            zAddAll = delegate().addAll(i9, collection);
        }
        return zAddAll;
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        boolean zEquals;
        if (obj == this) {
            return true;
        }
        synchronized (this.mutex) {
            zEquals = delegate().equals(obj);
        }
        return zEquals;
    }

    @Override // java.util.List
    public E get(int i9) {
        E e3;
        synchronized (this.mutex) {
            e3 = delegate().get(i9);
        }
        return e3;
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        int iHashCode;
        synchronized (this.mutex) {
            iHashCode = delegate().hashCode();
        }
        return iHashCode;
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        int iIndexOf;
        synchronized (this.mutex) {
            iIndexOf = delegate().indexOf(obj);
        }
        return iIndexOf;
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        int iLastIndexOf;
        synchronized (this.mutex) {
            iLastIndexOf = delegate().lastIndexOf(obj);
        }
        return iLastIndexOf;
    }

    @Override // java.util.List
    public ListIterator<E> listIterator() {
        return delegate().listIterator();
    }

    @Override // java.util.List
    public E remove(int i9) {
        E eRemove;
        synchronized (this.mutex) {
            eRemove = delegate().remove(i9);
        }
        return eRemove;
    }

    @Override // java.util.List
    public E set(int i9, E e3) {
        E e10;
        synchronized (this.mutex) {
            e10 = delegate().set(i9, e3);
        }
        return e10;
    }

    @Override // java.util.List
    public List<E> subList(int i9, int i10) {
        List<E> listJ;
        synchronized (this.mutex) {
            listJ = u6.J(delegate().subList(i9, i10), this.mutex);
        }
        return listJ;
    }

    @Override // java.util.List
    public ListIterator<E> listIterator(int i9) {
        return delegate().listIterator(i9);
    }

    @Override // com.google.common.collect.Synchronized$SynchronizedCollection, com.google.common.collect.Synchronized$SynchronizedObject
    public List<E> delegate() {
        return (List) super.delegate();
    }
}
