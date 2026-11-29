package com.google.common.collect;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class Synchronized$SynchronizedMultiset<E> extends Synchronized$SynchronizedCollection<E> implements a7 {
    private static final long serialVersionUID = 0;
    transient Set<E> elementSet;
    transient Set<z6> entrySet;

    public Synchronized$SynchronizedMultiset(a7 a7Var, Object obj) {
        super(a7Var, obj, null);
    }

    @Override // com.google.common.collect.a7
    public int add(E e3, int i9) {
        int iAdd;
        synchronized (this.mutex) {
            iAdd = delegate().add(e3, i9);
        }
        return iAdd;
    }

    @Override // com.google.common.collect.a7
    public int count(Object obj) {
        int iCount;
        synchronized (this.mutex) {
            iCount = delegate().count(obj);
        }
        return iCount;
    }

    @Override // com.google.common.collect.a7
    public Set<E> elementSet() {
        Set<E> set;
        synchronized (this.mutex) {
            try {
                if (this.elementSet == null) {
                    this.elementSet = u6.c(delegate().elementSet(), this.mutex);
                }
                set = this.elementSet;
            } catch (Throwable th) {
                throw th;
            }
        }
        return set;
    }

    @Override // com.google.common.collect.a7
    public Set<z6> entrySet() {
        Set<z6> set;
        synchronized (this.mutex) {
            try {
                if (this.entrySet == null) {
                    this.entrySet = u6.c(delegate().entrySet(), this.mutex);
                }
                set = this.entrySet;
            } catch (Throwable th) {
                throw th;
            }
        }
        return set;
    }

    @Override // java.util.Collection, com.google.common.collect.a7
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

    @Override // java.util.Collection, com.google.common.collect.a7
    public int hashCode() {
        int iHashCode;
        synchronized (this.mutex) {
            iHashCode = delegate().hashCode();
        }
        return iHashCode;
    }

    @Override // com.google.common.collect.a7
    public int remove(Object obj, int i9) {
        int iRemove;
        synchronized (this.mutex) {
            iRemove = delegate().remove(obj, i9);
        }
        return iRemove;
    }

    @Override // com.google.common.collect.a7
    public int setCount(E e3, int i9) {
        int count;
        synchronized (this.mutex) {
            count = delegate().setCount(e3, i9);
        }
        return count;
    }

    @Override // com.google.common.collect.Synchronized$SynchronizedCollection, com.google.common.collect.Synchronized$SynchronizedObject
    public a7 delegate() {
        return (a7) super.delegate();
    }

    @Override // com.google.common.collect.a7
    public boolean setCount(E e3, int i9, int i10) {
        boolean count;
        synchronized (this.mutex) {
            count = delegate().setCount(e3, i9, i10);
        }
        return count;
    }
}
