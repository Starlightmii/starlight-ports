package m;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class j implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11509a = 16;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f11510b = new int[16];
    public int[] c = new int[16];
    public int[] d = new int[16];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f11511e = new float[16];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f11512f = new int[16];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[] f11513g = new int[16];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11514h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f11515i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final d f11516j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final jc.i f11517k;

    public j(d dVar, jc.i iVar) {
        this.f11516j = dVar;
        this.f11517k = iVar;
        clear();
    }

    @Override // m.b
    public final float a(int i9) {
        int i10 = this.f11514h;
        int i11 = this.f11515i;
        for (int i12 = 0; i12 < i10; i12++) {
            if (i12 == i9) {
                return this.f11511e[i11];
            }
            i11 = this.f11513g[i11];
            if (i11 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    @Override // m.b
    public final void b(i iVar, float f3, boolean z10) {
        if (f3 <= -0.001f || f3 >= 0.001f) {
            int iN = n(iVar);
            if (iN == -1) {
                f(iVar, f3);
                return;
            }
            float[] fArr = this.f11511e;
            float f10 = fArr[iN] + f3;
            fArr[iN] = f10;
            if (f10 <= -0.001f || f10 >= 0.001f) {
                return;
            }
            fArr[iN] = 0.0f;
            j(iVar, z10);
        }
    }

    @Override // m.b
    public final boolean c(i iVar) {
        return n(iVar) != -1;
    }

    @Override // m.b
    public final void clear() {
        int i9 = this.f11514h;
        for (int i10 = 0; i10 < i9; i10++) {
            i iVarG = g(i10);
            if (iVarG != null) {
                iVarG.b(this.f11516j);
            }
        }
        for (int i11 = 0; i11 < this.f11509a; i11++) {
            this.d[i11] = -1;
            this.c[i11] = -1;
        }
        for (int i12 = 0; i12 < 16; i12++) {
            this.f11510b[i12] = -1;
        }
        this.f11514h = 0;
        this.f11515i = -1;
    }

    @Override // m.b
    public final float d(i iVar) {
        int iN = n(iVar);
        if (iN != -1) {
            return this.f11511e[iN];
        }
        return 0.0f;
    }

    @Override // m.b
    public final int e() {
        return this.f11514h;
    }

    @Override // m.b
    public final void f(i iVar, float f3) {
        if (f3 > -0.001f && f3 < 0.001f) {
            j(iVar, true);
            return;
        }
        int i9 = 0;
        if (this.f11514h == 0) {
            m(0, iVar, f3);
            l(iVar, 0);
            this.f11515i = 0;
            return;
        }
        int iN = n(iVar);
        if (iN != -1) {
            this.f11511e[iN] = f3;
            return;
        }
        int i10 = this.f11514h + 1;
        int i11 = this.f11509a;
        if (i10 >= i11) {
            int i12 = i11 * 2;
            this.d = Arrays.copyOf(this.d, i12);
            this.f11511e = Arrays.copyOf(this.f11511e, i12);
            this.f11512f = Arrays.copyOf(this.f11512f, i12);
            this.f11513g = Arrays.copyOf(this.f11513g, i12);
            this.c = Arrays.copyOf(this.c, i12);
            for (int i13 = this.f11509a; i13 < i12; i13++) {
                this.d[i13] = -1;
                this.c[i13] = -1;
            }
            this.f11509a = i12;
        }
        int i14 = this.f11514h;
        int i15 = this.f11515i;
        int i16 = -1;
        for (int i17 = 0; i17 < i14; i17++) {
            int i18 = this.d[i15];
            int i19 = iVar.f11500b;
            if (i18 == i19) {
                this.f11511e[i15] = f3;
                return;
            }
            if (i18 < i19) {
                i16 = i15;
            }
            i15 = this.f11513g[i15];
            if (i15 == -1) {
                break;
            }
        }
        while (true) {
            if (i9 >= this.f11509a) {
                i9 = -1;
                break;
            } else if (this.d[i9] == -1) {
                break;
            } else {
                i9++;
            }
        }
        m(i9, iVar, f3);
        if (i16 != -1) {
            this.f11512f[i9] = i16;
            int[] iArr = this.f11513g;
            iArr[i9] = iArr[i16];
            iArr[i16] = i9;
        } else {
            this.f11512f[i9] = -1;
            if (this.f11514h > 0) {
                this.f11513g[i9] = this.f11515i;
                this.f11515i = i9;
            } else {
                this.f11513g[i9] = -1;
            }
        }
        int i20 = this.f11513g[i9];
        if (i20 != -1) {
            this.f11512f[i20] = i9;
        }
        l(iVar, i9);
    }

    @Override // m.b
    public final i g(int i9) {
        int i10 = this.f11514h;
        if (i10 == 0) {
            return null;
        }
        int i11 = this.f11515i;
        for (int i12 = 0; i12 < i10; i12++) {
            if (i12 == i9 && i11 != -1) {
                return ((i[]) this.f11517k.d)[this.d[i11]];
            }
            i11 = this.f11513g[i11];
            if (i11 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // m.b
    public final void h(float f3) {
        int i9 = this.f11514h;
        int i10 = this.f11515i;
        for (int i11 = 0; i11 < i9; i11++) {
            float[] fArr = this.f11511e;
            fArr[i10] = fArr[i10] / f3;
            i10 = this.f11513g[i10];
            if (i10 == -1) {
                return;
            }
        }
    }

    @Override // m.b
    public final float i(c cVar, boolean z10) {
        float fD = d(cVar.f11476a);
        j(cVar.f11476a, z10);
        j jVar = (j) cVar.d;
        int i9 = jVar.f11514h;
        int i10 = 0;
        int i11 = 0;
        while (i10 < i9) {
            int i12 = jVar.d[i11];
            if (i12 != -1) {
                b(((i[]) this.f11517k.d)[i12], jVar.f11511e[i11] * fD, z10);
                i10++;
            }
            i11++;
        }
        return fD;
    }

    @Override // m.b
    public final float j(i iVar, boolean z10) {
        int[] iArr;
        int i9;
        int iN = n(iVar);
        if (iN == -1) {
            return 0.0f;
        }
        int i10 = iVar.f11500b;
        int i11 = i10 % 16;
        int[] iArr2 = this.f11510b;
        int i12 = iArr2[i11];
        if (i12 != -1) {
            if (this.d[i12] == i10) {
                int[] iArr3 = this.c;
                iArr2[i11] = iArr3[i12];
                iArr3[i12] = -1;
            } else {
                while (true) {
                    iArr = this.c;
                    i9 = iArr[i12];
                    if (i9 == -1 || this.d[i9] == i10) {
                        break;
                    }
                    i12 = i9;
                }
                if (i9 != -1 && this.d[i9] == i10) {
                    iArr[i12] = iArr[i9];
                    iArr[i9] = -1;
                }
            }
        }
        float f3 = this.f11511e[iN];
        if (this.f11515i == iN) {
            this.f11515i = this.f11513g[iN];
        }
        this.d[iN] = -1;
        int[] iArr4 = this.f11512f;
        int i13 = iArr4[iN];
        if (i13 != -1) {
            int[] iArr5 = this.f11513g;
            iArr5[i13] = iArr5[iN];
        }
        int i14 = this.f11513g[iN];
        if (i14 != -1) {
            iArr4[i14] = iArr4[iN];
        }
        this.f11514h--;
        iVar.f11508l--;
        if (z10) {
            iVar.b(this.f11516j);
        }
        return f3;
    }

    @Override // m.b
    public final void k() {
        int i9 = this.f11514h;
        int i10 = this.f11515i;
        for (int i11 = 0; i11 < i9; i11++) {
            float[] fArr = this.f11511e;
            fArr[i10] = fArr[i10] * (-1.0f);
            i10 = this.f11513g[i10];
            if (i10 == -1) {
                return;
            }
        }
    }

    public final void l(i iVar, int i9) {
        int[] iArr;
        int i10 = iVar.f11500b % 16;
        int[] iArr2 = this.f11510b;
        int i11 = iArr2[i10];
        if (i11 == -1) {
            iArr2[i10] = i9;
        } else {
            while (true) {
                iArr = this.c;
                int i12 = iArr[i11];
                if (i12 == -1) {
                    break;
                } else {
                    i11 = i12;
                }
            }
            iArr[i11] = i9;
        }
        this.c[i9] = -1;
    }

    public final void m(int i9, i iVar, float f3) {
        this.d[i9] = iVar.f11500b;
        this.f11511e[i9] = f3;
        this.f11512f[i9] = -1;
        this.f11513g[i9] = -1;
        iVar.a(this.f11516j);
        iVar.f11508l++;
        this.f11514h++;
    }

    public final int n(i iVar) {
        if (this.f11514h == 0) {
            return -1;
        }
        int i9 = iVar.f11500b;
        int i10 = this.f11510b[i9 % 16];
        if (i10 == -1) {
            return -1;
        }
        if (this.d[i10] == i9) {
            return i10;
        }
        do {
            i10 = this.c[i10];
            if (i10 == -1) {
                break;
            }
        } while (this.d[i10] != i9);
        if (i10 != -1 && this.d[i10] == i9) {
            return i10;
        }
        return -1;
    }

    public final String toString() {
        String strL;
        String strL2;
        String strL3 = hashCode() + " { ";
        int i9 = this.f11514h;
        for (int i10 = 0; i10 < i9; i10++) {
            i iVarG = g(i10);
            if (iVarG != null) {
                String str = strL3 + iVarG + " = " + a(i10) + " ";
                int iN = n(iVarG);
                String strL4 = androidx.view.e.l(str, "[p: ");
                int i11 = this.f11512f[iN];
                jc.i iVar = this.f11517k;
                if (i11 != -1) {
                    StringBuilder sbS = androidx.view.e.s(strL4);
                    sbS.append(((i[]) iVar.d)[this.d[this.f11512f[iN]]]);
                    strL = sbS.toString();
                } else {
                    strL = androidx.view.e.l(strL4, "none");
                }
                String strL5 = androidx.view.e.l(strL, ", n: ");
                if (this.f11513g[iN] != -1) {
                    StringBuilder sbS2 = androidx.view.e.s(strL5);
                    sbS2.append(((i[]) iVar.d)[this.d[this.f11513g[iN]]]);
                    strL2 = sbS2.toString();
                } else {
                    strL2 = androidx.view.e.l(strL5, "none");
                }
                strL3 = androidx.view.e.l(strL2, "]");
            }
        }
        return androidx.view.e.l(strL3, " }");
    }
}
