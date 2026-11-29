package com.google.common.collect;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class RegularImmutableBiMap<K, V> extends ImmutableBiMap<K, V> {
    static final RegularImmutableBiMap<Object, Object> EMPTY = new RegularImmutableBiMap<>();
    final transient Object[] alternatingKeysAndValues;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient Object f6234e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient int f6235f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final transient int f6236g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final transient RegularImmutableBiMap f6237h;

    private RegularImmutableBiMap() {
        this.f6234e = null;
        this.alternatingKeysAndValues = new Object[0];
        this.f6235f = 0;
        this.f6236g = 0;
        this.f6237h = this;
    }

    @Override // com.google.common.collect.ImmutableMap
    public ImmutableSet<Map.Entry<K, V>> createEntrySet() {
        return new RegularImmutableMap.EntrySet(this, this.alternatingKeysAndValues, this.f6235f, this.f6236g);
    }

    @Override // com.google.common.collect.ImmutableMap
    public ImmutableSet<K> createKeySet() {
        return new RegularImmutableMap.KeySet(this, new RegularImmutableMap.KeysOrValuesAsList(this.alternatingKeysAndValues, this.f6235f, this.f6236g));
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public V get(Object obj) {
        V v5 = (V) RegularImmutableMap.get(this.f6234e, this.alternatingKeysAndValues, this.f6236g, this.f6235f, obj);
        if (v5 == null) {
            return null;
        }
        return v5;
    }

    @Override // com.google.common.collect.ImmutableMap
    public boolean isPartialView() {
        return false;
    }

    @Override // java.util.Map
    public int size() {
        return this.f6236g;
    }

    @Override // com.google.common.collect.ImmutableBiMap, com.google.common.collect.ImmutableMap
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // com.google.common.collect.ImmutableBiMap, com.google.common.collect.v0
    public ImmutableBiMap<V, K> inverse() {
        return this.f6237h;
    }

    public RegularImmutableBiMap(Object[] objArr, int i9) {
        this.alternatingKeysAndValues = objArr;
        this.f6236g = i9;
        this.f6235f = 0;
        int iChooseTableSize = i9 >= 2 ? ImmutableSet.chooseTableSize(i9) : 0;
        this.f6234e = RegularImmutableMap.createHashTableOrThrow(objArr, i9, iChooseTableSize, 0);
        this.f6237h = new RegularImmutableBiMap(RegularImmutableMap.createHashTableOrThrow(objArr, i9, iChooseTableSize, 1), objArr, i9, this);
    }

    public RegularImmutableBiMap(Object obj, Object[] objArr, int i9, RegularImmutableBiMap regularImmutableBiMap) {
        this.f6234e = obj;
        this.alternatingKeysAndValues = objArr;
        this.f6235f = 1;
        this.f6236g = i9;
        this.f6237h = regularImmutableBiMap;
    }
}
