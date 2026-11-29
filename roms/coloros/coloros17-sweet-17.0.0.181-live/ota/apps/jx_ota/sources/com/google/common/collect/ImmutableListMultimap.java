package com.google.common.collect;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Field;
import java.util.Arrays;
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
public class ImmutableListMultimap<K, V> extends ImmutableMultimap<K, V> implements y4 {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public transient ImmutableListMultimap f6199f;

    public ImmutableListMultimap(ImmutableMap<K, ImmutableList<V>> immutableMap, int i9) {
        super(immutableMap, i9);
    }

    public static <K, V> b3 builder() {
        return new b3();
    }

    public static <K, V> b3 builderWithExpectedKeys(int i9) {
        u6.o(i9, "expectedKeys");
        return new b3(i9);
    }

    public static <K, V> ImmutableListMultimap<K, V> copyOf(t6 t6Var) {
        if (t6Var.isEmpty()) {
            return of();
        }
        if (t6Var instanceof ImmutableListMultimap) {
            ImmutableListMultimap<K, V> immutableListMultimap = (ImmutableListMultimap) t6Var;
            if (!immutableListMultimap.isPartialView()) {
                return immutableListMultimap;
            }
        }
        return fromMapEntries(t6Var.asMap().entrySet(), null);
    }

    public static <T, K, V> Collector<T, ?, ImmutableListMultimap<K, V>> flatteningToImmutableListMultimap(Function<? super T, ? extends K> function, Function<? super T, ? extends Stream<? extends V>> function2) {
        int i9 = 4;
        Collector collector = h1.f6371a;
        function.getClass();
        function2.getClass();
        b1 b1Var = new b1(function, 0);
        b1 b1Var2 = new b1(function2, 1);
        u6.o(8, "expectedKeys");
        te.a aVar = new te.a(5);
        u6.o(2, "expectedValuesPerKey");
        return Collectors.collectingAndThen(Collector.of(new c1(new u6(aVar), 0), new a1(b1Var, b1Var2, i9), new x0(10), new Collector.Characteristics[0]), new y0(i9));
    }

    public static <K, V> ImmutableListMultimap<K, V> fromMapBuilderEntries(Collection<? extends Map.Entry<K, x2>> collection, Comparator<? super V> comparator) {
        ImmutableList immutableListAsImmutableList;
        if (collection.isEmpty()) {
            return of();
        }
        e3 e3Var = new e3(collection.size());
        int size = 0;
        for (Map.Entry<K, x2> entry : collection) {
            K key = entry.getKey();
            a3 a3Var = (a3) entry.getValue();
            if (comparator == null) {
                immutableListAsImmutableList = a3Var.b();
            } else {
                a3Var.c = true;
                Arrays.sort(a3Var.f6518a, 0, a3Var.f6519b, comparator);
                immutableListAsImmutableList = ImmutableList.asImmutableList(a3Var.f6518a, a3Var.f6519b);
            }
            e3Var.g(key, immutableListAsImmutableList);
            size += immutableListAsImmutableList.size();
        }
        return new ImmutableListMultimap<>(e3Var.b(true), size);
    }

    public static <K, V> ImmutableListMultimap<K, V> fromMapEntries(Collection<? extends Map.Entry<? extends K, ? extends Collection<? extends V>>> collection, Comparator<? super V> comparator) {
        if (collection.isEmpty()) {
            return of();
        }
        e3 e3Var = new e3(collection.size());
        int size = 0;
        for (Map.Entry<? extends K, ? extends Collection<? extends V>> entry : collection) {
            K key = entry.getKey();
            Collection<? extends V> value = entry.getValue();
            ImmutableList immutableListCopyOf = comparator == null ? ImmutableList.copyOf((Collection) value) : ImmutableList.sortedCopyOf(comparator, value);
            if (!immutableListCopyOf.isEmpty()) {
                e3Var.g(key, immutableListCopyOf);
                size = immutableListCopyOf.size() + size;
            }
        }
        return new ImmutableListMultimap<>(e3Var.b(true), size);
    }

