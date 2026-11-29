package com.google.common.collect;

import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: loaded from: classes.dex */
abstract class AbstractMapBasedMultimap<K, V> extends b0 implements Serializable {
    private static final long serialVersionUID = 2447537837011683357L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public transient Map f6157f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public transient int f6158g;

    public AbstractMapBasedMultimap(Map<K, Collection<V>> map) {
        com.google.common.base.y.g(map.isEmpty());
        this.f6157f = map;
    }

    public static Iterator access$100(Collection collection) {
        return collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    public static /* synthetic */ int access$208(AbstractMapBasedMultimap abstractMapBasedMultimap) {
        int i9 = abstractMapBasedMultimap.f6158g;
        abstractMapBasedMultimap.f6158g = i9 + 1;
        return i9;
    }

    public static /* synthetic */ int access$210(AbstractMapBasedMultimap abstractMapBasedMultimap) {
        int i9 = abstractMapBasedMultimap.f6158g;
        abstractMapBasedMultimap.f6158g = i9 - 1;
        return i9;
    }

    public static /* synthetic */ int access$212(AbstractMapBasedMultimap abstractMapBasedMultimap, int i9) {
        int i10 = abstractMapBasedMultimap.f6158g + i9;
        abstractMapBasedMultimap.f6158g = i10;
        return i10;
    }

    public static /* synthetic */ int access$220(AbstractMapBasedMultimap abstractMapBasedMultimap, int i9) {
        int i10 = abstractMapBasedMultimap.f6158g - i9;
        abstractMapBasedMultimap.f6158g = i10;
        return i10;
    }

    public static void access$300(AbstractMapBasedMultimap abstractMapBasedMultimap, Object obj) {
        Object objRemove;
        Map map = abstractMapBasedMultimap.f6157f;
        map.getClass();
        try {
            objRemove = map.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            objRemove = null;
        }
        Collection collection = (Collection) objRemove;
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            abstractMapBasedMultimap.f6158g -= size;
        }
    }

    public Map<K, Collection<V>> backingMap() {
        return this.f6157f;
    }

    @Override // com.google.common.collect.t6
    public void clear() {
        Iterator<V> it = this.f6157f.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        this.f6157f.clear();
        this.f6158g = 0;
    }

    @Override // com.google.common.collect.t6
    public boolean containsKey(Object obj) {
        return this.f6157f.containsKey(obj);
    }

    @Override // com.google.common.collect.b0
    public Map<K, Collection<V>> createAsMap() {
        return new j(this, this.f6157f);
    }

    public abstract Collection<V> createCollection();

    public Collection<V> createCollection(K k3) {
        return createCollection();
    }

    public Collection<Map.Entry<K, V>> createEntries() {
        return this instanceof s7 ? new a0(this, 0) : new z(this, 0);
    }

    @Override // com.google.common.collect.b0
    public Set<K> createKeySet() {
        return new k(this, this.f6157f);
    }

    @Override // com.google.common.collect.b0
    public a7 createKeys() {
        return new w6(this);
    }

    public final Map<K, Collection<V>> createMaybeNavigableAsMap() {
        Map map = this.f6157f;
        if (map instanceof NavigableMap) {
            return new l(this, (NavigableMap) this.f6157f);
        }
        return map instanceof SortedMap ? new o(this, (SortedMap) this.f6157f) : new j(this, this.f6157f);
    }

    public final Set<K> createMaybeNavigableKeySet() {
        Map map = this.f6157f;
        if (map instanceof NavigableMap) {
            return new m(this, (NavigableMap) this.f6157f);
        }
        return map instanceof SortedMap ? new p(this, (SortedMap) this.f6157f) : new k(this, this.f6157f);
    }

    public Collection<V> createUnmodifiableEmptyCollection() {
        return (Collection<V>) unmodifiableCollectionSubclass(createCollection());
    }

    @Override // com.google.common.collect.b0
    public Collection<V> createValues() {
        return new z(this, 1);
    }

