package com.google.common.primitives;

import com.google.common.base.y;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
import java.util.Spliterator;
import java.util.Spliterators;

/* JADX INFO: loaded from: classes.dex */
final class Doubles$DoubleArrayAsList extends AbstractList<Double> implements RandomAccess, Serializable {
    private static final long serialVersionUID = 0;
    final double[] array;
    final int end;
    final int start;

    public Doubles$DoubleArrayAsList(double[] dArr) {
        this(dArr, 0, dArr.length);
    }

    /* JADX WARN: Code duplicated, block: B:18:? A[RETURN, SYNTHETIC] */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        if (obj instanceof Double) {
            double[] dArr = this.array;
            double dDoubleValue = ((Double) obj).doubleValue();
            int i9 = this.start;
            int i10 = this.end;
            int i11 = a.f6674h;
            while (i9 < i10) {
                if (dArr[i9] != dDoubleValue) {
                    i9++;
                } else if (i9 != -1) {
                    return true;
                }
            }
            i9 = -1;
            if (i9 != -1) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Doubles$DoubleArrayAsList)) {
            return super.equals(obj);
        }
        Doubles$DoubleArrayAsList doubles$DoubleArrayAsList = (Doubles$DoubleArrayAsList) obj;
        int size = size();
        if (doubles$DoubleArrayAsList.size() != size) {
            return false;
        }
        for (int i9 = 0; i9 < size; i9++) {
            if (this.array[this.start + i9] != doubles$DoubleArrayAsList.array[doubles$DoubleArrayAsList.start + i9]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iHashCode = 1;
        for (int i9 = this.start; i9 < this.end; i9++) {
            iHashCode = (iHashCode * 31) + Double.hashCode(this.array[i9]);
        }
        return iHashCode;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0022  */
    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (obj instanceof Double) {
            double[] dArr = this.array;
            double dDoubleValue = ((Double) obj).doubleValue();
            int i9 = this.start;
            int i10 = this.end;
            int i11 = a.f6674h;
            while (i9 < i10) {
                if (dArr[i9] != dDoubleValue) {
                    i9++;
                } else if (i9 >= 0) {
                    return i9 - this.start;
                }
            }
            i9 = -1;
            if (i9 >= 0) {
                return i9 - this.start;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0023  */
    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        if (obj instanceof Double) {
            double[] dArr = this.array;
            double dDoubleValue = ((Double) obj).doubleValue();
            int i9 = this.start;
            int i10 = this.end;
            int i11 = a.f6674h;
            int i12 = i10 - 1;
            while (i12 >= i9) {
                if (dArr[i12] != dDoubleValue) {
                    i12--;
                } else if (i12 >= 0) {
                    return i12 - this.start;
                }
            }
            i12 = -1;
            if (i12 >= 0) {
                return i12 - this.start;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.end - this.start;
    }

    @Override // java.util.AbstractList, java.util.List
    public List<Double> subList(int i9, int i10) {
        y.n(i9, i10, size());
        if (i9 == i10) {
            return Collections.emptyList();
        }
        double[] dArr = this.array;
        int i11 = this.start;
        return new Doubles$DoubleArrayAsList(dArr, i9 + i11, i11 + i10);
    }

    public double[] toDoubleArray() {
        return Arrays.copyOfRange(this.array, this.start, this.end);
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        StringBuilder sb2 = new StringBuilder(size() * 12);
        sb2.append('[');
        sb2.append(this.array[this.start]);
        int i9 = this.start;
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

    public Doubles$DoubleArrayAsList(double[] dArr, int i9, int i10) {
        this.array = dArr;
        this.start = i9;
        this.end = i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public Double get(int i9) {
        y.k(i9, size());
        return Double.valueOf(this.array[this.start + i9]);
    }

    @Override // java.util.AbstractList, java.util.List
    public Double set(int i9, Double d) {
        y.k(i9, size());
        double[] dArr = this.array;
        int i10 = this.start + i9;
        double d10 = dArr[i10];
        d.getClass();
        dArr[i10] = d.doubleValue();
        return Double.valueOf(d10);
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.List
    public Spliterator.OfDouble spliterator() {
        return Spliterators.spliterator(this.array, this.start, this.end, 0);
    }
}
