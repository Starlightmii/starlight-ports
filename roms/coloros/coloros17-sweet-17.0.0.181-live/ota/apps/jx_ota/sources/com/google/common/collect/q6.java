package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class q6 extends c2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Collection f6470a;

    public q6(Collection collection) {
        this.f6470a = collection;
    }

    @Override // com.google.common.collect.i2
    public final Object delegate() {
        return this.f6470a;
    }

    @Override // com.google.common.collect.c2, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new f4(this.f6470a.iterator(), 1);
    }

    @Override // com.google.common.collect.c2, java.util.Collection
    public final Object[] toArray() {
        return standardToArray();
    }

    @Override // com.google.common.collect.c2, com.google.common.collect.i2
    public final Collection delegate() {
        return this.f6470a;
    }

    @Override // com.google.common.collect.c2, java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        return standardToArray(objArr);
    }
}
