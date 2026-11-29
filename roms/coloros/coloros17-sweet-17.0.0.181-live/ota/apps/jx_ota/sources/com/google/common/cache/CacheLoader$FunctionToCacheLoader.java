package com.google.common.cache;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
final class CacheLoader$FunctionToCacheLoader<K, V> extends i implements Serializable {
    private static final long serialVersionUID = 0;
    private final com.google.common.base.o computingFunction;

    public CacheLoader$FunctionToCacheLoader(com.google.common.base.o oVar) {
        oVar.getClass();
        this.computingFunction = oVar;
    }

    @Override // com.google.common.cache.i
    public V load(K k3) {
        com.google.common.base.o oVar = this.computingFunction;
        k3.getClass();
        return (V) oVar.apply(k3);
    }
}
