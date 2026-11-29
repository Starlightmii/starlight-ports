package l;

/* JADX INFO: loaded from: classes.dex */
public final class m implements Cloneable {
    public static final Object d = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f6873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f6874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6875c;

    public m() {
        int i7;
        int i10 = 4;
        while (true) {
            i7 = 40;
            if (i10 >= 32) {
                break;
            }
            int i11 = (1 << i10) - 12;
            if (40 <= i11) {
                i7 = i11;
                break;
            }
            i10++;
        }
        int i12 = i7 / 4;
        this.f6873a = new int[i12];
        this.f6874b = new Object[i12];
    }

    public final void a(int i7, Object obj) {
        int i10 = this.f6875c;
        if (i10 != 0 && i7 <= this.f6873a[i10 - 1]) {
            c(i7, obj);
            return;
        }
        if (i10 >= this.f6873a.length) {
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
            int[] iArr2 = this.f6873a;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr2 = this.f6874b;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f6873a = iArr;
            this.f6874b = objArr;
        }
        this.f6873a[i10] = i7;
        this.f6874b[i10] = obj;
        this.f6875c = i10 + 1;
    }

    public final Object b(Integer num, int i7) {
        Object obj;
        int iA = d.a(this.f6875c, i7, this.f6873a);
        return (iA < 0 || (obj = this.f6874b[iA]) == d) ? num : obj;
    }

    public final void c(int i7, Object obj) {
        int iA = d.a(this.f6875c, i7, this.f6873a);
        if (iA >= 0) {
            this.f6874b[iA] = obj;
            return;
        }
        int i10 = ~iA;
        int i11 = this.f6875c;
        if (i10 < i11) {
            Object[] objArr = this.f6874b;
            if (objArr[i10] == d) {
                this.f6873a[i10] = i7;
                objArr[i10] = obj;
                return;
            }
        }
        if (i11 >= this.f6873a.length) {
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
            int[] iArr2 = this.f6873a;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.f6874b;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f6873a = iArr;
            this.f6874b = objArr2;
        }
        int i16 = this.f6875c - i10;
        if (i16 != 0) {
            int[] iArr3 = this.f6873a;
            int i17 = i10 + 1;
            System.arraycopy(iArr3, i10, iArr3, i17, i16);
            Object[] objArr4 = this.f6874b;
            System.arraycopy(objArr4, i10, objArr4, i17, this.f6875c - i10);
        }
        this.f6873a[i10] = i7;
        this.f6874b[i10] = obj;
        this.f6875c++;
    }

    public final Object clone() {
        try {
            m mVar = (m) super.clone();
            mVar.f6873a = (int[]) this.f6873a.clone();
            mVar.f6874b = (Object[]) this.f6874b.clone();
            return mVar;
        } catch (CloneNotSupportedException e10) {
            throw new AssertionError(e10);
        }
    }

    public final String toString() {
        int i7 = this.f6875c;
        if (i7 <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i7 * 28);
        sb.append('{');
        for (int i10 = 0; i10 < this.f6875c; i10++) {
            if (i10 > 0) {
                sb.append(", ");
            }
            sb.append(this.f6873a[i10]);
            sb.append('=');
            Object obj = this.f6874b[i10];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
