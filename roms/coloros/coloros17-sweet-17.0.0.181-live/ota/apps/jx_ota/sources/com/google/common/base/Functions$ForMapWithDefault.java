package com.google.common.base;

import java.io.Serializable;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class Functions$ForMapWithDefault<K, V> implements o, Serializable {
    private static final long serialVersionUID = 0;
    final V defaultValue;
    final Map<K, ? extends V> map;

    public Functions$ForMapWithDefault(Map<K, ? extends V> map, V v5) {
        map.getClass();
        this.map = map;
        this.defaultValue = v5;
    }

    @Override // com.google.common.base.o
    public V apply(K k3) {
        V v5 = this.map.get(k3);
        return (v5 != null || this.map.containsKey(k3)) ? v5 : this.defaultValue;
    }

    @Override // com.google.common.base.o
    public boolean equals(Object obj) {
        if (!(obj instanceof Functions$ForMapWithDefault)) {
            return false;
        }
        Functions$ForMapWithDefault functions$ForMapWithDefault = (Functions$ForMapWithDefault) obj;
        return this.map.equals(functions$ForMapWithDefault.map) && Objects.equals(this.defaultValue, functions$ForMapWithDefault.defaultValue);
    }

    public int hashCode() {
        return Objects.hash(this.map, this.defaultValue);
    }

    public String toString() {
        return "Functions.forMap(" + this.map + ", defaultValue=" + this.defaultValue + ")";
    }
}
