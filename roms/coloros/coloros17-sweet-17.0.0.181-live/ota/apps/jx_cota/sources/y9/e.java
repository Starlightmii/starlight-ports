package y9;

import java.io.NotSerializableException;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Map, Serializable, la.a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final e f10830n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f10831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f10832b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f10833c;
    public int[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10834e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10835f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10836g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10837h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10838i;
    public f j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public g f10839k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public f f10840l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f10841m;

    static {
        e eVar = new e(0);
        eVar.f10841m = true;
        f10830n = eVar;
    }

    public e(int i7) {
        if (i7 < 0) {
            throw new IllegalArgumentException("capacity must be non-negative.");
        }
        Object[] objArr = new Object[i7];
        int[] iArr = new int[i7];
        int iHighestOneBit = Integer.highestOneBit((i7 < 1 ? 1 : i7) * 3);
        this.f10831a = objArr;
        this.f10832b = null;
        this.f10833c = iArr;
        this.d = new int[iHighestOneBit];
        this.f10834e = 2;
        this.f10835f = 0;
        this.f10836g = Integer.numberOfLeadingZeros(iHighestOneBit) + 1;
    }

    private final Object writeReplace() throws NotSerializableException {
        if (!this.f10841m) {
            throw new NotSerializableException("The map cannot be serialized while it is being built.");
        }
        i iVar = new i();
        iVar.f10847a = this;
        return iVar;
    }

    public final int a(Object obj) {
        b();
        while (true) {
            int iH = h(obj);
            int i7 = this.f10834e * 2;
            int length = this.d.length / 2;
            if (i7 > length) {
                i7 = length;
            }
            int i10 = 0;
            while (true) {
                int[] iArr = this.d;
                int i11 = iArr[iH];
                if (i11 <= 0) {
                    int i12 = this.f10835f;
                    Object[] objArr = this.f10831a;
                    if (i12 >= objArr.length) {
                        e(1);
                        break;
                    }
                    int i13 = i12 + 1;
                    this.f10835f = i13;
                    objArr[i12] = obj;
                    this.f10833c[i12] = iH;
                    iArr[iH] = i13;
                    this.f10838i++;
                    this.f10837h++;
                    if (i10 > this.f10834e) {
                        this.f10834e = i10;
                    }
                    return i12;
                }
                if (ka.i.a(this.f10831a[i11 - 1], obj)) {
                    return -i11;
                }
                i10++;
                if (i10 > i7) {
                    i(this.d.length * 2);
                    break;
                }
                iH = iH == 0 ? this.d.length - 1 : iH - 1;
            }
        }
    }

    public final void b() {
        if (this.f10841m) {
            throw new UnsupportedOperationException();
        }
    }

    public final boolean c(Collection collection) {
        ka.i.e(collection, "m");
        for (Object obj : collection) {
            if (obj != null) {
                try {
                    if (!d((Map.Entry) obj)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map
    public final void clear() {
        b();
        pa.g it = new pa.h(0, this.f10835f - 1, 1).iterator();
        while (it.f8310c) {
            int iA = it.a();
            int[] iArr = this.f10833c;
            int i7 = iArr[iA];
            if (i7 >= 0) {
                this.d[i7] = 0;
                iArr[iA] = -1;
            }
        }
        z7.d.s(this.f10831a, 0, this.f10835f);
        Object[] objArr = this.f10832b;
        if (objArr != null) {
            z7.d.s(objArr, 0, this.f10835f);
        }
        this.f10838i = 0;
        this.f10835f = 0;
        this.f10837h++;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return f(obj) >= 0;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return g(obj) >= 0;
    }

    public final boolean d(Map.Entry entry) {
        ka.i.e(entry, "entry");
        int iF = f(entry.getKey());
        if (iF < 0) {
            return false;
        }
        Object[] objArr = this.f10832b;
        ka.i.b(objArr);
        return ka.i.a(objArr[iF], entry.getValue());
    }

    public final void e(int i7) {
        Object[] objArrCopyOf;
        Object[] objArr = this.f10831a;
        int length = objArr.length;
        int i10 = this.f10835f;
        int i11 = length - i10;
        int i12 = i10 - this.f10838i;
        if (i11 < i7 && i11 + i12 >= i7 && i12 >= objArr.length / 4) {
            i(this.d.length);
            return;
        }
        int i13 = i10 + i7;
        if (i13 < 0) {
            throw new OutOfMemoryError();
        }
        if (i13 > objArr.length) {
            x9.b bVar = x9.e.Companion;
            int length2 = objArr.length;
            bVar.getClass();
            int iD = x9.b.d(length2, i13);
            Object[] objArr2 = this.f10831a;
            ka.i.e(objArr2, "<this>");
            Object[] objArrCopyOf2 = Arrays.copyOf(objArr2, iD);
            ka.i.d(objArrCopyOf2, "copyOf(...)");
            this.f10831a = objArrCopyOf2;
            Object[] objArr3 = this.f10832b;
            if (objArr3 != null) {
                objArrCopyOf = Arrays.copyOf(objArr3, iD);
                ka.i.d(objArrCopyOf, "copyOf(...)");
            } else {
                objArrCopyOf = null;
            }
            this.f10832b = objArrCopyOf;
            int[] iArrCopyOf = Arrays.copyOf(this.f10833c, iD);
            ka.i.d(iArrCopyOf, "copyOf(...)");
            this.f10833c = iArrCopyOf;
            if (iD < 1) {
                iD = 1;
            }
            int iHighestOneBit = Integer.highestOneBit(iD * 3);
            if (iHighestOneBit > this.d.length) {
                i(iHighestOneBit);
            }
        }
    }

    @Override // java.util.Map
    public final Set entrySet() {
        f fVar = this.f10840l;
        if (fVar != null) {
            return fVar;
        }
        f fVar2 = new f(this, 0);
        this.f10840l = fVar2;
        return fVar2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        return this.f10838i == map.size() && c(map.entrySet());
    }

    public final int f(Object obj) {
        int iH = h(obj);
        int i7 = this.f10834e;
        while (true) {
            int i10 = this.d[iH];
            if (i10 == 0) {
                return -1;
            }
            if (i10 > 0) {
                int i11 = i10 - 1;
                if (ka.i.a(this.f10831a[i11], obj)) {
                    return i11;
                }
            }
            i7--;
            if (i7 < 0) {
                return -1;
            }
            iH = iH == 0 ? this.d.length - 1 : iH - 1;
        }
    }

    public final int g(Object obj) {
        int i7 = this.f10835f;
        while (true) {
            i7--;
            if (i7 < 0) {
                return -1;
            }
            if (this.f10833c[i7] >= 0) {
                Object[] objArr = this.f10832b;
                ka.i.b(objArr);
                if (ka.i.a(objArr[i7], obj)) {
                    return i7;
                }
            }
        }
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        int iF = f(obj);
        if (iF < 0) {
            return null;
        }
        Object[] objArr = this.f10832b;
        ka.i.b(objArr);
        return objArr[iF];
    }

    public final int h(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.f10836g;
    }

    @Override // java.util.Map
    public final int hashCode() {
        c cVar = new c(this, 0);
        int i7 = 0;
        while (cVar.hasNext()) {
            int i10 = cVar.f6300a;
            e eVar = (e) cVar.d;
            if (i10 >= eVar.f10835f) {
                throw new NoSuchElementException();
            }
            cVar.f6300a = i10 + 1;
            cVar.f6301b = i10;
            Object obj = eVar.f10831a[i10];
            int iHashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = eVar.f10832b;
            ka.i.b(objArr);
            Object obj2 = objArr[cVar.f6301b];
            int iHashCode2 = obj2 != null ? obj2.hashCode() : 0;
            cVar.e();
            i7 += iHashCode ^ iHashCode2;
        }
        return i7;
    }

    public final void i(int i7) {
        int[] iArr;
        int i10;
        this.f10837h++;
        int i11 = 0;
        if (this.f10835f > this.f10838i) {
            Object[] objArr = this.f10832b;
            int i12 = 0;
            int i13 = 0;
            while (true) {
                i10 = this.f10835f;
                if (i12 >= i10) {
                    break;
                }
                if (this.f10833c[i12] >= 0) {
                    Object[] objArr2 = this.f10831a;
                    objArr2[i13] = objArr2[i12];
                    if (objArr != null) {
                        objArr[i13] = objArr[i12];
                    }
                    i13++;
                }
                i12++;
            }
            z7.d.s(this.f10831a, i13, i10);
            if (objArr != null) {
                z7.d.s(objArr, i13, this.f10835f);
            }
            this.f10835f = i13;
        }
        int[] iArr2 = this.d;
        if (i7 != iArr2.length) {
            this.d = new int[i7];
            this.f10836g = Integer.numberOfLeadingZeros(i7) + 1;
        } else {
            Arrays.fill(iArr2, 0, iArr2.length, 0);
        }
        while (i11 < this.f10835f) {
            int i14 = i11 + 1;
            int iH = h(this.f10831a[i11]);
            int i15 = this.f10834e;
            while (true) {
                iArr = this.d;
                if (iArr[iH] == 0) {
                    break;
                }
                i15--;
                if (i15 < 0) {
                    throw new IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
                }
                iH = iH == 0 ? iArr.length - 1 : iH - 1;
            }
            iArr[iH] = i14;
            this.f10833c[i11] = iH;
            i11 = i14;
        }
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f10838i == 0;
    }

    public final void j(int i7) {
        Object[] objArr = this.f10831a;
        ka.i.e(objArr, "<this>");
        objArr[i7] = null;
        int length = this.f10833c[i7];
        int i10 = this.f10834e * 2;
        int length2 = this.d.length / 2;
        if (i10 > length2) {
            i10 = length2;
        }
        int i11 = i10;
        int i12 = 0;
        int i13 = length;
        do {
            length = length == 0 ? this.d.length - 1 : length - 1;
            i12++;
            if (i12 > this.f10834e) {
                this.d[i13] = 0;
            } else {
                int[] iArr = this.d;
                int i14 = iArr[length];
                if (i14 == 0) {
                    iArr[i13] = 0;
                } else {
                    if (i14 < 0) {
                        iArr[i13] = -1;
                    } else {
                        int i15 = i14 - 1;
                        int iH = h(this.f10831a[i15]) - length;
                        int[] iArr2 = this.d;
                        if ((iH & (iArr2.length - 1)) >= i12) {
                            iArr2[i13] = i14;
                            this.f10833c[i15] = i13;
                        }
                        i11--;
                    }
                    i13 = length;
                    i12 = 0;
                    i11--;
                }
            }
            this.f10833c[i7] = -1;
            this.f10838i--;
            this.f10837h++;
        } while (i11 >= 0);
        this.d[i13] = -1;
        this.f10833c[i7] = -1;
        this.f10838i--;
        this.f10837h++;
    }

    @Override // java.util.Map
    public final Set keySet() {
        f fVar = this.j;
        if (fVar != null) {
            return fVar;
        }
        f fVar2 = new f(this, 1);
        this.j = fVar2;
        return fVar2;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        b();
        int iA = a(obj);
        Object[] objArr = this.f10832b;
        if (objArr == null) {
            int length = this.f10831a.length;
            if (length < 0) {
                throw new IllegalArgumentException("capacity must be non-negative.");
            }
            objArr = new Object[length];
            this.f10832b = objArr;
        }
        if (iA >= 0) {
            objArr[iA] = obj2;
            return null;
        }
        int i7 = (-iA) - 1;
        Object obj3 = objArr[i7];
        objArr[i7] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        ka.i.e(map, "from");
        b();
        Set<Map.Entry> setEntrySet = map.entrySet();
        if (setEntrySet.isEmpty()) {
            return;
        }
        e(setEntrySet.size());
        for (Map.Entry entry : setEntrySet) {
            int iA = a(entry.getKey());
            Object[] objArr = this.f10832b;
            if (objArr == null) {
                int length = this.f10831a.length;
                if (length < 0) {
                    throw new IllegalArgumentException("capacity must be non-negative.");
                }
                objArr = new Object[length];
                this.f10832b = objArr;
            }
            if (iA >= 0) {
                objArr[iA] = entry.getValue();
            } else {
                int i7 = (-iA) - 1;
                if (!ka.i.a(entry.getValue(), objArr[i7])) {
                    objArr[i7] = entry.getValue();
                }
            }
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        b();
        int iF = f(obj);
        if (iF < 0) {
            iF = -1;
        } else {
            j(iF);
        }
        if (iF < 0) {
            return null;
        }
        Object[] objArr = this.f10832b;
        ka.i.b(objArr);
        Object obj2 = objArr[iF];
        objArr[iF] = null;
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f10838i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((this.f10838i * 3) + 2);
        sb.append("{");
        c cVar = new c(this, 0);
        int i7 = 0;
        while (cVar.hasNext()) {
            if (i7 > 0) {
                sb.append(", ");
            }
            int i10 = cVar.f6300a;
            e eVar = (e) cVar.d;
            if (i10 >= eVar.f10835f) {
                throw new NoSuchElementException();
            }
            cVar.f6300a = i10 + 1;
            cVar.f6301b = i10;
            Object obj = eVar.f10831a[i10];
            if (obj == eVar) {
                sb.append("(this Map)");
            } else {
                sb.append(obj);
            }
            sb.append('=');
            Object[] objArr = eVar.f10832b;
            ka.i.b(objArr);
            Object obj2 = objArr[cVar.f6301b];
            if (obj2 == eVar) {
                sb.append("(this Map)");
            } else {
                sb.append(obj2);
            }
            cVar.e();
            i7++;
        }
        sb.append("}");
        String string = sb.toString();
        ka.i.d(string, "toString(...)");
        return string;
    }

    @Override // java.util.Map
    public final Collection values() {
        g gVar = this.f10839k;
        if (gVar != null) {
            return gVar;
        }
        g gVar2 = new g(this);
        this.f10839k = gVar2;
        return gVar2;
    }
}
