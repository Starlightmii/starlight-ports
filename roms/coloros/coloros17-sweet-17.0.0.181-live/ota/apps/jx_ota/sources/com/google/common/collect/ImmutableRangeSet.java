package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.Comparable;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.SortedSet;
import java.util.stream.Collector;

/* JADX INFO: loaded from: classes.dex */
public final class ImmutableRangeSet<C extends Comparable> extends h0 implements Serializable {
    public static final ImmutableRangeSet d = new ImmutableRangeSet(ImmutableList.of());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ImmutableRangeSet f6206e = new ImmutableRangeSet(ImmutableList.of(Range.all()));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient ImmutableList f6207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final transient ImmutableRangeSet f6208b;
    public transient ImmutableRangeSet c;

    public final class AsSet extends ImmutableSortedSet<C> {
        public transient Integer c;
        private final w1 domain;

        public AsSet(w1 w1Var) {
            super(j7.natural());
            this.domain = w1Var;
        }

        private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("Use SerializedForm");
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (obj == null) {
                return false;
            }
            try {
                return ImmutableRangeSet.this.contains((Comparable) obj);
            } catch (ClassCastException unused) {
                return false;
            }
        }

        @Override // com.google.common.collect.ImmutableSortedSet
        public ImmutableSortedSet<C> createDescendingSet() {
            return new DescendingImmutableSortedSet(this);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.ImmutableSortedSet
        public int indexOf(Object obj) {
            if (!contains(obj)) {
                return -1;
            }
            Objects.requireNonNull(obj);
            Comparable comparable = (Comparable) obj;
            h9 it = ImmutableRangeSet.this.f6207a.iterator();
            long size = 0;
            while (it.hasNext()) {
                Range range = (Range) it.next();
                if (range.contains(comparable)) {
                    return e9.a.W(size + ((long) ContiguousSet.create(range, this.domain).indexOf(comparable)));
                }
                size += (long) ContiguousSet.create(range, this.domain).size();
            }
            throw new AssertionError("impossible");
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return ImmutableRangeSet.this.f6207a.isPartialView();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            Integer numValueOf = this.c;
            if (numValueOf == null) {
                h9 it = ImmutableRangeSet.this.f6207a.iterator();
                long size = 0;
                while (it.hasNext()) {
                    size += (long) ContiguousSet.create((Range) it.next(), this.domain).size();
                    if (size >= 2147483647L) {
                        break;
                    }
                }
                numValueOf = Integer.valueOf(e9.a.W(size));
                this.c = numValueOf;
            }
            return numValueOf.intValue();
        }

        public ImmutableSortedSet<C> subSet(Range<C> range) {
            return ImmutableRangeSet.this.m13subRangeSet((Range) range).asSet(this.domain);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return ImmutableRangeSet.this.f6207a.toString();
        }

        @Override // com.google.common.collect.ImmutableSortedSet, com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return new AsSetSerializedForm(ImmutableRangeSet.this.f6207a, this.domain);
        }

        @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
        public h9 descendingIterator() {
            return new s3(this);
        }

        @Override // com.google.common.collect.ImmutableSortedSet
        public ImmutableSortedSet<C> headSetImpl(C c, boolean z10) {
            return subSet(Range.upTo(c, BoundType.forBoolean(z10)));
        }

