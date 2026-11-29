package m;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class h extends c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public i[] f11495f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public i[] f11496g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11497h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public g f11498i;

    @Override // m.c
    public final i d(boolean[] zArr) {
        int i9 = -1;
        for (int i10 = 0; i10 < this.f11497h; i10++) {
            i[] iVarArr = this.f11495f;
            i iVar = iVarArr[i10];
            if (!zArr[iVar.f11500b]) {
                g gVar = this.f11498i;
                gVar.f11493a = iVar;
                int i11 = 8;
                if (i9 != -1) {
                    i iVar2 = iVarArr[i9];
                    while (i11 >= 0) {
                        float f3 = iVar2.f11504h[i11];
                        float f10 = gVar.f11493a.f11504h[i11];
                        if (f10 != f3) {
                            if (f10 >= f3) {
                                break;
                            }
                            i9 = i10;
                            break;
                            break;
                        }
                        i11--;
                    }
                } else {
                    while (i11 >= 0) {
                        float f11 = gVar.f11493a.f11504h[i11];
                        if (f11 > 0.0f) {
                            break;
                        }
                        if (f11 < 0.0f) {
                            i9 = i10;
                            break;
                        }
                        i11--;
                    }
                }
            }
        }
        if (i9 == -1) {
            return null;
        }
        return this.f11495f[i9];
    }

    @Override // m.c
    public final void h(c cVar, boolean z10) {
        i iVar = cVar.f11476a;
        if (iVar == null) {
            return;
        }
        b bVar = cVar.d;
        int iE = bVar.e();
        for (int i9 = 0; i9 < iE; i9++) {
            i iVarG = bVar.g(i9);
            float fA = bVar.a(i9);
            g gVar = this.f11498i;
            gVar.f11493a = iVarG;
            boolean z11 = iVarG.f11499a;
            float[] fArr = iVar.f11504h;
            if (z11) {
                boolean z12 = true;
                for (int i10 = 0; i10 < 9; i10++) {
                    float[] fArr2 = gVar.f11493a.f11504h;
                    float f3 = (fArr[i10] * fA) + fArr2[i10];
                    fArr2[i10] = f3;
                    if (Math.abs(f3) < 1.0E-4f) {
                        gVar.f11493a.f11504h[i10] = 0.0f;
                    } else {
                        z12 = false;
                    }
                }
                if (z12) {
                    gVar.f11494b.j(gVar.f11493a);
                }
            } else {
                for (int i11 = 0; i11 < 9; i11++) {
                    float f10 = fArr[i11];
                    if (f10 != 0.0f) {
                        float f11 = f10 * fA;
                        if (Math.abs(f11) < 1.0E-4f) {
                            f11 = 0.0f;
                        }
                        gVar.f11493a.f11504h[i11] = f11;
                    } else {
                        gVar.f11493a.f11504h[i11] = 0.0f;
                    }
                }
                i(iVarG);
            }
            this.f11477b = (cVar.f11477b * fA) + this.f11477b;
        }
        j(iVar);
    }

    public final void i(i iVar) {
        int i9;
        int i10 = this.f11497h + 1;
        i[] iVarArr = this.f11495f;
        if (i10 > iVarArr.length) {
            i[] iVarArr2 = (i[]) Arrays.copyOf(iVarArr, iVarArr.length * 2);
            this.f11495f = iVarArr2;
            this.f11496g = (i[]) Arrays.copyOf(iVarArr2, iVarArr2.length * 2);
        }
        i[] iVarArr3 = this.f11495f;
        int i11 = this.f11497h;
        iVarArr3[i11] = iVar;
        int i12 = i11 + 1;
        this.f11497h = i12;
        if (i12 > 1 && iVarArr3[i11].f11500b > iVar.f11500b) {
            int i13 = 0;
            while (true) {
                i9 = this.f11497h;
                if (i13 >= i9) {
                    break;
                }
                this.f11496g[i13] = this.f11495f[i13];
                i13++;
            }
            Arrays.sort(this.f11496g, 0, i9, new androidx.constraintlayout.motion.widget.d(6));
            for (int i14 = 0; i14 < this.f11497h; i14++) {
                this.f11495f[i14] = this.f11496g[i14];
            }
        }
        iVar.f11499a = true;
        iVar.a(this);
    }

    public final void j(i iVar) {
        int i9 = 0;
        while (i9 < this.f11497h) {
            if (this.f11495f[i9] == iVar) {
                while (true) {
                    int i10 = this.f11497h;
                    if (i9 >= i10 - 1) {
                        this.f11497h = i10 - 1;
                        iVar.f11499a = false;
                        return;
                    } else {
                        i[] iVarArr = this.f11495f;
                        int i11 = i9 + 1;
                        iVarArr[i9] = iVarArr[i11];
                        i9 = i11;
                    }
                }
            } else {
                i9++;
            }
        }
    }

    @Override // m.c
    public final String toString() {
        String str = " goal -> (" + this.f11477b + ") : ";
        for (int i9 = 0; i9 < this.f11497h; i9++) {
            i iVar = this.f11495f[i9];
            g gVar = this.f11498i;
            gVar.f11493a = iVar;
            str = str + gVar + " ";
        }
        return str;
    }
}
