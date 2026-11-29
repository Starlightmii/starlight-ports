package com.google.common.primitives;

import com.google.common.base.y;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
final class Chars$CharArrayAsList extends AbstractList<Character> implements RandomAccess, Serializable {
    private static final long serialVersionUID = 0;
    final char[] array;
    final int end;
    final int start;

    public Chars$CharArrayAsList(char[] cArr) {
        this(cArr, 0, cArr.length);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001e A[RETURN, SYNTHETIC] */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        if (obj instanceof Character) {
            char[] cArr = this.array;
            char cCharValue = ((Character) obj).charValue();
            int i9 = this.start;
            int i10 = this.end;
            while (i9 < i10) {
                if (cArr[i9] != cCharValue) {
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
        if (!(obj instanceof Chars$CharArrayAsList)) {
            return super.equals(obj);
        }
        Chars$CharArrayAsList chars$CharArrayAsList = (Chars$CharArrayAsList) obj;
        int size = size();
        if (chars$CharArrayAsList.size() != size) {
            return false;
        }
        for (int i9 = 0; i9 < size; i9++) {
            if (this.array[this.start + i9] != chars$CharArrayAsList.array[chars$CharArrayAsList.start + i9]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iHashCode = 1;
        for (int i9 = this.start; i9 < this.end; i9++) {
            iHashCode = (iHashCode * 31) + Character.hashCode(this.array[i9]);
        }
        return iHashCode;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001e  */
    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (obj instanceof Character) {
            char[] cArr = this.array;
            char cCharValue = ((Character) obj).charValue();
            int i9 = this.start;
            int i10 = this.end;
            while (i9 < i10) {
                if (cArr[i9] != cCharValue) {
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
        if (obj instanceof Character) {
            char[] cArr = this.array;
            char cCharValue = ((Character) obj).charValue();
            int i9 = this.start;
            int i10 = this.end - 1;
            while (i10 >= i9) {
                if (cArr[i10] != cCharValue) {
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
    public List<Character> subList(int i9, int i10) {
        y.n(i9, i10, size());
        if (i9 == i10) {
            return Collections.emptyList();
        }
        char[] cArr = this.array;
        int i11 = this.start;
        return new Chars$CharArrayAsList(cArr, i9 + i11, i11 + i10);
    }

    public char[] toCharArray() {
        return Arrays.copyOfRange(this.array, this.start, this.end);
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        StringBuilder sb2 = new StringBuilder(size() * 3);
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

    public Chars$CharArrayAsList(char[] cArr, int i9, int i10) {
        this.array = cArr;
        this.start = i9;
        this.end = i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public Character get(int i9) {
        y.k(i9, size());
        return Character.valueOf(this.array[this.start + i9]);
    }

    @Override // java.util.AbstractList, java.util.List
    public Character set(int i9, Character ch2) {
        y.k(i9, size());
        char[] cArr = this.array;
        int i10 = this.start + i9;
        char c = cArr[i10];
        ch2.getClass();
        cArr[i10] = ch2.charValue();
        return Character.valueOf(c);
    }
}
