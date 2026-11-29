package com.google.common.collect;

import java.io.Serializable;
import java.util.Collections;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: loaded from: classes.dex */
final class Maps$UnmodifiableNavigableMap<K, V> extends l2 implements NavigableMap<K, V>, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient Maps$UnmodifiableNavigableMap f6229a;
    private final NavigableMap<K, ? extends V> delegate;

    public Maps$UnmodifiableNavigableMap(NavigableMap<K, ? extends V> navigableMap) {
        this.delegate = navigableMap;
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> ceilingEntry(K k3) {
        return u6.f(this.delegate.ceilingEntry(k3));
    }

    @Override // java.util.NavigableMap
    public K ceilingKey(K k3) {
        return this.delegate.ceilingKey(k3);
    }

    @Override // java.util.NavigableMap
    public NavigableSet<K> descendingKeySet() {
        return u6.m0(this.delegate.descendingKeySet());
    }

    @Override // java.util.NavigableMap
    public NavigableMap<K, V> descendingMap() {
        Maps$UnmodifiableNavigableMap maps$UnmodifiableNavigableMap = this.f6229a;
        if (maps$UnmodifiableNavigableMap != null) {
            return maps$UnmodifiableNavigableMap;
        }
        Maps$UnmodifiableNavigableMap maps$UnmodifiableNavigableMap2 = new Maps$UnmodifiableNavigableMap(this.delegate.descendingMap(), this);
        this.f6229a = maps$UnmodifiableNavigableMap2;
        return maps$UnmodifiableNavigableMap2;
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> firstEntry() {
        return u6.f(this.delegate.firstEntry());
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> floorEntry(K k3) {
        return u6.f(this.delegate.floorEntry(k3));
    }

    @Override // java.util.NavigableMap
    public K floorKey(K k3) {
        return this.delegate.floorKey(k3);
    }

    @Override // java.util.SortedMap, java.util.NavigableMap
    public SortedMap<K, V> headMap(K k3) {
        return headMap(k3, false);
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> higherEntry(K k3) {
        return u6.f(this.delegate.higherEntry(k3));
    }

    @Override // java.util.NavigableMap
    public K higherKey(K k3) {
        return this.delegate.higherKey(k3);
    }

    @Override // com.google.common.collect.e2, java.util.Map
    public Set<K> keySet() {
        return navigableKeySet();
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> lastEntry() {
        return u6.f(this.delegate.lastEntry());
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> lowerEntry(K k3) {
        return u6.f(this.delegate.lowerEntry(k3));
    }

    @Override // java.util.NavigableMap
    public K lowerKey(K k3) {
        return this.delegate.lowerKey(k3);
    }

    @Override // java.util.NavigableMap
    public NavigableSet<K> navigableKeySet() {
        return u6.m0(this.delegate.navigableKeySet());
    }

    @Override // java.util.NavigableMap
    public final Map.Entry<K, V> pollFirstEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry<K, V> pollLastEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.SortedMap, java.util.NavigableMap
    public SortedMap<K, V> subMap(K k3, K k6) {
        return subMap(k3, true, k6, false);
    }

    @Override // java.util.SortedMap, java.util.NavigableMap
    public SortedMap<K, V> tailMap(K k3) {
        return tailMap(k3, true);
    }

    @Override // java.util.NavigableMap
    public NavigableMap<K, V> headMap(K k3, boolean z10) {
        NavigableMap<K, ? extends V> navigableMapHeadMap = this.delegate.headMap(k3, z10);
        navigableMapHeadMap.getClass();
        return navigableMapHeadMap instanceof Maps$UnmodifiableNavigableMap ? navigableMapHeadMap : new Maps$UnmodifiableNavigableMap(navigableMapHeadMap);
    }

    @Override // java.util.NavigableMap
    public NavigableMap<K, V> subMap(K k3, boolean z10, K k6, boolean z11) {
        NavigableMap<K, ? extends V> navigableMapSubMap = this.delegate.subMap(k3, z10, k6, z11);
        navigableMapSubMap.getClass();
        return navigableMapSubMap instanceof Maps$UnmodifiableNavigableMap ? navigableMapSubMap : new Maps$UnmodifiableNavigableMap(navigableMapSubMap);
    }

    @Override // java.util.NavigableMap
    public NavigableMap<K, V> tailMap(K k3, boolean z10) {
        NavigableMap<K, ? extends V> navigableMapTailMap = this.delegate.tailMap(k3, z10);
        navigableMapTailMap.getClass();
        return navigableMapTailMap instanceof Maps$UnmodifiableNavigableMap ? navigableMapTailMap : new Maps$UnmodifiableNavigableMap(navigableMapTailMap);
    }

    public Maps$UnmodifiableNavigableMap(NavigableMap<K, ? extends V> navigableMap, Maps$UnmodifiableNavigableMap<K, V> maps$UnmodifiableNavigableMap) {
        this.delegate = navigableMap;
        this.f6229a = maps$UnmodifiableNavigableMap;
    }

    @Override // com.google.common.collect.e2, com.google.common.collect.i2
    public SortedMap<K, V> delegate() {
        return Collections.unmodifiableSortedMap(this.delegate);
    }
}
