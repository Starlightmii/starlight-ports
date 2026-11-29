package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class b0 implements t6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient Collection f6276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient Set f6277b;
    public transient a7 c;
    public transient Collection d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient Map f6278e;

    @Override // com.google.common.collect.t6
    public Map<Object, Collection<Object>> asMap() {
        Map<Object, Collection<Object>> map = this.f6278e;
        if (map != null) {
            return map;
        }
        Map<Object, Collection<Object>> mapCreateAsMap = createAsMap();
        this.f6278e = mapCreateAsMap;
        return mapCreateAsMap;
    }

    @Override // com.google.common.collect.t6
    public boolean containsEntry(Object obj, Object obj2) {
        Collection<Object> collection = asMap().get(obj);
        return collection != null && collection.contains(obj2);
    }

    @Override // com.google.common.collect.t6
    public boolean containsValue(Object obj) {
        Iterator<Collection<Object>> it = asMap().values().iterator();
        while (it.hasNext()) {
            if (it.next().contains(obj)) {
                return true;
            }
        }
        return false;
    }

    public abstract Map createAsMap();

    public abstract Set createKeySet();

    public abstract a7 createKeys();

    public abstract Collection createValues();

    public abstract Iterator entryIterator();

    @Override // com.google.common.collect.t6
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof t6) {
            return asMap().equals(((t6) obj).asMap());
        }
        return false;
    }

    @Override // com.google.common.collect.t6
    public int hashCode() {
        return asMap().hashCode();
    }

    @Override // com.google.common.collect.t6
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // com.google.common.collect.t6
    public Set<Object> keySet() {
        Set<Object> set = this.f6277b;
        if (set != null) {
            return set;
        }
        Set<Object> setCreateKeySet = createKeySet();
        this.f6277b = setCreateKeySet;
        return setCreateKeySet;
    }

    @Override // com.google.common.collect.t6
    public a7 keys() {
        a7 a7Var = this.c;
        if (a7Var != null) {
            return a7Var;
        }
        a7 a7VarCreateKeys = createKeys();
        this.c = a7VarCreateKeys;
        return a7VarCreateKeys;
    }

    @Override // com.google.common.collect.t6
    public boolean putAll(t6 t6Var) {
        boolean zPut = false;
        for (Map.Entry entry : t6Var.entries()) {
            zPut |= put(entry.getKey(), entry.getValue());
        }
        return zPut;
    }

    @Override // com.google.common.collect.t6
    public boolean remove(Object obj, Object obj2) {
        Collection<Object> collection = asMap().get(obj);
        return collection != null && collection.remove(obj2);
    }

    public String toString() {
        return asMap().toString();
    }

    public Iterator<Object> valueIterator() {
        return new l0(entries().iterator(), 1);
    }

    @Override // com.google.common.collect.t6
    public Collection<Object> values() {
        Collection<Object> collection = this.d;
        if (collection != null) {
            return collection;
        }
        Collection<Object> collectionCreateValues = createValues();
        this.d = collectionCreateValues;
        return collectionCreateValues;
    }

    @Override // com.google.common.collect.t6
    public boolean putAll(Object obj, Iterable<Object> iterable) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            return !collection.isEmpty() && get(obj).addAll(collection);
        }
        Iterator<Object> it = iterable.iterator();
        return it.hasNext() && u6.h(get(obj), it);
    }
}
