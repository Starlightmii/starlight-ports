package com.google.common.collect;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class c9 extends c2 implements Set {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Collection f6298a;

    public c9(Collection collection) {
        this.f6298a = collection;
    }

    @Override // com.google.common.collect.i2
    public final Object delegate() {
        return this.f6298a;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        return u6.y(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return u6.E(this);
    }

    @Override // com.google.common.collect.c2, com.google.common.collect.i2
    public final Collection delegate() {
        return this.f6298a;
    }
}
