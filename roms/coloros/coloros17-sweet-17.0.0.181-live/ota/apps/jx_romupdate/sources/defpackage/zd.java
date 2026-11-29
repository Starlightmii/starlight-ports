package defpackage;

import android.content.res.ColorStateList;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class zd implements Cloneable {
    public static final Object e = new Object();
    public boolean a = false;
    public int[] b;
    public Object[] c;
    public int d;

    public zd() {
        int i;
        int i2 = 4;
        while (true) {
            i = 40;
            if (i2 >= 32) {
                break;
            }
            int i3 = (1 << i2) - 12;
            if (40 <= i3) {
                i = i3;
                break;
            }
            i2++;
        }
        int i4 = i / 4;
        this.b = new int[i4];
        this.c = new Object[i4];
    }

    public final void a(int i, ColorStateList colorStateList) {
        int i2 = this.d;
        if (i2 != 0) {
            int[] iArr = this.b;
            if (i <= iArr[i2 - 1]) {
                int iD = yb.d(i2, i, iArr);
                if (iD >= 0) {
                    this.c[iD] = colorStateList;
                    return;
                }
                int i3 = ~iD;
                int i4 = this.d;
                if (i3 < i4) {
                    Object[] objArr = this.c;
                    if (objArr[i3] == e) {
                        this.b[i3] = i;
                        objArr[i3] = colorStateList;
                        return;
                    }
                }
                if (this.a && i4 >= this.b.length) {
                    b();
                    i3 = ~yb.d(this.d, i, this.b);
                }
                int i5 = this.d;
                if (i5 >= this.b.length) {
                    int i6 = (i5 + 1) * 4;
                    for (int i7 = 4; i7 < 32; i7++) {
                        int i8 = (1 << i7) - 12;
                        if (i6 <= i8) {
                            i6 = i8;
                            break;
                        }
                    }
                    int i9 = i6 / 4;
                    int[] iArr2 = new int[i9];
                    Object[] objArr2 = new Object[i9];
                    int[] iArr3 = this.b;
                    System.arraycopy(iArr3, 0, iArr2, 0, iArr3.length);
                    Object[] objArr3 = this.c;
                    System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
                    this.b = iArr2;
                    this.c = objArr2;
                }
                int i10 = this.d - i3;
                if (i10 != 0) {
                    int[] iArr4 = this.b;
                    int i11 = i3 + 1;
                    System.arraycopy(iArr4, i3, iArr4, i11, i10);
                    Object[] objArr4 = this.c;
                    System.arraycopy(objArr4, i3, objArr4, i11, this.d - i3);
                }
                this.b[i3] = i;
                this.c[i3] = colorStateList;
                this.d++;
                return;
            }
        }
        if (this.a && i2 >= this.b.length) {
            b();
        }
        int i12 = this.d;
        if (i12 >= this.b.length) {
            int i13 = (i12 + 1) * 4;
            for (int i14 = 4; i14 < 32; i14++) {
                int i15 = (1 << i14) - 12;
                if (i13 <= i15) {
                    i13 = i15;
                    break;
                }
            }
            int i16 = i13 / 4;
            int[] iArr5 = new int[i16];
            Object[] objArr5 = new Object[i16];
            int[] iArr6 = this.b;
            System.arraycopy(iArr6, 0, iArr5, 0, iArr6.length);
            Object[] objArr6 = this.c;
            System.arraycopy(objArr6, 0, objArr5, 0, objArr6.length);
            this.b = iArr5;
            this.c = objArr5;
        }
        this.b[i12] = i;
        this.c[i12] = colorStateList;
        this.d = i12 + 1;
    }

    public final void b() {
        int i = this.d;
        int[] iArr = this.b;
        Object[] objArr = this.c;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != e) {
                if (i3 != i2) {
                    iArr[i2] = iArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        this.a = false;
        this.d = i2;
    }

    public final Object clone() {
        try {
            zd zdVar = (zd) super.clone();
            zdVar.b = (int[]) this.b.clone();
            zdVar.c = (Object[]) this.c.clone();
            return zdVar;
        } catch (CloneNotSupportedException e2) {
            throw new AssertionError(e2);
        }
    }

    public final String toString() {
        if (this.a) {
            b();
        }
        int i = this.d;
        if (i <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i * 28);
        sb.append('{');
        for (int i2 = 0; i2 < this.d; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            if (this.a) {
                b();
            }
            sb.append(this.b[i2]);
            sb.append('=');
            if (this.a) {
                b();
            }
            Object obj = this.c[i2];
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