    @Override // com.google.common.collect.t6
    public Collection<Map.Entry<K, V>> entries() {
        Collection<Map.Entry<K, V>> collection = this.f6276a;
        if (collection != null) {
            return collection;
        }
        Collection<Map.Entry<K, V>> collectionCreateEntries = createEntries();
        this.f6276a = collectionCreateEntries;
        return collectionCreateEntries;
    }

    @Override // com.google.common.collect.b0
    public Iterator<Map.Entry<K, V>> entryIterator() {
        return new g(this, 1);
    }

    @Override // com.google.common.collect.t6
    public Collection<V> get(K k3) {
        Collection<V> collectionCreateCollection = (Collection) this.f6157f.get(k3);
        if (collectionCreateCollection == null) {
            collectionCreateCollection = createCollection(k3);
        }
        return wrapCollection(k3, collectionCreateCollection);
    }

    @Override // com.google.common.collect.t6
    public boolean put(K k3, V v5) {
        Collection collection = (Collection) this.f6157f.get(k3);
        if (collection != null) {
            if (!collection.add(v5)) {
                return false;
            }
            this.f6158g++;
            return true;
        }
        Collection<V> collectionCreateCollection = createCollection(k3);
        if (!collectionCreateCollection.add(v5)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.f6158g++;
        this.f6157f.put(k3, collectionCreateCollection);
        return true;
    }

    @Override // com.google.common.collect.t6
    public Collection<V> removeAll(Object obj) {
        Collection collection = (Collection) this.f6157f.remove(obj);
        if (collection == null) {
            return createUnmodifiableEmptyCollection();
        }
        Collection collectionCreateCollection = createCollection();
        collectionCreateCollection.addAll(collection);
        this.f6158g -= collection.size();
        collection.clear();
        return (Collection<V>) unmodifiableCollectionSubclass(collectionCreateCollection);
    }

    @Override // com.google.common.collect.t6
    public Collection<V> replaceValues(K k3, Iterable<? extends V> iterable) {
        Iterator<? extends V> it = iterable.iterator();
        if (!it.hasNext()) {
            return removeAll(k3);
        }
        Collection<V> collectionCreateCollection = (Collection) this.f6157f.get(k3);
        if (collectionCreateCollection == null) {
            collectionCreateCollection = createCollection(k3);
            this.f6157f.put(k3, collectionCreateCollection);
        }
        Collection collectionCreateCollection2 = createCollection();
        collectionCreateCollection2.addAll(collectionCreateCollection);
        this.f6158g -= collectionCreateCollection.size();
        collectionCreateCollection.clear();
        while (it.hasNext()) {
            if (collectionCreateCollection.add(it.next())) {
                this.f6158g++;
            }
        }
        return (Collection<V>) unmodifiableCollectionSubclass(collectionCreateCollection2);
    }

    public final void setMap(Map<K, Collection<V>> map) {
        this.f6157f = map;
        this.f6158g = 0;
        for (Collection<V> collection : map.values()) {
            com.google.common.base.y.g(!collection.isEmpty());
            this.f6158g = collection.size() + this.f6158g;
        }
    }

    @Override // com.google.common.collect.t6
    public int size() {
        return this.f6158g;
    }

    public <E> Collection<E> unmodifiableCollectionSubclass(Collection<E> collection) {
        return Collections.unmodifiableCollection(collection);
    }

    @Override // com.google.common.collect.b0
    public Iterator<V> valueIterator() {
        return new g(this, 0);
    }

    @Override // com.google.common.collect.b0, com.google.common.collect.t6
    public Collection<V> values() {
        return (Collection<V>) super.values();
    }

    public Collection<V> wrapCollection(K k3, Collection<V> collection) {
        return new q(this, k3, collection, null);
    }

    public final List<V> wrapList(K k3, List<V> list, q qVar) {
        return list instanceof RandomAccess ? new n(this, k3, list, qVar) : new s(this, k3, list, qVar);
    }
}
