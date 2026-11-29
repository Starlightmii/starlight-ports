package com.google.common.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class LinkedHashMultimap<K, V> extends AbstractSetMultimap<K, V> {
    static final double VALUE_SET_LOAD_FACTOR = 1.0d;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public transient o4 f6220h;
    transient int valueSetCapacity;

    public static final class ValueEntry<K, V> extends AbstractMap.SimpleImmutableEntry<K, V> {
        ValueEntry<K, V> nextInValueBucket;
        private ValueEntry<K, V> predecessorInMultimap;
        private ValueEntry<K, V> predecessorInValueSet;
        final int smearedValueHash;
        private ValueEntry<K, V> successorInMultimap;
        private ValueEntry<K, V> successorInValueSet;

        public ValueEntry(K k3, V v5, int i9, ValueEntry<K, V> valueEntry) {
            super(k3, v5);
            this.smearedValueHash = i9;
            this.nextInValueBucket = valueEntry;
        }

        public boolean matchesValue(Object obj, int i9) {
            return this.smearedValueHash == i9 && Objects.equals(getValue(), obj);
        }
    }

    public LinkedHashMultimap(int i9, int i10) {
        super(CompactLinkedHashMap.createWithExpectedSize(i9));
        this.f6220h = new o4();
        u6.o(i10, "expectedValuesPerKey");
        this.valueSetCapacity = i10;
    }

    public static <K, V> LinkedHashMultimap<K, V> create() {
        return new LinkedHashMultimap<>(16, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.f6220h = new o4();
        this.valueSetCapacity = 2;
        int i9 = objectInputStream.readInt();
        CompactLinkedHashMap compactLinkedHashMapCreateWithExpectedSize = CompactLinkedHashMap.createWithExpectedSize(12);
        for (int i10 = 0; i10 < i9; i10++) {
            Object object = objectInputStream.readObject();
            compactLinkedHashMapCreateWithExpectedSize.put(object, createCollection(object));
        }
        int i11 = objectInputStream.readInt();
        for (int i12 = 0; i12 < i11; i12++) {
            Object object2 = objectInputStream.readObject();
            Object object3 = objectInputStream.readObject();
            Collection collection = (Collection) compactLinkedHashMapCreateWithExpectedSize.get(object2);
            Objects.requireNonNull(collection);
            collection.add(object3);
        }
        setMap(compactLinkedHashMapCreateWithExpectedSize);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(keySet().size());
        Iterator<K> it = keySet().iterator();
        while (it.hasNext()) {
            objectOutputStream.writeObject(it.next());
        }
        objectOutputStream.writeInt(size());
        for (Map.Entry<K, V> entry : entries()) {
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeObject(entry.getValue());
        }
    }

    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.b0, com.google.common.collect.t6
    public /* bridge */ /* synthetic */ Map asMap() {
        return super.asMap();
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.t6
    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    @Override // com.google.common.collect.b0, com.google.common.collect.t6
    public /* bridge */ /* synthetic */ boolean containsEntry(Object obj, Object obj2) {
        return super.containsEntry(obj, obj2);
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.t6
    public /* bridge */ /* synthetic */ boolean containsKey(Object obj) {
        return super.containsKey(obj);
    }

    @Override // com.google.common.collect.b0, com.google.common.collect.t6
    public /* bridge */ /* synthetic */ boolean containsValue(Object obj) {
        return super.containsValue(obj);
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.b0
    public Iterator<Map.Entry<K, V>> entryIterator() {
        return new n4(this);
    }

    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.b0, com.google.common.collect.t6
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.t6
    public /* bridge */ /* synthetic */ Set get(Object obj) {
        return super.get(obj);
    }

    @Override // com.google.common.collect.b0, com.google.common.collect.t6
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.b0, com.google.common.collect.t6
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // com.google.common.collect.b0, com.google.common.collect.t6
    public Set<K> keySet() {
        return (Set<K>) super.keySet();
    }

    @Override // com.google.common.collect.b0, com.google.common.collect.t6
    public /* bridge */ /* synthetic */ a7 keys() {
        return super.keys();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.t6
    public /* bridge */ /* synthetic */ boolean put(Object obj, Object obj2) {
        return super.put(obj, obj2);
    }

    @Override // com.google.common.collect.b0, com.google.common.collect.t6
    public /* bridge */ /* synthetic */ boolean putAll(t6 t6Var) {
        return super.putAll(t6Var);
    }

    @Override // com.google.common.collect.b0, com.google.common.collect.t6
    public /* bridge */ /* synthetic */ boolean remove(Object obj, Object obj2) {
        return super.remove(obj, obj2);
    }

    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.t6
    public /* bridge */ /* synthetic */ Set removeAll(Object obj) {
        return super.removeAll(obj);
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.t6
    public /* bridge */ /* synthetic */ int size() {
        return super.size();
    }

    @Override // com.google.common.collect.b0
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.b0
    public Iterator<V> valueIterator() {
        return new l0(entryIterator(), 1);
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.b0, com.google.common.collect.t6
    public Collection<V> values() {
        return super.values();
    }

    public static <K, V> LinkedHashMultimap<K, V> create(int i9, int i10) {
        return new LinkedHashMultimap<>(u6.l(i9), u6.l(i10));
    }

    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap
    public Set<V> createCollection() {
        return CompactLinkedHashSet.createWithExpectedSize(this.valueSetCapacity);
    }

    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.t6
    public Set<Map.Entry<K, V>> entries() {
        return super.entries();
    }

    @Override // com.google.common.collect.b0, com.google.common.collect.t6
    public /* bridge */ /* synthetic */ boolean putAll(Object obj, Iterable iterable) {
        return super.putAll(obj, iterable);
    }

    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.t6
    public Set<V> replaceValues(K k3, Iterable<? extends V> iterable) {
        return super.replaceValues((Object) k3, (Iterable) iterable);
    }

    public static <K, V> LinkedHashMultimap<K, V> create(t6 t6Var) {
        LinkedHashMultimap<K, V> linkedHashMultimapCreate = create(t6Var.keySet().size(), 2);
        linkedHashMultimapCreate.putAll(t6Var);
        return linkedHashMultimapCreate;
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap
    public Collection<V> createCollection(K k3) {
        return new q4(this, k3, this.valueSetCapacity);
    }
}
