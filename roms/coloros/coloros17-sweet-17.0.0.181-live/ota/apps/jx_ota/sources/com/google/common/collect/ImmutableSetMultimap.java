package com.google.common.collect;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Field;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes.dex */
public class ImmutableSetMultimap<K, V> extends ImmutableMultimap<K, V> implements s7 {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient ImmutableSet f6210f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public transient ImmutableSetMultimap f6211g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public transient ImmutableSet f6212h;

    public static final class EntrySet<K, V> extends ImmutableSet<Map.Entry<K, V>> {
        public final transient ImmutableSetMultimap c;

        public EntrySet(ImmutableSetMultimap<K, V> immutableSetMultimap) {
            this.c = immutableSetMultimap;
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return this.c.containsEntry(entry.getKey(), entry.getValue());
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.c.size();
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return super.writeReplace();
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        public h9 iterator() {
            return this.c.entryIterator();
        }
    }

    public ImmutableSetMultimap(ImmutableMap<K, ImmutableSet<V>> immutableMap, int i9, Comparator<? super V> comparator) {
        super(immutableMap, i9);
        this.f6210f = comparator == null ? ImmutableSet.of() : ImmutableSortedSet.emptySet(comparator);
    }

    public static <K, V> v3 builder() {
        return new v3();
    }

    public static <K, V> v3 builderWithExpectedKeys(int i9) {
        u6.o(i9, "expectedKeys");
        return new v3(i9);
    }

    public static <K, V> ImmutableSetMultimap<K, V> copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        v3 v3Var = new v3();
        Iterator<? extends Map.Entry<? extends K, ? extends V>> it = iterable.iterator();
        while (it.hasNext()) {
            v3Var.e(it.next());
        }
        return v3Var.f();
    }

    public static <T, K, V> Collector<T, ?, ImmutableSetMultimap<K, V>> flatteningToImmutableSetMultimap(Function<? super T, ? extends K> function, Function<? super T, ? extends Stream<? extends V>> function2) {
        Collector collector = h1.f6371a;
        function.getClass();
        function2.getClass();
        b1 b1Var = new b1(function, 2);
        b1 b1Var2 = new b1(function2, 3);
        u6.o(8, "expectedKeys");
        te.a aVar = new te.a(5);
        u6.o(2, "expectedValuesPerKey");
        return Collectors.collectingAndThen(Collector.of(new c1(new u6(aVar), 1), new a1(b1Var, b1Var2, 4), new x0(10), new Collector.Characteristics[0]), new y0(6));
    }

    public static <K, V> ImmutableSetMultimap<K, V> fromMapBuilderEntries(Collection<? extends Map.Entry<K, x2>> collection, Comparator<? super V> comparator) {
        if (collection.isEmpty()) {
            return of();
        }
        e3 e3Var = new e3(collection.size());
        int size = 0;
        for (Map.Entry<K, x2> entry : collection) {
            K key = entry.getKey();
            ImmutableSet immutableSetH = ((u3) entry.getValue()).b();
            AbstractCollection abstractCollectionCopyOf = comparator == null ? ImmutableSet.copyOf((Collection) immutableSetH) : ImmutableSortedSet.copyOf((Comparator) comparator, (Collection) immutableSetH);
            if (!abstractCollectionCopyOf.isEmpty()) {
                e3Var.g(key, abstractCollectionCopyOf);
                size = abstractCollectionCopyOf.size() + size;
            }
        }
        return new ImmutableSetMultimap<>(e3Var.b(true), size, comparator);
    }

    public static <K, V> ImmutableSetMultimap<K, V> fromMapEntries(Collection<? extends Map.Entry<? extends K, ? extends Collection<? extends V>>> collection, Comparator<? super V> comparator) {
        if (collection.isEmpty()) {
            return of();
        }
        e3 e3Var = new e3(collection.size());
        int size = 0;
        for (Map.Entry<? extends K, ? extends Collection<? extends V>> entry : collection) {
            K key = entry.getKey();
            Collection<? extends V> value = entry.getValue();
            AbstractCollection abstractCollectionCopyOf = comparator == null ? ImmutableSet.copyOf((Collection) value) : ImmutableSortedSet.copyOf((Comparator) comparator, (Collection) value);
            if (!abstractCollectionCopyOf.isEmpty()) {
                e3Var.g(key, abstractCollectionCopyOf);
                size = abstractCollectionCopyOf.size() + size;
            }
        }
        return new ImmutableSetMultimap<>(e3Var.b(true), size, comparator);
    }

