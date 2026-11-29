package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collector;

/* JADX INFO: loaded from: classes.dex */
public abstract class ImmutableBiMap<K, V> extends ImmutableMap<K, V> implements v0 {
    private static final long serialVersionUID = 912559;

    public static final class SerializedForm<K, V> extends ImmutableMap.SerializedForm<K, V> {
        private static final long serialVersionUID = 0;

        public SerializedForm(ImmutableBiMap<K, V> immutableBiMap) {
            super(immutableBiMap);
        }

        @Override // com.google.common.collect.ImmutableMap.SerializedForm
        public t2 makeBuilder(int i9) {
            return new t2(i9);
        }
    }

    public static <K, V> t2 builder() {
        return new t2(4);
    }

    public static <K, V> t2 builderWithExpectedSize(int i9) {
        u6.o(i9, "expectedSize");
        return new t2(i9);
    }

    public static <K, V> ImmutableBiMap<K, V> copyOf(Map<? extends K, ? extends V> map) {
        if (map instanceof ImmutableBiMap) {
            ImmutableBiMap<K, V> immutableBiMap = (ImmutableBiMap) map;
            if (!immutableBiMap.isPartialView()) {
                return immutableBiMap;
            }
        }
        return copyOf((Iterable) map.entrySet());
    }

    public static <K, V> ImmutableBiMap<K, V> of() {
        return RegularImmutableBiMap.EMPTY;
    }

    @SafeVarargs
    public static <K, V> ImmutableBiMap<K, V> ofEntries(Map.Entry<? extends K, ? extends V>... entryArr) {
        return copyOf((Iterable) Arrays.asList(entryArr));
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <T, K, V> Collector<T, ?, ImmutableBiMap<K, V>> toImmutableBiMap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        int i9 = 0;
        Collector collector = h1.f6371a;
        function.getClass();
        function2.getClass();
        return Collector.of(new c1(11), new a1(function, function2, 6), new x0(i9), new y0(i9), new Collector.Characteristics[0]);
    }

    @Deprecated
    public static <T, K, V> Collector<T, ?, ImmutableMap<K, V>> toImmutableMap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.v0
    @Deprecated
    public final V forcePut(K k3, V v5) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.v0
    public abstract ImmutableBiMap<V, K> inverse();

    @Override // com.google.common.collect.ImmutableMap
    public Object writeReplace() {
        return new SerializedForm(this);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k3, V v5) {
        u6.n(k3, v5);
        return new RegularImmutableBiMap(new Object[]{k3, v5}, 1);
    }

    @Deprecated
    public static <T, K, V> Collector<T, ?, ImmutableMap<K, V>> toImmutableMap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2, BinaryOperator<V> binaryOperator) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableMap
    public final ImmutableSet<V> createValues() {
        throw new AssertionError("should never be called");
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k3, V v5, K k6, V v7) {
        u6.n(k3, v5);
        u6.n(k6, v7);
        return new RegularImmutableBiMap(new Object[]{k3, v5, k6, v7}, 2);
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public ImmutableSet<V> values() {
        return inverse().keySet();
    }

    public static <K, V> ImmutableBiMap<K, V> copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        t2 t2Var = new t2(iterable instanceof Collection ? ((Collection) iterable).size() : 4);
        t2Var.m(iterable);
        return t2Var.d();
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k3, V v5, K k6, V v7, K k10, V v10) {
        u6.n(k3, v5);
        u6.n(k6, v7);
        u6.n(k10, v10);
        return new RegularImmutableBiMap(new Object[]{k3, v5, k6, v7, k10, v10}, 3);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k3, V v5, K k6, V v7, K k10, V v10, K k11, V v11) {
        u6.n(k3, v5);
        u6.n(k6, v7);
        u6.n(k10, v10);
        u6.n(k11, v11);
        return new RegularImmutableBiMap(new Object[]{k3, v5, k6, v7, k10, v10, k11, v11}, 4);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k3, V v5, K k6, V v7, K k10, V v10, K k11, V v11, K k12, V v12) {
        u6.n(k3, v5);
        u6.n(k6, v7);
        u6.n(k10, v10);
        u6.n(k11, v11);
        u6.n(k12, v12);
        return new RegularImmutableBiMap(new Object[]{k3, v5, k6, v7, k10, v10, k11, v11, k12, v12}, 5);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k3, V v5, K k6, V v7, K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13) {
        u6.n(k3, v5);
        u6.n(k6, v7);
        u6.n(k10, v10);
        u6.n(k11, v11);
        u6.n(k12, v12);
        u6.n(k13, v13);
        return new RegularImmutableBiMap(new Object[]{k3, v5, k6, v7, k10, v10, k11, v11, k12, v12, k13, v13}, 6);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k3, V v5, K k6, V v7, K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14) {
        u6.n(k3, v5);
        u6.n(k6, v7);
        u6.n(k10, v10);
        u6.n(k11, v11);
        u6.n(k12, v12);
        u6.n(k13, v13);
        u6.n(k14, v14);
        return new RegularImmutableBiMap(new Object[]{k3, v5, k6, v7, k10, v10, k11, v11, k12, v12, k13, v13, k14, v14}, 7);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k3, V v5, K k6, V v7, K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14, K k15, V v15) {
        u6.n(k3, v5);
        u6.n(k6, v7);
        u6.n(k10, v10);
        u6.n(k11, v11);
        u6.n(k12, v12);
        u6.n(k13, v13);
        u6.n(k14, v14);
        u6.n(k15, v15);
        return new RegularImmutableBiMap(new Object[]{k3, v5, k6, v7, k10, v10, k11, v11, k12, v12, k13, v13, k14, v14, k15, v15}, 8);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k3, V v5, K k6, V v7, K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14, K k15, V v15, K k16, V v16) {
        u6.n(k3, v5);
        u6.n(k6, v7);
        u6.n(k10, v10);
        u6.n(k11, v11);
        u6.n(k12, v12);
        u6.n(k13, v13);
        u6.n(k14, v14);
        u6.n(k15, v15);
        u6.n(k16, v16);
        return new RegularImmutableBiMap(new Object[]{k3, v5, k6, v7, k10, v10, k11, v11, k12, v12, k13, v13, k14, v14, k15, v15, k16, v16}, 9);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k3, V v5, K k6, V v7, K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14, K k15, V v15, K k16, V v16, K k17, V v17) {
        u6.n(k3, v5);
        u6.n(k6, v7);
        u6.n(k10, v10);
        u6.n(k11, v11);
        u6.n(k12, v12);
        u6.n(k13, v13);
        u6.n(k14, v14);
        u6.n(k15, v15);
        u6.n(k16, v16);
        u6.n(k17, v17);
        return new RegularImmutableBiMap(new Object[]{k3, v5, k6, v7, k10, v10, k11, v11, k12, v12, k13, v13, k14, v14, k15, v15, k16, v16, k17, v17}, 10);
    }
}
