package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
class Synchronized$SynchronizedMultimap<K, V> extends Synchronized$SynchronizedObject implements t6 {
    private static final long serialVersionUID = 0;
    transient Map<K, Collection<V>> asMap;
    transient Collection<Map.Entry<K, V>> entries;
    transient Set<K> keySet;
    transient a7 keys;
    transient Collection<V> valuesCollection;

    public Synchronized$SynchronizedMultimap(t6 t6Var, Object obj) {
        super(t6Var, obj);
    }

    @Override // com.google.common.collect.t6
    public Map<K, Collection<V>> asMap() {
        Map<K, Collection<V>> map;
        synchronized (this.mutex) {
            try {
                if (this.asMap == null) {
                    final Map mapAsMap = delegate().asMap();
                    final Object obj = this.mutex;
                    this.asMap = new Synchronized$SynchronizedMap<K, Collection<V>>(mapAsMap, obj) { // from class: com.google.common.collect.Synchronized$SynchronizedAsMap
                        private static final long serialVersionUID = 0;
                        transient Set<Map.Entry<K, Collection<V>>> asMapEntrySet;
                        transient Collection<Collection<V>> asMapValues;

                        @Override // com.google.common.collect.Synchronized$SynchronizedMap, java.util.Map
                        public boolean containsValue(Object obj2) {
                            return values().contains(obj2);
                        }

                        @Override // com.google.common.collect.Synchronized$SynchronizedMap, java.util.Map
                        public Set<Map.Entry<K, Collection<V>>> entrySet() {
                            Set<Map.Entry<K, Collection<V>>> set;
                            synchronized (this.mutex) {
                                try {
                                    if (this.asMapEntrySet == null) {
                                        this.asMapEntrySet = new Synchronized$SynchronizedSet<Map.Entry<K, Collection<V>>>(delegate().entrySet(), this.mutex) { // from class: com.google.common.collect.Synchronized$SynchronizedAsMapEntries
                                            private static final long serialVersionUID = 0;

                                            @Override // com.google.common.collect.Synchronized$SynchronizedCollection, java.util.Collection, java.util.Set
                                            public boolean contains(Object obj2) {
                                                boolean zContains;
                                                synchronized (this.mutex) {
                                                    Set<Map.Entry<K, Collection<V>>> setDelegate = delegate();
                                                    if (obj2 instanceof Map.Entry) {
                                                        Map.Entry entry = (Map.Entry) obj2;
                                                        entry.getClass();
                                                        zContains = setDelegate.contains(new h6(entry));
                                                    } else {
                                                        zContains = false;
                                                    }
                                                }
                                                return zContains;
                                            }

                                            @Override // com.google.common.collect.Synchronized$SynchronizedCollection, java.util.Collection, java.util.Set
                                            public boolean containsAll(Collection<?> collection) {
                                                boolean zV;
                                                synchronized (this.mutex) {
                                                    zV = u6.v(delegate(), collection);
                                                }
                                                return zV;
                                            }

                                            @Override // com.google.common.collect.Synchronized$SynchronizedSet, java.util.Collection, java.util.Set
                                            public boolean equals(Object obj2) {
                                                boolean zY;
                                                if (obj2 == this) {
                                                    return true;
                                                }
                                                synchronized (this.mutex) {
                                                    zY = u6.y(delegate(), obj2);
                                                }
                                                return zY;
                                            }

                                            @Override // com.google.common.collect.Synchronized$SynchronizedCollection, java.util.Collection, java.lang.Iterable, java.util.Set
                                            public Iterator<Map.Entry<K, Collection<V>>> iterator() {
                                                return new k8(this, super.iterator(), 0);
                                            }

                                            @Override // com.google.common.collect.Synchronized$SynchronizedCollection, java.util.Collection, java.util.Set
                                            public boolean remove(Object obj2) {
                                                boolean zRemove;
                                                synchronized (this.mutex) {
                                                    Set<Map.Entry<K, Collection<V>>> setDelegate = delegate();
                                                    if (obj2 instanceof Map.Entry) {
                                                        Map.Entry entry = (Map.Entry) obj2;
                                                        entry.getClass();
                                                        zRemove = setDelegate.remove(new h6(entry));
                                                    } else {
                                                        zRemove = false;
                                                    }
                                                }
                                                return zRemove;
                                            }

                                            @Override // com.google.common.collect.Synchronized$SynchronizedCollection, java.util.Collection, java.util.Set
                                            public boolean removeAll(Collection<?> collection) {
                                                boolean zU;
                                                synchronized (this.mutex) {
                                                    zU = u6.U(collection, delegate().iterator());
                                                }
                                                return zU;
                                            }

                                            @Override // com.google.common.collect.Synchronized$SynchronizedCollection, java.util.Collection, java.util.Set
                                            public boolean retainAll(Collection<?> collection) {
                                                boolean z10;
                                                synchronized (this.mutex) {
                                                    Iterator<Map.Entry<K, Collection<V>>> it = delegate().iterator();
                                                    collection.getClass();
                                                    z10 = false;
                                                    while (it.hasNext()) {
                                                        if (!collection.contains(it.next())) {
                                                            it.remove();
                                                            z10 = true;
                                                        }
                                                    }
                                                }
                                                return z10;
                                            }

                                            @Override // com.google.common.collect.Synchronized$SynchronizedCollection, java.util.Collection, java.util.Set
                                            public Object[] toArray() {
                                                Object[] objArr;
                                                synchronized (this.mutex) {
                                                    Set<Map.Entry<K, Collection<V>>> setDelegate = delegate();
                                                    objArr = new Object[setDelegate.size()];
                                                    u6.z(setDelegate, objArr);
                                                }
                                                return objArr;
                                            }

                                            @Override // com.google.common.collect.Synchronized$SynchronizedCollection, java.util.Collection, java.util.Set
                                            public <T> T[] toArray(T[] tArr) {
                                                T[] tArr2;
                                                synchronized (this.mutex) {
                                                    tArr2 = (T[]) u6.g0(delegate(), tArr);
                                                }
                                                return tArr2;
                                            }
                                        };
                                    }
                                    set = this.asMapEntrySet;
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            return set;
                        }

                        @Override // com.google.common.collect.Synchronized$SynchronizedMap, java.util.Map
                        public Collection<Collection<V>> values() {
                            Collection<Collection<V>> collection;
                            synchronized (this.mutex) {
                                try {
                                    if (this.asMapValues == null) {
                                        final Collection<V> collectionValues = delegate().values();
                                        final Object obj2 = this.mutex;
                                        this.asMapValues = new Synchronized$SynchronizedCollection<Collection<V>>(collectionValues, obj2) { // from class: com.google.common.collect.Synchronized$SynchronizedAsMapValues
                                            private static final long serialVersionUID = 0;

                                            @Override // com.google.common.collect.Synchronized$SynchronizedCollection, java.util.Collection, java.lang.Iterable, java.util.Set
                                            public Iterator<Collection<V>> iterator() {
                                                return new k8(this, super.iterator(), 1);
                                            }
                                        };
                                    }
                                    collection = this.asMapValues;
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            return collection;
                        }

                        @Override // com.google.common.collect.Synchronized$SynchronizedMap, java.util.Map
                        public Collection<V> get(Object obj2) {
                            Collection<V> collectionD;
                            synchronized (this.mutex) {
                                Collection collection = (Collection) super.get(obj2);
                                collectionD = collection == null ? null : u6.d(collection, this.mutex);
                            }
                            return collectionD;
                        }
                    };
                }
                map = this.asMap;
            } catch (Throwable th) {
                throw th;
            }
        }
        return map;
    }

    @Override // com.google.common.collect.t6
    public void clear() {
        synchronized (this.mutex) {
            delegate().clear();
        }
    }

    @Override // com.google.common.collect.t6
    public boolean containsEntry(Object obj, Object obj2) {
        boolean zContainsEntry;
        synchronized (this.mutex) {
            zContainsEntry = delegate().containsEntry(obj, obj2);
        }
        return zContainsEntry;
    }

    @Override // com.google.common.collect.t6
    public boolean containsKey(Object obj) {
        boolean zContainsKey;
        synchronized (this.mutex) {
            zContainsKey = delegate().containsKey(obj);
        }
        return zContainsKey;
    }

    @Override // com.google.common.collect.t6
    public boolean containsValue(Object obj) {
        boolean zContainsValue;
        synchronized (this.mutex) {
            zContainsValue = delegate().containsValue(obj);
        }
        return zContainsValue;
    }

    @Override // com.google.common.collect.t6
    public Collection<Map.Entry<K, V>> entries() {
        Collection<Map.Entry<K, V>> collection;
        synchronized (this.mutex) {
            try {
                if (this.entries == null) {
                    this.entries = u6.d(delegate().entries(), this.mutex);
                }
                collection = this.entries;
            } catch (Throwable th) {
                throw th;
            }
        }
        return collection;
    }

    @Override // com.google.common.collect.t6
    public boolean equals(Object obj) {
        boolean zEquals;
        if (obj == this) {
            return true;
        }
        synchronized (this.mutex) {
            zEquals = delegate().equals(obj);
        }
        return zEquals;
    }

    public Collection<V> get(K k3) {
        Collection<V> collectionD;
        synchronized (this.mutex) {
            collectionD = u6.d(delegate().get(k3), this.mutex);
        }
        return collectionD;
    }

    @Override // com.google.common.collect.t6
    public int hashCode() {
        int iHashCode;
        synchronized (this.mutex) {
            iHashCode = delegate().hashCode();
        }
        return iHashCode;
    }

    @Override // com.google.common.collect.t6
    public boolean isEmpty() {
        boolean zIsEmpty;
        synchronized (this.mutex) {
            zIsEmpty = delegate().isEmpty();
        }
        return zIsEmpty;
    }

    @Override // com.google.common.collect.t6
    public Set<K> keySet() {
        Set<K> set;
        synchronized (this.mutex) {
            try {
                if (this.keySet == null) {
                    this.keySet = u6.c(delegate().keySet(), this.mutex);
                }
                set = this.keySet;
            } catch (Throwable th) {
                throw th;
            }
        }
        return set;
    }

    @Override // com.google.common.collect.t6
    public a7 keys() {
        a7 a7Var;
        synchronized (this.mutex) {
            try {
                if (this.keys == null) {
                    a7 a7VarKeys = delegate().keys();
                    Object obj = this.mutex;
                    if (!(a7VarKeys instanceof Synchronized$SynchronizedMultiset) && !(a7VarKeys instanceof ImmutableMultiset)) {
                        a7VarKeys = new Synchronized$SynchronizedMultiset(a7VarKeys, obj);
                    }
                    this.keys = a7VarKeys;
                }
                a7Var = this.keys;
            } catch (Throwable th) {
                throw th;
            }
        }
        return a7Var;
    }

    @Override // com.google.common.collect.t6
    public boolean put(K k3, V v5) {
        boolean zPut;
        synchronized (this.mutex) {
            zPut = delegate().put(k3, v5);
        }
        return zPut;
    }

    @Override // com.google.common.collect.t6
    public boolean putAll(K k3, Iterable<? extends V> iterable) {
        boolean zPutAll;
        synchronized (this.mutex) {
            zPutAll = delegate().putAll(k3, iterable);
        }
        return zPutAll;
    }

    @Override // com.google.common.collect.t6
    public boolean remove(Object obj, Object obj2) {
        boolean zRemove;
        synchronized (this.mutex) {
            zRemove = delegate().remove(obj, obj2);
        }
        return zRemove;
    }

    public Collection<V> removeAll(Object obj) {
        Collection<V> collectionRemoveAll;
        synchronized (this.mutex) {
            collectionRemoveAll = delegate().removeAll(obj);
        }
        return collectionRemoveAll;
    }

    public Collection<V> replaceValues(K k3, Iterable<? extends V> iterable) {
        Collection<V> collectionReplaceValues;
        synchronized (this.mutex) {
            collectionReplaceValues = delegate().replaceValues(k3, iterable);
        }
        return collectionReplaceValues;
    }

    @Override // com.google.common.collect.t6
    public int size() {
        int size;
        synchronized (this.mutex) {
            size = delegate().size();
        }
        return size;
    }

    @Override // com.google.common.collect.t6
    public Collection<V> values() {
        Collection<V> collection;
        synchronized (this.mutex) {
            try {
                if (this.valuesCollection == null) {
                    this.valuesCollection = new Synchronized$SynchronizedCollection(delegate().values(), this.mutex, null);
                }
                collection = this.valuesCollection;
            } catch (Throwable th) {
                throw th;
            }
        }
        return collection;
    }

    @Override // com.google.common.collect.Synchronized$SynchronizedObject
    public t6 delegate() {
        return (t6) super.delegate();
    }

    @Override // com.google.common.collect.t6
    public boolean putAll(t6 t6Var) {
        boolean zPutAll;
        synchronized (this.mutex) {
            zPutAll = delegate().putAll(t6Var);
        }
        return zPutAll;
    }
}
