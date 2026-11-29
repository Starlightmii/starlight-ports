package com.google.common.cache;

import com.google.common.collect.ImmutableMap;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes.dex */
final class LocalCache$LoadingSerializationProxy<K, V> extends LocalCache$ManualSerializationProxy<K, V> implements l {
    private static final long serialVersionUID = 1;
    transient l autoDelegate;

    public LocalCache$LoadingSerializationProxy(m0 m0Var) {
        super(m0Var);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        g gVarRecreateCacheBuilder = recreateCacheBuilder();
        i iVar = this.loader;
        gVarRecreateCacheBuilder.a();
        this.autoDelegate = new LocalCache$LocalLoadingCache(gVarRecreateCacheBuilder, iVar);
    }

    private Object readResolve() {
        return this.autoDelegate;
    }

    @Override // com.google.common.cache.l, com.google.common.base.o
    public V apply(K k3) {
        return (V) this.autoDelegate.apply(k3);
    }

    @Override // com.google.common.cache.l
    public V get(K k3) throws ExecutionException {
        return (V) this.autoDelegate.get(k3);
    }

    @Override // com.google.common.cache.l
    public ImmutableMap<K, V> getAll(Iterable<? extends K> iterable) throws ExecutionException {
        return this.autoDelegate.getAll(iterable);
    }

    @Override // com.google.common.cache.l
    public V getUnchecked(K k3) {
        return (V) this.autoDelegate.getUnchecked(k3);
    }

    @Override // com.google.common.cache.l
    public void refresh(K k3) {
        this.autoDelegate.refresh(k3);
    }
}