    public static <K, V> ImmutableSetMultimap<K, V> of() {
        return EmptyImmutableSetMultimap.INSTANCE;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        Comparator comparator = (Comparator) objectInputStream.readObject();
        int i9 = objectInputStream.readInt();
        if (i9 < 0) {
            throw new InvalidObjectException(androidx.view.e.f(i9, "Invalid key count "));
        }
        e3 e3VarBuilder = ImmutableMap.builder();
        int i10 = 0;
        for (int i11 = 0; i11 < i9; i11++) {
            Object object = objectInputStream.readObject();
            Objects.requireNonNull(object);
            int i12 = objectInputStream.readInt();
            if (i12 <= 0) {
                throw new InvalidObjectException(androidx.view.e.f(i12, "Invalid value count "));
            }
            u3 u3Var = comparator == null ? new u3(4) : new a4(comparator);
            for (int i13 = 0; i13 < i12; i13++) {
                Object object2 = objectInputStream.readObject();
                Objects.requireNonNull(object2);
                u3Var.a(object2);
            }
            ImmutableSet immutableSetH = u3Var.b();
            if (immutableSetH.size() != i12) {
                throw new InvalidObjectException("Duplicate key-value pairs exist for key " + object);
            }
            e3VarBuilder.g(object, immutableSetH);
            i10 += i12;
        }
        try {
            l3.f6415a.q(this, e3VarBuilder.d());
            a0.d dVar = l3.f6416b;
            dVar.getClass();
            try {
                ((Field) dVar.f31a).set(this, Integer.valueOf(i10));
                w3.f6520a.q(this, comparator == null ? ImmutableSet.of() : ImmutableSortedSet.emptySet(comparator));
            } catch (IllegalAccessException e3) {
                throw new AssertionError(e3);
            }
        } catch (IllegalArgumentException e10) {
            throw ((InvalidObjectException) new InvalidObjectException(e10.getMessage()).initCause(e10));
        }
    }

    public static <T, K, V> Collector<T, ?, ImmutableSetMultimap<K, V>> toImmutableSetMultimap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        int i9 = 9;
        Collector collector = h1.f6371a;
        com.google.common.base.y.l(function, "keyFunction");
        com.google.common.base.y.l(function2, "valueFunction");
        return Collector.of(new c1(i9), new a1(function, function2, 3), new x0(i9), new y0(12), new Collector.Characteristics[0]);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(valueComparator());
        u6.o0(this, objectOutputStream);
    }

    public Comparator<? super V> valueComparator() {
        ImmutableSet immutableSet = this.f6210f;
        if (immutableSet instanceof ImmutableSortedSet) {
            return ((ImmutableSortedSet) immutableSet).comparator();
        }
        return null;
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K k3, V v5) {
        v3 v3VarBuilder = builder();
        v3VarBuilder.g(k3, v5);
        return v3VarBuilder.f();
    }

    @Override // com.google.common.collect.ImmutableMultimap
    public ImmutableSetMultimap<V, K> inverse() {
        ImmutableSetMultimap<V, K> immutableSetMultimap = this.f6211g;
        if (immutableSetMultimap != null) {
            return immutableSetMultimap;
        }
        v3 v3VarBuilder = builder();
        h9 it = entries().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            v3VarBuilder.g(entry.getValue(), entry.getKey());
        }
        ImmutableSetMultimap<V, K> immutableSetMultimapF = v3VarBuilder.f();
        immutableSetMultimapF.f6211g = this;
        this.f6211g = immutableSetMultimapF;
        return immutableSetMultimapF;
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.t6
    public ImmutableSet<Map.Entry<K, V>> entries() {
        ImmutableSet<Map.Entry<K, V>> immutableSet = this.f6212h;
        if (immutableSet != null) {
            return immutableSet;
        }
        EntrySet entrySet = new EntrySet(this);
        this.f6212h = entrySet;
        return entrySet;
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.t6
    public ImmutableSet<V> get(K k3) {
        return (ImmutableSet) com.google.common.base.y.w((ImmutableSet) this.map.get(k3), this.f6210f);
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.t6
    @Deprecated
    public final ImmutableSet<V> removeAll(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.t6
    @Deprecated
    public final ImmutableSet<V> replaceValues(K k3, Iterable<? extends V> iterable) {
        throw new UnsupportedOperationException();
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K k3, V v5, K k6, V v7) {
        v3 v3VarBuilder = builder();
        v3VarBuilder.g(k3, v5);
        v3VarBuilder.g(k6, v7);
        return v3VarBuilder.f();
    }

    public static <K, V> ImmutableSetMultimap<K, V> copyOf(t6 t6Var) {
        t6Var.getClass();
        if (t6Var.isEmpty()) {
            return of();
        }
        if (t6Var instanceof ImmutableSetMultimap) {
            ImmutableSetMultimap<K, V> immutableSetMultimap = (ImmutableSetMultimap) t6Var;
            if (!immutableSetMultimap.isPartialView()) {
                return immutableSetMultimap;
            }
        }
        return fromMapEntries(t6Var.asMap().entrySet(), null);
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K k3, V v5, K k6, V v7, K k10, V v10) {
        v3 v3VarBuilder = builder();
        v3VarBuilder.g(k3, v5);
        v3VarBuilder.g(k6, v7);
        v3VarBuilder.g(k10, v10);
        return v3VarBuilder.f();
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K k3, V v5, K k6, V v7, K k10, V v10, K k11, V v11) {
        v3 v3VarBuilder = builder();
        v3VarBuilder.g(k3, v5);
        v3VarBuilder.g(k6, v7);
        v3VarBuilder.g(k10, v10);
        v3VarBuilder.g(k11, v11);
        return v3VarBuilder.f();
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K k3, V v5, K k6, V v7, K k10, V v10, K k11, V v11, K k12, V v12) {
        v3 v3VarBuilder = builder();
        v3VarBuilder.g(k3, v5);
        v3VarBuilder.g(k6, v7);
        v3VarBuilder.g(k10, v10);
        v3VarBuilder.g(k11, v11);
        v3VarBuilder.g(k12, v12);
        return v3VarBuilder.f();
    }
}
