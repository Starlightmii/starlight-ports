package com.google.common.collect;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class k1 extends AbstractCollection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f6405b;

    public /* synthetic */ k1(Object obj, int i9) {
        this.f6404a = i9;
        this.f6405b = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        switch (this.f6404a) {
            case 0:
                ((CompactHashMap) this.f6405b).clear();
                break;
            case 1:
                ((MapMakerInternalMap) this.f6405b).clear();
                break;
            case 2:
                ((m0) this.f6405b).clear();
                break;
            default:
                ((Map) this.f6405b).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        switch (this.f6404a) {
            case 1:
                return ((MapMakerInternalMap) this.f6405b).containsValue(obj);
            case 2:
                return ((m0) this.f6405b).containsValue(obj);
            case 3:
                return ((Map) this.f6405b).containsValue(obj);
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        switch (this.f6404a) {
            case 1:
                return ((MapMakerInternalMap) this.f6405b).isEmpty();
            case 2:
            default:
                return super.isEmpty();
            case 3:
                return ((Map) this.f6405b).isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f6404a) {
            case 0:
                return ((CompactHashMap) this.f6405b).valuesIterator();
            case 1:
                return new s5((MapMakerInternalMap) this.f6405b);
            case 2:
                return ((m0) this.f6405b).valuesIterator();
            default:
                return new l0(((Map) this.f6405b).entrySet().iterator(), 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        switch (this.f6404a) {
            case 3:
                try {
                    return super.remove(obj);
                } catch (UnsupportedOperationException unused) {
                    Map map = (Map) this.f6405b;
                    for (Map.Entry entry : map.entrySet()) {
                        if (Objects.equals(obj, entry.getValue())) {
                            map.remove(entry.getKey());
                            return true;
                        }
                    }
                    return false;
                }
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        switch (this.f6404a) {
            case 3:
                try {
                    collection.getClass();
                    return super.removeAll(collection);
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    Map map = (Map) this.f6405b;
                    for (Map.Entry entry : map.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return map.keySet().removeAll(hashSet);
                }
            default:
                return super.removeAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection collection) {
        switch (this.f6404a) {
            case 3:
                try {
                    collection.getClass();
                    return super.retainAll(collection);
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    Map map = (Map) this.f6405b;
                    for (Map.Entry entry : map.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return map.keySet().retainAll(hashSet);
                }
            default:
                return super.retainAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        switch (this.f6404a) {
            case 0:
                return ((CompactHashMap) this.f6405b).size();
            case 1:
                return ((MapMakerInternalMap) this.f6405b).size();
            case 2:
                return ((m0) this.f6405b).size();
            default:
                return ((Map) this.f6405b).size();
        }
    }

    public k1(Map map) {
        this.f6404a = 3;
        map.getClass();
        this.f6405b = map;
    }
}
