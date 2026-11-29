package com.google.common.base;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class Functions$FunctionForMapNoDefault<K, V> implements o, Serializable {
    private static final long serialVersionUID = 0;
    final Map<K, V> map;

    public Functions$FunctionForMapNoDefault(Map<K, V> map) {
        map.getClass();
        this.map = map;
    }

    @Override // com.google.common.base.o
    public V apply(K k3) {
        V v5 = this.map.get(k3);
        y.i(v5 != null || this.map.containsKey(k3), "Key '%s' not present in map", k3);
        return v5;
    }

    @Override // com.google.common.base.o
    public boolean equals(Object obj) {
        if (obj instanceof Functions$FunctionForMapNoDefault) {
            return this.map.equals(((Functions$FunctionForMapNoDefault) obj).map);
        }
        return false;
    }

    public int hashCode() {
        return this.map.hashCode();
    }

    public String toString() {
        return "Functions.forMap(" + this.map + ")";
    }
}
