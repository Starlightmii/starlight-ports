package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class w6 extends e0 {
    public final b0 c;

    public w6(b0 b0Var) {
        this.c = b0Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.c.clear();
    }

    @Override // com.google.common.collect.e0, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.c.containsKey(obj);
    }

    @Override // com.google.common.collect.a7
    public final int count(Object obj) {
        Collection collection = (Collection) u6.Y(this.c.asMap(), obj);
        if (collection == null) {
            return 0;
        }
        return collection.size();
    }

    @Override // com.google.common.collect.e0
    public final int distinctElements() {
        return this.c.asMap().size();
    }

    @Override // com.google.common.collect.e0
    public final Iterator elementIterator() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.e0, com.google.common.collect.a7
    public final Set elementSet() {
        return this.c.keySet();
    }

    @Override // com.google.common.collect.e0
    public final Iterator entryIterator() {
        return new l0(this.c.asMap().entrySet().iterator(), 2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new g6(this.c.entries().iterator());
    }

    @Override // com.google.common.collect.a7
    public final int remove(Object obj, int i9) {
        u6.o(i9, "occurrences");
        if (i9 == 0) {
            return count(obj);
        }
        Collection collection = (Collection) u6.Y(this.c.asMap(), obj);
        if (collection == null) {
            return 0;
        }
        int size = collection.size();
        if (i9 >= size) {
            collection.clear();
        } else {
            Iterator it = collection.iterator();
            for (int i10 = 0; i10 < i9; i10++) {
                it.next();
                it.remove();
            }
        }
        return size;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.c.size();
    }
}
