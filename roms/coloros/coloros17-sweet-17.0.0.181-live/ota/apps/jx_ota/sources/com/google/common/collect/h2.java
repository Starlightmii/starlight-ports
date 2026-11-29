package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class h2 extends c2 implements a7 {
    public int add(Object obj, int i9) {
        return delegate().add(obj, i9);
    }

    @Override // com.google.common.collect.a7
    public int count(Object obj) {
        return delegate().count(obj);
    }

    @Override // com.google.common.collect.c2, com.google.common.collect.i2
    public abstract a7 delegate();

    @Override // java.util.Collection, com.google.common.collect.a7
    public boolean equals(Object obj) {
        return obj == this || delegate().equals(obj);
    }

    @Override // java.util.Collection, com.google.common.collect.a7
    public int hashCode() {
        return delegate().hashCode();
    }

    public int remove(Object obj, int i9) {
        return delegate().remove(obj, i9);
    }

    public int setCount(Object obj, int i9) {
        return delegate().setCount(obj, i9);
    }

    public boolean standardAdd(Object obj) {
        add(obj, 1);
        return true;
    }

    @Override // com.google.common.collect.c2
    public boolean standardAddAll(Collection<Object> collection) {
        return u6.i(this, collection);
    }

    @Override // com.google.common.collect.c2
    public void standardClear() {
        u6.s(entrySet().iterator());
    }

    @Override // com.google.common.collect.c2
    public boolean standardContains(Object obj) {
        return count(obj) > 0;
    }

    public int standardCount(Object obj) {
        for (z6 z6Var : entrySet()) {
            if (Objects.equals(z6Var.getElement(), obj)) {
                return z6Var.getCount();
            }
        }
        return 0;
    }

    public boolean standardEquals(Object obj) {
        return u6.x(this, obj);
    }

    public int standardHashCode() {
        return entrySet().hashCode();
    }

    public Iterator<Object> standardIterator() {
        return u6.H(this);
    }

    @Override // com.google.common.collect.c2
    public boolean standardRemove(Object obj) {
        return remove(obj, 1) > 0;
    }

    @Override // com.google.common.collect.c2
    public boolean standardRemoveAll(Collection<?> collection) {
        if (collection instanceof a7) {
            collection = ((a7) collection).elementSet();
        }
        return elementSet().removeAll(collection);
    }

    @Override // com.google.common.collect.c2
    public boolean standardRetainAll(Collection<?> collection) {
        collection.getClass();
        if (collection instanceof a7) {
            collection = ((a7) collection).elementSet();
        }
        return elementSet().retainAll(collection);
    }

    public boolean standardSetCount(Object obj, int i9, int i10) {
        return u6.Z(this, obj, i9, i10);
    }

    public int standardSize() {
        Iterator it = entrySet().iterator();
        long count = 0;
        while (it.hasNext()) {
            count += (long) ((z6) it.next()).getCount();
        }
        return e9.a.W(count);
    }

    @Override // com.google.common.collect.c2
    public String standardToString() {
        return entrySet().toString();
    }

    public boolean setCount(Object obj, int i9, int i10) {
        return delegate().setCount(obj, i9, i10);
    }

    public int standardSetCount(Object obj, int i9) {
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
