package x9;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class i extends f {
    public static final Object[] d = new Object[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f10709b = d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10710c;

    @Override // x9.f
    public final int a() {
        return this.f10710c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        ka.i.e(collection, "elements");
        if (collection.isEmpty()) {
            return false;
        }
        d(collection.size() + a());
        c(f(a() + this.f10708a), collection);
        return true;
    }

    public final void addFirst(Object obj) {
        d(this.f10710c + 1);
        int length = this.f10708a;
        if (length == 0) {
            Object[] objArr = this.f10709b;
            ka.i.e(objArr, "<this>");
            length = objArr.length;
        }
        int i7 = length - 1;
        this.f10708a = i7;
        this.f10709b[i7] = obj;
        this.f10710c++;
    }

    public final void addLast(Object obj) {
        d(a() + 1);
        this.f10709b[f(a() + this.f10708a)] = obj;
        this.f10710c = a() + 1;
    }

    @Override // x9.f
    public final Object b(int i7) {
        b bVar = e.Companion;
        int i10 = this.f10710c;
        bVar.getClass();
        b.a(i7, i10);
        if (i7 == m.w(this)) {
            return removeLast();
        }
        if (i7 == 0) {
            return removeFirst();
        }
        int iF = f(this.f10708a + i7);
        Object[] objArr = this.f10709b;
        Object obj = objArr[iF];
        if (i7 < (this.f10710c >> 1)) {
            int i11 = this.f10708a;
            if (iF >= i11) {
                j.B(i11 + 1, i11, objArr, iF, objArr);
            } else {
                j.B(1, 0, objArr, iF, objArr);
                Object[] objArr2 = this.f10709b;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i12 = this.f10708a;
                j.B(i12 + 1, i12, objArr2, objArr2.length - 1, objArr2);
            }
            Object[] objArr3 = this.f10709b;
            int i13 = this.f10708a;
            objArr3[i13] = null;
            this.f10708a = e(i13);
        } else {
            int iF2 = f(m.w(this) + this.f10708a);
            if (iF <= iF2) {
                Object[] objArr4 = this.f10709b;
                j.B(iF, iF + 1, objArr4, iF2 + 1, objArr4);
            } else {
                Object[] objArr5 = this.f10709b;
                j.B(iF, iF + 1, objArr5, objArr5.length, objArr5);
                Object[] objArr6 = this.f10709b;
                objArr6[objArr6.length - 1] = objArr6[0];
                j.B(0, 1, objArr6, iF2 + 1, objArr6);
            }
            this.f10709b[iF2] = null;
        }
        this.f10710c--;
        return obj;
    }

    public final void c(int i7, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f10709b.length;
        while (i7 < length && it.hasNext()) {
            this.f10709b[i7] = it.next();
            i7++;
        }
        int i10 = this.f10708a;
        for (int i11 = 0; i11 < i10 && it.hasNext(); i11++) {
            this.f10709b[i11] = it.next();
        }
        this.f10710c = collection.size() + this.f10710c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        int iF = f(this.f10710c + this.f10708a);
        int i7 = this.f10708a;
        if (i7 < iF) {
            j.G(this.f10709b, null, i7, iF);
        } else if (!isEmpty()) {
            Object[] objArr = this.f10709b;
            Arrays.fill(objArr, this.f10708a, objArr.length, (Object) null);
            j.G(this.f10709b, null, 0, iF);
        }
        this.f10708a = 0;
        this.f10710c = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(int i7) {
        if (i7 < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.f10709b;
        if (i7 <= objArr.length) {
            return;
        }
        if (objArr == d) {
            if (i7 < 10) {
                i7 = 10;
            }
            this.f10709b = new Object[i7];
            return;
        }
        b bVar = e.Companion;
        int length = objArr.length;
        bVar.getClass();
        Object[] objArr2 = new Object[b.d(length, i7)];
        Object[] objArr3 = this.f10709b;
        j.B(0, this.f10708a, objArr3, objArr3.length, objArr2);
        Object[] objArr4 = this.f10709b;
        int length2 = objArr4.length;
        int i10 = this.f10708a;
        j.B(length2 - i10, 0, objArr4, i10, objArr2);
        this.f10708a = 0;
        this.f10709b = objArr2;
    }

    public final int e(int i7) {
        Object[] objArr = this.f10709b;
        ka.i.e(objArr, "<this>");
        if (i7 == objArr.length - 1) {
            return 0;
        }
        return i7 + 1;
    }

    public final int f(int i7) {
        Object[] objArr = this.f10709b;
        return i7 >= objArr.length ? i7 - objArr.length : i7;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i7) {
        b bVar = e.Companion;
        int i10 = this.f10710c;
        bVar.getClass();
        b.a(i7, i10);
        return this.f10709b[f(this.f10708a + i7)];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i7;
        int iF = f(a() + this.f10708a);
        int length = this.f10708a;
        if (length < iF) {
            while (length < iF) {
                if (ka.i.a(obj, this.f10709b[length])) {
                    i7 = this.f10708a;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < iF) {
            return -1;
        }
        int length2 = this.f10709b.length;
        while (length < length2) {
            if (ka.i.a(obj, this.f10709b[length])) {
                i7 = this.f10708a;
            } else {
                length++;
            }
        }
        for (int i10 = 0; i10 < iF; i10++) {
            if (ka.i.a(obj, this.f10709b[i10])) {
                length = i10 + this.f10709b.length;
                i7 = this.f10708a;
            }
        }
        return -1;
        return length - i7;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return a() == 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int i7;
        int iF = f(this.f10710c + this.f10708a);
        int i10 = this.f10708a;
        if (i10 < iF) {
            length = iF - 1;
            if (i10 <= length) {
                while (!ka.i.a(obj, this.f10709b[length])) {
                    if (length != i10) {
                        length--;
                    }
                }
                i7 = this.f10708a;
                return length - i7;
            }
            return -1;
        }
        if (i10 > iF) {
            for (int i11 = iF - 1; -1 < i11; i11--) {
                if (ka.i.a(obj, this.f10709b[i11])) {
                    length = i11 + this.f10709b.length;
                    i7 = this.f10708a;
                    return length - i7;
                }
            }
            Object[] objArr = this.f10709b;
            ka.i.e(objArr, "<this>");
            length = objArr.length - 1;
            int i12 = this.f10708a;
            if (i12 <= length) {
                while (!ka.i.a(obj, this.f10709b[length])) {
                    if (length != i12) {
                        length--;
                    }
                }
                i7 = this.f10708a;
                return length - i7;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        b(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int iF;
        ka.i.e(collection, "elements");
        boolean z10 = false;
        z10 = false;
        z10 = false;
        if (!isEmpty() && this.f10709b.length != 0) {
            int iF2 = f(this.f10710c + this.f10708a);
            int i7 = this.f10708a;
            if (i7 < iF2) {
                iF = i7;
                while (i7 < iF2) {
                    Object obj = this.f10709b[i7];
                    if (collection.contains(obj)) {
                        z10 = true;
                    } else {
                        this.f10709b[iF] = obj;
                        iF++;
                    }
                    i7++;
                }
                j.G(this.f10709b, null, iF, iF2);
            } else {
                int length = this.f10709b.length;
                boolean z11 = false;
                int i10 = i7;
                while (i7 < length) {
                    Object[] objArr = this.f10709b;
                    Object obj2 = objArr[i7];
                    objArr[i7] = null;
                    if (collection.contains(obj2)) {
                        z11 = true;
                    } else {
                        this.f10709b[i10] = obj2;
                        i10++;
                    }
                    i7++;
                }
                iF = f(i10);
                for (int i11 = 0; i11 < iF2; i11++) {
                    Object[] objArr2 = this.f10709b;
                    Object obj3 = objArr2[i11];
                    objArr2[i11] = null;
                    if (collection.contains(obj3)) {
                        z11 = true;
                    } else {
                        this.f10709b[iF] = obj3;
                        iF = e(iF);
                    }
                }
                z10 = z11;
            }
            if (z10) {
                int length2 = iF - this.f10708a;
                if (length2 < 0) {
                    length2 += this.f10709b.length;
                }
                this.f10710c = length2;
            }
        }
        return z10;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        Object[] objArr = this.f10709b;
        int i7 = this.f10708a;
        Object obj = objArr[i7];
        objArr[i7] = null;
        this.f10708a = e(i7);
        this.f10710c = a() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        int iF = f(m.w(this) + this.f10708a);
        Object[] objArr = this.f10709b;
        Object obj = objArr[iF];
        objArr[iF] = null;
        this.f10710c = a() - 1;
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int iF;
        ka.i.e(collection, "elements");
        boolean z10 = false;
        z10 = false;
        z10 = false;
        if (!isEmpty() && this.f10709b.length != 0) {
            int iF2 = f(this.f10710c + this.f10708a);
            int i7 = this.f10708a;
            if (i7 < iF2) {
                iF = i7;
                while (i7 < iF2) {
                    Object obj = this.f10709b[i7];
                    if (collection.contains(obj)) {
                        this.f10709b[iF] = obj;
                        iF++;
                    } else {
                        z10 = true;
                    }
                    i7++;
                }
                j.G(this.f10709b, null, iF, iF2);
            } else {
                int length = this.f10709b.length;
                boolean z11 = false;
                int i10 = i7;
                while (i7 < length) {
                    Object[] objArr = this.f10709b;
                    Object obj2 = objArr[i7];
                    objArr[i7] = null;
                    if (collection.contains(obj2)) {
                        this.f10709b[i10] = obj2;
                        i10++;
                    } else {
                        z11 = true;
                    }
                    i7++;
                }
                iF = f(i10);
                for (int i11 = 0; i11 < iF2; i11++) {
                    Object[] objArr2 = this.f10709b;
                    Object obj3 = objArr2[i11];
                    objArr2[i11] = null;
                    if (collection.contains(obj3)) {
                        this.f10709b[iF] = obj3;
                        iF = e(iF);
                    } else {
                        z11 = true;
                    }
                }
                z10 = z11;
            }
            if (z10) {
                int length2 = iF - this.f10708a;
                if (length2 < 0) {
                    length2 += this.f10709b.length;
                }
                this.f10710c = length2;
            }
        }
        return z10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i7, Object obj) {
        b bVar = e.Companion;
        int i10 = this.f10710c;
        bVar.getClass();
        b.a(i7, i10);
        int iF = f(this.f10708a + i7);
        Object[] objArr = this.f10709b;
        Object obj2 = objArr[iF];
        objArr[iF] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[a()]);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i7, Object obj) {
        int length;
        b bVar = e.Companion;
        int i10 = this.f10710c;
        bVar.getClass();
        b.b(i7, i10);
        int i11 = this.f10710c;
        if (i7 == i11) {
            addLast(obj);
            return;
        }
        if (i7 == 0) {
            addFirst(obj);
            return;
        }
        d(i11 + 1);
        int iF = f(this.f10708a + i7);
        int i12 = this.f10710c;
        if (i7 < ((i12 + 1) >> 1)) {
            if (iF == 0) {
                Object[] objArr = this.f10709b;
                ka.i.e(objArr, "<this>");
                iF = objArr.length;
            }
            int i13 = iF - 1;
            int i14 = this.f10708a;
            if (i14 == 0) {
                Object[] objArr2 = this.f10709b;
                ka.i.e(objArr2, "<this>");
                length = objArr2.length - 1;
            } else {
                length = i14 - 1;
            }
            int i15 = this.f10708a;
            if (i13 >= i15) {
                Object[] objArr3 = this.f10709b;
                objArr3[length] = objArr3[i15];
                j.B(i15, i15 + 1, objArr3, i13 + 1, objArr3);
            } else {
                Object[] objArr4 = this.f10709b;
                j.B(i15 - 1, i15, objArr4, objArr4.length, objArr4);
                Object[] objArr5 = this.f10709b;
                objArr5[objArr5.length - 1] = objArr5[0];
                j.B(0, 1, objArr5, i13 + 1, objArr5);
            }
            this.f10709b[i13] = obj;
            this.f10708a = length;
        } else {
            int iF2 = f(i12 + this.f10708a);
            if (iF < iF2) {
                Object[] objArr6 = this.f10709b;
                j.B(iF + 1, iF, objArr6, iF2, objArr6);
            } else {
                Object[] objArr7 = this.f10709b;
                j.B(1, 0, objArr7, iF2, objArr7);
                Object[] objArr8 = this.f10709b;
                objArr8[0] = objArr8[objArr8.length - 1];
                j.B(iF + 1, iF, objArr8, objArr8.length - 1, objArr8);
            }
            this.f10709b[iF] = obj;
        }
        this.f10710c++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        ka.i.e(objArr, "array");
        int length = objArr.length;
        int i7 = this.f10710c;
        if (length < i7) {
            Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), i7);
            ka.i.c(objNewInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
            objArr = (Object[]) objNewInstance;
        }
        Object[] objArr2 = objArr;
        int iF = f(this.f10710c + this.f10708a);
        int i10 = this.f10708a;
        if (i10 < iF) {
            j.D(this.f10709b, objArr2, 0, i10, iF, 2);
        } else if (!isEmpty()) {
            Object[] objArr3 = this.f10709b;
            j.B(0, this.f10708a, objArr3, objArr3.length, objArr2);
            Object[] objArr4 = this.f10709b;
            j.B(objArr4.length - this.f10708a, 0, objArr4, iF, objArr2);
        }
        int i11 = this.f10710c;
        if (i11 < objArr2.length) {
            objArr2[i11] = null;
        }
        return objArr2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i7, Collection collection) {
        ka.i.e(collection, "elements");
        b bVar = e.Companion;
        int i10 = this.f10710c;
        bVar.getClass();
        b.b(i7, i10);
        if (collection.isEmpty()) {
            return false;
        }
        int i11 = this.f10710c;
        if (i7 == i11) {
            return addAll(collection);
        }
        d(collection.size() + i11);
        int iF = f(this.f10710c + this.f10708a);
        int iF2 = f(this.f10708a + i7);
        int size = collection.size();
        if (i7 < ((this.f10710c + 1) >> 1)) {
            int i12 = this.f10708a;
            int length = i12 - size;
            if (iF2 < i12) {
                Object[] objArr = this.f10709b;
                j.B(length, i12, objArr, objArr.length, objArr);
                if (size >= iF2) {
                    Object[] objArr2 = this.f10709b;
                    j.B(objArr2.length - size, 0, objArr2, iF2, objArr2);
                } else {
                    Object[] objArr3 = this.f10709b;
                    j.B(objArr3.length - size, 0, objArr3, size, objArr3);
                    Object[] objArr4 = this.f10709b;
                    j.B(0, size, objArr4, iF2, objArr4);
                }
            } else if (length >= 0) {
                Object[] objArr5 = this.f10709b;
                j.B(length, i12, objArr5, iF2, objArr5);
            } else {
                Object[] objArr6 = this.f10709b;
                length += objArr6.length;
                int i13 = iF2 - i12;
                int length2 = objArr6.length - length;
                if (length2 >= i13) {
                    j.B(length, i12, objArr6, iF2, objArr6);
                } else {
                    j.B(length, i12, objArr6, i12 + length2, objArr6);
                    Object[] objArr7 = this.f10709b;
                    j.B(0, this.f10708a + length2, objArr7, iF2, objArr7);
                }
            }
            this.f10708a = length;
            int length3 = iF2 - size;
            if (length3 < 0) {
                length3 += this.f10709b.length;
            }
            c(length3, collection);
            return true;
        }
        int i14 = iF2 + size;
        if (iF2 < iF) {
            int i15 = size + iF;
            Object[] objArr8 = this.f10709b;
            if (i15 <= objArr8.length) {
                j.B(i14, iF2, objArr8, iF, objArr8);
            } else if (i14 >= objArr8.length) {
                j.B(i14 - objArr8.length, iF2, objArr8, iF, objArr8);
            } else {
                int length4 = iF - (i15 - objArr8.length);
                j.B(0, length4, objArr8, iF, objArr8);
                Object[] objArr9 = this.f10709b;
                j.B(i14, iF2, objArr9, length4, objArr9);
            }
        } else {
            Object[] objArr10 = this.f10709b;
            j.B(size, 0, objArr10, iF, objArr10);
            Object[] objArr11 = this.f10709b;
            if (i14 >= objArr11.length) {
                j.B(i14 - objArr11.length, iF2, objArr11, objArr11.length, objArr11);
            } else {
                j.B(0, objArr11.length - size, objArr11, objArr11.length, objArr11);
                Object[] objArr12 = this.f10709b;
                j.B(i14, iF2, objArr12, objArr12.length - size, objArr12);
            }
        }
        c(iF2, collection);
        return true;
    }
}
