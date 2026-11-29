package l;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class l {
    public static Object[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f6867e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Object[] f6868f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static int f6869g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f6870a = d.f6843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f6871b = d.f6845c;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6872c = 0;

    public static void c(int[] iArr, Object[] objArr, int i7) {
        if (iArr.length == 8) {
            synchronized (l.class) {
                try {
                    if (f6869g < 10) {
                        objArr[0] = f6868f;
                        objArr[1] = iArr;
                        for (int i10 = (i7 << 1) - 1; i10 >= 2; i10--) {
                            objArr[i10] = null;
                        }
                        f6868f = objArr;
                        f6869g++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (l.class) {
                try {
                    if (f6867e < 10) {
                        objArr[0] = d;
                        objArr[1] = iArr;
                        for (int i11 = (i7 << 1) - 1; i11 >= 2; i11--) {
                            objArr[i11] = null;
                        }
                        d = objArr;
                        f6867e++;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final void a(int i7) {
        if (i7 == 8) {
            synchronized (l.class) {
                try {
                    Object[] objArr = f6868f;
                    if (objArr != null) {
                        this.f6871b = objArr;
                        f6868f = (Object[]) objArr[0];
                        this.f6870a = (int[]) objArr[1];
                        objArr[1] = null;
                        objArr[0] = null;
                        f6869g--;
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (i7 == 4) {
            synchronized (l.class) {
                try {
                    Object[] objArr2 = d;
                    if (objArr2 != null) {
                        this.f6871b = objArr2;
                        d = (Object[]) objArr2[0];
                        this.f6870a = (int[]) objArr2[1];
                        objArr2[1] = null;
                        objArr2[0] = null;
                        f6867e--;
                        return;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        this.f6870a = new int[i7];
        this.f6871b = new Object[i7 << 1];
    }

    public final void b(int i7) {
        int i10 = this.f6872c;
        int[] iArr = this.f6870a;
        if (iArr.length < i7) {
            Object[] objArr = this.f6871b;
            a(i7);
            if (this.f6872c > 0) {
                System.arraycopy(iArr, 0, this.f6870a, 0, i10);
                System.arraycopy(objArr, 0, this.f6871b, 0, i10 << 1);
            }
            c(iArr, objArr, i10);
        }
        if (this.f6872c != i10) {
            throw new ConcurrentModificationException();
        }
    }

    public void clear() {
        int i7 = this.f6872c;
        if (i7 > 0) {
            int[] iArr = this.f6870a;
            Object[] objArr = this.f6871b;
            this.f6870a = d.f6843a;
            this.f6871b = d.f6845c;
            this.f6872c = 0;
            c(iArr, objArr, i7);
        }
        if (this.f6872c > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public final boolean containsKey(Object obj) {
        return e(obj) >= 0;
    }

    public final boolean containsValue(Object obj) {
        return g(obj) >= 0;
    }

    public final int d(int i7, Object obj) {
        int i10 = this.f6872c;
        if (i10 == 0) {
            return -1;
        }
        try {
            int iA = d.a(i10, i7, this.f6870a);
            if (iA < 0 || obj.equals(this.f6871b[iA << 1])) {
                return iA;
            }
            int i11 = iA + 1;
            while (i11 < i10 && this.f6870a[i11] == i7) {
                if (obj.equals(this.f6871b[i11 << 1])) {
                    return i11;
                }
                i11++;
            }
            for (int i12 = iA - 1; i12 >= 0 && this.f6870a[i12] == i7; i12--) {
                if (obj.equals(this.f6871b[i12 << 1])) {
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
        if (obj instanceof l) {
            l lVar = (l) obj;
            if (this.f6872c != lVar.f6872c) {
                return false;
            }
            for (int i7 = 0; i7 < this.f6872c; i7++) {
                try {
                    Object objH = h(i7);
                    Object objL = l(i7);
                    Object orDefault = lVar.getOrDefault(objH, null);
                    if (objL == null) {
                        if (orDefault != null || !lVar.containsKey(objH)) {
                            return false;
                        }
                    } else if (!objL.equals(orDefault)) {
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
            if (this.f6872c != map.size()) {
                return false;
            }
            for (int i10 = 0; i10 < this.f6872c; i10++) {
                try {
                    Object objH2 = h(i10);
                    Object objL2 = l(i10);
                    Object obj2 = map.get(objH2);
                    if (objL2 == null) {
                        if (obj2 != null || !map.containsKey(objH2)) {
                            return false;
                        }
                    } else if (!objL2.equals(obj2)) {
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
        int i7 = this.f6872c;
        if (i7 == 0) {
            return -1;
        }
        try {
            int iA = d.a(i7, 0, this.f6870a);
            if (iA < 0 || this.f6871b[iA << 1] == null) {
                return iA;
            }
            int i10 = iA + 1;
            while (i10 < i7 && this.f6870a[i10] == 0) {
                if (this.f6871b[i10 << 1] == null) {
                    return i10;
                }
                i10++;
            }
            for (int i11 = iA - 1; i11 >= 0 && this.f6870a[i11] == 0; i11--) {
                if (this.f6871b[i11 << 1] == null) {
                    return i11;
                }
            }
            return ~i10;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public final int g(Object obj) {
        int i7 = this.f6872c * 2;
        Object[] objArr = this.f6871b;
        if (obj == null) {
            for (int i10 = 1; i10 < i7; i10 += 2) {
                if (objArr[i10] == null) {
                    return i10 >> 1;
                }
            }
            return -1;
        }
        for (int i11 = 1; i11 < i7; i11 += 2) {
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
        return iE >= 0 ? this.f6871b[(iE << 1) + 1] : obj2;
    }

    public final Object h(int i7) {
        return this.f6871b[i7 << 1];
    }

    public int hashCode() {
        int[] iArr = this.f6870a;
        Object[] objArr = this.f6871b;
        int i7 = this.f6872c;
        int i10 = 1;
        int i11 = 0;
        int iHashCode = 0;
        while (i11 < i7) {
            Object obj = objArr[i10];
            iHashCode += (obj == null ? 0 : obj.hashCode()) ^ iArr[i11];
            i11++;
            i10 += 2;
        }
        return iHashCode;
    }

    public void i(b bVar) {
        int i7 = bVar.f6872c;
        b(this.f6872c + i7);
        if (this.f6872c != 0) {
            for (int i10 = 0; i10 < i7; i10++) {
                put(bVar.h(i10), bVar.l(i10));
            }
        } else if (i7 > 0) {
            System.arraycopy(bVar.f6870a, 0, this.f6870a, 0, i7);
            System.arraycopy(bVar.f6871b, 0, this.f6871b, 0, i7 << 1);
            this.f6872c = i7;
        }
    }

    public final boolean isEmpty() {
        return this.f6872c <= 0;
    }

    public Object j(int i7) {
        Object[] objArr = this.f6871b;
        int i10 = i7 << 1;
        Object obj = objArr[i10 + 1];
        int i11 = this.f6872c;
        int i12 = 0;
        if (i11 <= 1) {
            c(this.f6870a, objArr, i11);
            this.f6870a = d.f6843a;
            this.f6871b = d.f6845c;
        } else {
            int i13 = i11 - 1;
            int[] iArr = this.f6870a;
            if (iArr.length <= 8 || i11 >= iArr.length / 3) {
                if (i7 < i13) {
                    int i14 = i7 + 1;
                    int i15 = i13 - i7;
                    System.arraycopy(iArr, i14, iArr, i7, i15);
                    Object[] objArr2 = this.f6871b;
                    System.arraycopy(objArr2, i14 << 1, objArr2, i10, i15 << 1);
                }
                Object[] objArr3 = this.f6871b;
                int i16 = i13 << 1;
                objArr3[i16] = null;
                objArr3[i16 + 1] = null;
            } else {
                a(i11 > 8 ? i11 + (i11 >> 1) : 8);
                if (i11 != this.f6872c) {
                    throw new ConcurrentModificationException();
                }
                if (i7 > 0) {
                    System.arraycopy(iArr, 0, this.f6870a, 0, i7);
                    System.arraycopy(objArr, 0, this.f6871b, 0, i10);
                }
                if (i7 < i13) {
                    int i17 = i7 + 1;
                    int i18 = i13 - i7;
                    System.arraycopy(iArr, i17, this.f6870a, i7, i18);
                    System.arraycopy(objArr, i17 << 1, this.f6871b, i10, i18 << 1);
                }
            }
            i12 = i13;
        }
        if (i11 != this.f6872c) {
            throw new ConcurrentModificationException();
        }
        this.f6872c = i12;
        return obj;
    }

    public Object k(int i7, Object obj) {
        int i10 = (i7 << 1) + 1;
        Object[] objArr = this.f6871b;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        return obj2;
    }

    public final Object l(int i7) {
        return this.f6871b[(i7 << 1) + 1];
    }

    public Object put(Object obj, Object obj2) {
        int i7;
        int iD;
        int i10 = this.f6872c;
        if (obj == null) {
            iD = f();
            i7 = 0;
        } else {
            int iHashCode = obj.hashCode();
            i7 = iHashCode;
            iD = d(iHashCode, obj);
        }
        if (iD >= 0) {
            int i11 = (iD << 1) + 1;
            Object[] objArr = this.f6871b;
            Object obj3 = objArr[i11];
            objArr[i11] = obj2;
            return obj3;
        }
        int i12 = ~iD;
        int[] iArr = this.f6870a;
        if (i10 >= iArr.length) {
            int i13 = 8;
            if (i10 >= 8) {
                i13 = (i10 >> 1) + i10;
            } else if (i10 < 4) {
                i13 = 4;
            }
            Object[] objArr2 = this.f6871b;
            a(i13);
            if (i10 != this.f6872c) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.f6870a;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr2, 0, this.f6871b, 0, objArr2.length);
            }
            c(iArr, objArr2, i10);
        }
        if (i12 < i10) {
            int[] iArr3 = this.f6870a;
            int i14 = i12 + 1;
            System.arraycopy(iArr3, i12, iArr3, i14, i10 - i12);
            Object[] objArr3 = this.f6871b;
            System.arraycopy(objArr3, i12 << 1, objArr3, i14 << 1, (this.f6872c - i12) << 1);
        }
        int i15 = this.f6872c;
        if (i10 == i15) {
            int[] iArr4 = this.f6870a;
            if (i12 < iArr4.length) {
                iArr4[i12] = i7;
                Object[] objArr4 = this.f6871b;
                int i16 = i12 << 1;
                objArr4[i16] = obj;
                objArr4[i16 + 1] = obj2;
                this.f6872c = i15 + 1;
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
            return j(iE);
        }
        return null;
    }

    public final Object replace(Object obj, Object obj2) {
        int iE = e(obj);
        if (iE >= 0) {
            return k(iE, obj2);
        }
        return null;
    }

    public final int size() {
        return this.f6872c;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f6872c * 28);
        sb.append('{');
        for (int i7 = 0; i7 < this.f6872c; i7++) {
            if (i7 > 0) {
                sb.append(", ");
            }
            Object objH = h(i7);
            if (objH != this) {
                sb.append(objH);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object objL = l(i7);
            if (objL != this) {
                sb.append(objL);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public final boolean remove(Object obj, Object obj2) {
        int iE = e(obj);
        if (iE < 0) {
            return false;
        }
        Object objL = l(iE);
        if (obj2 != objL && (obj2 == null || !obj2.equals(objL))) {
            return false;
        }
        j(iE);
        return true;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int iE = e(obj);
        if (iE < 0) {
            return false;
        }
        Object objL = l(iE);
        if (objL != obj2 && (obj2 == null || !obj2.equals(objL))) {
            return false;
        }
        k(iE, obj3);
        return true;
    }
}
