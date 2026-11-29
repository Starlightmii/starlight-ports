package k;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Cloneable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f10561e = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f10562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long[] f10563b;
    public Object[] c;
    public int d;

    public e() {
        this(10);
    }

    public final void b() {
        int i9 = this.d;
        Object[] objArr = this.c;
        for (int i10 = 0; i10 < i9; i10++) {
            objArr[i10] = null;
        }
        this.d = 0;
        this.f10562a = false;
    }

    public final void c() {
        int i9 = this.d;
        long[] jArr = this.f10563b;
        Object[] objArr = this.c;
        int i10 = 0;
        for (int i11 = 0; i11 < i9; i11++) {
            Object obj = objArr[i11];
            if (obj != f10561e) {
                if (i11 != i10) {
                    jArr[i10] = jArr[i11];
                    objArr[i10] = obj;
                    objArr[i11] = null;
                }
                i10++;
            }
        }
        this.f10562a = false;
        this.d = i10;
    }

    public final Object clone() {
        try {
            e eVar = (e) super.clone();
            eVar.f10563b = (long[]) this.f10563b.clone();
            eVar.c = (Object[]) this.c.clone();
            return eVar;
        } catch (CloneNotSupportedException e3) {
            throw new AssertionError(e3);
        }
    }

    public final Object d(Long l4, long j2) {
        Object obj;
        int iB = d.b(this.f10563b, this.d, j2);
        return (iB < 0 || (obj = this.c[iB]) == f10561e) ? l4 : obj;
    }

    public final void e(Object obj, long j2) {
        int iB = d.b(this.f10563b, this.d, j2);
        if (iB >= 0) {
            this.c[iB] = obj;
            return;
        }
        int i9 = ~iB;
        int i10 = this.d;
        if (i9 < i10) {
            Object[] objArr = this.c;
            if (objArr[i9] == f10561e) {
                this.f10563b[i9] = j2;
                objArr[i9] = obj;
                return;
            }
        }
        if (this.f10562a && i10 >= this.f10563b.length) {
            c();
            i9 = ~d.b(this.f10563b, this.d, j2);
        }
        int i11 = this.d;
        if (i11 >= this.f10563b.length) {
            int i12 = (i11 + 1) * 8;
            for (int i13 = 4; i13 < 32; i13++) {
                int i14 = (1 << i13) - 12;
                if (i12 <= i14) {
                    i12 = i14;
                    break;
                }
            }
            int i15 = i12 / 8;
            long[] jArr = new long[i15];
            Object[] objArr2 = new Object[i15];
            long[] jArr2 = this.f10563b;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.c;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f10563b = jArr;
            this.c = objArr2;
        }
        int i16 = this.d - i9;
        if (i16 != 0) {
            long[] jArr3 = this.f10563b;
            int i17 = i9 + 1;
            System.arraycopy(jArr3, i9, jArr3, i17, i16);
            Object[] objArr4 = this.c;
            System.arraycopy(objArr4, i9, objArr4, i17, this.d - i9);
        }
        this.f10563b[i9] = j2;
        this.c[i9] = obj;
        this.d++;
    }

    public final int f() {
        if (this.f10562a) {
            c();
        }
        return this.d;
    }

    public final Object g(int i9) {
        if (this.f10562a) {
            c();
        }
        return this.c[i9];
    }

    public final String toString() {
        if (f() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.d * 28);
        sb2.append('{');
        for (int i9 = 0; i9 < this.d; i9++) {
            if (i9 > 0) {
                sb2.append(", ");
            }
            if (this.f10562a) {
                c();
            }
            sb2.append(this.f10563b[i9]);
            sb2.append('=');
            Object objG = g(i9);
            if (objG != this) {
                sb2.append(objG);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    public e(int i9) {
        this.f10562a = false;
        if (i9 == 0) {
            this.f10563b = d.f10560b;
            this.c = d.c;
            return;
        }
        int i10 = i9 * 8;
        for (int i11 = 4; i11 < 32; i11++) {
            int i12 = (1 << i11) - 12;
            if (i10 <= i12) {
                i10 = i12;
                break;
            }
        }
        int i13 = i10 / 8;
        this.f10563b = new long[i13];
        this.c = new Object[i13];
    }
}
