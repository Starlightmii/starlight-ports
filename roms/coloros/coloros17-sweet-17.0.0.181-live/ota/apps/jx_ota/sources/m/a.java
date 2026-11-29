package m;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f11469b;
    public final jc.i c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11468a = 0;
    public int d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f11470e = new int[8];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f11471f = new int[8];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f11472g = new float[8];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11473h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f11474i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f11475j = false;

    public a(c cVar, jc.i iVar) {
        this.f11469b = cVar;
        this.c = iVar;
    }

    @Override // m.b
    public final float a(int i9) {
        int i10 = this.f11473h;
        for (int i11 = 0; i10 != -1 && i11 < this.f11468a; i11++) {
            if (i11 == i9) {
                return this.f11472g[i10];
            }
            i10 = this.f11471f[i10];
        }
        return 0.0f;
    }

    @Override // m.b
    public final void b(i iVar, float f3, boolean z10) {
        if (f3 <= -0.001f || f3 >= 0.001f) {
            int i9 = this.f11473h;
            c cVar = this.f11469b;
            if (i9 == -1) {
                this.f11473h = 0;
                this.f11472g[0] = f3;
                this.f11470e[0] = iVar.f11500b;
                this.f11471f[0] = -1;
                iVar.f11508l++;
                iVar.a(cVar);
                this.f11468a++;
                if (this.f11475j) {
                    return;
                }
                int i10 = this.f11474i + 1;
                this.f11474i = i10;
                int[] iArr = this.f11470e;
                if (i10 >= iArr.length) {
                    this.f11475j = true;
                    this.f11474i = iArr.length - 1;
                    return;
                }
                return;
            }
            int i11 = -1;
            for (int i12 = 0; i9 != -1 && i12 < this.f11468a; i12++) {
                int i13 = this.f11470e[i9];
                int i14 = iVar.f11500b;
                if (i13 == i14) {
                    float[] fArr = this.f11472g;
                    float f10 = fArr[i9] + f3;
                    if (f10 > -0.001f && f10 < 0.001f) {
                        f10 = 0.0f;
                    }
                    fArr[i9] = f10;
                    if (f10 == 0.0f) {
                        if (i9 == this.f11473h) {
                            this.f11473h = this.f11471f[i9];
                        } else {
                            int[] iArr2 = this.f11471f;
                            iArr2[i11] = iArr2[i9];
                        }
                        if (z10) {
                            iVar.b(cVar);
                        }
                        if (this.f11475j) {
                            this.f11474i = i9;
                        }
                        iVar.f11508l--;
                        this.f11468a--;
                        return;
                    }
                    return;
                }
                if (i13 < i14) {
                    i11 = i9;
                }
                i9 = this.f11471f[i9];
            }
            int length = this.f11474i;
            int i15 = length + 1;
            if (this.f11475j) {
                int[] iArr3 = this.f11470e;
                if (iArr3[length] != -1) {
                    length = iArr3.length;
                }
            } else {
                length = i15;
            }
            int[] iArr4 = this.f11470e;
            if (length >= iArr4.length && this.f11468a < iArr4.length) {
                int i16 = 0;
                while (true) {
                    int[] iArr5 = this.f11470e;
                    if (i16 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i16] == -1) {
                        length = i16;
                        break;
                    }
                    i16++;
                }
            }
            int[] iArr6 = this.f11470e;
            if (length >= iArr6.length) {
                length = iArr6.length;
                int i17 = this.d * 2;
                this.d = i17;
                this.f11475j = false;
                this.f11474i = length - 1;
                this.f11472g = Arrays.copyOf(this.f11472g, i17);
                this.f11470e = Arrays.copyOf(this.f11470e, this.d);
                this.f11471f = Arrays.copyOf(this.f11471f, this.d);
            }
            this.f11470e[length] = iVar.f11500b;
            this.f11472g[length] = f3;
            if (i11 != -1) {
                int[] iArr7 = this.f11471f;
                iArr7[length] = iArr7[i11];
                iArr7[i11] = length;
            } else {
                this.f11471f[length] = this.f11473h;
                this.f11473h = length;
            }
            iVar.f11508l++;
            iVar.a(cVar);
            this.f11468a++;
            if (!this.f11475j) {
                this.f11474i++;
            }
            int i18 = this.f11474i;
            int[] iArr8 = this.f11470e;
            if (i18 >= iArr8.length) {
                this.f11475j = true;
                this.f11474i = iArr8.length - 1;
            }
        }
    }

    @Override // m.b
    public final boolean c(i iVar) {
        int i9 = this.f11473h;
        if (i9 == -1) {
            return false;
        }
        for (int i10 = 0; i9 != -1 && i10 < this.f11468a; i10++) {
            if (this.f11470e[i9] == iVar.f11500b) {
                return true;
            }
            i9 = this.f11471f[i9];
        }
        return false;
    }

    @Override // m.b
    public final void clear() {
        int i9 = this.f11473h;
        for (int i10 = 0; i9 != -1 && i10 < this.f11468a; i10++) {
            i iVar = ((i[]) this.c.d)[this.f11470e[i9]];
            if (iVar != null) {
                iVar.b(this.f11469b);
            }
            i9 = this.f11471f[i9];
        }
        this.f11473h = -1;
        this.f11474i = -1;
        this.f11475j = false;
        this.f11468a = 0;
    }

    @Override // m.b
    public final float d(i iVar) {
        int i9 = this.f11473h;
        for (int i10 = 0; i9 != -1 && i10 < this.f11468a; i10++) {
            if (this.f11470e[i9] == iVar.f11500b) {
                return this.f11472g[i9];
            }
            i9 = this.f11471f[i9];
        }
        return 0.0f;
    }

    @Override // m.b
    public final int e() {
        return this.f11468a;
    }

    @Override // m.b
    public final void f(i iVar, float f3) {
        if (f3 == 0.0f) {
            j(iVar, true);
            return;
        }
        int i9 = this.f11473h;
        c cVar = this.f11469b;
        if (i9 == -1) {
            this.f11473h = 0;
            this.f11472g[0] = f3;
            this.f11470e[0] = iVar.f11500b;
            this.f11471f[0] = -1;
            iVar.f11508l++;
            iVar.a(cVar);
            this.f11468a++;
            if (this.f11475j) {
                return;
            }
            int i10 = this.f11474i + 1;
            this.f11474i = i10;
            int[] iArr = this.f11470e;
            if (i10 >= iArr.length) {
                this.f11475j = true;
                this.f11474i = iArr.length - 1;
                return;
            }
            return;
        }
        int i11 = -1;
        for (int i12 = 0; i9 != -1 && i12 < this.f11468a; i12++) {
            int i13 = this.f11470e[i9];
            int i14 = iVar.f11500b;
            if (i13 == i14) {
                this.f11472g[i9] = f3;
                return;
            }
            if (i13 < i14) {
                i11 = i9;
            }
            i9 = this.f11471f[i9];
        }
        int length = this.f11474i;
        int i15 = length + 1;
        if (this.f11475j) {
            int[] iArr2 = this.f11470e;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length = i15;
        }
        int[] iArr3 = this.f11470e;
        if (length >= iArr3.length && this.f11468a < iArr3.length) {
            int i16 = 0;
            while (true) {
                int[] iArr4 = this.f11470e;
                if (i16 >= iArr4.length) {
                    break;
                }
                if (iArr4[i16] == -1) {
                    length = i16;
                    break;
                }
                i16++;
            }
        }
        int[] iArr5 = this.f11470e;
        if (length >= iArr5.length) {
            length = iArr5.length;
            int i17 = this.d * 2;
            this.d = i17;
            this.f11475j = false;
            this.f11474i = length - 1;
            this.f11472g = Arrays.copyOf(this.f11472g, i17);
            this.f11470e = Arrays.copyOf(this.f11470e, this.d);
            this.f11471f = Arrays.copyOf(this.f11471f, this.d);
        }
        this.f11470e[length] = iVar.f11500b;
        this.f11472g[length] = f3;
        if (i11 != -1) {
            int[] iArr6 = this.f11471f;
            iArr6[length] = iArr6[i11];
            iArr6[i11] = length;
        } else {
            this.f11471f[length] = this.f11473h;
            this.f11473h = length;
        }
        iVar.f11508l++;
        iVar.a(cVar);
        int i18 = this.f11468a + 1;
        this.f11468a = i18;
        if (!this.f11475j) {
            this.f11474i++;
        }
        int[] iArr7 = this.f11470e;
        if (i18 >= iArr7.length) {
            this.f11475j = true;
        }
        if (this.f11474i >= iArr7.length) {
            this.f11475j = true;
            this.f11474i = iArr7.length - 1;
        }
    }

    @Override // m.b
    public final i g(int i9) {
        int i10 = this.f11473h;
        for (int i11 = 0; i10 != -1 && i11 < this.f11468a; i11++) {
            if (i11 == i9) {
                return ((i[]) this.c.d)[this.f11470e[i10]];
            }
            i10 = this.f11471f[i10];
        }
        return null;
    }

    @Override // m.b
    public final void h(float f3) {
        int i9 = this.f11473h;
        for (int i10 = 0; i9 != -1 && i10 < this.f11468a; i10++) {
            float[] fArr = this.f11472g;
            fArr[i9] = fArr[i9] / f3;
            i9 = this.f11471f[i9];
        }
    }

    @Override // m.b
    public final float i(c cVar, boolean z10) {
        float fD = d(cVar.f11476a);
        j(cVar.f11476a, z10);
        b bVar = cVar.d;
        int iE = bVar.e();
        for (int i9 = 0; i9 < iE; i9++) {
            i iVarG = bVar.g(i9);
            b(iVarG, bVar.d(iVarG) * fD, z10);
        }
        return fD;
    }

    @Override // m.b
    public final float j(i iVar, boolean z10) {
        int i9 = this.f11473h;
        if (i9 == -1) {
            return 0.0f;
        }
        int i10 = 0;
        int i11 = -1;
        while (i9 != -1 && i10 < this.f11468a) {
            if (this.f11470e[i9] == iVar.f11500b) {
                if (i9 == this.f11473h) {
                    this.f11473h = this.f11471f[i9];
                } else {
                    int[] iArr = this.f11471f;
                    iArr[i11] = iArr[i9];
                }
                if (z10) {
                    iVar.b(this.f11469b);
                }
                iVar.f11508l--;
                this.f11468a--;
                this.f11470e[i9] = -1;
                if (this.f11475j) {
                    this.f11474i = i9;
                }
                return this.f11472g[i9];
            }
            i10++;
            i11 = i9;
            i9 = this.f11471f[i9];
        }
        return 0.0f;
    }

    @Override // m.b
    public final void k() {
        int i9 = this.f11473h;
        for (int i10 = 0; i9 != -1 && i10 < this.f11468a; i10++) {
            float[] fArr = this.f11472g;
            fArr[i9] = fArr[i9] * (-1.0f);
            i9 = this.f11471f[i9];
        }
    }

    public final String toString() {
        int i9 = this.f11473h;
        String string = "";
        for (int i10 = 0; i9 != -1 && i10 < this.f11468a; i10++) {
            StringBuilder sbS = androidx.view.e.s(androidx.view.e.l(string, " -> "));
            sbS.append(this.f11472g[i9]);
            sbS.append(" : ");
            StringBuilder sbS2 = androidx.view.e.s(sbS.toString());
            sbS2.append(((i[]) this.c.d)[this.f11470e[i9]]);
            string = sbS2.toString();
            i9 = this.f11471f[i9];
        }
        return string;
    }
}
