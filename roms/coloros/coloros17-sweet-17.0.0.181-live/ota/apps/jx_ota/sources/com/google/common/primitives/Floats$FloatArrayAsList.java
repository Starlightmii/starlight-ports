package com.google.common.primitives;

import com.google.common.base.y;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
final class Floats$FloatArrayAsList extends AbstractList<Float> implements RandomAccess, Serializable {
    private static final long serialVersionUID = 0;
    final float[] array;
    final int end;
    final int start;

    public Floats$FloatArrayAsList(float[] fArr) {
        this(fArr, 0, fArr.length);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0020 A[RETURN, SYNTHETIC] */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        if (obj instanceof Float) {
            float[] fArr = this.array;
            float fFloatValue = ((Float) obj).floatValue();
            int i9 = this.start;
            int i10 = this.end;
            while (i9 < i10) {
                if (fArr[i9] != fFloatValue) {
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
        if (!(obj instanceof Floats$FloatArrayAsList)) {
            return super.equals(obj);
        }
        Floats$FloatArrayAsList floats$FloatArrayAsList = (Floats$FloatArrayAsList) obj;
        int size = size();
        if (floats$FloatArrayAsList.size() != size) {
            return false;
        }
        for (int i9 = 0; i9 < size; i9++) {
            if (this.array[this.start + i9] != floats$FloatArrayAsList.array[floats$FloatArrayAsList.start + i9]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iHashCode = 1;
        for (int i9 = this.start; i9 < this.end; i9++) {
            iHashCode = (iHashCode * 31) + Float.hashCode(this.array[i9]);
        }
        return iHashCode;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0020  */
    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (obj instanceof Float) {
            float[] fArr = this.array;
            float fFloatValue = ((Float) obj).floatValue();
            int i9 = this.start;
            int i10 = this.end;
            while (i9 < i10) {
                if (fArr[i9] != fFloatValue) {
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
        if (obj instanceof Float) {
            float[] fArr = this.array;
            float fFloatValue = ((Float) obj).floatValue();
            int i9 = this.start;
            int i10 = this.end - 1;
            while (i10 >= i9) {
                if (fArr[i10] != fFloatValue) {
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
    public List<Float> subList(int i9, int i10) {
        y.n(i9, i10, size());
        if (i9 == i10) {
            return Collections.emptyList();
        }
        float[] fArr = this.array;
        int i11 = this.start;
        return new Floats$FloatArrayAsList(fArr, i9 + i11, i11 + i10);
    }

    public float[] toFloatArray() {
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

    public Floats$FloatArrayAsList(float[] fArr, int i9, int i10) {
        this.array = fArr;
        this.start = i9;
        this.end = i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public Float get(int i9) {
        y.k(i9, size());
        return Float.valueOf(this.array[this.start + i9]);
    }

    @Override // java.util.AbstractList, java.util.List
    public Float set(int i9, Float f3) {
        y.k(i9, size());
        float[] fArr = this.array;
        int i10 = this.start + i9;
        float f10 = fArr[i10];
        f3.getClass();
        fArr[i10] = f3.floatValue();
        return Float.valueOf(f10);
    }
}