        @Override // com.google.common.collect.ImmutableSortedSet, com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        public h9 iterator() {
            return new r3(this);
        }

        @Override // com.google.common.collect.ImmutableSortedSet
        public ImmutableSortedSet<C> subSetImpl(C c, boolean z10, C c4, boolean z11) {
            return (z10 || z11 || Range.compareOrThrow(c, c4) != 0) ? subSet(Range.range(c, BoundType.forBoolean(z10), c4, BoundType.forBoolean(z11))) : ImmutableSortedSet.of();
        }

        @Override // com.google.common.collect.ImmutableSortedSet
        public ImmutableSortedSet<C> tailSetImpl(C c, boolean z10) {
            return subSet(Range.downTo(c, BoundType.forBoolean(z10)));
        }
    }

    public static final class AsSetSerializedForm<C extends Comparable> implements Serializable {
        private final w1 domain;
        private final ImmutableList<Range<C>> ranges;

        public AsSetSerializedForm(ImmutableList<Range<C>> immutableList, w1 w1Var) {
            this.ranges = immutableList;
            this.domain = w1Var;
        }

        public Object readResolve() {
            return new ImmutableRangeSet(this.ranges).asSet(this.domain);
        }
    }

    public static final class ComplementRanges<C extends Comparable> extends ImmutableList<Range<C>> {
        private final boolean positiveBoundedAbove;
        private final boolean positiveBoundedBelow;
        private final ImmutableList<Range<C>> ranges;
        private final int size;

        /* JADX WARN: Multi-variable type inference failed */
        public ComplementRanges(ImmutableList<Range<C>> immutableList) {
            Object next;
            Object objLast;
            this.ranges = immutableList;
            boolean zHasLowerBound = ((Range) immutableList.get(0)).hasLowerBound();
            this.positiveBoundedBelow = zHasLowerBound;
            if (immutableList != 0) {
                if (immutableList.isEmpty()) {
                    throw new NoSuchElementException();
                }
                objLast = immutableList.get(immutableList.size() - 1);
            } else if (immutableList instanceof SortedSet) {
                objLast = ((SortedSet) immutableList).last();
            } else {
                Iterator it = immutableList.iterator();
                do {
                    next = it.next();
                } while (it.hasNext());
                objLast = next;
            }
            boolean zHasUpperBound = ((Range) objLast).hasUpperBound();
            this.positiveBoundedAbove = zHasUpperBound;
            int size = immutableList.size();
            size = zHasLowerBound ? size : size - 1;
            this.size = zHasUpperBound ? size + 1 : size;
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.size;
        }

        @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return super.writeReplace();
        }

        @Override // java.util.List
        public Range<C> get(int i9) {
            Cut<C> cutBelowAll;
            com.google.common.base.y.k(i9, this.size);
            if (this.positiveBoundedBelow) {
                cutBelowAll = i9 == 0 ? Cut.belowAll() : this.ranges.get(i9 - 1).upperBound;
            } else {
                cutBelowAll = this.ranges.get(i9).upperBound;
            }
            return Range.create(cutBelowAll, (this.positiveBoundedAbove && i9 == this.size + (-1)) ? Cut.aboveAll() : this.ranges.get(i9 + (!this.positiveBoundedBelow ? 1 : 0)).lowerBound);
        }
    }

    public static final class SerializedForm<C extends Comparable> implements Serializable {
        private final ImmutableList<Range<C>> ranges;

        public SerializedForm(ImmutableList<Range<C>> immutableList) {
            this.ranges = immutableList;
        }

        public Object readResolve() {
            if (this.ranges.isEmpty()) {
                return ImmutableRangeSet.of();
            }
            return this.ranges.equals(ImmutableList.of(Range.all())) ? ImmutableRangeSet.all() : new ImmutableRangeSet(this.ranges);
        }
    }

    public ImmutableRangeSet(ImmutableList<Range<C>> immutableList) {
        this(immutableList, null);
    }

    public static <C extends Comparable> ImmutableRangeSet<C> all() {
        return f6206e;
    }

    public static <C extends Comparable<?>> t3 builder() {
        return new t3();
    }

    public static <C extends Comparable<?>> ImmutableRangeSet<C> copyOf(Iterable<Range<C>> iterable) {
        t3 t3Var = new t3();
        for (Range<C> range : iterable) {
            com.google.common.base.y.i(!range.isEmpty(), "range must not be empty, but was %s", range);
            t3Var.f6497a.add(range);
        }
        return t3Var.a();
    }

    public static <C extends Comparable> ImmutableRangeSet<C> of() {
        return d;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <E extends Comparable<? super E>> Collector<Range<E>, ?, ImmutableRangeSet<E>> toImmutableRangeSet() {
        return h1.c;
    }

    public static <C extends Comparable<?>> ImmutableRangeSet<C> unionOf(Iterable<Range<C>> iterable) {
        return copyOf(TreeRangeSet.create(iterable));
    }

    @Deprecated
    public void add(Range<C> range) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public void addAll(m7 m7Var) {
        throw new UnsupportedOperationException();
    }

    public ImmutableSortedSet<C> asSet(w1 w1Var) {
        w1Var.getClass();
        if (isEmpty()) {
            return ImmutableSortedSet.of();
        }
        Range<C> rangeCanonical = span().canonical(w1Var);
        if (!rangeCanonical.hasLowerBound()) {
            throw new IllegalArgumentException("Neither the DiscreteDomain nor this range set are bounded below");
        }
        if (!rangeCanonical.hasUpperBound()) {
            try {
                w1Var.maxValue();
            } catch (NoSuchElementException unused) {
                throw new IllegalArgumentException("Neither the DiscreteDomain nor this range set are bounded above");
            }
        }
        return new AsSet(w1Var);
    }

    public void clear() {
        remove(Range.all());
    }

    public boolean contains(Comparable comparable) {
        return rangeContaining(comparable) != null;
    }

    public ImmutableRangeSet<C> difference(m7 m7Var) {
        TreeRangeSet treeRangeSetCreate = TreeRangeSet.create(this);
        treeRangeSetCreate.removeAll(m7Var);
        return copyOf(treeRangeSetCreate);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.m7
    public boolean encloses(Range<C> range) {
        int iK = u6.k(this.f6207a, new p3(2), range.lowerBound, j7.natural(), SortedLists$KeyPresentBehavior.ANY_PRESENT, SortedLists$KeyAbsentBehavior.NEXT_LOWER);
        return iK != -1 && ((Range) this.f6207a.get(iK)).encloses(range);
    }

    public boolean enclosesAll(m7 m7Var) {
        return enclosesAll(m7Var.asRanges());
    }

    @Override // com.google.common.collect.h0
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    public ImmutableRangeSet<C> intersection(m7 m7Var) {
        TreeRangeSet treeRangeSetCreate = TreeRangeSet.create(this);
        treeRangeSetCreate.removeAll(m7Var.complement());
        return copyOf(treeRangeSetCreate);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean intersects(Range<C> range) {
        int iK = u6.k(this.f6207a, new p3(2), range.lowerBound, j7.natural(), SortedLists$KeyPresentBehavior.ANY_PRESENT, SortedLists$KeyAbsentBehavior.NEXT_HIGHER);
        ImmutableList immutableList = this.f6207a;
        if (iK < immutableList.size() && ((Range) immutableList.get(iK)).isConnected(range) && !((Range) immutableList.get(iK)).intersection(range).isEmpty()) {
            return true;
        }
        if (iK > 0) {
            int i9 = iK - 1;
            if (((Range) immutableList.get(i9)).isConnected(range) && !((Range) immutableList.get(i9)).intersection(range).isEmpty()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.common.collect.m7
    public boolean isEmpty() {
        return this.f6207a.isEmpty();
    }

    public boolean isPartialView() {
        return this.f6207a.isPartialView();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Range<C> rangeContaining(C c) {
        int iK = u6.k(this.f6207a, new p3(2), Cut.belowValue(c), j7.natural(), SortedLists$KeyPresentBehavior.ANY_PRESENT, SortedLists$KeyAbsentBehavior.NEXT_LOWER);
        if (iK == -1) {
            return null;
        }
        Range<C> range = (Range) this.f6207a.get(iK);
        if (range.contains(c)) {
            return range;
        }
        return null;
    }

    @Deprecated
    public void remove(Range<C> range) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.m7
    @Deprecated
    public void removeAll(m7 m7Var) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Range<C> span() {
        ImmutableList immutableList = this.f6207a;
        if (immutableList.isEmpty()) {
            throw new NoSuchElementException();
        }
        return Range.create(((Range) immutableList.get(0)).lowerBound, ((Range) immutableList.get(immutableList.size() - 1)).upperBound);
    }

    public ImmutableRangeSet<C> union(m7 m7Var) {
        Iterable[] iterableArr = {asRanges(), m7Var.asRanges()};
        for (int i9 = 0; i9 < 2; i9++) {
            iterableArr[i9].getClass();
        }
        return unionOf(new a2(iterableArr));
    }

    public Object writeReplace() {
        return new SerializedForm(this.f6207a);
    }

    public ImmutableRangeSet(ImmutableList immutableList, ImmutableRangeSet immutableRangeSet) {
        this.f6207a = immutableList;
        this.f6208b = immutableRangeSet;
    }

    public static <C extends Comparable> ImmutableRangeSet<C> of(Range<C> range) {
        range.getClass();
        if (range.isEmpty()) {
            return of();
        }
        return range.equals(Range.all()) ? all() : new ImmutableRangeSet<>(ImmutableList.of(range));
    }

    @Deprecated
    public void addAll(Iterable<Range<C>> iterable) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: asDescendingSetOfRanges, reason: merged with bridge method [inline-methods] */
    public ImmutableSet<Range<C>> m12asDescendingSetOfRanges() {
        ImmutableList immutableList = this.f6207a;
        return immutableList.isEmpty() ? ImmutableSet.of() : new RegularImmutableSortedSet(immutableList.reverse(), Range.rangeLexOrdering().reverse());
    }

    @Override // com.google.common.collect.m7
    public ImmutableSet<Range<C>> asRanges() {
        ImmutableList immutableList = this.f6207a;
        return immutableList.isEmpty() ? ImmutableSet.of() : new RegularImmutableSortedSet(immutableList, Range.rangeLexOrdering());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.m7
    public ImmutableRangeSet<C> complement() {
        ImmutableRangeSet<C> immutableRangeSet = this.f6208b;
        if (immutableRangeSet != null) {
            return immutableRangeSet;
        }
        ImmutableList immutableList = this.f6207a;
        if (immutableList.isEmpty()) {
            return all();
        }
        if (immutableList.size() == 1 && ((Range) immutableList.get(0)).equals(Range.all())) {
            return of();
        }
        ImmutableRangeSet<C> immutableRangeSet2 = this.c;
        if (immutableRangeSet2 != null) {
            return immutableRangeSet2;
        }
        ImmutableRangeSet<C> immutableRangeSet3 = new ImmutableRangeSet<>(new ComplementRanges(immutableList), this);
        this.c = immutableRangeSet3;
        return immutableRangeSet3;
    }

    public boolean enclosesAll(Iterable iterable) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            if (!encloses((Range) it.next())) {
                return false;
            }
        }
        return true;
    }

    @Deprecated
    public void removeAll(Iterable<Range<C>> iterable) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: subRangeSet, reason: merged with bridge method [inline-methods] */
    public ImmutableRangeSet<C> m13subRangeSet(final Range<C> range) {
        if (!isEmpty()) {
            Range<C> rangeSpan = span();
            if (range.encloses(rangeSpan)) {
                return this;
            }
            if (range.isConnected(rangeSpan)) {
                ImmutableList<Range<Comparable>> immutableListOf = this.f6207a;
                if (immutableListOf.isEmpty() || range.isEmpty()) {
                    immutableListOf = ImmutableList.of();
                } else if (!range.encloses(span())) {
                    final int iJ = range.hasLowerBound() ? u6.j(immutableListOf, new p3(0), range.lowerBound, SortedLists$KeyPresentBehavior.FIRST_AFTER, SortedLists$KeyAbsentBehavior.NEXT_HIGHER) : 0;
                    final int iJ2 = (range.hasUpperBound() ? u6.j(immutableListOf, new p3(1), range.upperBound, SortedLists$KeyPresentBehavior.FIRST_PRESENT, SortedLists$KeyAbsentBehavior.NEXT_HIGHER) : immutableListOf.size()) - iJ;
                    immutableListOf = iJ2 == 0 ? ImmutableList.of() : new ImmutableList<Range<Comparable>>(this) { // from class: com.google.common.collect.ImmutableRangeSet.1
                        final /* synthetic */ ImmutableRangeSet this$0;

                        {
                            this.this$0 = this;
                        }

                        @Override // com.google.common.collect.ImmutableCollection
                        public boolean isPartialView() {
                            return true;
                        }

                        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
                        public int size() {
                            return iJ2;
                        }

                        @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
                        public Object writeReplace() {
                            return super.writeReplace();
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.List
                        public Range<Comparable> get(int i9) {
                            com.google.common.base.y.k(i9, iJ2);
                            return (i9 == 0 || i9 == iJ2 + (-1)) ? ((Range) this.this$0.f6207a.get(i9 + iJ)).intersection(range) : (Range) this.this$0.f6207a.get(i9 + iJ);
                        }
                    };
                }
                return new ImmutableRangeSet<>(immutableListOf);
            }
        }
        return of();
    }

    public static <C extends Comparable> ImmutableRangeSet<C> copyOf(m7 m7Var) {
        m7Var.getClass();
        if (m7Var.isEmpty()) {
            return of();
        }
        if (m7Var.encloses(Range.all())) {
            return all();
        }
        if (m7Var instanceof ImmutableRangeSet) {
            ImmutableRangeSet<C> immutableRangeSet = (ImmutableRangeSet) m7Var;
            if (!immutableRangeSet.isPartialView()) {
                return immutableRangeSet;
            }
        }
        return new ImmutableRangeSet<>(ImmutableList.copyOf((Collection) m7Var.asRanges()));
    }
}
