package com.google.common.collect;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class y6 extends t7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f6550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Multimaps$MapMultimap f6551b;

    public y6(Multimaps$MapMultimap multimaps$MapMultimap, Object obj) {
        this.f6550a = obj;
        this.f6551b = multimaps$MapMultimap;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new x6(this, this.f6550a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f6551b.map.containsKey(this.f6550a) ? 1 : 0;
    }
}
