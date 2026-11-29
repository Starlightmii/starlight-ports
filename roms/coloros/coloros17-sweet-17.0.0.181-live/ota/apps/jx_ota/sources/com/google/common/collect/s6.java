package com.google.common.collect;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class s6 extends AbstractMap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient Set f6490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient Set f6491b;
    public transient Collection c;

    public abstract Set a();

    public Set b() {
        return new a8(this);
    }

    public Collection c() {
        return new k1(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        Set set = this.f6490a;
        if (set != null) {
            return set;
        }
        Set setA = a();
        this.f6490a = setA;
        return setA;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        Set set = this.f6491b;
        if (set != null) {
            return set;
        }
        Set setB = b();
        this.f6491b = setB;
        return setB;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        Collection collection = this.c;
        if (collection != null) {
            return collection;
        }
        Collection collectionC = c();
        this.c = collectionC;
        return collectionC;
    }
}
