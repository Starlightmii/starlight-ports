package kotlin.collections;

import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
public final class z extends e implements RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f10881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10882b;
    public int c;
    public int d;

    public z(Object[] objArr, int i9) {
        this.f10881a = objArr;
        if (i9 < 0) {
            throw new IllegalArgumentException(androidx.view.e.f(i9, "ring buffer filled size should not be negative but it is ").toString());
        }
        if (i9 <= objArr.length) {
            this.f10882b = objArr.length;
            this.d = i9;
        } else {
            StringBuilder sbR = androidx.view.e.r(i9, "ring buffer filled size: ", " cannot be larger than the buffer size: ");
            sbR.append(objArr.length);
            throw new IllegalArgumentException(sbR.toString().toString());
        }
    }

    public final void a(int i9) {
        if (i9 < 0) {
            throw new IllegalArgumentException(androidx.view.e.f(i9, "n shouldn't be negative but it is ").toString());
        }
        if (i9 > size()) {
            StringBuilder sbR = androidx.view.e.r(i9, "n shouldn't be greater than the buffer size: n = ", ", size = ");
            sbR.append(size());
            throw new IllegalArgumentException(sbR.toString().toString());
        }
        if (i9 > 0) {
            int i10 = this.c;
            int i11 = this.f10882b;
            int i12 = (i10 + i9) % i11;
            Object[] objArr = this.f10881a;
            if (i10 > i12) {
                k.P(objArr, null, i10, i11);
                Arrays.fill(objArr, 0, i12, (Object) null);
            } else {
                k.P(objArr, null, i10, i12);
            }
            this.c = i12;
            this.d = size() - i9;
        }
    }

    @Override // java.util.List
    public final Object get(int i9) {
        b bVar = e.Companion;
        int size = size();
        bVar.getClass();
        b.a(i9, size);
        return this.f10881a[(this.c + i9) % this.f10882b];
    }

    @Override // kotlin.collections.AbstractCollection
    public final int getSize() {
        return this.d;
    }

    @Override // kotlin.collections.e, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new y(this);
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public final Object[] toArray(Object[] array) {
        Object[] objArr;
        kotlin.jvm.internal.j.g(array, "array");
        if (array.length < size()) {
            array = Arrays.copyOf(array, size());
            kotlin.jvm.internal.j.f(array, "copyOf(...)");
        }
        int size = size();
        int i9 = this.c;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            objArr = this.f10881a;
            if (i11 >= size || i9 >= this.f10882b) {
                break;
            }
            array[i11] = objArr[i9];
            i11++;
            i9++;
        }
        while (i11 < size) {
            array[i11] = objArr[i10];
            i11++;
            i10++;
        }
        o9.e.l0(size, array);
        return array;
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
