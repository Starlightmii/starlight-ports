package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collector;

/* JADX INFO: loaded from: classes.dex */
public abstract class ImmutableTable<R, C, V> extends m0 implements Serializable {
    private static final long serialVersionUID = 912559;

    public static final class SerializedForm implements Serializable {
        private static final long serialVersionUID = 0;
        private final int[] cellColumnIndices;
        private final int[] cellRowIndices;
        private final Object[] cellValues;
        private final Object[] columnKeys;
        private final Object[] rowKeys;

        public SerializedForm(Object[] objArr, Object[] objArr2, Object[] objArr3, int[] iArr, int[] iArr2) {
            this.rowKeys = objArr;
            this.columnKeys = objArr2;
            this.cellValues = objArr3;
            this.cellRowIndices = iArr;
            this.cellColumnIndices = iArr2;
        }

        public static SerializedForm create(ImmutableTable<?, ?, ?> immutableTable, int[] iArr, int[] iArr2) {
            return new SerializedForm(immutableTable.rowKeySet().toArray(), immutableTable.columnKeySet().toArray(), immutableTable.values().toArray(), iArr, iArr2);
        }

        public Object readResolve() {
            Object[] objArr = this.cellValues;
            if (objArr.length == 0) {
                return ImmutableTable.of();
            }
            int i9 = 0;
            if (objArr.length == 1) {
                return ImmutableTable.of(this.rowKeys[0], this.columnKeys[0], objArr[0]);
            }
            int length = objArr.length;
            u6.o(length, "initialCapacity");
            Object[] objArrCopyOf = new Object[length];
            int i10 = 0;
            while (true) {
                Object[] objArr2 = this.cellValues;
                if (i9 >= objArr2.length) {
                    return RegularImmutableTable.forOrderedComponents(ImmutableList.asImmutableList(objArrCopyOf, i10), ImmutableSet.copyOf(this.rowKeys), ImmutableSet.copyOf(this.columnKeys));
                }
                m8 m8VarCellOf = ImmutableTable.cellOf(this.rowKeys[this.cellRowIndices[i9]], this.columnKeys[this.cellColumnIndices[i9]], objArr2[i9]);
                m8VarCellOf.getClass();
                int i11 = i10 + 1;
                int iC = x2.c(objArrCopyOf.length, i11);
                if (iC > objArrCopyOf.length) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, iC);
                }
                objArrCopyOf[i10] = m8VarCellOf;
                i9++;
                i10 = i11;
            }
        }
    }

    public static <R, C, V> b4 builder() {
        return new b4();
    }

    public static <R, C, V> m8 cellOf(R r6, C c, V v5) {
        com.google.common.base.y.l(r6, "rowKey");
        com.google.common.base.y.l(c, "columnKey");
        com.google.common.base.y.l(v5, "value");
        return new Tables$ImmutableCell(r6, c, v5);
    }

    public static <R, C, V> ImmutableTable<R, C, V> copyOf(n8 n8Var) {
        return n8Var instanceof ImmutableTable ? (ImmutableTable) n8Var : copyOf(n8Var.cellSet());
    }

    public static <R, C, V> ImmutableTable<R, C, V> of() {
        return (ImmutableTable<R, C, V>) SparseImmutableTable.EMPTY;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <T, R, C, V> Collector<T, ?, ImmutableTable<R, C, V>> toImmutableTable(Function<? super T, ? extends R> function, Function<? super T, ? extends C> function2, Function<? super T, ? extends V> function3) {
        com.google.common.base.y.l(function, "rowFunction");
        com.google.common.base.y.l(function2, "columnFunction");
        com.google.common.base.y.l(function3, "valueFunction");
        return Collector.of(new c1(13), new q8(function, 0, function2, function3), new x0(13), new y0(16), new Collector.Characteristics[0]);
    }

    @Override // com.google.common.collect.n8
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.n8
    public abstract ImmutableMap<C, Map<R, V>> columnMap();

    @Override // com.google.common.collect.n8
    public boolean contains(Object obj, Object obj2) {
        return get(obj, obj2) != null;
    }

    @Override // com.google.common.collect.n8
    public boolean containsColumn(Object obj) {
        return u6.X(columnMap(), obj);
    }

    @Override // com.google.common.collect.n8
    public boolean containsRow(Object obj) {
        return u6.X(rowMap(), obj);
    }

    @Override // com.google.common.collect.n8
    public boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    @Override // com.google.common.collect.m0
    public abstract ImmutableSet<m8> createCellSet();

    @Override // com.google.common.collect.m0
    public abstract ImmutableCollection<V> createValues();

    @Override // com.google.common.collect.m0, com.google.common.collect.n8
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.collect.n8
    public Object get(Object obj, Object obj2) {
        Map map = (Map) u6.Y(rowMap(), obj);
        if (map == null) {
            return null;
        }
        return u6.Y(map, obj2);
    }

    @Override // com.google.common.collect.m0, com.google.common.collect.n8
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.n8
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // com.google.common.collect.n8
    @Deprecated
    public final V put(R r6, C c, V v5) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.m0, com.google.common.collect.n8
    @Deprecated
    public final void putAll(n8 n8Var) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.n8
    @Deprecated
    public final V remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.n8
    public abstract ImmutableMap<R, Map<C, V>> rowMap();

    @Override // com.google.common.collect.n8
    public abstract /* synthetic */ int size();

    @Override // com.google.common.collect.m0
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.google.common.collect.m0
    public final Iterator<V> valuesIterator() {
        throw new AssertionError("should never be called");
    }

    public abstract Object writeReplace();

    public static <R, C, V> ImmutableTable<R, C, V> of(R r6, C c, V v5) {
        return new SingletonImmutableTable(r6, c, v5);
    }

    @Override // com.google.common.collect.m0
    public final h9 cellIterator() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.n8
    public ImmutableSet<m8> cellSet() {
        Set setCreateCellSet = this.f6422a;
        if (setCreateCellSet == null) {
            setCreateCellSet = createCellSet();
            this.f6422a = setCreateCellSet;
        }
        return (ImmutableSet) setCreateCellSet;
    }

    @Override // com.google.common.collect.n8
    public ImmutableMap<R, V> column(C c) {
        com.google.common.base.y.l(c, "columnKey");
        return (ImmutableMap) com.google.common.base.y.w((ImmutableMap) columnMap().get(c), ImmutableMap.of());
    }

    @Override // com.google.common.collect.n8
    public ImmutableSet<C> columnKeySet() {
        return columnMap().keySet();
    }

    @Override // com.google.common.collect.n8
    public ImmutableMap<C, V> row(R r6) {
        com.google.common.base.y.l(r6, "rowKey");
        return (ImmutableMap) com.google.common.base.y.w((ImmutableMap) rowMap().get(r6), ImmutableMap.of());
    }

    @Override // com.google.common.collect.n8
    public ImmutableSet<R> rowKeySet() {
        return rowMap().keySet();
    }

    @Override // com.google.common.collect.n8
    public ImmutableCollection<V> values() {
        Collection collectionCreateValues = this.f6423b;
        if (collectionCreateValues == null) {
            collectionCreateValues = createValues();
            this.f6423b = collectionCreateValues;
        }
        return (ImmutableCollection) collectionCreateValues;
    }

    public static <R, C, V> ImmutableTable<R, C, V> copyOf(Iterable<? extends m8> iterable) {
        b4 b4VarBuilder = builder();
        for (m8 m8Var : iterable) {
            b4VarBuilder.getClass();
            boolean z10 = m8Var instanceof Tables$ImmutableCell;
            ArrayList arrayList = b4VarBuilder.f6282a;
            if (z10) {
                com.google.common.base.y.l(m8Var.getRowKey(), "row");
                com.google.common.base.y.l(m8Var.getColumnKey(), "column");
                com.google.common.base.y.l(m8Var.getValue(), "value");
                arrayList.add(m8Var);
            } else {
                arrayList.add(cellOf(m8Var.getRowKey(), m8Var.getColumnKey(), m8Var.getValue()));
            }
        }
        return b4VarBuilder.a();
    }

    public static <T, R, C, V> Collector<T, ?, ImmutableTable<R, C, V>> toImmutableTable(final Function<? super T, ? extends R> function, final Function<? super T, ? extends C> function2, final Function<? super T, ? extends V> function3, final BinaryOperator<V> binaryOperator) {
        com.google.common.base.y.l(function, "rowFunction");
        com.google.common.base.y.l(function2, "columnFunction");
        com.google.common.base.y.l(function3, "valueFunction");
        com.google.common.base.y.l(binaryOperator, "mergeFunction");
        return Collector.of(new c1(12), new BiConsumer() { // from class: com.google.common.collect.o8
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((r8) obj).a(function.apply(obj2), function2.apply(obj2), function3.apply(obj2), binaryOperator);
            }
        }, new BinaryOperator() { // from class: com.google.common.collect.p8
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                r8 r8Var = (r8) obj;
                r8Var.getClass();
                for (s8 s8Var : ((r8) obj2).f6481a) {
                    r8Var.a(s8Var.f6492a, s8Var.f6493b, s8Var.c, binaryOperator);
                }
                return r8Var;
            }
        }, new y0(15), new Collector.Characteristics[0]);
    }
}
