package com.google.common.collect;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class k2 extends c2 implements Set {
    @Override // com.google.common.collect.c2, com.google.common.collect.i2
    public abstract Set delegate();

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        return obj == this || delegate().equals(obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return delegate().hashCode();
    }

    public boolean standardEquals(Object obj) {
        return u6.y(this, obj);
    }

    public int standardHashCode() {
        return u6.E(this);
    }

    @Override // com.google.common.collect.c2
    public boolean standardRemoveAll(Collection<?> collection) {
        collection.getClass();
        return u6.V(this, collection);
    }
}
