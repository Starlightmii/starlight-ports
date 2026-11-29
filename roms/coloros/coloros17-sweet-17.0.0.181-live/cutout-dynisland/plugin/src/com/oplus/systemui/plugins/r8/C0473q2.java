package com.oplus.systemui.plugins.r8;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.q2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0473q2 extends AbstractC0470q {
    public static final Object[] e = new Object[0];
    public int b;
    public Object[] c = e;
    public int d;

    @Override // com.oplus.systemui.plugins.r8.AbstractC0470q
    public final int a() {
        return this.d;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        if (elements.isEmpty()) {
            return false;
        }
        i();
        d(elements.size() + a());
        c(h(a() + this.b), elements);
        return true;
    }

    public final void addFirst(Object obj) {
        i();
        d(this.d + 1);
        int length = this.b;
        if (length == 0) {
            Object[] objArr = this.c;
            Intrinsics.checkNotNullParameter(objArr, "<this>");
            length = objArr.length;
        }
        int i = length - 1;
        this.b = i;
        this.c[i] = obj;
        this.d++;
    }

    public final void addLast(Object obj) {
        i();
        d(a() + 1);
        this.c[h(a() + this.b)] = obj;
        this.d = a() + 1;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0470q
    public final Object b(int i) {
        C0330l c0330l = AbstractC0442p.Companion;
        int i2 = this.d;
        c0330l.getClass();
        C0330l.b(i, i2);
        if (i == H6.R(this)) {
            return removeLast();
        }
        if (i == 0) {
            return removeFirst();
        }
        i();
        int iH = h(this.b + i);
        Object[] objArr = this.c;
        Object obj = objArr[iH];
        if (i < (this.d >> 1)) {
            int i3 = this.b;
            if (iH >= i3) {
                AbstractC0423o8.k(objArr, objArr, i3 + 1, i3, iH);
            } else {
                AbstractC0423o8.k(objArr, objArr, 1, 0, iH);
                Object[] objArr2 = this.c;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i4 = this.b;
                AbstractC0423o8.k(objArr2, objArr2, i4 + 1, i4, objArr2.length - 1);
            }
            Object[] objArr3 = this.c;
            int i5 = this.b;
            objArr3[i5] = null;
            this.b = e(i5);
        } else {
            int iH2 = h(H6.R(this) + this.b);
            if (iH <= iH2) {
                Object[] objArr4 = this.c;
                AbstractC0423o8.k(objArr4, objArr4, iH, iH + 1, iH2 + 1);
            } else {
                Object[] objArr5 = this.c;
                AbstractC0423o8.k(objArr5, objArr5, iH, iH + 1, objArr5.length);
                Object[] objArr6 = this.c;
                objArr6[objArr6.length - 1] = objArr6[0];
                AbstractC0423o8.k(objArr6, objArr6, 0, 1, iH2 + 1);
            }
            this.c[iH2] = null;
        }
        this.d--;
        return obj;
    }

    public final void c(int i, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.c.length;
        while (i < length && it.hasNext()) {
            this.c[i] = it.next();
            i++;
        }
        int i2 = this.b;
        for (int i3 = 0; i3 < i2 && it.hasNext(); i3++) {
            this.c[i3] = it.next();
        }
        this.d = collection.size() + this.d;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            i();
            g(this.b, h(a() + this.b));
        }
        this.b = 0;
        this.d = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(int i) {
        if (i < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.c;
        if (i <= objArr.length) {
            return;
        }
        if (objArr == e) {
            if (i < 10) {
                i = 10;
            }
            this.c = new Object[i];
            return;
        }
        C0330l c0330l = AbstractC0442p.Companion;
        int length = objArr.length;
        c0330l.getClass();
        Object[] objArr2 = new Object[C0330l.e(length, i)];
        Object[] objArr3 = this.c;
        AbstractC0423o8.k(objArr3, objArr2, 0, this.b, objArr3.length);
        Object[] objArr4 = this.c;
        int length2 = objArr4.length;
        int i2 = this.b;
        AbstractC0423o8.k(objArr4, objArr2, length2 - i2, 0, i2);
        this.b = 0;
        this.c = objArr2;
    }

    public final int e(int i) {
        Object[] objArr = this.c;
        Intrinsics.checkNotNullParameter(objArr, "<this>");
        if (i == objArr.length - 1) {
            return 0;
        }
        return i + 1;
    }

    public final int f(int i) {
        return i < 0 ? i + this.c.length : i;
    }

    public final void g(int i, int i2) {
        if (i < i2) {
            AbstractC0423o8.p(this.c, null, i, i2);
            return;
        }
        Object[] objArr = this.c;
        int length = objArr.length;
        Intrinsics.checkNotNullParameter(objArr, "<this>");
        Arrays.fill(objArr, i, length, (Object) null);
        AbstractC0423o8.p(this.c, null, 0, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        C0330l c0330l = AbstractC0442p.Companion;
        int i2 = this.d;
        c0330l.getClass();
        C0330l.b(i, i2);
        return this.c[h(this.b + i)];
    }

    public final int h(int i) {
        Object[] objArr = this.c;
        return i >= objArr.length ? i - objArr.length : i;
    }

    public final void i() {
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i;
        int iH = h(a() + this.b);
        int length = this.b;
        if (length < iH) {
            while (length < iH) {
                if (Intrinsics.areEqual(obj, this.c[length])) {
                    i = this.b;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < iH) {
            return -1;
        }
        int length2 = this.c.length;
        while (length < length2) {
            if (Intrinsics.areEqual(obj, this.c[length])) {
                i = this.b;
            } else {
                length++;
            }
        }
        for (int i2 = 0; i2 < iH; i2++) {
            if (Intrinsics.areEqual(obj, this.c[i2])) {
                length = i2 + this.c.length;
                i = this.b;
            }
        }
        return -1;
        return length - i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return a() == 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int i;
        int iH = h(this.d + this.b);
        int i2 = this.b;
        if (i2 < iH) {
            length = iH - 1;
            if (i2 <= length) {
                while (!Intrinsics.areEqual(obj, this.c[length])) {
                    if (length != i2) {
                        length--;
                    }
                }
                i = this.b;
                return length - i;
            }
            return -1;
        }
        if (i2 > iH) {
            for (int i3 = iH - 1; -1 < i3; i3--) {
                if (Intrinsics.areEqual(obj, this.c[i3])) {
                    length = i3 + this.c.length;
                    i = this.b;
                    return length - i;
                }
            }
            Object[] objArr = this.c;
            Intrinsics.checkNotNullParameter(objArr, "<this>");
            length = objArr.length - 1;
            int i4 = this.b;
            if (i4 <= length) {
                while (!Intrinsics.areEqual(obj, this.c[length])) {
                    if (length != i4) {
                        length--;
                    }
                }
                i = this.b;
                return length - i;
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
    public final boolean removeAll(Collection elements) {
        int iH;
        Intrinsics.checkNotNullParameter(elements, "elements");
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.c.length != 0) {
            int iH2 = h(this.d + this.b);
            int i = this.b;
            if (i < iH2) {
                iH = i;
                while (i < iH2) {
                    Object obj = this.c[i];
                    if (elements.contains(obj)) {
                        z = true;
                    } else {
                        this.c[iH] = obj;
                        iH++;
                    }
                    i++;
                }
                AbstractC0423o8.p(this.c, null, iH, iH2);
            } else {
                int length = this.c.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr = this.c;
                    Object obj2 = objArr[i];
                    objArr[i] = null;
                    if (elements.contains(obj2)) {
                        z2 = true;
                    } else {
                        this.c[i2] = obj2;
                        i2++;
                    }
                    i++;
                }
                iH = h(i2);
                for (int i3 = 0; i3 < iH2; i3++) {
                    Object[] objArr2 = this.c;
                    Object obj3 = objArr2[i3];
                    objArr2[i3] = null;
                    if (elements.contains(obj3)) {
                        z2 = true;
                    } else {
                        this.c[iH] = obj3;
                        iH = e(iH);
                    }
                }
                z = z2;
            }
            if (z) {
                i();
                this.d = f(iH - this.b);
            }
        }
        return z;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        i();
        Object[] objArr = this.c;
        int i = this.b;
        Object obj = objArr[i];
        objArr[i] = null;
        this.b = e(i);
        this.d = a() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        i();
        int iH = h(H6.R(this) + this.b);
        Object[] objArr = this.c;
        Object obj = objArr[iH];
        objArr[iH] = null;
        this.d = a() - 1;
        return obj;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        C0330l c0330l = AbstractC0442p.Companion;
        int i3 = this.d;
        c0330l.getClass();
        C0330l.d(i, i2, i3);
        int i4 = i2 - i;
        if (i4 == 0) {
            return;
        }
        if (i4 == this.d) {
            clear();
            return;
        }
        if (i4 == 1) {
            b(i);
            return;
        }
        i();
        if (i < this.d - i2) {
            int iH = h((i - 1) + this.b);
            int iH2 = h((i2 - 1) + this.b);
            while (i > 0) {
                int i5 = iH + 1;
                int iMin = Math.min(i, Math.min(i5, iH2 + 1));
                Object[] objArr = this.c;
                int i6 = iH2 - iMin;
                int i7 = iH - iMin;
                AbstractC0423o8.k(objArr, objArr, i6 + 1, i7 + 1, i5);
                iH = f(i7);
                iH2 = f(i6);
                i -= iMin;
            }
            int iH3 = h(this.b + i4);
            g(this.b, iH3);
            this.b = iH3;
        } else {
            int iH4 = h(this.b + i2);
            int iH5 = h(this.b + i);
            int i8 = this.d;
            while (true) {
                i8 -= i2;
                if (i8 <= 0) {
                    break;
                }
                Object[] objArr2 = this.c;
                i2 = Math.min(i8, Math.min(objArr2.length - iH4, objArr2.length - iH5));
                Object[] objArr3 = this.c;
                int i9 = iH4 + i2;
                AbstractC0423o8.k(objArr3, objArr3, iH5, iH4, i9);
                iH4 = h(i9);
                iH5 = h(iH5 + i2);
            }
            int iH6 = h(this.d + this.b);
            g(f(iH6 - i4), iH6);
        }
        this.d -= i4;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection elements) {
        int iH;
        Intrinsics.checkNotNullParameter(elements, "elements");
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.c.length != 0) {
            int iH2 = h(this.d + this.b);
            int i = this.b;
            if (i < iH2) {
                iH = i;
                while (i < iH2) {
                    Object obj = this.c[i];
                    if (elements.contains(obj)) {
                        this.c[iH] = obj;
                        iH++;
                    } else {
                        z = true;
                    }
                    i++;
                }
                AbstractC0423o8.p(this.c, null, iH, iH2);
            } else {
                int length = this.c.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr = this.c;
                    Object obj2 = objArr[i];
                    objArr[i] = null;
                    if (elements.contains(obj2)) {
                        this.c[i2] = obj2;
                        i2++;
                    } else {
                        z2 = true;
                    }
                    i++;
                }
                iH = h(i2);
                for (int i3 = 0; i3 < iH2; i3++) {
                    Object[] objArr2 = this.c;
                    Object obj3 = objArr2[i3];
                    objArr2[i3] = null;
                    if (elements.contains(obj3)) {
                        this.c[iH] = obj3;
                        iH = e(iH);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                i();
                this.d = f(iH - this.b);
            }
        }
        return z;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        C0330l c0330l = AbstractC0442p.Companion;
        int i2 = this.d;
        c0330l.getClass();
        C0330l.b(i, i2);
        int iH = h(this.b + i);
        Object[] objArr = this.c;
        Object obj2 = objArr[iH];
        objArr[iH] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[a()]);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int length;
        C0330l c0330l = AbstractC0442p.Companion;
        int i2 = this.d;
        c0330l.getClass();
        C0330l.c(i, i2);
        if (i == this.d) {
            addLast(obj);
            return;
        }
        if (i == 0) {
            addFirst(obj);
            return;
        }
        i();
        d(this.d + 1);
        int iH = h(this.b + i);
        int i3 = this.d;
        if (i < ((i3 + 1) >> 1)) {
            if (iH == 0) {
                Object[] objArr = this.c;
                Intrinsics.checkNotNullParameter(objArr, "<this>");
                iH = objArr.length;
            }
            int i4 = iH - 1;
            int i5 = this.b;
            if (i5 == 0) {
                Object[] objArr2 = this.c;
                Intrinsics.checkNotNullParameter(objArr2, "<this>");
                length = objArr2.length - 1;
            } else {
                length = i5 - 1;
            }
            int i6 = this.b;
            if (i4 >= i6) {
                Object[] objArr3 = this.c;
                objArr3[length] = objArr3[i6];
                AbstractC0423o8.k(objArr3, objArr3, i6, i6 + 1, i4 + 1);
            } else {
                Object[] objArr4 = this.c;
                AbstractC0423o8.k(objArr4, objArr4, i6 - 1, i6, objArr4.length);
                Object[] objArr5 = this.c;
                objArr5[objArr5.length - 1] = objArr5[0];
                AbstractC0423o8.k(objArr5, objArr5, 0, 1, i4 + 1);
            }
            this.c[i4] = obj;
            this.b = length;
        } else {
            int iH2 = h(i3 + this.b);
            if (iH < iH2) {
                Object[] objArr6 = this.c;
                AbstractC0423o8.k(objArr6, objArr6, iH + 1, iH, iH2);
            } else {
                Object[] objArr7 = this.c;
                AbstractC0423o8.k(objArr7, objArr7, 1, 0, iH2);
                Object[] objArr8 = this.c;
                objArr8[0] = objArr8[objArr8.length - 1];
                AbstractC0423o8.k(objArr8, objArr8, iH + 1, iH, objArr8.length - 1);
            }
            this.c[iH] = obj;
        }
        this.d++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        int length = array.length;
        int i = this.d;
        if (length < i) {
            Intrinsics.checkNotNullParameter(array, "reference");
            Object objNewInstance = Array.newInstance(array.getClass().getComponentType(), i);
            Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
            array = (Object[]) objNewInstance;
        }
        int iH = h(this.d + this.b);
        int i2 = this.b;
        if (i2 < iH) {
            AbstractC0423o8.m(this.c, array, i2, iH, 2);
        } else if (!isEmpty()) {
            Object[] objArr = this.c;
            AbstractC0423o8.k(objArr, array, 0, this.b, objArr.length);
            Object[] objArr2 = this.c;
            AbstractC0423o8.k(objArr2, array, objArr2.length - this.b, 0, iH);
        }
        int i3 = this.d;
        Intrinsics.checkNotNullParameter(array, "array");
        if (i3 < array.length) {
            array[i3] = null;
        }
        return array;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        C0330l c0330l = AbstractC0442p.Companion;
        int i2 = this.d;
        c0330l.getClass();
        C0330l.c(i, i2);
        if (elements.isEmpty()) {
            return false;
        }
        if (i == this.d) {
            return addAll(elements);
        }
        i();
        d(elements.size() + this.d);
        int iH = h(this.d + this.b);
        int iH2 = h(this.b + i);
        int size = elements.size();
        if (i < ((this.d + 1) >> 1)) {
            int i3 = this.b;
            int length = i3 - size;
            if (iH2 < i3) {
                Object[] objArr = this.c;
                AbstractC0423o8.k(objArr, objArr, length, i3, objArr.length);
                if (size >= iH2) {
                    Object[] objArr2 = this.c;
                    AbstractC0423o8.k(objArr2, objArr2, objArr2.length - size, 0, iH2);
                } else {
                    Object[] objArr3 = this.c;
                    AbstractC0423o8.k(objArr3, objArr3, objArr3.length - size, 0, size);
                    Object[] objArr4 = this.c;
                    AbstractC0423o8.k(objArr4, objArr4, 0, size, iH2);
                }
            } else if (length >= 0) {
                Object[] objArr5 = this.c;
                AbstractC0423o8.k(objArr5, objArr5, length, i3, iH2);
            } else {
                Object[] objArr6 = this.c;
                length += objArr6.length;
                int i4 = iH2 - i3;
                int length2 = objArr6.length - length;
                if (length2 >= i4) {
                    AbstractC0423o8.k(objArr6, objArr6, length, i3, iH2);
                } else {
                    AbstractC0423o8.k(objArr6, objArr6, length, i3, i3 + length2);
                    Object[] objArr7 = this.c;
                    AbstractC0423o8.k(objArr7, objArr7, 0, this.b + length2, iH2);
                }
            }
            this.b = length;
            c(f(iH2 - size), elements);
            return true;
        }
        int i5 = iH2 + size;
        if (iH2 < iH) {
            int i6 = size + iH;
            Object[] objArr8 = this.c;
            if (i6 <= objArr8.length) {
                AbstractC0423o8.k(objArr8, objArr8, i5, iH2, iH);
            } else if (i5 >= objArr8.length) {
                AbstractC0423o8.k(objArr8, objArr8, i5 - objArr8.length, iH2, iH);
            } else {
                int length3 = iH - (i6 - objArr8.length);
                AbstractC0423o8.k(objArr8, objArr8, 0, length3, iH);
                Object[] objArr9 = this.c;
                AbstractC0423o8.k(objArr9, objArr9, i5, iH2, length3);
            }
        } else {
            Object[] objArr10 = this.c;
            AbstractC0423o8.k(objArr10, objArr10, size, 0, iH);
            Object[] objArr11 = this.c;
            if (i5 >= objArr11.length) {
                AbstractC0423o8.k(objArr11, objArr11, i5 - objArr11.length, iH2, objArr11.length);
            } else {
                AbstractC0423o8.k(objArr11, objArr11, 0, objArr11.length - size, objArr11.length);
                Object[] objArr12 = this.c;
                AbstractC0423o8.k(objArr12, objArr12, i5, iH2, objArr12.length - size);
            }
        }
        c(iH2, elements);
        return true;
    }
}
