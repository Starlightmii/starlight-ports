package com.google.common.collect;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class e5 extends AbstractSet {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MapMakerInternalMap f6324b;

    public /* synthetic */ e5(MapMakerInternalMap mapMakerInternalMap, int i9) {
        this.f6323a = i9;
        this.f6324b = mapMakerInternalMap;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f6323a) {
            case 0:
                this.f6324b.clear();
                break;
            default:
                this.f6324b.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        Map.Entry entry;
        Object key;
        MapMakerInternalMap mapMakerInternalMap;
        Object obj2;
        switch (this.f6323a) {
            case 0:
                return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && (obj2 = (mapMakerInternalMap = this.f6324b).get(key)) != null && mapMakerInternalMap.valueEquivalence().equivalent(entry.getValue(), obj2);
            default:
                return this.f6324b.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        switch (this.f6323a) {
            case 0:
                break;
        }
        return this.f6324b.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f6323a) {
            case 0:
                return new d5(this.f6324b);
            default:
                return new i5(this.f6324b);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        Map.Entry entry;
        Object key;
        switch (this.f6323a) {
            case 0:
                return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && this.f6324b.remove(key, entry.getValue());
            default:
                return this.f6324b.remove(obj) != null;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f6323a) {
            case 0:
                break;
        }
        return this.f6324b.size();
    }
}
