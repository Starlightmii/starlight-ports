package l;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Cloneable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f6846e = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f6847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long[] f6848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f6849c;
    public int d;

    public e() {
        this(10);
    }

    public final void a() {
        int i7 = this.d;
        Object[] objArr = this.f6849c;
        for (int i10 = 0; i10 < i7; i10++) {
            objArr[i10] = null;
        }
        this.d = 0;
        this.f6847a = false;
    }

    public final void b() {
        int i7 = this.d;
        long[] jArr = this.f6848b;
        Object[] objArr = this.f6849c;
        int i10 = 0;
        for (int i11 = 0; i11 < i7; i11++) {
            Object obj = objArr[i11];
            if (obj != f6846e) {
                if (i11 != i10) {
                    jArr[i10] = jArr[i11];
                    objArr[i10] = obj;
                    objArr[i11] = null;
                }
                i10++;
            }
        }
        this.f6847a = false;
        this.d = i10;
    }

    public final Object c(long j, Long l2) {
        Object obj;
        int iB = d.b(this.f6848b, this.d, j);
        return (iB < 0 || (obj = this.f6849c[iB]) == f6846e) ? l2 : obj;
    }

    public final Object clone() {
        try {
            e eVar = (e) super.clone();
            eVar.f6848b = (long[]) this.f6848b.clone();
            eVar.f6849c = (Object[]) this.f6849c.clone();
            return eVar;
        } catch (CloneNotSupportedException e10) {
            throw new AssertionError(e10);
        }
    }

    public final long d(int i7) {
        if (this.f6847a) {
            b();
        }
        return this.f6848b[i7];
    }

    public final void e(Object obj, long j) {
        int iB = d.b(this.f6848b, this.d, j);
        if (iB >= 0) {
            this.f6849c[iB] = obj;
            return;
        }
        int i7 = ~iB;
        int i10 = this.d;
        if (i7 < i10) {
            Object[] objArr = this.f6849c;
            if (objArr[i7] == f6846e) {
                this.f6848b[i7] = j;
                objArr[i7] = obj;
                return;
            }
        }
        if (this.f6847a && i10 >= this.f6848b.length) {
            b();
            i7 = ~d.b(this.f6848b, this.d, j);
        }
        int i11 = this.d;
        if (i11 >= this.f6848b.length) {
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
            long[] jArr2 = this.f6848b;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.f6849c;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f6848b = jArr;
            this.f6849c = objArr2;
        }
        int i16 = this.d - i7;
        if (i16 != 0) {
            long[] jArr3 = this.f6848b;
            int i17 = i7 + 1;
            System.arraycopy(jArr3, i7, jArr3, i17, i16);
            Object[] objArr4 = this.f6849c;
            System.arraycopy(objArr4, i7, objArr4, i17, this.d - i7);
        }
        this.f6848b[i7] = j;
        this.f6849c[i7] = obj;
        this.d++;
    }

    public final int f() {
        if (this.f6847a) {
            b();
        }
        return this.d;
    }

    public final Object g(int i7) {
        if (this.f6847a) {
            b();
        }
        return this.f6849c[i7];
    }

    public final String toString() {
        if (f() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.d * 28);
        sb.append('{');
        for (int i7 = 0; i7 < this.d; i7++) {
            if (i7 > 0) {
                sb.append(", ");
            }
            sb.append(d(i7));
            sb.append('=');
            Object objG = g(i7);
            if (objG != this) {
                sb.append(objG);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public e(int i7) {
        this.f6847a = false;
        if (i7 == 0) {
            this.f6848b = d.f6844b;
            this.f6849c = d.f6845c;
            return;
        }
        int i10 = i7 * 8;
        for (int i11 = 4; i11 < 32; i11++) {
            int i12 = (1 << i11) - 12;
            if (i10 <= i12) {
                i10 = i12;
                break;
            }
        }
        int i13 = i10 / 8;
        this.f6848b = new long[i13];
        this.f6849c = new Object[i13];
    }
}
