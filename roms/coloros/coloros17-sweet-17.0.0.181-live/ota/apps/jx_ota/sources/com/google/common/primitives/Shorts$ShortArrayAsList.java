package com.google.common.primitives;

import com.google.common.base.y;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
final class Shorts$ShortArrayAsList extends AbstractList<Short> implements RandomAccess, Serializable {
    private static final long serialVersionUID = 0;
    final short[] array;
    final int end;
    final int start;

    public Shorts$ShortArrayAsList(short[] sArr) {
        this(sArr, 0, sArr.length);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001e A[RETURN, SYNTHETIC] */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        if (obj instanceof Short) {
            short[] sArr = this.array;
            short sShortValue = ((Short) obj).shortValue();
            int i9 = this.start;
            int i10 = this.end;
            while (i9 < i10) {
                if (sArr[i9] != sShortValue) {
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
        if (!(obj instanceof Shorts$ShortArrayAsList)) {
            return super.equals(obj);
        }
        Shorts$ShortArrayAsList shorts$ShortArrayAsList = (Shorts$ShortArrayAsList) obj;
        int size = size();
        if (shorts$ShortArrayAsList.size() != size) {
            return false;
        }
        for (int i9 = 0; i9 < size; i9++) {
            if (this.array[this.start + i9] != shorts$ShortArrayAsList.array[shorts$ShortArrayAsList.start + i9]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iHashCode = 1;
        for (int i9 = this.start; i9 < this.end; i9++) {
            iHashCode = (iHashCode * 31) + Short.hashCode(this.array[i9]);
        }
        return iHashCode;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001e  */
    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (obj instanceof Short) {
            short[] sArr = this.array;
            short sShortValue = ((Short) obj).shortValue();
            int i9 = this.start;
            int i10 = this.end;
            while (i9 < i10) {
                if (sArr[i9] != sShortValue) {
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

    /* JADX WARN: Code duplicated, block: B:12:0x0020  */
    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        if (obj instanceof Short) {
            short[] sArr = this.array;
            short sShortValue = ((Short) obj).shortValue();
            int i9 = this.start;
            int i10 = this.end - 1;
            while (i10 >= i9) {
                if (sArr[i10] != sShortValue) {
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
    public List<Short> subList(int i9, int i10) {
        y.n(i9, i10, size());
        if (i9 == i10) {
            return Collections.emptyList();
        }
        short[] sArr = this.array;
        int i11 = this.start;
        return new Shorts$ShortArrayAsList(sArr, i9 + i11, i11 + i10);
    }

    public short[] toShortArray() {
        return Arrays.copyOfRange(this.array, this.start, this.end);
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        StringBuilder sb2 = new StringBuilder(size() * 6);
        sb2.append('[');
        sb2.append((int) this.array[this.start]);
        int i9 = this.start;
        while (true) {
            i9++;
            if (i9 >= this.end) {
                sb2.append(']');
                return sb2.toString();
            }
            sb2.append(", ");
            sb2.append((int) this.array[i9]);
        }
    }

    public Shorts$ShortArrayAsList(short[] sArr, int i9, int i10) {
        this.array = sArr;
        this.start = i9;
        this.end = i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public Short get(int i9) {
        y.k(i9, size());
        return Short.valueOf(this.array[this.start + i9]);
    }

    @Override // java.util.AbstractList, java.util.List
    public Short set(int i9, Short sh) {
        y.k(i9, size());
        short[] sArr = this.array;
        int i10 = this.start + i9;
        short s3 = sArr[i10];
        sh.getClass();
        sArr[i10] = sh.shortValue();
        return Short.valueOf(s3);
    }
}
