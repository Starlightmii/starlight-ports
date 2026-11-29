package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class c extends k2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set f6287b;
    public final /* synthetic */ AbstractBiMap c;

    public c(AbstractBiMap abstractBiMap, int i9) {
        this.f6286a = i9;
        switch (i9) {
            case 1:
                this.c = abstractBiMap;
                this.f6287b = abstractBiMap.inverse.keySet();
                break;
            default:
                this.c = abstractBiMap;
                this.f6287b = abstractBiMap.f6154a.entrySet();
                break;
        }
    }

    @Override // com.google.common.collect.c2, java.util.Collection
    public void clear() {
        switch (this.f6286a) {
            case 0:
                this.c.clear();
                break;
            default:
                super.clear();
                break;
        }
    }

    @Override // com.google.common.collect.c2, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        switch (this.f6286a) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                return this.f6287b.contains(new h6(entry));
            default:
                return super.contains(obj);
        }
    }

    @Override // com.google.common.collect.c2, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        switch (this.f6286a) {
            case 0:
                return standardContainsAll(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // com.google.common.collect.k2, com.google.common.collect.i2
    public final Object delegate() {
        switch (this.f6286a) {
            case 0:
                break;
        }
        return this.f6287b;
    }

    @Override // com.google.common.collect.c2, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f6286a) {
            case 0:
                return this.c.entrySetIterator();
            default:
                return new l0(this.c.entrySet().iterator(), 1);
        }
    }

    @Override // com.google.common.collect.c2, java.util.Collection
    public boolean remove(Object obj) {
        switch (this.f6286a) {
            case 0:
                Set set = this.f6287b;
                if (!set.contains(obj) || !(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                this.c.inverse.f6154a.remove(entry.getValue());
                set.remove(entry);
                return true;
            default:
                return super.remove(obj);
        }
    }

    @Override // com.google.common.collect.c2, java.util.Collection
    public boolean removeAll(Collection collection) {
        switch (this.f6286a) {
            case 0:
                return standardRemoveAll(collection);
            default:
                return super.removeAll(collection);
        }
    }

    @Override // com.google.common.collect.c2, java.util.Collection
    public boolean retainAll(Collection collection) {
        switch (this.f6286a) {
            case 0:
                return standardRetainAll(collection);
            default:
                return super.retainAll(collection);
        }
    }

    @Override // com.google.common.collect.c2, java.util.Collection
    public final Object[] toArray() {
        switch (this.f6286a) {
            case 0:
                break;
        }
        return standardToArray();
    }

    @Override // com.google.common.collect.i2
    public String toString() {
        switch (this.f6286a) {
            case 1:
                return standardToString();
            default:
                return super.toString();
        }
    }

    @Override // com.google.common.collect.k2, com.google.common.collect.c2, com.google.common.collect.i2
    public final Collection delegate() {
        switch (this.f6286a) {
            case 0:
                break;
        }
        return this.f6287b;
    }

    @Override // com.google.common.collect.c2, java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        switch (this.f6286a) {
            case 0:
                break;
        }
        return standardToArray(objArr);
    }

    @Override // com.google.common.collect.k2, com.google.common.collect.c2, com.google.common.collect.i2
    public final Set delegate() {
        switch (this.f6286a) {
            case 0:
                break;
        }
        return this.f6287b;
    }
}
