package com.google.common.collect;

import java.io.Serializable;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class Maps$UnmodifiableBiMap<K, V> extends e2 implements v0, Serializable {
    private static final long serialVersionUID = 0;
    final v0 delegate;
    v0 inverse;
    final Map<K, V> unmodifiableMap;
    transient Set<V> values;

    public Maps$UnmodifiableBiMap(v0 v0Var, v0 v0Var2) {
        this.unmodifiableMap = Collections.unmodifiableMap(v0Var);
        this.delegate = v0Var;
        this.inverse = v0Var2;
    }

    @Override // com.google.common.collect.v0
    public V forcePut(K k3, V v5) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.v0
    public v0 inverse() {
        v0 v0Var = this.inverse;
        if (v0Var != null) {
            return v0Var;
        }
        Maps$UnmodifiableBiMap maps$UnmodifiableBiMap = new Maps$UnmodifiableBiMap(this.delegate.inverse(), this);
        this.inverse = maps$UnmodifiableBiMap;
        return maps$UnmodifiableBiMap;
    }

    @Override // com.google.common.collect.i2
    public Map<K, V> delegate() {
        return this.unmodifiableMap;
    }

    @Override // com.google.common.collect.e2, java.util.Map
    public Set<V> values() {
        Set<V> set = this.values;
        if (set != null) {
            return set;
        }
        Set<V> setUnmodifiableSet = Collections.unmodifiableSet(this.delegate.values());
        this.values = setUnmodifiableSet;
        return setUnmodifiableSet;
    }
}
