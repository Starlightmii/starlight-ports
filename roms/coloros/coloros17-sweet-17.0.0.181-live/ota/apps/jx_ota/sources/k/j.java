package k;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class j {
    public static Object[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f10572e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Object[] f10573f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static int f10574g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f10575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f10576b;
    public int c;

    public j() {
        this.f10575a = d.f10559a;
        this.f10576b = d.c;
        this.c = 0;
    }

    public static void c(int[] iArr, Object[] objArr, int i9) {
        if (iArr.length == 8) {
            synchronized (j.class) {
                try {
                    if (f10574g < 10) {
                        objArr[0] = f10573f;
                        objArr[1] = iArr;
                        for (int i10 = (i9 << 1) - 1; i10 >= 2; i10--) {
                            objArr[i10] = null;
                        }
                        f10573f = objArr;
                        f10574g++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (j.class) {
                try {
                    if (f10572e < 10) {
                        objArr[0] = d;
                        objArr[1] = iArr;
                        for (int i11 = (i9 << 1) - 1; i11 >= 2; i11--) {
                            objArr[i11] = null;
                        }
                        d = objArr;
                        f10572e++;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final void a(int i9) {
        if (i9 == 8) {
            synchronized (j.class) {
                try {
                    Object[] objArr = f10573f;
                    if (objArr != null) {
                        this.f10576b = objArr;
                        f10573f = (Object[]) objArr[0];
                        this.f10575a = (int[]) objArr[1];
                        objArr[1] = null;
                        objArr[0] = null;
                        f10574g--;
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (i9 == 4) {
            synchronized (j.class) {
                try {
                    Object[] objArr2 = d;
                    if (objArr2 != null) {
                        this.f10576b = objArr2;
                        d = (Object[]) objArr2[0];
                        this.f10575a = (int[]) objArr2[1];
                        objArr2[1] = null;
                        objArr2[0] = null;
                        f10572e--;
                        return;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        this.f10575a = new int[i9];
        this.f10576b = new Object[i9 << 1];
    }

    public final void b(int i9) {
        int i10 = this.c;
        int[] iArr = this.f10575a;
        if (iArr.length < i9) {
            Object[] objArr = this.f10576b;
            a(i9);
            if (this.c > 0) {
                System.arraycopy(iArr, 0, this.f10575a, 0, i10);
                System.arraycopy(objArr, 0, this.f10576b, 0, i10 << 1);
            }
            c(iArr, objArr, i10);
        }
        if (this.c != i10) {
            throw new ConcurrentModificationException();
        }
    }

    public final void clear() {
        int i9 = this.c;
        if (i9 > 0) {
            int[] iArr = this.f10575a;
            Object[] objArr = this.f10576b;
            this.f10575a = d.f10559a;
            this.f10576b = d.c;
            this.c = 0;
            c(iArr, objArr, i9);
        }
        if (this.c > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public final boolean containsKey(Object obj) {
        return e(obj) >= 0;
    }

    public final boolean containsValue(Object obj) {
        return g(obj) >= 0;
    }

    public final int d(int i9, Object obj) {
        int i10 = this.c;
        if (i10 == 0) {
            return -1;
        }
        try {
            int iA = d.a(i10, i9, this.f10575a);
            if (iA < 0 || obj.equals(this.f10576b[iA << 1])) {
                return iA;
            }
            int i11 = iA + 1;
            while (i11 < i10 && this.f10575a[i11] == i9) {
                if (obj.equals(this.f10576b[i11 << 1])) {
                    return i11;
                }
                i11++;
            }
            for (int i12 = iA - 1; i12 >= 0 && this.f10575a[i12] == i9; i12--) {
                if (obj.equals(this.f10576b[i12 << 1])) {
                    return i12;
                }
            }
            return ~i11;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public final int e(Object obj) {
        return obj == null ? f() : d(obj.hashCode(), obj);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j) {
            j jVar = (j) obj;
            if (this.c != jVar.c) {
                return false;
            }
            for (int i9 = 0; i9 < this.c; i9++) {
                try {
                    Object objH = h(i9);
                    Object objJ = j(i9);
                    Object orDefault = jVar.getOrDefault(objH, null);
                    if (objJ == null) {
                        if (orDefault != null || !jVar.containsKey(objH)) {
                            return false;
                        }
                    } else if (!objJ.equals(orDefault)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            }
            return true;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (this.c != map.size()) {
                return false;
            }
            for (int i10 = 0; i10 < this.c; i10++) {
                try {
                    Object objH2 = h(i10);
                    Object objJ2 = j(i10);
                    Object obj2 = map.get(objH2);
                    if (objJ2 == null) {
                        if (obj2 != null || !map.containsKey(objH2)) {
                            return false;
                        }
                    } else if (!objJ2.equals(obj2)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused2) {
                }
            }
            return true;
        }
        return false;
    }

    public final int f() {
        int i9 = this.c;
        if (i9 == 0) {
            return -1;
        }
        try {
            int iA = d.a(i9, 0, this.f10575a);
            if (iA < 0 || this.f10576b[iA << 1] == null) {
                return iA;
            }
            int i10 = iA + 1;
            while (i10 < i9 && this.f10575a[i10] == 0) {
                if (this.f10576b[i10 << 1] == null) {
                    return i10;
                }
                i10++;
            }
            for (int i11 = iA - 1; i11 >= 0 && this.f10575a[i11] == 0; i11--) {
                if (this.f10576b[i11 << 1] == null) {
                    return i11;
                }
            }
            return ~i10;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public final int g(Object obj) {
        int i9 = this.c * 2;
        Object[] objArr = this.f10576b;
        if (obj == null) {
            for (int i10 = 1; i10 < i9; i10 += 2) {
                if (objArr[i10] == null) {
                    return i10 >> 1;
                }
            }
            return -1;
        }
        for (int i11 = 1; i11 < i9; i11 += 2) {
            if (obj.equals(objArr[i11])) {
                return i11 >> 1;
            }
        }
        return -1;
    }

    public final Object get(Object obj) {
        return getOrDefault(obj, null);
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        int iE = e(obj);
        return iE >= 0 ? this.f10576b[(iE << 1) + 1] : obj2;
    }

    public final Object h(int i9) {
        return this.f10576b[i9 << 1];
    }

    public final int hashCode() {
        int[] iArr = this.f10575a;
        Object[] objArr = this.f10576b;
        int i9 = this.c;
        int i10 = 1;
        int i11 = 0;
        int iHashCode = 0;
        while (i11 < i9) {
            Object obj = objArr[i10];
            iHashCode += (obj == null ? 0 : obj.hashCode()) ^ iArr[i11];
            i11++;
            i10 += 2;
        }
        return iHashCode;
    }

    public final Object i(int i9) {
        Object[] objArr = this.f10576b;
        int i10 = i9 << 1;
        Object obj = objArr[i10 + 1];
        int i11 = this.c;
        int i12 = 0;
        if (i11 <= 1) {
            c(this.f10575a, objArr, i11);
            this.f10575a = d.f10559a;
            this.f10576b = d.c;
        } else {
            int i13 = i11 - 1;
            int[] iArr = this.f10575a;
            if (iArr.length <= 8 || i11 >= iArr.length / 3) {
                if (i9 < i13) {
                    int i14 = i9 + 1;
                    int i15 = i13 - i9;
                    System.arraycopy(iArr, i14, iArr, i9, i15);
                    Object[] objArr2 = this.f10576b;
                    System.arraycopy(objArr2, i14 << 1, objArr2, i10, i15 << 1);
                }
                Object[] objArr3 = this.f10576b;
                int i16 = i13 << 1;
                objArr3[i16] = null;
                objArr3[i16 + 1] = null;
            } else {
                a(i11 > 8 ? i11 + (i11 >> 1) : 8);
                if (i11 != this.c) {
                    throw new ConcurrentModificationException();
                }
                if (i9 > 0) {
                    System.arraycopy(iArr, 0, this.f10575a, 0, i9);
                    System.arraycopy(objArr, 0, this.f10576b, 0, i10);
                }
                if (i9 < i13) {
                    int i17 = i9 + 1;
                    int i18 = i13 - i9;
                    System.arraycopy(iArr, i17, this.f10575a, i9, i18);
                    System.arraycopy(objArr, i17 << 1, this.f10576b, i10, i18 << 1);
                }
            }
            i12 = i13;
        }
        if (i11 != this.c) {
            throw new ConcurrentModificationException();
        }
        this.c = i12;
        return obj;
    }

    public final boolean isEmpty() {
        return this.c <= 0;
    }

    public final Object j(int i9) {
        return this.f10576b[(i9 << 1) + 1];
    }

    public final Object put(Object obj, Object obj2) {
        int i9;
        int iD;
        int i10 = this.c;
        if (obj == null) {
            iD = f();
            i9 = 0;
        } else {
            int iHashCode = obj.hashCode();
            i9 = iHashCode;
            iD = d(iHashCode, obj);
        }
        if (iD >= 0) {
            int i11 = (iD << 1) + 1;
            Object[] objArr = this.f10576b;
            Object obj3 = objArr[i11];
            objArr[i11] = obj2;
            return obj3;
        }
        int i12 = ~iD;
        int[] iArr = this.f10575a;
        if (i10 >= iArr.length) {
            int i13 = 8;
            if (i10 >= 8) {
                i13 = (i10 >> 1) + i10;
            } else if (i10 < 4) {
                i13 = 4;
            }
            Object[] objArr2 = this.f10576b;
            a(i13);
            if (i10 != this.c) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.f10575a;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr2, 0, this.f10576b, 0, objArr2.length);
            }
            c(iArr, objArr2, i10);
        }
        if (i12 < i10) {
            int[] iArr3 = this.f10575a;
            int i14 = i12 + 1;
            System.arraycopy(iArr3, i12, iArr3, i14, i10 - i12);
            Object[] objArr3 = this.f10576b;
            System.arraycopy(objArr3, i12 << 1, objArr3, i14 << 1, (this.c - i12) << 1);
        }
        int i15 = this.c;
        if (i10 == i15) {
            int[] iArr4 = this.f10575a;
            if (i12 < iArr4.length) {
                iArr4[i12] = i9;
                Object[] objArr4 = this.f10576b;
                int i16 = i12 << 1;
                objArr4[i16] = obj;
                objArr4[i16 + 1] = obj2;
                this.c = i15 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        Object orDefault = getOrDefault(obj, null);
        return orDefault == null ? put(obj, obj2) : orDefault;
    }

    public final Object remove(Object obj) {
        int iE = e(obj);
        if (iE >= 0) {
            return i(iE);
        }
        return null;
    }

    public final Object replace(Object obj, Object obj2) {
        int iE = e(obj);
        if (iE < 0) {
            return null;
        }
        int i9 = (iE << 1) + 1;
        Object[] objArr = this.f10576b;
        Object obj3 = objArr[i9];
        objArr[i9] = obj2;
        return obj3;
    }

    public final int size() {
        return this.c;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.c * 28);
        sb2.append('{');
        for (int i9 = 0; i9 < this.c; i9++) {
            if (i9 > 0) {
                sb2.append(", ");
            }
            Object objH = h(i9);
            if (objH != this) {
                sb2.append(objH);
            } else {
                sb2.append("(this Map)");
            }
            sb2.append('=');
            Object objJ = j(i9);
            if (objJ != this) {
                sb2.append(objJ);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    public final boolean remove(Object obj, Object obj2) {
        int iE = e(obj);
        if (iE < 0) {
            return false;
        }
        Object objJ = j(iE);
        if (obj2 != objJ && (obj2 == null || !obj2.equals(objJ))) {
            return false;
        }
        i(iE);
        return true;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int iE = e(obj);
        if (iE < 0) {
            return false;
        }
        Object objJ = j(iE);
        if (objJ != obj2 && (obj2 == null || !obj2.equals(objJ))) {
            return false;
        }
        int i9 = (iE << 1) + 1;
        Object[] objArr = this.f10576b;
        Object obj4 = objArr[i9];
        objArr[i9] = obj3;
        return true;
    }

    public j(int i9) {
        if (i9 == 0) {
            this.f10575a = d.f10559a;
            this.f10576b = d.c;
        } else {
            a(i9);
        }
        this.c = 0;
    }
}
