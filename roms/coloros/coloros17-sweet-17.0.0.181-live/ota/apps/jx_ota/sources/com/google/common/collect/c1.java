package com.google.common.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c1 implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6289a;

    public /* synthetic */ c1(int i9) {
        this.f6289a = i9;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f6289a) {
            case 0:
                final CompactLinkedHashMap compactLinkedHashMapCreateWithExpectedSize = CompactLinkedHashMap.createWithExpectedSize(8);
                final MultimapBuilder$ArrayListSupplier multimapBuilder$ArrayListSupplier = new MultimapBuilder$ArrayListSupplier(2);
                return new AbstractListMultimap<K, V>(compactLinkedHashMapCreateWithExpectedSize, multimapBuilder$ArrayListSupplier) { // from class: com.google.common.collect.Multimaps$CustomListMultimap
                    private static final long serialVersionUID = 0;
                    transient com.google.common.base.e0 factory;

                    {
                        multimapBuilder$ArrayListSupplier.getClass();
                        this.factory = multimapBuilder$ArrayListSupplier;
                    }

                    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
                        objectInputStream.defaultReadObject();
                        Object object = objectInputStream.readObject();
                        Objects.requireNonNull(object);
                        this.factory = (com.google.common.base.e0) object;
                        Object object2 = objectInputStream.readObject();
                        Objects.requireNonNull(object2);
                        setMap((Map) object2);
                    }

                    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
                        objectOutputStream.defaultWriteObject();
                        objectOutputStream.writeObject(this.factory);
                        objectOutputStream.writeObject(backingMap());
                    }

                    @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.b0
                    public Map<K, Collection<V>> createAsMap() {
                        return createMaybeNavigableAsMap();
                    }

                    @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.b0
                    public Set<K> createKeySet() {
                        return createMaybeNavigableKeySet();
                    }

                    @Override // com.google.common.collect.AbstractListMultimap, com.google.common.collect.AbstractMapBasedMultimap
                    public List<V> createCollection() {
                        return (List) this.factory.get();
                    }
                };
            case 1:
                final CompactLinkedHashMap compactLinkedHashMapCreateWithExpectedSize2 = CompactLinkedHashMap.createWithExpectedSize(8);
                final MultimapBuilder$LinkedHashSetSupplier multimapBuilder$LinkedHashSetSupplier = new MultimapBuilder$LinkedHashSetSupplier(2);
                return new AbstractSetMultimap<K, V>(compactLinkedHashMapCreateWithExpectedSize2, multimapBuilder$LinkedHashSetSupplier) { // from class: com.google.common.collect.Multimaps$CustomSetMultimap
                    private static final long serialVersionUID = 0;
                    transient com.google.common.base.e0 factory;

                    {
                        multimapBuilder$LinkedHashSetSupplier.getClass();
                        this.factory = multimapBuilder$LinkedHashSetSupplier;
                    }

                    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
                        objectInputStream.defaultReadObject();
                        Object object = objectInputStream.readObject();
                        Objects.requireNonNull(object);
                        this.factory = (com.google.common.base.e0) object;
                        Object object2 = objectInputStream.readObject();
                        Objects.requireNonNull(object2);
                        setMap((Map) object2);
                    }

                    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
                        objectOutputStream.defaultWriteObject();
                        objectOutputStream.writeObject(this.factory);
                        objectOutputStream.writeObject(backingMap());
                    }

                    @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.b0
                    public Map<K, Collection<V>> createAsMap() {
                        return createMaybeNavigableAsMap();
                    }

                    @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.b0
                    public Set<K> createKeySet() {
                        return createMaybeNavigableKeySet();
                    }

                    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap
                    public <E> Collection<E> unmodifiableCollectionSubclass(Collection<E> collection) {
                        if (collection instanceof NavigableSet) {
                            return u6.m0((NavigableSet) collection);
                        }
                        return collection instanceof SortedSet ? Collections.unmodifiableSortedSet((SortedSet) collection) : Collections.unmodifiableSet((Set) collection);
                    }

                    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap
                    public Collection<V> wrapCollection(K k3, Collection<V> collection) {
                        if (collection instanceof NavigableSet) {
                            return new t(this, k3, (NavigableSet) collection, null);
                        }
                        return collection instanceof SortedSet ? new v(this, k3, (SortedSet) collection, null) : new u(this, k3, (Set) collection);
                    }

                    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap
                    public Set<V> createCollection() {
                        return (Set) this.factory.get();
                    }
                };
            case 2:
                return ImmutableRangeMap.builder();
            case 3:
                return ImmutableList.builder();
            case 4:
                return ImmutableSet.builder();
            case 5:
                return ImmutableRangeSet.builder();
            case 6:
                return LinkedHashMultiset.create();
            case 7:
                return new e3(4);
            case 8:
                return ImmutableListMultimap.builder();
            case 9:
                return ImmutableSetMultimap.builder();
            case 10:
                return new LinkedHashMap();
            case 11:
                return new t2(4);
            case 12:
                return new r8();
            default:
                return new b4();
        }
    }

    public /* synthetic */ c1(u6 u6Var, int i9) {
        this.f6289a = i9;
    }
}
