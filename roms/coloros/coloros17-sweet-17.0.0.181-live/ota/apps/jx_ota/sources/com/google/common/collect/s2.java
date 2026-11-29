package com.google.common.collect;

import java.util.AbstractSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class s2 extends AbstractSet {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashBiMap f6486a;

    public s2(HashBiMap hashBiMap) {
        this.f6486a = hashBiMap;
    }

    public abstract Object a(int i9);

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f6486a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new r2(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f6486a.size;
    }
}
