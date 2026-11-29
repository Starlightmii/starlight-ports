package com.google.common.cache;

import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.UncheckedExecutionException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes.dex */
class LocalCache$LocalLoadingCache<K, V> extends LocalCache$LocalManualCache<K, V> implements l {
    private static final long serialVersionUID = 1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalCache$LocalLoadingCache(g gVar, i iVar) {
        super(new m0(gVar, iVar), null);
        iVar.getClass();
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use LoadingSerializationProxy");
    }

    @Override // com.google.common.cache.l, com.google.common.base.o
    public final V apply(K k3) {
        return getUnchecked(k3);
    }

    @Override // com.google.common.cache.l
    public V get(K k3) throws ExecutionException {
        m0 m0Var = this.localCache;
        i iVar = m0Var.x;
        k3.getClass();
        int iD = m0Var.d(k3);
        return (V) m0Var.g(iD).get(k3, iD, iVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.cache.l
    public ImmutableMap<K, V> getAll(Iterable<? extends K> iterable) throws ExecutionException {
        m0 m0Var = this.localCache;
        i iVar = m0Var.x;
        b bVar = m0Var.f6108w;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i9 = 0;
        int i10 = 0;
        for (K k3 : iterable) {
            Object obj = m0Var.get(k3);
            if (!linkedHashMap.containsKey(k3)) {
                linkedHashMap.put(k3, obj);
                if (obj == null) {
                    i10++;
                    linkedHashSet.add(k3);
                } else {
                    i9++;
                }
            }
        }
        try {
            if (!linkedHashSet.isEmpty()) {
                try {
                    Map mapF = m0Var.f(Collections.unmodifiableSet(linkedHashSet), iVar);
                    for (Object obj2 : linkedHashSet) {
                        Object obj3 = mapF.get(obj2);
                        if (obj3 == null) {
                            throw new CacheLoader$InvalidCacheLoadException("loadAll failed to return a value for " + obj2);
                        }
                        linkedHashMap.put(obj2, obj3);
                    }
                } catch (CacheLoader$UnsupportedLoadingOperationException unused) {
                    for (Object obj4 : linkedHashSet) {
                        i10--;
                        obj4.getClass();
                        int iD = m0Var.d(obj4);
                        linkedHashMap.put(obj4, m0Var.g(iD).get(obj4, iD, iVar));
                    }
                }
            }
            ImmutableMap<K, V> immutableMapCopyOf = ImmutableMap.copyOf((Map) linkedHashMap);
            bVar.d(i9);
            bVar.a(i10);
            return immutableMapCopyOf;
        } catch (Throwable th) {
            bVar.d(i9);
            bVar.a(i10);
            throw th;
        }
    }

    @Override // com.google.common.cache.l
    public V getUnchecked(K k3) {
        try {
            return get(k3);
        } catch (ExecutionException e3) {
            throw new UncheckedExecutionException(e3.getCause());
        }
    }

    @Override // com.google.common.cache.l
    public void refresh(K k3) {
        m0 m0Var = this.localCache;
        m0Var.getClass();
        k3.getClass();
        int iD = m0Var.d(k3);
        m0Var.g(iD).refresh(k3, iD, m0Var.x, false);
    }

    @Override // com.google.common.cache.LocalCache$LocalManualCache
    public Object writeReplace() {
        return new LocalCache$LoadingSerializationProxy(this.localCache);
    }
}
