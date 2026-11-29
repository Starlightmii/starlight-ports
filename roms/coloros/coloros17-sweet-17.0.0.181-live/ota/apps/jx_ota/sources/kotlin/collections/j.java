package kotlin.collections;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends g {
    public static final Object[] d = new Object[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10871a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f10872b = d;
    public int c;

    public final void a(int i9, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f10872b.length;
        while (i9 < length && it.hasNext()) {
            this.f10872b[i9] = it.next();
            i9++;
        }
        int i10 = this.f10871a;
        for (int i11 = 0; i11 < i10 && it.hasNext(); i11++) {
            this.f10872b[i11] = it.next();
        }
        this.c = collection.size() + size();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection elements) {
        kotlin.jvm.internal.j.g(elements, "elements");
        if (elements.isEmpty()) {
            return false;
        }
        l();
        b(elements.size() + size());
        a(k(size() + this.f10871a), elements);
        return true;
    }

    public final void addFirst(Object obj) {
        l();
        b(size() + 1);
        int length = this.f10871a;
        if (length == 0) {
            Object[] objArr = this.f10872b;
            kotlin.jvm.internal.j.g(objArr, "<this>");
            length = objArr.length;
        }
        int i9 = length - 1;
        this.f10871a = i9;
        this.f10872b[i9] = obj;
        this.c = size() + 1;
    }

    public final void addLast(Object obj) {
        l();
        b(size() + 1);
        this.f10872b[k(size() + this.f10871a)] = obj;
        this.c = size() + 1;
    }

    public final void b(int i9) {
        if (i9 < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.f10872b;
        if (i9 <= objArr.length) {
            return;
        }
        if (objArr == d) {
            if (i9 < 10) {
                i9 = 10;
            }
            this.f10872b = new Object[i9];
            return;
        }
        b bVar = e.Companion;
        int length = objArr.length;
        bVar.getClass();
        Object[] objArr2 = new Object[b.d(length, i9)];
        Object[] objArr3 = this.f10872b;
        k.M(objArr3, 0, objArr2, this.f10871a, objArr3.length);
        Object[] objArr4 = this.f10872b;
        int length2 = objArr4.length;
        int i10 = this.f10871a;
        k.M(objArr4, length2 - i10, objArr2, 0, i10);
        this.f10871a = 0;
        this.f10872b = objArr2;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            l();
            j(this.f10871a, k(size() + this.f10871a));
        }
        this.f10871a = 0;
        this.c = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i9) {
        b bVar = e.Companion;
        int size = size();
        bVar.getClass();
        b.a(i9, size);
        return this.f10872b[k(this.f10871a + i9)];
    }

    @Override // kotlin.collections.g
    /* JADX INFO: renamed from: getSize */
    public final int getLength() {
        return this.c;
    }

    public final int h(int i9) {
        Object[] objArr = this.f10872b;
        kotlin.jvm.internal.j.g(objArr, "<this>");
        if (i9 == objArr.length - 1) {
            return 0;
        }
        return i9 + 1;
    }

    public final int i(int i9) {
        return i9 < 0 ? i9 + this.f10872b.length : i9;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i9;
        int iK = k(size() + this.f10871a);
        int length = this.f10871a;
        if (length < iK) {
            while (length < iK) {
                if (kotlin.jvm.internal.j.b(obj, this.f10872b[length])) {
                    i9 = this.f10871a;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < iK) {
            return -1;
        }
        int length2 = this.f10872b.length;
        while (length < length2) {
            if (kotlin.jvm.internal.j.b(obj, this.f10872b[length])) {
                i9 = this.f10871a;
            } else {
                length++;
            }
        }
        for (int i10 = 0; i10 < iK; i10++) {
            if (kotlin.jvm.internal.j.b(obj, this.f10872b[i10])) {
                length = i10 + this.f10872b.length;
                i9 = this.f10871a;
            }
        }
        return -1;
        return length - i9;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return size() == 0;
    }

    public final void j(int i9, int i10) {
        if (i9 < i10) {
            k.P(this.f10872b, null, i9, i10);
            return;
        }
        Object[] objArr = this.f10872b;
        Arrays.fill(objArr, i9, objArr.length, (Object) null);
        k.P(this.f10872b, null, 0, i10);
    }

    public final int k(int i9) {
        Object[] objArr = this.f10872b;
        return i9 >= objArr.length ? i9 - objArr.length : i9;
    }

    public final void l() {
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int i9;
        int iK = k(size() + this.f10871a);
        int i10 = this.f10871a;
        if (i10 < iK) {
            length = iK - 1;
            if (i10 <= length) {
                while (!kotlin.jvm.internal.j.b(obj, this.f10872b[length])) {
                    if (length != i10) {
                        length--;
                    }
                }
                i9 = this.f10871a;
                return length - i9;
            }
            return -1;
        }
        if (i10 > iK) {
            for (int i11 = iK - 1; -1 < i11; i11--) {
                if (kotlin.jvm.internal.j.b(obj, this.f10872b[i11])) {
                    length = i11 + this.f10872b.length;
                    i9 = this.f10871a;
                    return length - i9;
                }
            }
            Object[] objArr = this.f10872b;
            kotlin.jvm.internal.j.g(objArr, "<this>");
            length = objArr.length - 1;
            int i12 = this.f10871a;
            if (i12 <= length) {
                while (!kotlin.jvm.internal.j.b(obj, this.f10872b[length])) {
                    if (length != i12) {
                        length--;
                    }
                }
                i9 = this.f10871a;
                return length - i9;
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
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection elements) {
        int iK;
        kotlin.jvm.internal.j.g(elements, "elements");
        boolean z10 = false;
        z10 = false;
        z10 = false;
        if (!isEmpty() && this.f10872b.length != 0) {
            int iK2 = k(size() + this.f10871a);
            int i9 = this.f10871a;
            if (i9 < iK2) {
                iK = i9;
                while (i9 < iK2) {
                    Object obj = this.f10872b[i9];
                    if (elements.contains(obj)) {
                        z10 = true;
                    } else {
                        this.f10872b[iK] = obj;
                        iK++;
                    }
                    i9++;
                }
                k.P(this.f10872b, null, iK, iK2);
            } else {
                int length = this.f10872b.length;
                boolean z11 = false;
                int i10 = i9;
                while (i9 < length) {
                    Object[] objArr = this.f10872b;
                    Object obj2 = objArr[i9];
                    objArr[i9] = null;
                    if (elements.contains(obj2)) {
                        z11 = true;
                    } else {
                        this.f10872b[i10] = obj2;
                        i10++;
                    }
                    i9++;
                }
                iK = k(i10);
                for (int i11 = 0; i11 < iK2; i11++) {
                    Object[] objArr2 = this.f10872b;
                    Object obj3 = objArr2[i11];
                    objArr2[i11] = null;
                    if (elements.contains(obj3)) {
                        z11 = true;
                    } else {
                        this.f10872b[iK] = obj3;
                        iK = h(iK);
                    }
                }
                z10 = z11;
            }
            if (z10) {
                l();
                this.c = i(iK - this.f10871a);
            }
        }
        return z10;
    }

    @Override // kotlin.collections.g
    public final Object removeAt(int i9) {
        b bVar = e.Companion;
        int size = size();
        bVar.getClass();
        b.a(i9, size);
        if (i9 == o.r0(this)) {
            return removeLast();
        }
        if (i9 == 0) {
            return removeFirst();
        }
        l();
        int iK = k(this.f10871a + i9);
        Object obj = this.f10872b[iK];
        if (i9 < (size() >> 1)) {
            int i10 = this.f10871a;
            if (iK >= i10) {
                Object[] objArr = this.f10872b;
                k.M(objArr, i10 + 1, objArr, i10, iK);
            } else {
                Object[] objArr2 = this.f10872b;
                k.M(objArr2, 1, objArr2, 0, iK);
                Object[] objArr3 = this.f10872b;
                objArr3[0] = objArr3[objArr3.length - 1];
                int i11 = this.f10871a;
                k.M(objArr3, i11 + 1, objArr3, i11, objArr3.length - 1);
            }
            Object[] objArr4 = this.f10872b;
            int i12 = this.f10871a;
            objArr4[i12] = null;
            this.f10871a = h(i12);
        } else {
            int iK2 = k(o.r0(this) + this.f10871a);
            if (iK <= iK2) {
                Object[] objArr5 = this.f10872b;
                k.M(objArr5, iK, objArr5, iK + 1, iK2 + 1);
            } else {
                Object[] objArr6 = this.f10872b;
                k.M(objArr6, iK, objArr6, iK + 1, objArr6.length);
                Object[] objArr7 = this.f10872b;
                objArr7[objArr7.length - 1] = objArr7[0];
                k.M(objArr7, 0, objArr7, 1, iK2 + 1);
            }
            this.f10872b[iK2] = null;
        }
        this.c = size() - 1;
        return obj;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        l();
        Object[] objArr = this.f10872b;
        int i9 = this.f10871a;
        Object obj = objArr[i9];
        objArr[i9] = null;
        this.f10871a = h(i9);
        this.c = size() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        l();
        int iK = k(o.r0(this) + this.f10871a);
        Object[] objArr = this.f10872b;
        Object obj = objArr[iK];
        objArr[iK] = null;
        this.c = size() - 1;
        return obj;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i9, int i10) {
        b bVar = e.Companion;
        int size = size();
        bVar.getClass();
        b.c(i9, i10, size);
        int i11 = i10 - i9;
        if (i11 == 0) {
            return;
        }
        if (i11 == size()) {
            clear();
            return;
        }
        if (i11 == 1) {
            remove(i9);
            return;
        }
        l();
        if (i9 < size() - i10) {
            int iK = k((i9 - 1) + this.f10871a);
            int iK2 = k((i10 - 1) + this.f10871a);
            while (i9 > 0) {
                int i12 = iK + 1;
                int iMin = Math.min(i9, Math.min(i12, iK2 + 1));
                Object[] objArr = this.f10872b;
                int i13 = iK2 - iMin;
                int i14 = iK - iMin;
                k.M(objArr, i13 + 1, objArr, i14 + 1, i12);
                iK = i(i14);
                iK2 = i(i13);
                i9 -= iMin;
            }
            int iK3 = k(this.f10871a + i11);
            j(this.f10871a, iK3);
            this.f10871a = iK3;
        } else {
            int iK4 = k(this.f10871a + i10);
            int iK5 = k(this.f10871a + i9);
            int size2 = size();
            while (true) {
                size2 -= i10;
                if (size2 <= 0) {
                    break;
                }
                Object[] objArr2 = this.f10872b;
                i10 = Math.min(size2, Math.min(objArr2.length - iK4, objArr2.length - iK5));
                Object[] objArr3 = this.f10872b;
                int i15 = iK4 + i10;
                k.M(objArr3, iK5, objArr3, iK4, i15);
                iK4 = k(i15);
                iK5 = k(iK5 + i10);
            }
            int iK6 = k(size() + this.f10871a);
            j(i(iK6 - i11), iK6);
        }
        this.c = size() - i11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection elements) {
        int iK;
        kotlin.jvm.internal.j.g(elements, "elements");
        boolean z10 = false;
        z10 = false;
        z10 = false;
        if (!isEmpty() && this.f10872b.length != 0) {
            int iK2 = k(size() + this.f10871a);
            int i9 = this.f10871a;
            if (i9 < iK2) {
                iK = i9;
                while (i9 < iK2) {
                    Object obj = this.f10872b[i9];
                    if (elements.contains(obj)) {
                        this.f10872b[iK] = obj;
                        iK++;
                    } else {
                        z10 = true;
                    }
                    i9++;
                }
                k.P(this.f10872b, null, iK, iK2);
            } else {
                int length = this.f10872b.length;
                boolean z11 = false;
                int i10 = i9;
                while (i9 < length) {
                    Object[] objArr = this.f10872b;
                    Object obj2 = objArr[i9];
                    objArr[i9] = null;
                    if (elements.contains(obj2)) {
                        this.f10872b[i10] = obj2;
                        i10++;
                    } else {
                        z11 = true;
                    }
                    i9++;
                }
                iK = k(i10);
                for (int i11 = 0; i11 < iK2; i11++) {
                    Object[] objArr2 = this.f10872b;
                    Object obj3 = objArr2[i11];
                    objArr2[i11] = null;
                    if (elements.contains(obj3)) {
                        this.f10872b[iK] = obj3;
                        iK = h(iK);
                    } else {
                        z11 = true;
                    }
                }
                z10 = z11;
            }
            if (z10) {
                l();
                this.c = i(iK - this.f10871a);
            }
        }
        return z10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i9, Object obj) {
        b bVar = e.Companion;
        int size = size();
        bVar.getClass();
        b.a(i9, size);
        int iK = k(this.f10871a + i9);
        Object[] objArr = this.f10872b;
        Object obj2 = objArr[iK];
        objArr[iK] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] array) {
        kotlin.jvm.internal.j.g(array, "array");
        if (array.length < size()) {
            Object objNewInstance = Array.newInstance(array.getClass().getComponentType(), size());
            kotlin.jvm.internal.j.e(objNewInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
            array = (Object[]) objNewInstance;
        }
        int iK = k(size() + this.f10871a);
        int i9 = this.f10871a;
        if (i9 < iK) {
            k.M(this.f10872b, 0, array, i9, iK);
        } else if (!isEmpty()) {
            Object[] objArr = this.f10872b;
            k.M(objArr, 0, array, this.f10871a, objArr.length);
            Object[] objArr2 = this.f10872b;
            k.M(objArr2, objArr2.length - this.f10871a, array, 0, iK);
        }
        o9.e.l0(size(), array);
        return array;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i9, Object obj) {
        int length;
        b bVar = e.Companion;
        int size = size();
        bVar.getClass();
        b.b(i9, size);
        if (i9 == size()) {
            addLast(obj);
            return;
        }
        if (i9 == 0) {
            addFirst(obj);
            return;
        }
        l();
        b(size() + 1);
        int iK = k(this.f10871a + i9);
        if (i9 < ((size() + 1) >> 1)) {
            if (iK == 0) {
                Object[] objArr = this.f10872b;
                kotlin.jvm.internal.j.g(objArr, "<this>");
                iK = objArr.length;
            }
            int i10 = iK - 1;
            int i11 = this.f10871a;
            if (i11 == 0) {
                Object[] objArr2 = this.f10872b;
                kotlin.jvm.internal.j.g(objArr2, "<this>");
                length = objArr2.length - 1;
            } else {
                length = i11 - 1;
            }
            int i12 = this.f10871a;
            if (i10 >= i12) {
                Object[] objArr3 = this.f10872b;
                objArr3[length] = objArr3[i12];
                k.M(objArr3, i12, objArr3, i12 + 1, i10 + 1);
            } else {
                Object[] objArr4 = this.f10872b;
                k.M(objArr4, i12 - 1, objArr4, i12, objArr4.length);
                Object[] objArr5 = this.f10872b;
                objArr5[objArr5.length - 1] = objArr5[0];
                k.M(objArr5, 0, objArr5, 1, i10 + 1);
            }
            this.f10872b[i10] = obj;
            this.f10871a = length;
        } else {
            int iK2 = k(size() + this.f10871a);
            if (iK < iK2) {
                Object[] objArr6 = this.f10872b;
                k.M(objArr6, iK + 1, objArr6, iK, iK2);
            } else {
                Object[] objArr7 = this.f10872b;
                k.M(objArr7, 1, objArr7, 0, iK2);
                Object[] objArr8 = this.f10872b;
                objArr8[0] = objArr8[objArr8.length - 1];
                k.M(objArr8, iK + 1, objArr8, iK, objArr8.length - 1);
            }
            this.f10872b[iK] = obj;
        }
        this.c = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i9, Collection elements) {
        kotlin.jvm.internal.j.g(elements, "elements");
        b bVar = e.Companion;
        int size = size();
        bVar.getClass();
        b.b(i9, size);
        if (elements.isEmpty()) {
            return false;
        }
        if (i9 == size()) {
            return addAll(elements);
        }
        l();
        b(elements.size() + size());
        int iK = k(size() + this.f10871a);
        int iK2 = k(this.f10871a + i9);
        int size2 = elements.size();
        if (i9 < ((size() + 1) >> 1)) {
            int i10 = this.f10871a;
            int length = i10 - size2;
            if (iK2 < i10) {
                Object[] objArr = this.f10872b;
                k.M(objArr, length, objArr, i10, objArr.length);
                if (size2 >= iK2) {
                    Object[] objArr2 = this.f10872b;
                    k.M(objArr2, objArr2.length - size2, objArr2, 0, iK2);
                } else {
                    Object[] objArr3 = this.f10872b;
                    k.M(objArr3, objArr3.length - size2, objArr3, 0, size2);
                    Object[] objArr4 = this.f10872b;
                    k.M(objArr4, 0, objArr4, size2, iK2);
                }
            } else if (length >= 0) {
                Object[] objArr5 = this.f10872b;
                k.M(objArr5, length, objArr5, i10, iK2);
            } else {
                Object[] objArr6 = this.f10872b;
                length += objArr6.length;
                int i11 = iK2 - i10;
                int length2 = objArr6.length - length;
                if (length2 >= i11) {
                    k.M(objArr6, length, objArr6, i10, iK2);
                } else {
                    k.M(objArr6, length, objArr6, i10, i10 + length2);
                    Object[] objArr7 = this.f10872b;
                    k.M(objArr7, 0, objArr7, this.f10871a + length2, iK2);
                }
            }
            this.f10871a = length;
            a(i(iK2 - size2), elements);
        } else {
            int i12 = iK2 + size2;
            if (iK2 < iK) {
                int i13 = size2 + iK;
                Object[] objArr8 = this.f10872b;
                if (i13 <= objArr8.length) {
                    k.M(objArr8, i12, objArr8, iK2, iK);
                } else if (i12 >= objArr8.length) {
                    k.M(objArr8, i12 - objArr8.length, objArr8, iK2, iK);
                } else {
                    int length3 = iK - (i13 - objArr8.length);
                    k.M(objArr8, 0, objArr8, length3, iK);
                    Object[] objArr9 = this.f10872b;
                    k.M(objArr9, i12, objArr9, iK2, length3);
                }
            } else {
                Object[] objArr10 = this.f10872b;
                k.M(objArr10, size2, objArr10, 0, iK);
                Object[] objArr11 = this.f10872b;
                if (i12 >= objArr11.length) {
                    k.M(objArr11, i12 - objArr11.length, objArr11, iK2, objArr11.length);
                } else {
                    k.M(objArr11, 0, objArr11, objArr11.length - size2, objArr11.length);
                    Object[] objArr12 = this.f10872b;
                    k.M(objArr12, i12, objArr12, iK2, objArr12.length - size2);
                }
            }
            a(iK2, elements);
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
