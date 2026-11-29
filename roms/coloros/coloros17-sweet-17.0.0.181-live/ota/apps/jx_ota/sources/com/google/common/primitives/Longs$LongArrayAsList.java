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
final class Longs$LongArrayAsList extends AbstractList<Long> implements RandomAccess, Serializable {
    private static final long serialVersionUID = 0;
    final long[] array;
    final int end;
    final int start;

    public Longs$LongArrayAsList(long[] jArr) {
        this(jArr, 0, jArr.length);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0020 A[RETURN, SYNTHETIC] */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        if (obj instanceof Long) {
            long[] jArr = this.array;
            long jLongValue = ((Long) obj).longValue();
            int i9 = this.start;
            int i10 = this.end;
            while (i9 < i10) {
                if (jArr[i9] != jLongValue) {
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
        if (!(obj instanceof Longs$LongArrayAsList)) {
            return super.equals(obj);
        }
        Longs$LongArrayAsList longs$LongArrayAsList = (Longs$LongArrayAsList) obj;
        int size = size();
        if (longs$LongArrayAsList.size() != size) {
            return false;
        }
        for (int i9 = 0; i9 < size; i9++) {
            if (this.array[this.start + i9] != longs$LongArrayAsList.array[longs$LongArrayAsList.start + i9]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iHashCode = 1;
        for (int i9 = this.start; i9 < this.end; i9++) {
            iHashCode = (iHashCode * 31) + Long.hashCode(this.array[i9]);
        }
        return iHashCode;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0020  */
    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (obj instanceof Long) {
            long[] jArr = this.array;
            long jLongValue = ((Long) obj).longValue();
            int i9 = this.start;
            int i10 = this.end;
            while (i9 < i10) {
                if (jArr[i9] != jLongValue) {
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

    /* JADX WARN: Code duplicated, block: B:12:0x0022  */
    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        if (obj instanceof Long) {
            long[] jArr = this.array;
            long jLongValue = ((Long) obj).longValue();
            int i9 = this.start;
            int i10 = this.end - 1;
            while (i10 >= i9) {
                if (jArr[i10] != jLongValue) {
                    i10--;
                } else if (i10 >= 0) {
                    return i10 - this.start;
                }
            }
            i10 = -1;
            if (i10 >= 0) {
                return i10 - this.start;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.end - this.start;
    }

    @Override // java.util.AbstractList, java.util.List
    public List<Long> subList(int i9, int i10) {
        y.n(i9, i10, size());
        if (i9 == i10) {
            return Collections.emptyList();
        }
        long[] jArr = this.array;
        int i11 = this.start;
        return new Longs$LongArrayAsList(jArr, i9 + i11, i11 + i10);
    }

    public long[] toLongArray() {
        return Arrays.copyOfRange(this.array, this.start, this.end);
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        StringBuilder sb2 = new StringBuilder(size() * 10);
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

    public Longs$LongArrayAsList(long[] jArr, int i9, int i10) {
        this.array = jArr;
        this.start = i9;
        this.end = i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public Long get(int i9) {
        y.k(i9, size());
        return Long.valueOf(this.array[this.start + i9]);
    }

    @Override // java.util.AbstractList, java.util.List
    public Long set(int i9, Long l4) {
        y.k(i9, size());
        long[] jArr = this.array;
        int i10 = this.start + i9;
        long j2 = jArr[i10];
        l4.getClass();
        jArr[i10] = l4.longValue();
        return Long.valueOf(j2);
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.List
    public Spliterator.OfLong spliterator() {
        return Spliterators.spliterator(this.array, this.start, this.end, 0);
    }
}
