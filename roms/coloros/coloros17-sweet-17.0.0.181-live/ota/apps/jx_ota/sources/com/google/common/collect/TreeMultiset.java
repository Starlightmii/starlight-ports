package com.google.common.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class TreeMultiset<E> extends k0 implements Serializable {
    private static final long serialVersionUID = 1;
    public final transient a9 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient GeneralRange f6259e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient z8 f6260f;

    public enum Aggregate {
        SIZE { // from class: com.google.common.collect.TreeMultiset.Aggregate.1
            @Override // com.google.common.collect.TreeMultiset.Aggregate
            public int nodeAggregate(z8 z8Var) {
                return z8Var.f6568b;
            }

            @Override // com.google.common.collect.TreeMultiset.Aggregate
            public long treeAggregate(z8 z8Var) {
                if (z8Var == null) {
                    return 0L;
                }
                return z8Var.d;
            }
        },
        DISTINCT { // from class: com.google.common.collect.TreeMultiset.Aggregate.2
            @Override // com.google.common.collect.TreeMultiset.Aggregate
            public int nodeAggregate(z8 z8Var) {
                return 1;
            }

            @Override // com.google.common.collect.TreeMultiset.Aggregate
            public long treeAggregate(z8 z8Var) {
                if (z8Var == null) {
                    return 0L;
                }
                return z8Var.c;
            }
        };

        Aggregate(w8 w8Var) {
        }

        public abstract int nodeAggregate(z8 z8Var);

        public abstract long treeAggregate(z8 z8Var);
    }

    public TreeMultiset(a9 a9Var, GeneralRange<E> generalRange, z8 z8Var) {
        super(generalRange.comparator());
        this.d = a9Var;
        this.f6259e = generalRange;
        this.f6260f = z8Var;
    }

    public static z8 access$1300(TreeMultiset treeMultiset) {
        z8 z8VarD;
        z8 z8Var = treeMultiset.d.f6273a;
        if (z8Var == null) {
            return null;
        }
        GeneralRange generalRange = treeMultiset.f6259e;
        boolean zHasLowerBound = generalRange.hasLowerBound();
        z8 z8Var2 = treeMultiset.f6260f;
        if (zHasLowerBound) {
            Object lowerEndpoint = generalRange.getLowerEndpoint();
            z8VarD = z8Var.d(lowerEndpoint, treeMultiset.comparator());
            if (z8VarD == null) {
                return null;
            }
            if (generalRange.getLowerBoundType() == BoundType.OPEN && treeMultiset.comparator().compare(lowerEndpoint, z8VarD.f6567a) == 0) {
                z8VarD = z8VarD.f6573i;
                Objects.requireNonNull(z8VarD);
            }
        } else {
            z8VarD = z8Var2.f6573i;
            Objects.requireNonNull(z8VarD);
        }
        if (z8VarD == z8Var2 || !generalRange.contains(z8VarD.f6567a)) {
            return null;
        }
        return z8VarD;
    }

    public static z6 access$1500(TreeMultiset treeMultiset, z8 z8Var) {
        treeMultiset.getClass();
        return new w8(treeMultiset, z8Var);
    }

    public static z8 access$1700(TreeMultiset treeMultiset) {
        z8 z8VarG;
        z8 z8Var = treeMultiset.d.f6273a;
        if (z8Var == null) {
            return null;
        }
        GeneralRange generalRange = treeMultiset.f6259e;
        boolean zHasUpperBound = generalRange.hasUpperBound();
        z8 z8Var2 = treeMultiset.f6260f;
        if (zHasUpperBound) {
            Object upperEndpoint = generalRange.getUpperEndpoint();
            z8VarG = z8Var.g(upperEndpoint, treeMultiset.comparator());
            if (z8VarG == null) {
                return null;
            }
            if (generalRange.getUpperBoundType() == BoundType.OPEN && treeMultiset.comparator().compare(upperEndpoint, z8VarG.f6567a) == 0) {
                z8VarG = z8VarG.f6572h;
                Objects.requireNonNull(z8VarG);
            }
        } else {
            z8VarG = z8Var2.f6572h;
            Objects.requireNonNull(z8VarG);
        }
        if (z8VarG == z8Var2 || !generalRange.contains(z8VarG.f6567a)) {
            return null;
        }
        return z8VarG;
    }

    public static void access$1800(z8 z8Var, z8 z8Var2, z8 z8Var3) {
        z8Var.f6573i = z8Var2;
        z8Var2.f6572h = z8Var;
        z8Var2.f6573i = z8Var3;
        z8Var3.f6572h = z8Var2;
    }

    public static void access$1900(z8 z8Var, z8 z8Var2) {
        z8Var.f6573i = z8Var2;
        z8Var2.f6572h = z8Var;
    }

    public static <E extends Comparable> TreeMultiset<E> create() {
        return new TreeMultiset<>(j7.natural());
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        Object object = objectInputStream.readObject();
        Objects.requireNonNull(object);
        Comparator comparator = (Comparator) object;
        u6.A(k0.class, "comparator").q(this, comparator);
        u6.A(TreeMultiset.class, "range").q(this, GeneralRange.all(comparator));
        u6.A(TreeMultiset.class, "rootReference").q(this, new a9());
        z8 z8Var = new z8();
        u6.A(TreeMultiset.class, "header").q(this, z8Var);
        z8Var.f6573i = z8Var;
        z8Var.f6572h = z8Var;
        u6.S(this, objectInputStream, objectInputStream.readInt());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(elementSet().comparator());
        u6.p0(this, objectOutputStream);
    }

    public final long a(Aggregate aggregate, z8 z8Var) {
        if (z8Var == null) {
            return 0L;
        }
        Comparator comparator = comparator();
        GeneralRange generalRange = this.f6259e;
        int iCompare = comparator.compare(generalRange.getUpperEndpoint(), z8Var.f6567a);
        if (iCompare > 0) {
            return a(aggregate, z8Var.f6571g);
        }
        if (iCompare != 0) {
            return a(aggregate, z8Var.f6570f) + aggregate.treeAggregate(z8Var.f6571g) + ((long) aggregate.nodeAggregate(z8Var));
        }
        int i9 = y8.f6552a[generalRange.getUpperBoundType().ordinal()];
        if (i9 == 1) {
            return ((long) aggregate.nodeAggregate(z8Var)) + aggregate.treeAggregate(z8Var.f6571g);
        }
        if (i9 == 2) {
            return aggregate.treeAggregate(z8Var.f6571g);
        }
        throw new AssertionError();
    }

    @Override // com.google.common.collect.e0, com.google.common.collect.a7
    public int add(E e3, int i9) {
        u6.o(i9, "occurrences");
        if (i9 == 0) {
            return count(e3);
        }
        com.google.common.base.y.g(this.f6259e.contains(e3));
        a9 a9Var = this.d;
        z8 z8Var = a9Var.f6273a;
        if (z8Var != null) {
            int[] iArr = new int[1];
            a9Var.a(z8Var, z8Var.a(comparator(), e3, i9, iArr));
            return iArr[0];
        }
        comparator().compare(e3, e3);
        z8 z8Var2 = new z8(e3, i9);
        z8 z8Var3 = this.f6260f;
        z8Var3.f6573i = z8Var2;
        z8Var2.f6572h = z8Var3;
        z8Var2.f6573i = z8Var3;
        z8Var3.f6572h = z8Var2;
        a9Var.a(z8Var, z8Var2);
        return 0;
    }

    public final long b(Aggregate aggregate, z8 z8Var) {
        if (z8Var == null) {
            return 0L;
        }
        Comparator comparator = comparator();
        GeneralRange generalRange = this.f6259e;
        int iCompare = comparator.compare(generalRange.getLowerEndpoint(), z8Var.f6567a);
        if (iCompare < 0) {
            return b(aggregate, z8Var.f6570f);
        }
        if (iCompare != 0) {
            return b(aggregate, z8Var.f6571g) + aggregate.treeAggregate(z8Var.f6570f) + ((long) aggregate.nodeAggregate(z8Var));
        }
        int i9 = y8.f6552a[generalRange.getLowerBoundType().ordinal()];
        if (i9 == 1) {
            return ((long) aggregate.nodeAggregate(z8Var)) + aggregate.treeAggregate(z8Var.f6570f);
        }
        if (i9 == 2) {
            return aggregate.treeAggregate(z8Var.f6570f);
        }
        throw new AssertionError();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        GeneralRange generalRange = this.f6259e;
        if (generalRange.hasLowerBound() || generalRange.hasUpperBound()) {
            u6.s(entryIterator());
            return;
        }
        z8 z8Var = this.f6260f;
        z8 z8Var2 = z8Var.f6573i;
        Objects.requireNonNull(z8Var2);
        while (z8Var2 != z8Var) {
            z8 z8Var3 = z8Var2.f6573i;
            Objects.requireNonNull(z8Var3);
            z8Var2.f6568b = 0;
            z8Var2.f6570f = null;
            z8Var2.f6571g = null;
            z8Var2.f6572h = null;
            z8Var2.f6573i = null;
            z8Var2 = z8Var3;
        }
        z8Var.f6573i = z8Var;
        z8Var.f6572h = z8Var;
        this.d.f6273a = null;
    }

    @Override // com.google.common.collect.k0, com.google.common.collect.w7, com.google.common.collect.u7
    public /* bridge */ /* synthetic */ Comparator comparator() {
        return super.comparator();
    }

    @Override // com.google.common.collect.e0, java.util.AbstractCollection, java.util.Collection
    public /* bridge */ /* synthetic */ boolean contains(Object obj) {
        return super.contains(obj);
    }

    @Override // com.google.common.collect.a7
    public int count(Object obj) {
        try {
            z8 z8Var = this.d.f6273a;
            if (this.f6259e.contains(obj) && z8Var != null) {
                return z8Var.e(obj, comparator());
            }
        } catch (ClassCastException | NullPointerException unused) {
        }
        return 0;
    }

    @Override // com.google.common.collect.k0
    public Iterator<z6> descendingEntryIterator() {
        return new x8(this, 1);
    }

    @Override // com.google.common.collect.w7
    public w7 descendingMultiset() {
        w7 w7Var = this.c;
        if (w7Var != null) {
            return w7Var;
        }
        w7 w7VarCreateDescendingMultiset = createDescendingMultiset();
        this.c = w7VarCreateDescendingMultiset;
        return w7VarCreateDescendingMultiset;
    }

    @Override // com.google.common.collect.e0
    public int distinctElements() {
        return e9.a.W(h(Aggregate.DISTINCT));
    }

    @Override // com.google.common.collect.e0
    public Iterator<E> elementIterator() {
        return new l0(entryIterator(), 3);
    }

    @Override // com.google.common.collect.k0, com.google.common.collect.e0, com.google.common.collect.a7
    public /* bridge */ /* synthetic */ NavigableSet elementSet() {
        return super.elementSet();
    }

    @Override // com.google.common.collect.e0
    public Iterator<z6> entryIterator() {
        return new x8(this, 0);
    }

    @Override // com.google.common.collect.e0, com.google.common.collect.a7
    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    @Override // com.google.common.collect.w7
    public z6 firstEntry() {
        Iterator<z6> itEntryIterator = entryIterator();
        if (itEntryIterator.hasNext()) {
            return itEntryIterator.next();
        }
        return null;
    }

    public final long h(Aggregate aggregate) {
        z8 z8Var = this.d.f6273a;
        long jTreeAggregate = aggregate.treeAggregate(z8Var);
        GeneralRange generalRange = this.f6259e;
        if (generalRange.hasLowerBound()) {
            jTreeAggregate -= b(aggregate, z8Var);
        }
        return generalRange.hasUpperBound() ? jTreeAggregate - a(aggregate, z8Var) : jTreeAggregate;
    }

    @Override // com.google.common.collect.w7
    public w7 headMultiset(E e3, BoundType boundType) {
        return new TreeMultiset(this.d, this.f6259e.intersect(GeneralRange.upTo(comparator(), e3, boundType)), this.f6260f);
    }

    @Override // com.google.common.collect.e0, java.util.AbstractCollection, java.util.Collection
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return u6.H(this);
    }

    @Override // com.google.common.collect.w7
    public z6 lastEntry() {
        Iterator<z6> itDescendingEntryIterator = descendingEntryIterator();
        if (itDescendingEntryIterator.hasNext()) {
            return itDescendingEntryIterator.next();
        }
        return null;
    }

    @Override // com.google.common.collect.w7
    public z6 pollFirstEntry() {
        Iterator<z6> itEntryIterator = entryIterator();
        if (!itEntryIterator.hasNext()) {
            return null;
        }
        z6 next = itEntryIterator.next();
        Multisets$ImmutableEntry multisets$ImmutableEntry = new Multisets$ImmutableEntry(next.getElement(), next.getCount());
        itEntryIterator.remove();
        return multisets$ImmutableEntry;
    }

    @Override // com.google.common.collect.w7
    public z6 pollLastEntry() {
        Iterator<z6> itDescendingEntryIterator = descendingEntryIterator();
        if (!itDescendingEntryIterator.hasNext()) {
            return null;
        }
        z6 next = itDescendingEntryIterator.next();
        Multisets$ImmutableEntry multisets$ImmutableEntry = new Multisets$ImmutableEntry(next.getElement(), next.getCount());
        itDescendingEntryIterator.remove();
        return multisets$ImmutableEntry;
    }

    @Override // com.google.common.collect.a7
    public int remove(Object obj, int i9) {
        u6.o(i9, "occurrences");
        if (i9 == 0) {
            return count(obj);
        }
        a9 a9Var = this.d;
        z8 z8Var = a9Var.f6273a;
        int[] iArr = new int[1];
        try {
            if (this.f6259e.contains(obj) && z8Var != null) {
                a9Var.a(z8Var, z8Var.k(comparator(), obj, i9, iArr));
                return iArr[0];
            }
        } catch (ClassCastException | NullPointerException unused) {
        }
        return 0;
    }

    @Override // com.google.common.collect.e0, com.google.common.collect.a7
    public int setCount(E e3, int i9) {
        u6.o(i9, "count");
        if (!this.f6259e.contains(e3)) {
            com.google.common.base.y.g(i9 == 0);
            return 0;
        }
        a9 a9Var = this.d;
        z8 z8Var = a9Var.f6273a;
        if (z8Var == null) {
            if (i9 > 0) {
                add(e3, i9);
            }
            return 0;
        }
        int[] iArr = new int[1];
        a9Var.a(z8Var, z8Var.q(comparator(), e3, i9, iArr));
        return iArr[0];
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return e9.a.W(h(Aggregate.SIZE));
    }

    @Override // com.google.common.collect.w7
    public w7 subMultiset(Object obj, BoundType boundType, Object obj2, BoundType boundType2) {
        boundType.getClass();
        boundType2.getClass();
        return tailMultiset(obj, boundType).headMultiset(obj2, boundType2);
    }

    @Override // com.google.common.collect.w7
    public w7 tailMultiset(E e3, BoundType boundType) {
        return new TreeMultiset(this.d, this.f6259e.intersect(GeneralRange.downTo(comparator(), e3, boundType)), this.f6260f);
    }

    public static <E> TreeMultiset<E> create(Comparator<? super E> comparator) {
        return comparator == null ? new TreeMultiset<>(j7.natural()) : new TreeMultiset<>(comparator);
    }

    public static int distinctElements(z8 z8Var) {
        if (z8Var == null) {
            return 0;
        }
        return z8Var.c;
    }

    public static <E extends Comparable> TreeMultiset<E> create(Iterable<? extends E> iterable) {
        TreeMultiset<E> treeMultisetCreate = create();
        u6.g(treeMultisetCreate, iterable);
        return treeMultisetCreate;
    }

    public TreeMultiset(Comparator<? super E> comparator) {
        super(comparator);
        this.f6259e = GeneralRange.all(comparator);
        z8 z8Var = new z8();
        this.f6260f = z8Var;
        z8Var.f6573i = z8Var;
        z8Var.f6572h = z8Var;
        this.d = new a9();
    }

    @Override // com.google.common.collect.e0, com.google.common.collect.a7
    public boolean setCount(E e3, int i9, int i10) {
        u6.o(i10, "newCount");
        u6.o(i9, "oldCount");
        com.google.common.base.y.g(this.f6259e.contains(e3));
        a9 a9Var = this.d;
        z8 z8Var = a9Var.f6273a;
        if (z8Var != null) {
            int[] iArr = new int[1];
            a9Var.a(z8Var, z8Var.p(comparator(), e3, i9, i10, iArr));
            return iArr[0] == i9;
        }
        if (i9 != 0) {
            return false;
        }
        if (i10 > 0) {
            add(e3, i10);
        }
        return true;
    }
}
