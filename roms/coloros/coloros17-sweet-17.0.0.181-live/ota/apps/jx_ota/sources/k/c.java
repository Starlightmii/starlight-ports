package k;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Collection, Set {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f10551e = new int[0];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Object[] f10552f = new Object[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Object[] f10553g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f10554h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Object[] f10555i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static int f10556j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f10557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f10558b;
    public int c;
    public a d;

    public c(int i9) {
        if (i9 == 0) {
            this.f10557a = f10551e;
            this.f10558b = f10552f;
        } else {
            a(i9);
        }
        this.c = 0;
    }

    public static void b(int[] iArr, Object[] objArr, int i9) {
        if (iArr.length == 8) {
            synchronized (c.class) {
                try {
                    if (f10556j < 10) {
                        objArr[0] = f10555i;
                        objArr[1] = iArr;
                        for (int i10 = i9 - 1; i10 >= 2; i10--) {
                            objArr[i10] = null;
                        }
                        f10555i = objArr;
                        f10556j++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (c.class) {
                try {
                    if (f10554h < 10) {
                        objArr[0] = f10553g;
                        objArr[1] = iArr;
                        for (int i11 = i9 - 1; i11 >= 2; i11--) {
                            objArr[i11] = null;
                        }
                        f10553g = objArr;
                        f10554h++;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final void a(int i9) {
        if (i9 == 8) {
            synchronized (c.class) {
                try {
                    Object[] objArr = f10555i;
                    if (objArr != null) {
                        this.f10558b = objArr;
                        f10555i = (Object[]) objArr[0];
                        this.f10557a = (int[]) objArr[1];
                        objArr[1] = null;
                        objArr[0] = null;
                        f10556j--;
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (i9 == 4) {
            synchronized (c.class) {
                try {
                    Object[] objArr2 = f10553g;
                    if (objArr2 != null) {
                        this.f10558b = objArr2;
                        f10553g = (Object[]) objArr2[0];
                        this.f10557a = (int[]) objArr2[1];
                        objArr2[1] = null;
                        objArr2[0] = null;
                        f10554h--;
                        return;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        this.f10557a = new int[i9];
        this.f10558b = new Object[i9];
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int i9;
        int iH;
        if (obj == null) {
            iH = i();
            i9 = 0;
        } else {
            int iHashCode = obj.hashCode();
            i9 = iHashCode;
            iH = h(iHashCode, obj);
        }
        if (iH >= 0) {
            return false;
        }
        int i10 = ~iH;
        int i11 = this.c;
        int[] iArr = this.f10557a;
        if (i11 >= iArr.length) {
            int i12 = 8;
            if (i11 >= 8) {
                i12 = (i11 >> 1) + i11;
            } else if (i11 < 4) {
                i12 = 4;
            }
            Object[] objArr = this.f10558b;
            a(i12);
            int[] iArr2 = this.f10557a;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.f10558b, 0, objArr.length);
            }
            b(iArr, objArr, this.c);
        }
        int i13 = this.c;
        if (i10 < i13) {
            int[] iArr3 = this.f10557a;
            int i14 = i10 + 1;
            System.arraycopy(iArr3, i10, iArr3, i14, i13 - i10);
            Object[] objArr2 = this.f10558b;
            System.arraycopy(objArr2, i10, objArr2, i14, this.c - i10);
        }
        this.f10557a[i10] = i9;
        this.f10558b[i10] = obj;
        this.c++;
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        int size = collection.size() + this.c;
        int[] iArr = this.f10557a;
        boolean zAdd = false;
        if (iArr.length < size) {
            Object[] objArr = this.f10558b;
            a(size);
            int i9 = this.c;
            if (i9 > 0) {
                System.arraycopy(iArr, 0, this.f10557a, 0, i9);
                System.arraycopy(objArr, 0, this.f10558b, 0, this.c);
            }
            b(iArr, objArr, this.c);
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        int i9 = this.c;
        if (i9 != 0) {
            b(this.f10557a, this.f10558b, i9);
            this.f10557a = f10551e;
            this.f10558b = f10552f;
            this.c = 0;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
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
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (this.c != set.size()) {
                return false;
            }
            for (int i9 = 0; i9 < this.c; i9++) {
                try {
                    if (!set.contains(this.f10558b[i9])) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    public final int h(int i9, Object obj) {
        int i10 = this.c;
        if (i10 == 0) {
            return -1;
        }
        int iA = d.a(i10, i9, this.f10557a);
        if (iA < 0 || obj.equals(this.f10558b[iA])) {
            return iA;
        }
        int i11 = iA + 1;
        while (i11 < i10 && this.f10557a[i11] == i9) {
            if (obj.equals(this.f10558b[i11])) {
                return i11;
            }
            i11++;
        }
        for (int i12 = iA - 1; i12 >= 0 && this.f10557a[i12] == i9; i12--) {
            if (obj.equals(this.f10558b[i12])) {
                return i12;
            }
        }
        return ~i11;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.f10557a;
        int i9 = this.c;
        int i10 = 0;
        for (int i11 = 0; i11 < i9; i11++) {
            i10 += iArr[i11];
        }
        return i10;
    }

    public final int i() {
        int i9 = this.c;
        if (i9 == 0) {
            return -1;
        }
        int iA = d.a(i9, 0, this.f10557a);
        if (iA < 0 || this.f10558b[iA] == null) {
            return iA;
        }
        int i10 = iA + 1;
        while (i10 < i9 && this.f10557a[i10] == 0) {
            if (this.f10558b[i10] == null) {
                return i10;
            }
            i10++;
        }
        for (int i11 = iA - 1; i11 >= 0 && this.f10557a[i11] == 0; i11--) {
            if (this.f10558b[i11] == null) {
                return i11;
            }
        }
        return ~i10;
    }

    public final int indexOf(Object obj) {
        return obj == null ? i() : h(obj.hashCode(), obj);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.c <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        if (this.d == null) {
            this.d = new a(this, 1);
        }
        a aVar = this.d;
        if (((g) aVar.f2751b) == null) {
            aVar.f2751b = new g(aVar, 1);
        }
        return ((g) aVar.f2751b).iterator();
    }

    public final void j(int i9) {
        Object[] objArr = this.f10558b;
        Object obj = objArr[i9];
        int i10 = this.c;
        if (i10 <= 1) {
            b(this.f10557a, objArr, i10);
            this.f10557a = f10551e;
            this.f10558b = f10552f;
            this.c = 0;
            return;
        }
        int[] iArr = this.f10557a;
        if (iArr.length <= 8 || i10 >= iArr.length / 3) {
            int i11 = i10 - 1;
            this.c = i11;
            if (i9 < i11) {
                int i12 = i9 + 1;
                System.arraycopy(iArr, i12, iArr, i9, i11 - i9);
                Object[] objArr2 = this.f10558b;
                System.arraycopy(objArr2, i12, objArr2, i9, this.c - i9);
            }
            this.f10558b[this.c] = null;
            return;
        }
        a(i10 > 8 ? i10 + (i10 >> 1) : 8);
        this.c--;
        if (i9 > 0) {
            System.arraycopy(iArr, 0, this.f10557a, 0, i9);
            System.arraycopy(objArr, 0, this.f10558b, 0, i9);
        }
        int i13 = this.c;
        if (i9 < i13) {
            int i14 = i9 + 1;
            System.arraycopy(iArr, i14, this.f10557a, i9, i13 - i9);
            System.arraycopy(objArr, i14, this.f10558b, i9, this.c - i9);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        j(iIndexOf);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        boolean z10 = false;
        for (int i9 = this.c - 1; i9 >= 0; i9--) {
            if (!collection.contains(this.f10558b[i9])) {
                j(i9);
                z10 = true;
            }
        }
        return z10;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.c;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        int i9 = this.c;
        Object[] objArr = new Object[i9];
        System.arraycopy(this.f10558b, 0, objArr, 0, i9);
        return objArr;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.c * 14);
        sb2.append('{');
        for (int i9 = 0; i9 < this.c; i9++) {
            if (i9 > 0) {
                sb2.append(", ");
            }
            Object obj = this.f10558b[i9];
            if (obj != this) {
                sb2.append(obj);
            } else {
                sb2.append("(this Set)");
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        if (objArr.length < this.c) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), this.c);
        }
        System.arraycopy(this.f10558b, 0, objArr, 0, this.c);
        int length = objArr.length;
        int i9 = this.c;
        if (length > i9) {
            objArr[i9] = null;
        }
        return objArr;
    }
}
