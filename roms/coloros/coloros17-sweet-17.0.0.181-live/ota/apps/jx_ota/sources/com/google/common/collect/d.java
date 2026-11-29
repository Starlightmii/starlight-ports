package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class d extends k2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6300b;

    public /* synthetic */ d(Object obj, int i9) {
        this.f6299a = i9;
        this.f6300b = obj;
    }

    @Override // com.google.common.collect.c2, java.util.Collection
    public void clear() {
        switch (this.f6299a) {
            case 0:
                ((AbstractBiMap) this.f6300b).clear();
                break;
            default:
                super.clear();
                break;
        }
    }

    @Override // com.google.common.collect.c2, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        boolean zContains;
        switch (this.f6299a) {
            case 1:
                if (obj == null) {
                    return false;
                }
                Set set = (Set) this.f6300b;
                set.getClass();
                try {
                    zContains = set.contains(obj);
                    break;
                } catch (ClassCastException | NullPointerException unused) {
                    zContains = false;
                }
                return zContains;
            default:
                return super.contains(obj);
        }
    }

    @Override // com.google.common.collect.c2, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        switch (this.f6299a) {
            case 1:
                return standardContainsAll(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // com.google.common.collect.k2, com.google.common.collect.c2, com.google.common.collect.i2
    public final Set delegate() {
        switch (this.f6299a) {
            case 0:
                return ((AbstractBiMap) this.f6300b).f6154a.keySet();
            case 1:
                return (Set) this.f6300b;
            default:
                return ((MutableClassToInstanceMap) this.f6300b).delegate().entrySet();
        }
    }

    @Override // com.google.common.collect.c2, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        switch (this.f6299a) {
            case 0:
                return new g6(((AbstractBiMap) this.f6300b).entrySet().iterator());
            case 1:
            default:
                return super.iterator();
            case 2:
                return new l0(delegate().iterator(), 4);
        }
    }

    @Override // com.google.common.collect.c2, java.util.Collection
    public boolean remove(Object obj) {
        boolean zRemove;
        switch (this.f6299a) {
            case 0:
                if (!contains(obj)) {
                    return false;
                }
                AbstractBiMap.access$200((AbstractBiMap) this.f6300b, obj);
                return true;
            case 1:
                if (obj == null) {
                    return false;
                }
                Set set = (Set) this.f6300b;
                set.getClass();
                try {
                    zRemove = set.remove(obj);
                    break;
                } catch (ClassCastException | NullPointerException unused) {
                    zRemove = false;
                }
                return zRemove;
            default:
                return super.remove(obj);
        }
    }

    @Override // com.google.common.collect.c2, java.util.Collection
    public boolean removeAll(Collection collection) {
        switch (this.f6299a) {
            case 0:
                return standardRemoveAll(collection);
            case 1:
                return standardRemoveAll(collection);
            default:
                return super.removeAll(collection);
        }
    }

    @Override // com.google.common.collect.c2, java.util.Collection
    public boolean retainAll(Collection collection) {
        switch (this.f6299a) {
            case 0:
                return standardRetainAll(collection);
            default:
                return super.retainAll(collection);
        }
    }

    @Override // com.google.common.collect.c2, java.util.Collection
    public Object[] toArray() {
        switch (this.f6299a) {
            case 2:
                return standardToArray();
            default:
                return super.toArray();
        }
    }

    @Override // com.google.common.collect.c2, java.util.Collection, java.util.Set
    public Object[] toArray(Object[] objArr) {
        switch (this.f6299a) {
            case 2:
                return standardToArray(objArr);
            default:
                return super.toArray(objArr);
        }
    }

    @Override // com.google.common.collect.k2, com.google.common.collect.i2
    public Object delegate() {
        switch (this.f6299a) {
            case 1:
                return (Set) this.f6300b;
            default:
                return super.delegate();
        }
    }

    @Override // com.google.common.collect.k2, com.google.common.collect.c2, com.google.common.collect.i2
    public Collection delegate() {
        switch (this.f6299a) {
            case 1:
                return (Set) this.f6300b;
            default:
                return super.delegate();
        }
    }
}