    public static <K, V> ImmutableListMultimap<K, V> of() {
        return EmptyImmutableListMultimap.INSTANCE;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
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
            a3 a3VarBuilder = ImmutableList.builder();
            for (int i13 = 0; i13 < i12; i13++) {
                Object object2 = objectInputStream.readObject();
                Objects.requireNonNull(object2);
                a3VarBuilder.d(object2);
            }
            e3VarBuilder.g(object, a3VarBuilder.b());
            i10 += i12;
        }
        try {
            l3.f6415a.q(this, e3VarBuilder.d());
            a0.d dVar = l3.f6416b;
            dVar.getClass();
            try {
                ((Field) dVar.f31a).set(this, Integer.valueOf(i10));
            } catch (IllegalAccessException e3) {
                throw new AssertionError(e3);
            }
        } catch (IllegalArgumentException e10) {
            throw ((InvalidObjectException) new InvalidObjectException(e10.getMessage()).initCause(e10));
        }
    }

    public static <T, K, V> Collector<T, ?, ImmutableListMultimap<K, V>> toImmutableListMultimap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        int i9 = 8;
        Collector collector = h1.f6371a;
        com.google.common.base.y.l(function, "keyFunction");
        com.google.common.base.y.l(function2, "valueFunction");
        return Collector.of(new c1(i9), new a1(function, function2, 2), new x0(i9), new y0(11), new Collector.Characteristics[0]);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        u6.o0(this, objectOutputStream);
    }

    public static <K, V> ImmutableListMultimap<K, V> of(K k3, V v5) {
        b3 b3VarBuilder = builder();
        b3VarBuilder.g(k3, v5);
        return b3VarBuilder.f();
    }

    @Override // com.google.common.collect.ImmutableMultimap
    public ImmutableListMultimap<V, K> inverse() {
        ImmutableListMultimap<V, K> immutableListMultimap = this.f6199f;
        if (immutableListMultimap != null) {
            return immutableListMultimap;
        }
        b3 b3VarBuilder = builder();
        h9 it = entries().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            b3VarBuilder.g(entry.getValue(), entry.getKey());
        }
        ImmutableListMultimap<V, K> immutableListMultimapF = b3VarBuilder.f();
        immutableListMultimapF.f6199f = this;
        this.f6199f = immutableListMultimapF;
        return immutableListMultimapF;
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.t6
    public ImmutableList<V> get(K k3) {
        ImmutableList<V> immutableList = (ImmutableList) this.map.get(k3);
        return immutableList == null ? ImmutableList.of() : immutableList;
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.t6
    @Deprecated
    public final ImmutableList<V> removeAll(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.t6
    @Deprecated
    public final ImmutableList<V> replaceValues(K k3, Iterable<? extends V> iterable) {
        throw new UnsupportedOperationException();
    }

    public static <K, V> ImmutableListMultimap<K, V> of(K k3, V v5, K k6, V v7) {
        b3 b3VarBuilder = builder();
        b3VarBuilder.g(k3, v5);
        b3VarBuilder.g(k6, v7);
        return b3VarBuilder.f();
    }

    public static <K, V> ImmutableListMultimap<K, V> copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        b3 b3Var = new b3();
        Iterator<? extends Map.Entry<? extends K, ? extends V>> it = iterable.iterator();
        while (it.hasNext()) {
            b3Var.e(it.next());
        }
        return b3Var.f();
    }

    public static <K, V> ImmutableListMultimap<K, V> of(K k3, V v5, K k6, V v7, K k10, V v10) {
        b3 b3VarBuilder = builder();
        b3VarBuilder.g(k3, v5);
        b3VarBuilder.g(k6, v7);
        b3VarBuilder.g(k10, v10);
        return b3VarBuilder.f();
    }

    public static <K, V> ImmutableListMultimap<K, V> of(K k3, V v5, K k6, V v7, K k10, V v10, K k11, V v11) {
        b3 b3VarBuilder = builder();
        b3VarBuilder.g(k3, v5);
        b3VarBuilder.g(k6, v7);
        b3VarBuilder.g(k10, v10);
        b3VarBuilder.g(k11, v11);
        return b3VarBuilder.f();
    }

    public static <K, V> ImmutableListMultimap<K, V> of(K k3, V v5, K k6, V v7, K k10, V v10, K k11, V v11, K k12, V v12) {
        b3 b3VarBuilder = builder();
        b3VarBuilder.g(k3, v5);
        b3VarBuilder.g(k6, v7);
        b3VarBuilder.g(k10, v10);
        b3VarBuilder.g(k11, v11);
        b3VarBuilder.g(k12, v12);
        return b3VarBuilder.f();
    }
}
