package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.function.Function;
import java.util.stream.Collector;

/* JADX INFO: loaded from: classes.dex */
public class ImmutableRangeMap<K extends Comparable<?>, V> implements l7, Serializable {
    public static final ImmutableRangeMap c = new ImmutableRangeMap(ImmutableList.of(), ImmutableList.of());
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient ImmutableList f6204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final transient ImmutableList f6205b;

    public static final class SerializedForm<K extends Comparable<?>, V> implements Serializable {
        private static final long serialVersionUID = 0;
        private final ImmutableMap<Range<K>, V> mapOfRanges;

        public SerializedForm(ImmutableMap<Range<K>, V> immutableMap) {
            this.mapOfRanges = immutableMap;
        }

        public Object createRangeMap() {
            q3 q3Var = new q3();
            h9 it = this.mapOfRanges.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                q3Var.b((Range) entry.getKey(), entry.getValue());
            }
            return q3Var.a();
        }

        public Object readResolve() {
            return this.mapOfRanges.isEmpty() ? ImmutableRangeMap.of() : createRangeMap();
        }
    }

    public ImmutableRangeMap(ImmutableList<Range<K>> immutableList, ImmutableList<V> immutableList2) {
        this.f6204a = immutableList;
        this.f6205b = immutableList2;
    }

    public static <K extends Comparable<?>, V> q3 builder() {
        return new q3();
    }

    public static <K extends Comparable<?>, V> ImmutableRangeMap<K, V> copyOf(l7 l7Var) {
        if (l7Var instanceof ImmutableRangeMap) {
            return (ImmutableRangeMap) l7Var;
        }
        Map mapAsMapOfRanges = l7Var.asMapOfRanges();
        int size = mapAsMapOfRanges.size();
        u6.o(size, "initialCapacity");
        Object[] objArrCopyOf = new Object[size];
        int size2 = mapAsMapOfRanges.size();
        u6.o(size2, "initialCapacity");
        Object[] objArrCopyOf2 = new Object[size2];
        int i9 = 0;
        int i10 = 0;
        for (Map.Entry entry : mapAsMapOfRanges.entrySet()) {
            Range range = (Range) entry.getKey();
            range.getClass();
            int i11 = i9 + 1;
            int iC = x2.c(objArrCopyOf.length, i11);
            if (iC > objArrCopyOf.length) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iC);
            }
            objArrCopyOf[i9] = range;
            Object value = entry.getValue();
            value.getClass();
            int i12 = i10 + 1;
            int iC2 = x2.c(objArrCopyOf2.length, i12);
            if (iC2 > objArrCopyOf2.length) {
                objArrCopyOf2 = Arrays.copyOf(objArrCopyOf2, iC2);
            }
            objArrCopyOf2[i10] = value;
            i10 = i12;
            i9 = i11;
        }
        return new ImmutableRangeMap<>(ImmutableList.asImmutableList(objArrCopyOf, i9), ImmutableList.asImmutableList(objArrCopyOf2, i10));
    }

    public static <K extends Comparable<?>, V> ImmutableRangeMap<K, V> of() {
        return c;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <T, K extends Comparable<? super K>, V> Collector<T, ?, ImmutableRangeMap<K, V>> toImmutableRangeMap(Function<? super T, Range<K>> function, Function<? super T, ? extends V> function2) {
        Collector collector = h1.f6371a;
        function.getClass();
        function2.getClass();
        return Collector.of(new c1(2), new a1(function, function2, 0), new x0(4), new y0(8), new Collector.Characteristics[0]);
    }

    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    public boolean equals(Object obj) {
        if (obj instanceof l7) {
            return asMapOfRanges().equals(((l7) obj).asMapOfRanges());
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public V get(K k3) {
        p3 p3Var = new p3(2);
        Cut cutBelowValue = Cut.belowValue(k3);
        SortedLists$KeyPresentBehavior sortedLists$KeyPresentBehavior = SortedLists$KeyPresentBehavior.ANY_PRESENT;
        SortedLists$KeyAbsentBehavior sortedLists$KeyAbsentBehavior = SortedLists$KeyAbsentBehavior.NEXT_LOWER;
        ImmutableList immutableList = this.f6204a;
        int iJ = u6.j(immutableList, p3Var, cutBelowValue, sortedLists$KeyPresentBehavior, sortedLists$KeyAbsentBehavior);
        if (iJ != -1 && ((Range) immutableList.get(iJ)).contains(k3)) {
            return (V) this.f6205b.get(iJ);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Map.Entry<Range<K>, V> getEntry(K k3) {
        p3 p3Var = new p3(2);
        Cut cutBelowValue = Cut.belowValue(k3);
        SortedLists$KeyPresentBehavior sortedLists$KeyPresentBehavior = SortedLists$KeyPresentBehavior.ANY_PRESENT;
        SortedLists$KeyAbsentBehavior sortedLists$KeyAbsentBehavior = SortedLists$KeyAbsentBehavior.NEXT_LOWER;
        ImmutableList immutableList = this.f6204a;
        int iJ = u6.j(immutableList, p3Var, cutBelowValue, sortedLists$KeyPresentBehavior, sortedLists$KeyAbsentBehavior);
        if (iJ == -1) {
            return null;
        }
        Range range = (Range) immutableList.get(iJ);
        if (range.contains(k3)) {
            return new AbstractMap.SimpleImmutableEntry(range, this.f6205b.get(iJ));
        }
        return null;
    }

    public int hashCode() {
        return asMapOfRanges().hashCode();
    }

    @Deprecated
    public final void put(Range<K> range, V v5) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public final void putAll(l7 l7Var) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public final void putCoalescing(Range<K> range, V v5) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public final void remove(Range<K> range) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Range<K> span() {
        ImmutableList immutableList = this.f6204a;
        if (immutableList.isEmpty()) {
            throw new NoSuchElementException();
        }
        return Range.create(((Range) immutableList.get(0)).lowerBound, ((Range) immutableList.get(immutableList.size() - 1)).upperBound);
    }

    public String toString() {
        return asMapOfRanges().toString();
    }

    public Object writeReplace() {
        return new SerializedForm(asMapOfRanges());
    }

    public static <K extends Comparable<?>, V> ImmutableRangeMap<K, V> of(Range<K> range, V v5) {
        return new ImmutableRangeMap<>(ImmutableList.of(range), ImmutableList.of(v5));
    }

    @Override // 
    /* JADX INFO: renamed from: asDescendingMapOfRanges, reason: merged with bridge method [inline-methods] */
    public ImmutableMap<Range<K>, V> mo10asDescendingMapOfRanges() {
        ImmutableList immutableList = this.f6204a;
        return immutableList.isEmpty() ? ImmutableMap.of() : new ImmutableSortedMap(new RegularImmutableSortedSet(immutableList.reverse(), Range.rangeLexOrdering().reverse()), this.f6205b.reverse());
    }

    @Override // com.google.common.collect.l7
    public ImmutableMap<Range<K>, V> asMapOfRanges() {
        ImmutableList immutableList = this.f6204a;
        return immutableList.isEmpty() ? ImmutableMap.of() : new ImmutableSortedMap(new RegularImmutableSortedSet(immutableList, Range.rangeLexOrdering()), this.f6205b);
    }

    @Override // 
    /* JADX INFO: renamed from: subRangeMap */
    public ImmutableRangeMap<K, V> mo11subRangeMap(final Range<K> range) {
        range.getClass();
        if (range.isEmpty()) {
            return of();
        }
        ImmutableList immutableList = this.f6204a;
        if (immutableList.isEmpty() || range.encloses(span())) {
            return this;
        }
        p3 p3Var = new p3(0);
        Comparable comparable = range.lowerBound;
        SortedLists$KeyPresentBehavior sortedLists$KeyPresentBehavior = SortedLists$KeyPresentBehavior.FIRST_AFTER;
        SortedLists$KeyAbsentBehavior sortedLists$KeyAbsentBehavior = SortedLists$KeyAbsentBehavior.NEXT_HIGHER;
        final int iJ = u6.j(immutableList, p3Var, comparable, sortedLists$KeyPresentBehavior, sortedLists$KeyAbsentBehavior);
        int iJ2 = u6.j(immutableList, new p3(1), range.upperBound, SortedLists$KeyPresentBehavior.ANY_PRESENT, sortedLists$KeyAbsentBehavior);
        if (iJ >= iJ2) {
            return of();
        }
        final int i9 = iJ2 - iJ;
        return (ImmutableRangeMap<K, V>) new ImmutableRangeMap<K, V>(this, new ImmutableList<Range<K>>(this) { // from class: com.google.common.collect.ImmutableRangeMap.1
            final /* synthetic */ ImmutableRangeMap this$0;

            {
                this.this$0 = this;
            }

            @Override // com.google.common.collect.ImmutableCollection
            public boolean isPartialView() {
                return true;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return i9;
            }

            @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
            public Object writeReplace() {
                return super.writeReplace();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.List
            public Range<K> get(int i10) {
                com.google.common.base.y.k(i10, i9);
                return (i10 == 0 || i10 == i9 + (-1)) ? ((Range) this.this$0.f6204a.get(i10 + iJ)).intersection(range) : (Range) this.this$0.f6204a.get(i10 + iJ);
            }
        }, this.f6205b.subList(iJ, iJ2)) { // from class: com.google.common.collect.ImmutableRangeMap.2
            final /* synthetic */ ImmutableRangeMap this$0;

            {
                this.this$0 = this;
            }

            @Override // com.google.common.collect.ImmutableRangeMap
            /* JADX INFO: renamed from: asDescendingMapOfRanges */
            public /* bridge */ /* synthetic */ Map mo10asDescendingMapOfRanges() {
                return super.mo10asDescendingMapOfRanges();
            }

            @Override // com.google.common.collect.ImmutableRangeMap, com.google.common.collect.l7
            public /* bridge */ /* synthetic */ Map asMapOfRanges() {
                return super.asMapOfRanges();
            }

            @Override // com.google.common.collect.ImmutableRangeMap
            public Object writeReplace() {
                return super.writeReplace();
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // com.google.common.collect.ImmutableRangeMap
            /* JADX INFO: renamed from: subRangeMap, reason: merged with bridge method [inline-methods] */
            public ImmutableRangeMap<K, V> mo11subRangeMap(Range<K> range2) {
                return range.isConnected(range2) ? this.mo11subRangeMap((Range) range2.intersection(range)) : ImmutableRangeMap.of();
            }
        };
    }
}
