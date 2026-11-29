package l;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Collection, Set {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f6835e = new int[0];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Object[] f6836f = new Object[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Object[] f6837g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f6838h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Object[] f6839i;
    public static int j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f6840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f6841b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6842c;
    public a d;

    public c(int i7) {
        if (i7 == 0) {
            this.f6840a = f6835e;
            this.f6841b = f6836f;
        } else {
            a(i7);
        }
        this.f6842c = 0;
    }

    public static void b(int[] iArr, Object[] objArr, int i7) {
        if (iArr.length == 8) {
            synchronized (c.class) {
                try {
                    if (j < 10) {
                        objArr[0] = f6839i;
                        objArr[1] = iArr;
                        for (int i10 = i7 - 1; i10 >= 2; i10--) {
                            objArr[i10] = null;
                        }
                        f6839i = objArr;
                        j++;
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
                    if (f6838h < 10) {
                        objArr[0] = f6837g;
                        objArr[1] = iArr;
                        for (int i11 = i7 - 1; i11 >= 2; i11--) {
                            objArr[i11] = null;
                        }
                        f6837g = objArr;
                        f6838h++;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final void a(int i7) {
        if (i7 == 8) {
            synchronized (c.class) {
                try {
                    Object[] objArr = f6839i;
                    if (objArr != null) {
                        this.f6841b = objArr;
                        f6839i = (Object[]) objArr[0];
                        this.f6840a = (int[]) objArr[1];
                        objArr[1] = null;
                        objArr[0] = null;
                        j--;
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (i7 == 4) {
            synchronized (c.class) {
                try {
                    Object[] objArr2 = f6837g;
                    if (objArr2 != null) {
                        this.f6841b = objArr2;
                        f6837g = (Object[]) objArr2[0];
                        this.f6840a = (int[]) objArr2[1];
                        objArr2[1] = null;
                        objArr2[0] = null;
                        f6838h--;
                        return;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        this.f6840a = new int[i7];
        this.f6841b = new Object[i7];
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int i7;
        int iC;
        if (obj == null) {
            iC = d();
            i7 = 0;
        } else {
            int iHashCode = obj.hashCode();
            i7 = iHashCode;
            iC = c(iHashCode, obj);
        }
        if (iC >= 0) {
            return false;
        }
        int i10 = ~iC;
        int i11 = this.f6842c;
        int[] iArr = this.f6840a;
        if (i11 >= iArr.length) {
            int i12 = 8;
            if (i11 >= 8) {
                i12 = (i11 >> 1) + i11;
            } else if (i11 < 4) {
                i12 = 4;
            }
            Object[] objArr = this.f6841b;
            a(i12);
            int[] iArr2 = this.f6840a;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.f6841b, 0, objArr.length);
            }
            b(iArr, objArr, this.f6842c);
        }
        int i13 = this.f6842c;
        if (i10 < i13) {
            int[] iArr3 = this.f6840a;
            int i14 = i10 + 1;
            System.arraycopy(iArr3, i10, iArr3, i14, i13 - i10);
            Object[] objArr2 = this.f6841b;
            System.arraycopy(objArr2, i10, objArr2, i14, this.f6842c - i10);
        }
        this.f6840a[i10] = i7;
        this.f6841b[i10] = obj;
        this.f6842c++;
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        int size = collection.size() + this.f6842c;
        int[] iArr = this.f6840a;
        boolean zAdd = false;
        if (iArr.length < size) {
            Object[] objArr = this.f6841b;
            a(size);
            int i7 = this.f6842c;
            if (i7 > 0) {
                System.arraycopy(iArr, 0, this.f6840a, 0, i7);
                System.arraycopy(objArr, 0, this.f6841b, 0, this.f6842c);
            }
            b(iArr, objArr, this.f6842c);
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    public final int c(int i7, Object obj) {
        int i10 = this.f6842c;
        if (i10 == 0) {
            return -1;
        }
        int iA = d.a(i10, i7, this.f6840a);
        if (iA < 0 || obj.equals(this.f6841b[iA])) {
            return iA;
        }
        int i11 = iA + 1;
        while (i11 < i10 && this.f6840a[i11] == i7) {
            if (obj.equals(this.f6841b[i11])) {
                return i11;
            }
            i11++;
        }
        for (int i12 = iA - 1; i12 >= 0 && this.f6840a[i12] == i7; i12--) {
            if (obj.equals(this.f6841b[i12])) {
                return i12;
            }
        }
        return ~i11;
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        int i7 = this.f6842c;
        if (i7 != 0) {
            b(this.f6840a, this.f6841b, i7);
            this.f6840a = f6835e;
            this.f6841b = f6836f;
            this.f6842c = 0;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return (obj == null ? d() : c(obj.hashCode(), obj)) >= 0;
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

    public final int d() {
        int i7 = this.f6842c;
        if (i7 == 0) {
            return -1;
        }
        int iA = d.a(i7, 0, this.f6840a);
        if (iA < 0 || this.f6841b[iA] == null) {
            return iA;
        }
        int i10 = iA + 1;
        while (i10 < i7 && this.f6840a[i10] == 0) {
            if (this.f6841b[i10] == null) {
                return i10;
            }
            i10++;
        }
        for (int i11 = iA - 1; i11 >= 0 && this.f6840a[i11] == 0; i11--) {
            if (this.f6841b[i11] == null) {
                return i11;
            }
        }
        return ~i10;
    }

    public final void e(int i7) {
        Object[] objArr = this.f6841b;
        Object obj = objArr[i7];
        int i10 = this.f6842c;
        if (i10 <= 1) {
            b(this.f6840a, objArr, i10);
            this.f6840a = f6835e;
            this.f6841b = f6836f;
            this.f6842c = 0;
            return;
        }
        int[] iArr = this.f6840a;
        if (iArr.length <= 8 || i10 >= iArr.length / 3) {
            int i11 = i10 - 1;
            this.f6842c = i11;
            if (i7 < i11) {
                int i12 = i7 + 1;
                System.arraycopy(iArr, i12, iArr, i7, i11 - i7);
                Object[] objArr2 = this.f6841b;
                System.arraycopy(objArr2, i12, objArr2, i7, this.f6842c - i7);
            }
            this.f6841b[this.f6842c] = null;
            return;
        }
        a(i10 > 8 ? i10 + (i10 >> 1) : 8);
        this.f6842c--;
        if (i7 > 0) {
            System.arraycopy(iArr, 0, this.f6840a, 0, i7);
            System.arraycopy(objArr, 0, this.f6841b, 0, i7);
        }
        int i13 = this.f6842c;
        if (i7 < i13) {
            int i14 = i7 + 1;
            System.arraycopy(iArr, i14, this.f6840a, i7, i13 - i7);
            System.arraycopy(objArr, i14, this.f6841b, i7, this.f6842c - i7);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (this.f6842c != set.size()) {
                return false;
            }
            for (int i7 = 0; i7 < this.f6842c; i7++) {
                try {
                    if (!set.contains(this.f6841b[i7])) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.f6840a;
        int i7 = this.f6842c;
        int i10 = 0;
        for (int i11 = 0; i11 < i7; i11++) {
            i10 += iArr[i11];
        }
        return i10;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f6842c <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        if (this.d == null) {
            this.d = new a(1, this);
        }
        a aVar = this.d;
        if (((h) aVar.f6865b) == null) {
            aVar.f6865b = new h(aVar, 1);
        }
        return ((h) aVar.f6865b).iterator();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int iD = obj == null ? d() : c(obj.hashCode(), obj);
        if (iD < 0) {
            return false;
        }
        e(iD);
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
        for (int i7 = this.f6842c - 1; i7 >= 0; i7--) {
            if (!collection.contains(this.f6841b[i7])) {
                e(i7);
                z10 = true;
            }
        }
        return z10;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.f6842c;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        int i7 = this.f6842c;
        Object[] objArr = new Object[i7];
        System.arraycopy(this.f6841b, 0, objArr, 0, i7);
        return objArr;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f6842c * 14);
        sb.append('{');
        for (int i7 = 0; i7 < this.f6842c; i7++) {
            if (i7 > 0) {
                sb.append(", ");
            }
            Object obj = this.f6841b[i7];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        if (objArr.length < this.f6842c) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), this.f6842c);
        }
        System.arraycopy(this.f6841b, 0, objArr, 0, this.f6842c);
        int length = objArr.length;
        int i7 = this.f6842c;
        if (length > i7) {
            objArr[i7] = null;
        }
        return objArr;
    }
}
