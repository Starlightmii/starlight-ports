package com.google.common.cache;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.e3;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes.dex */
class LocalCache$LocalManualCache<K, V> implements c, Serializable {
    private static final long serialVersionUID = 1;
    final m0 localCache;

    public /* synthetic */ LocalCache$LocalManualCache(m0 m0Var, m mVar) {
        this(m0Var);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use ManualSerializationProxy");
    }

    @Override // com.google.common.cache.c
    public ConcurrentMap<K, V> asMap() {
        return this.localCache;
    }

    @Override // com.google.common.cache.c
    public void cleanUp() {
        for (LocalCache$Segment localCache$Segment : this.localCache.c) {
            localCache$Segment.cleanUp();
        }
    }

    @Override // com.google.common.cache.c
    public V get(K k3, Callable<? extends V> callable) throws ExecutionException {
        callable.getClass();
        m0 m0Var = this.localCache;
        v vVar = new v(callable);
        m0Var.getClass();
        k3.getClass();
        int iD = m0Var.d(k3);
        return (V) m0Var.g(iD).get(k3, iD, vVar);
    }

    @Override // com.google.common.cache.c
    public ImmutableMap<K, V> getAllPresent(Iterable<?> iterable) {
        m0 m0Var = this.localCache;
        m0Var.getClass();
        e3 e3VarBuilder = ImmutableMap.builder();
        int i9 = 0;
        int i10 = 0;
        for (Object obj : iterable) {
            Object obj2 = m0Var.get(obj);
            if (obj2 == null) {
                i10++;
            } else {
                e3VarBuilder.g(obj, obj2);
                i9++;
            }
        }
        b bVar = m0Var.f6108w;
        bVar.d(i9);
        bVar.a(i10);
        return e3VarBuilder.c();
    }

    @Override // com.google.common.cache.c
    public V getIfPresent(Object obj) {
        m0 m0Var = this.localCache;
        m0Var.getClass();
        obj.getClass();
        int iD = m0Var.d(obj);
        V v5 = (V) m0Var.g(iD).get(obj, iD);
        b bVar = m0Var.f6108w;
        if (v5 == null) {
            bVar.a(1);
        } else {
            bVar.d(1);
        }
        return v5;
    }

    @Override // com.google.common.cache.c
    public void invalidate(Object obj) {
        obj.getClass();
        this.localCache.remove(obj);
    }

    @Override // com.google.common.cache.c
    public void invalidateAll(Iterable<?> iterable) {
        m0 m0Var = this.localCache;
        m0Var.getClass();
        Iterator<?> it = iterable.iterator();
        while (it.hasNext()) {
            m0Var.remove(it.next());
        }
    }

    @Override // com.google.common.cache.c
    public void put(K k3, V v5) {
        this.localCache.put(k3, v5);
    }

    @Override // com.google.common.cache.c
    public void putAll(Map<? extends K, ? extends V> map) {
        this.localCache.putAll(map);
    }

    @Override // com.google.common.cache.c
    public long size() {
        long jMax = 0;
        for (LocalCache$Segment localCache$Segment : this.localCache.c) {
            jMax += (long) Math.max(0, localCache$Segment.count);
        }
        return jMax;
    }

    @Override // com.google.common.cache.c
    public j stats() {
        a aVar = new a();
        aVar.g(this.localCache.f6108w);
        for (LocalCache$Segment localCache$Segment : this.localCache.c) {
            aVar.g(localCache$Segment.statsCounter);
        }
        return aVar.f();
    }

    public Object writeReplace() {
        return new LocalCache$ManualSerializationProxy(this.localCache);
    }

    public LocalCache$LocalManualCache(g gVar) {
        this(new m0(gVar, null));
    }

    public LocalCache$LocalManualCache(m0 m0Var) {
        this.localCache = m0Var;
    }

    @Override // com.google.common.cache.c
    public void invalidateAll() {
        this.localCache.clear();
    }
}
