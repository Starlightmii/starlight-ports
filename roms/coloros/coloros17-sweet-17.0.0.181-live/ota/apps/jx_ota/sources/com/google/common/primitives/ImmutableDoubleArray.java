package com.google.common.primitives;

import com.google.common.base.y;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.function.DoubleConsumer;
import java.util.stream.DoubleStream;

/* JADX INFO: loaded from: classes.dex */
public final class ImmutableDoubleArray implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ImmutableDoubleArray f6660b = new ImmutableDoubleArray(new double[0], 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient int f6661a;
    private final double[] array;
    private final int end;

    public static final class AsList extends AbstractList<Double> implements RandomAccess, Serializable {
        private final ImmutableDoubleArray parent;

        public AsList(ImmutableDoubleArray immutableDoubleArray, b bVar) {
            this.parent = immutableDoubleArray;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return indexOf(obj) >= 0;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            if (obj instanceof AsList) {
                return this.parent.equals(((AsList) obj).parent);
            }
            if (!(obj instanceof List)) {
                return false;
            }
            List list = (List) obj;
            if (size() != list.size()) {
                return false;
            }
            int i9 = this.parent.f6661a;
            for (Object obj2 : list) {
                if (obj2 instanceof Double) {
                    int i10 = i9 + 1;
                    if (ImmutableDoubleArray.a(this.parent.array[i9], ((Double) obj2).doubleValue())) {
                        i9 = i10;
                    }
                }
                return false;
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            return this.parent.hashCode();
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            if (obj instanceof Double) {
                return this.parent.indexOf(((Double) obj).doubleValue());
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            if (obj instanceof Double) {
                return this.parent.lastIndexOf(((Double) obj).doubleValue());
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.parent.length();
        }

        @Override // java.util.Collection, java.lang.Iterable, java.util.List
        public Spliterator<Double> spliterator() {
            return this.parent.spliterator();
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Double> subList(int i9, int i10) {
            return this.parent.subArray(i9, i10).asList();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return this.parent.toString();
        }

        @Override // java.util.AbstractList, java.util.List
        public Double get(int i9) {
            return Double.valueOf(this.parent.get(i9));
        }
    }

    public static boolean a(double d, double d10) {
        return Double.doubleToLongBits(d) == Double.doubleToLongBits(d10);
    }

    public static c builder(int i9) {
        y.e("Invalid initialCapacity: %s", i9, i9 >= 0);
        return new c(i9);
    }

    public static ImmutableDoubleArray copyOf(double[] dArr) {
        return dArr.length == 0 ? f6660b : new ImmutableDoubleArray(Arrays.copyOf(dArr, dArr.length));
    }

    public static ImmutableDoubleArray of() {
        return f6660b;
    }

    public List<Double> asList() {
        return new AsList(this, null);
    }

    public boolean contains(double d) {
        return indexOf(d) >= 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImmutableDoubleArray)) {
            return false;
        }
        ImmutableDoubleArray immutableDoubleArray = (ImmutableDoubleArray) obj;
        if (length() != immutableDoubleArray.length()) {
            return false;
        }
        for (int i9 = 0; i9 < length(); i9++) {
            if (!a(get(i9), immutableDoubleArray.get(i9))) {
                return false;
            }
        }
        return true;
    }

    public void forEach(DoubleConsumer doubleConsumer) {
        doubleConsumer.getClass();
        for (int i9 = this.f6661a; i9 < this.end; i9++) {
            doubleConsumer.accept(this.array[i9]);
        }
    }

    public double get(int i9) {
        y.k(i9, length());
        return this.array[this.f6661a + i9];
    }

    public int hashCode() {
        int iHashCode = 1;
        for (int i9 = this.f6661a; i9 < this.end; i9++) {
            iHashCode = (iHashCode * 31) + Double.hashCode(this.array[i9]);
        }
        return iHashCode;
    }

    public int indexOf(double d) {
        int i9 = this.f6661a;
        for (int i10 = i9; i10 < this.end; i10++) {
            if (a(this.array[i10], d)) {
                return i10 - i9;
            }
        }
        return -1;
    }

    public boolean isEmpty() {
        return this.end == this.f6661a;
    }

    public int lastIndexOf(double d) {
        int i9;
        int i10 = this.end;
        do {
            i10--;
            i9 = this.f6661a;
            if (i10 < i9) {
                return -1;
            }
        } while (!a(this.array[i10], d));
        return i10 - i9;
    }

    public int length() {
        return this.end - this.f6661a;
    }

    public Object readResolve() {
        return isEmpty() ? f6660b : this;
    }

    public Spliterator.OfDouble spliterator() {
        return Spliterators.spliterator(this.array, this.f6661a, this.end, 1040);
    }

    public DoubleStream stream() {
        return Arrays.stream(this.array, this.f6661a, this.end);
    }

    public ImmutableDoubleArray subArray(int i9, int i10) {
        y.n(i9, i10, length());
        if (i9 == i10) {
            return f6660b;
        }
        double[] dArr = this.array;
        int i11 = this.f6661a;
        return new ImmutableDoubleArray(dArr, i9 + i11, i11 + i10);
    }

    public double[] toArray() {
        return Arrays.copyOfRange(this.array, this.f6661a, this.end);
    }

    public String toString() {
        if (isEmpty()) {
            return "[]";
        }
        StringBuilder sb2 = new StringBuilder(length() * 5);
        sb2.append('[');
        double[] dArr = this.array;
        int i9 = this.f6661a;
        sb2.append(dArr[i9]);
        while (true) {
            i9++;
            if (i9 >= this.end) {
                sb2.append(']');
                return sb2.toString();
            }
            sb2.append(", ");
            sb2.append(this.array[i9]);
        }
    }

    public ImmutableDoubleArray trimmed() {
        return (this.f6661a > 0 || this.end < this.array.length) ? new ImmutableDoubleArray(toArray()) : this;
    }

    public Object writeReplace() {
        return trimmed();
    }

    public ImmutableDoubleArray(double[] dArr) {
        this(dArr, 0, dArr.length);
    }

    public static ImmutableDoubleArray of(double d) {
        return new ImmutableDoubleArray(new double[]{d}, 0, 1);
    }

    public ImmutableDoubleArray(double[] dArr, int i9, int i10) {
        this.array = dArr;
        this.f6661a = i9;
        this.end = i10;
    }

    public static c builder() {
        return new c(10);
    }

    public static ImmutableDoubleArray copyOf(Collection<Double> collection) {
        double[] doubleArray;
        if (collection.isEmpty()) {
            return f6660b;
        }
        int i9 = a.f6674h;
        if (collection instanceof Doubles$DoubleArrayAsList) {
            doubleArray = ((Doubles$DoubleArrayAsList) collection).toDoubleArray();
        } else {
            Object[] array = collection.toArray();
            int length = array.length;
            double[] dArr = new double[length];
            for (int i10 = 0; i10 < length; i10++) {
                Object obj = array[i10];
                obj.getClass();
                dArr[i10] = ((Number) obj).doubleValue();
            }
            doubleArray = dArr;
        }
        return new ImmutableDoubleArray(doubleArray);
    }

    public static ImmutableDoubleArray of(double d, double d10) {
        return new ImmutableDoubleArray(new double[]{d, d10}, 0, 2);
    }

    public static ImmutableDoubleArray of(double d, double d10, double d11) {
        return new ImmutableDoubleArray(new double[]{d, d10, d11}, 0, 3);
    }

    public static ImmutableDoubleArray of(double d, double d10, double d11, double d12) {
        return new ImmutableDoubleArray(new double[]{d, d10, d11, d12}, 0, 4);
    }

    public static ImmutableDoubleArray of(double d, double d10, double d11, double d12, double d13) {
        return new ImmutableDoubleArray(new double[]{d, d10, d11, d12, d13}, 0, 5);
    }

    public static ImmutableDoubleArray of(double d, double d10, double d11, double d12, double d13, double d14) {
        return new ImmutableDoubleArray(new double[]{d, d10, d11, d12, d13, d14}, 0, 6);
    }

    public static ImmutableDoubleArray copyOf(Iterable<Double> iterable) {
        boolean z10 = iterable instanceof Collection;
        if (z10) {
            return copyOf((Collection<Double>) iterable);
        }
        c cVarBuilder = builder();
        cVarBuilder.getClass();
        if (z10) {
            Collection<Double> collection = (Collection) iterable;
            cVarBuilder.a(collection.size());
            for (Double d : collection) {
                double[] dArr = cVarBuilder.f6675a;
                int i9 = cVarBuilder.f6676b;
                cVarBuilder.f6676b = i9 + 1;
                dArr[i9] = d.doubleValue();
            }
        } else {
            Iterator<Double> it = iterable.iterator();
            while (it.hasNext()) {
                double dDoubleValue = it.next().doubleValue();
                cVarBuilder.a(1);
                double[] dArr2 = cVarBuilder.f6675a;
                int i10 = cVarBuilder.f6676b;
                dArr2[i10] = dDoubleValue;
                cVarBuilder.f6676b = i10 + 1;
            }
        }
        int i11 = cVarBuilder.f6676b;
        return i11 == 0 ? f6660b : new ImmutableDoubleArray(cVarBuilder.f6675a, 0, i11);
    }

    public static ImmutableDoubleArray of(double d, double... dArr) {
        y.f("the total number of elements must fit in an int", dArr.length <= 2147483646);
        int length = dArr.length + 1;
        double[] dArr2 = new double[length];
        dArr2[0] = d;
        System.arraycopy(dArr, 0, dArr2, 1, dArr.length);
        return new ImmutableDoubleArray(dArr2, 0, length);
    }

    public static ImmutableDoubleArray copyOf(DoubleStream doubleStream) {
        double[] array = doubleStream.toArray();
        return array.length == 0 ? f6660b : new ImmutableDoubleArray(array, 0, array.length);
    }
}
