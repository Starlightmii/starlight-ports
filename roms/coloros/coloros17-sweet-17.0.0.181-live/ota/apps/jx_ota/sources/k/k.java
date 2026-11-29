package k;

/* JADX INFO: loaded from: classes.dex */
public final class k implements Cloneable {
    public static final Object d = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f10577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f10578b;
    public int c;

    public k() {
        int i9;
        int i10 = 4;
        while (true) {
            i9 = 40;
            if (i10 >= 32) {
                break;
            }
            int i11 = (1 << i10) - 12;
            if (40 <= i11) {
                i9 = i11;
                break;
            }
            i10++;
        }
        int i12 = i9 / 4;
        this.f10577a = new int[i12];
        this.f10578b = new Object[i12];
    }

    public final void b(int i9, Object obj) {
        int i10 = this.c;
        if (i10 != 0 && i9 <= this.f10577a[i10 - 1]) {
            d(i9, obj);
            return;
        }
        if (i10 >= this.f10577a.length) {
            int i11 = (i10 + 1) * 4;
            for (int i12 = 4; i12 < 32; i12++) {
                int i13 = (1 << i12) - 12;
                if (i11 <= i13) {
                    i11 = i13;
                    break;
                }
            }
            int i14 = i11 / 4;
            int[] iArr = new int[i14];
            Object[] objArr = new Object[i14];
            int[] iArr2 = this.f10577a;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr2 = this.f10578b;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f10577a = iArr;
            this.f10578b = objArr;
        }
        this.f10577a[i10] = i9;
        this.f10578b[i10] = obj;
        this.c = i10 + 1;
    }

    public final Object c(int i9, Integer num) {
        Object obj;
        int iA = d.a(this.c, i9, this.f10577a);
        return (iA < 0 || (obj = this.f10578b[iA]) == d) ? num : obj;
    }

    public final Object clone() {
        try {
            k kVar = (k) super.clone();
            kVar.f10577a = (int[]) this.f10577a.clone();
            kVar.f10578b = (Object[]) this.f10578b.clone();
            return kVar;
        } catch (CloneNotSupportedException e3) {
            throw new AssertionError(e3);
        }
    }

    public final void d(int i9, Object obj) {
        int iA = d.a(this.c, i9, this.f10577a);
        if (iA >= 0) {
            this.f10578b[iA] = obj;
            return;
        }
        int i10 = ~iA;
        int i11 = this.c;
        if (i10 < i11) {
            Object[] objArr = this.f10578b;
            if (objArr[i10] == d) {
                this.f10577a[i10] = i9;
                objArr[i10] = obj;
                return;
            }
        }
        if (i11 >= this.f10577a.length) {
            int i12 = (i11 + 1) * 4;
            for (int i13 = 4; i13 < 32; i13++) {
                int i14 = (1 << i13) - 12;
                if (i12 <= i14) {
                    i12 = i14;
                    break;
                }
            }
            int i15 = i12 / 4;
            int[] iArr = new int[i15];
            Object[] objArr2 = new Object[i15];
            int[] iArr2 = this.f10577a;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.f10578b;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f10577a = iArr;
            this.f10578b = objArr2;
        }
        int i16 = this.c - i10;
        if (i16 != 0) {
            int[] iArr3 = this.f10577a;
            int i17 = i10 + 1;
            System.arraycopy(iArr3, i10, iArr3, i17, i16);
            Object[] objArr4 = this.f10578b;
            System.arraycopy(objArr4, i10, objArr4, i17, this.c - i10);
        }
        this.f10577a[i10] = i9;
        this.f10578b[i10] = obj;
        this.c++;
    }

    public final String toString() {
        int i9 = this.c;
        if (i9 <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(i9 * 28);
        sb2.append('{');
        for (int i10 = 0; i10 < this.c; i10++) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            sb2.append(this.f10577a[i10]);
            sb2.append('=');
            Object obj = this.f10578b[i10];
            if (obj != this) {
                sb2.append(obj);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        return sb2.toString();
    }
}
