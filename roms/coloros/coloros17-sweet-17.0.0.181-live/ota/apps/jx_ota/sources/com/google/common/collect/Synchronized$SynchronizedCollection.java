package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
class Synchronized$SynchronizedCollection<E> extends Synchronized$SynchronizedObject implements Collection<E> {
    private static final long serialVersionUID = 0;

    public Synchronized$SynchronizedCollection(Collection collection, Object obj, j8 j8Var) {
        super(collection, obj);
    }

    @Override // java.util.Collection
    public boolean add(E e3) {
        boolean zAdd;
        synchronized (this.mutex) {
            zAdd = delegate().add(e3);
        }
        return zAdd;
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends E> collection) {
        boolean zAddAll;
        synchronized (this.mutex) {
            zAddAll = delegate().addAll(collection);
        }
        return zAddAll;
    }

    @Override // java.util.Collection
    public void clear() {
        synchronized (this.mutex) {
            delegate().clear();
        }
    }

    public boolean contains(Object obj) {
        boolean zContains;
        synchronized (this.mutex) {
            zContains = delegate().contains(obj);
        }
        return zContains;
    }

    public boolean containsAll(Collection<?> collection) {
        boolean zContainsAll;
        synchronized (this.mutex) {
            zContainsAll = delegate().containsAll(collection);
        }
        return zContainsAll;
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        boolean zIsEmpty;
        synchronized (this.mutex) {
            zIsEmpty = delegate().isEmpty();
        }
        return zIsEmpty;
    }

    public Iterator<E> iterator() {
        return delegate().iterator();
    }

    public boolean remove(Object obj) {
        boolean zRemove;
        synchronized (this.mutex) {
            zRemove = delegate().remove(obj);
        }
        return zRemove;
    }

    public boolean removeAll(Collection<?> collection) {
        boolean zRemoveAll;
        synchronized (this.mutex) {
            zRemoveAll = delegate().removeAll(collection);
        }
        return zRemoveAll;
    }

    public boolean retainAll(Collection<?> collection) {
        boolean zRetainAll;
        synchronized (this.mutex) {
            zRetainAll = delegate().retainAll(collection);
        }
        return zRetainAll;
    }

    @Override // java.util.Collection
    public int size() {
        int size;
        synchronized (this.mutex) {
            size = delegate().size();
        }
        return size;
    }

    public Object[] toArray() {
        Object[] array;
        synchronized (this.mutex) {
            array = delegate().toArray();
        }
        return array;
    }

    @Override // com.google.common.collect.Synchronized$SynchronizedObject
    public Collection<E> delegate() {
        return (Collection) super.delegate();
    }

    public <T> T[] toArray(T[] tArr) {
        T[] tArr2;
        synchronized (this.mutex) {
            tArr2 = (T[]) delegate().toArray(tArr);
        }
        return tArr2;
    }
}
