package com.oplus.systemui.plugins.r8;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableCollection;
import kotlin.jvm.internal.markers.KMutableSet;

/* JADX INFO: loaded from: classes.dex */
public final class B2 implements Collection, Set, KMutableCollection, KMutableSet {
    public int[] b = AbstractC0423o8.E0;
    public Object[] c = AbstractC0423o8.G0;
    public int d;

    public B2(int i) {
        if (i > 0) {
            fr.c(this, i);
        }
    }

    public final Object a(int i) {
        int i2 = this.d;
        Object[] objArr = this.c;
        Object obj = objArr[i];
        if (i2 <= 1) {
            clear();
            return obj;
        }
        int i3 = i2 - 1;
        int[] iArr = this.b;
        if (iArr.length <= 8 || i2 >= iArr.length / 3) {
            if (i < i3) {
                int i4 = i + 1;
                AbstractC0423o8.j(i, i4, iArr, iArr, i2);
                Object[] objArr2 = this.c;
                AbstractC0423o8.k(objArr2, objArr2, i, i4, i2);
            }
            this.c[i3] = null;
        } else {
            fr.c(this, i2 > 8 ? i2 + (i2 >> 1) : 8);
            if (i > 0) {
                AbstractC0423o8.j(0, 0, iArr, this.b, i);
                AbstractC0423o8.m(objArr, this.c, 0, i, 6);
            }
            if (i < i3) {
                int i5 = i + 1;
                AbstractC0423o8.j(i, i5, iArr, this.b, i2);
                AbstractC0423o8.k(objArr, this.c, i, i5, i2);
            }
        }
        if (i2 != this.d) {
            throw new ConcurrentModificationException();
        }
        this.d = i3;
        return obj;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int i;
        int iX;
        int i2 = this.d;
        if (obj == null) {
            Intrinsics.checkNotNullParameter(this, "<this>");
            iX = fr.x(this, null, 0);
            i = 0;
        } else {
            int iHashCode = obj.hashCode();
            i = iHashCode;
            iX = fr.x(this, obj, iHashCode);
        }
        if (iX >= 0) {
            return false;
        }
        int i3 = ~iX;
        int[] iArr = this.b;
        if (i2 >= iArr.length) {
            int i4 = 8;
            if (i2 >= 8) {
                i4 = (i2 >> 1) + i2;
            } else if (i2 < 4) {
                i4 = 4;
            }
            Object[] objArr = this.c;
            fr.c(this, i4);
            if (i2 != this.d) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.b;
            if (iArr2.length != 0) {
                AbstractC0423o8.j(0, 0, iArr, iArr2, iArr.length);
                AbstractC0423o8.m(objArr, this.c, 0, objArr.length, 6);
            }
        }
        if (i3 < i2) {
            int[] iArr3 = this.b;
            int i5 = i3 + 1;
            AbstractC0423o8.j(i5, i3, iArr3, iArr3, i2);
            Object[] objArr2 = this.c;
            AbstractC0423o8.k(objArr2, objArr2, i5, i3, i2);
        }
        int i6 = this.d;
        if (i2 == i6) {
            int[] iArr4 = this.b;
            if (i3 < iArr4.length) {
                iArr4[i3] = i;
                this.c[i3] = obj;
                this.d = i6 + 1;
                return true;
            }
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        int size = elements.size() + this.d;
        int i = this.d;
        int[] iArr = this.b;
        boolean zAdd = false;
        if (iArr.length < size) {
            Object[] objArr = this.c;
            fr.c(this, size);
            int i2 = this.d;
            if (i2 > 0) {
                AbstractC0423o8.j(0, 0, iArr, this.b, i2);
                AbstractC0423o8.m(objArr, this.c, 0, this.d, 6);
            }
        }
        if (this.d != i) {
            throw new ConcurrentModificationException();
        }
        Iterator it = elements.iterator();
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        if (this.d != 0) {
            int[] iArr = AbstractC0423o8.E0;
            Intrinsics.checkNotNullParameter(iArr, "<set-?>");
            this.b = iArr;
            Object[] objArr = AbstractC0423o8.G0;
            Intrinsics.checkNotNullParameter(objArr, "<set-?>");
            this.c = objArr;
            this.d = 0;
        }
        if (this.d != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        int iX;
        if (obj == null) {
            Intrinsics.checkNotNullParameter(this, "<this>");
            iX = fr.x(this, null, 0);
        } else {
            iX = fr.x(this, obj, obj.hashCode());
        }
        return iX >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Iterator it = elements.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set) || this.d != ((Set) obj).size()) {
            return false;
        }
        try {
            int i = this.d;
            for (int i2 = 0; i2 < i; i2++) {
                if (!((Set) obj).contains(this.c[i2])) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.b;
        int i = this.d;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += iArr[i3];
        }
        return i2;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.d <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C0556t2(this);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int iX;
        if (obj == null) {
            Intrinsics.checkNotNullParameter(this, "<this>");
            iX = fr.x(this, null, 0);
        } else {
            iX = fr.x(this, obj, obj.hashCode());
        }
        if (iX < 0) {
            return false;
        }
        a(iX);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Iterator it = elements.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        boolean z = false;
        for (int i = this.d - 1; -1 < i; i--) {
            if (!L6.a0(elements, this.c[i])) {
                a(i);
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.d;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return AbstractC0423o8.n(this.c, 0, this.d);
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.d * 14);
        sb.append('{');
        int i = this.d;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Object obj = this.c[i2];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] result) {
        Intrinsics.checkNotNullParameter(result, "array");
        int i = this.d;
        if (result.length < i) {
            result = (Object[]) Array.newInstance(result.getClass().getComponentType(), i);
        } else if (result.length > i) {
            result[i] = null;
        }
        AbstractC0423o8.k(this.c, result, 0, 0, this.d);
        Intrinsics.checkNotNullExpressionValue(result, "result");
        return result;
    }
}
