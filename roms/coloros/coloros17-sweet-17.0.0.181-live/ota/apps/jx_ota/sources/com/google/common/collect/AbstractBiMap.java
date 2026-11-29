package com.google.common.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
abstract class AbstractBiMap<K, V> extends e2 implements v0, Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient Map f6154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient d f6155b;
    public transient c c;
    public transient c d;
    transient AbstractBiMap<V, K> inverse;

    public static final class Inverse<K, V> extends AbstractBiMap<K, V> {
        private static final long serialVersionUID = 0;

        public Inverse(Map<K, V> map, AbstractBiMap<V, K> abstractBiMap) {
            super(map, abstractBiMap, null);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            Object object = objectInputStream.readObject();
            Objects.requireNonNull(object);
            setInverse((AbstractBiMap) object);
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.defaultWriteObject();
            objectOutputStream.writeObject(inverse());
        }

        @Override // com.google.common.collect.AbstractBiMap
        public K checkKey(K k3) {
            return this.inverse.checkValue(k3);
        }

        @Override // com.google.common.collect.AbstractBiMap
        public V checkValue(V v5) {
            return this.inverse.checkKey(v5);
        }

        @Override // com.google.common.collect.AbstractBiMap, com.google.common.collect.i2
        public /* bridge */ /* synthetic */ Object delegate() {
            return super.delegate();
        }

        public Object readResolve() {
            return inverse().inverse();
        }

        @Override // com.google.common.collect.AbstractBiMap, com.google.common.collect.e2, java.util.Map
        public /* bridge */ /* synthetic */ Collection values() {
            return super.values();
        }
    }

    public AbstractBiMap(Map<K, V> map, Map<V, K> map2) {
        setDelegates(map, map2);
    }

    public static Object access$200(AbstractBiMap abstractBiMap, Object obj) {
        Object objRemove = abstractBiMap.f6154a.remove(obj);
        abstractBiMap.inverse.f6154a.remove(objRemove);
        return objRemove;
    }

    public static void access$500(AbstractBiMap abstractBiMap, Object obj, boolean z10, Object obj2, Object obj3) {
        if (z10) {
            abstractBiMap.inverse.f6154a.remove(obj2);
        }
        abstractBiMap.inverse.f6154a.put(obj3, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object a(Object obj, Object obj2, boolean z10) {
        checkKey(obj);
        checkValue(obj2);
        boolean zContainsKey = containsKey(obj);
        if (zContainsKey && Objects.equals(obj2, get(obj))) {
            return obj2;
        }
        if (z10) {
            inverse().remove(obj2);
        } else {
            com.google.common.base.y.i(!containsValue(obj2), "value already present: %s", obj2);
        }
        Object objPut = this.f6154a.put(obj, obj2);
        if (zContainsKey) {
            this.inverse.f6154a.remove(objPut);
        }
        this.inverse.f6154a.put(obj2, obj);
        return objPut;
    }

    public K checkKey(K k3) {
        return k3;
    }

    public V checkValue(V v5) {
        return v5;
    }

    @Override // com.google.common.collect.e2, java.util.Map
    public void clear() {
        this.f6154a.clear();
        this.inverse.f6154a.clear();
    }

    @Override // com.google.common.collect.e2, java.util.Map
    public boolean containsValue(Object obj) {
        return this.inverse.containsKey(obj);
    }

    @Override // com.google.common.collect.e2, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        c cVar = this.d;
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c(this, 0);
        this.d = cVar2;
        return cVar2;
    }

    public Iterator<Map.Entry<K, V>> entrySetIterator() {
        return new a(this, this.f6154a.entrySet().iterator());
    }

    @Override // com.google.common.collect.v0
    public V forcePut(K k3, V v5) {
        return (V) a(k3, v5, true);
    }

    @Override // com.google.common.collect.v0
    public v0 inverse() {
        return this.inverse;
    }

    @Override // com.google.common.collect.e2, java.util.Map
    public Set<K> keySet() {
        d dVar = this.f6155b;
        if (dVar != null) {
            return dVar;
        }
        d dVar2 = new d(this, 0);
        this.f6155b = dVar2;
        return dVar2;
    }

    public AbstractBiMap<V, K> makeInverse(Map<V, K> map) {
        return new Inverse(map, this);
    }

    @Override // com.google.common.collect.e2, java.util.Map
    public V put(K k3, V v5) {
        return (V) a(k3, v5, false);
    }

    @Override // com.google.common.collect.e2, java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.common.collect.e2, java.util.Map
    public V remove(Object obj) {
        if (!containsKey(obj)) {
            return null;
        }
        V v5 = (V) this.f6154a.remove(obj);
        this.inverse.f6154a.remove(v5);
        return v5;
    }

    public void setDelegates(Map<K, V> map, Map<V, K> map2) {
        com.google.common.base.y.q(this.f6154a == null);
        com.google.common.base.y.q(this.inverse == null);
        com.google.common.base.y.g(map.isEmpty());
        com.google.common.base.y.g(map2.isEmpty());
        com.google.common.base.y.g(map != map2);
        this.f6154a = map;
        this.inverse = makeInverse(map2);
    }

    public void setInverse(AbstractBiMap<V, K> abstractBiMap) {
        this.inverse = abstractBiMap;
    }

    @Override // com.google.common.collect.i2
    public Map<K, V> delegate() {
        return this.f6154a;
    }

    @Override // com.google.common.collect.e2, java.util.Map
    public Set<V> values() {
        c cVar = this.c;
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c(this, 1);
        this.c = cVar2;
        return cVar2;
    }

    public AbstractBiMap(Map map, AbstractBiMap abstractBiMap, a aVar) {
        this.f6154a = map;
        this.inverse = abstractBiMap;
    }
}
