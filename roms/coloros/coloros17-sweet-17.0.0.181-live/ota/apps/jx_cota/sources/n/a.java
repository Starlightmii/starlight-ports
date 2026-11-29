package n;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f7166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t8.a f7167c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7165a = 0;
    public int d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f7168e = new int[8];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f7169f = new int[8];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f7170g = new float[8];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f7171h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f7172i = -1;
    public boolean j = false;

    public a(b bVar, t8.a aVar) {
        this.f7166b = bVar;
        this.f7167c = aVar;
    }

    public final void a(g gVar, float f2, boolean z10) {
        if (f2 <= -0.001f || f2 >= 0.001f) {
            int i7 = this.f7171h;
            b bVar = this.f7166b;
            if (i7 == -1) {
                this.f7171h = 0;
                this.f7170g[0] = f2;
                this.f7168e[0] = gVar.f7198b;
                this.f7169f[0] = -1;
                gVar.f7205k++;
                gVar.a(bVar);
                this.f7165a++;
                if (this.j) {
                    return;
                }
                int i10 = this.f7172i + 1;
                this.f7172i = i10;
                int[] iArr = this.f7168e;
                if (i10 >= iArr.length) {
                    this.j = true;
                    this.f7172i = iArr.length - 1;
                    return;
                }
                return;
            }
            int i11 = -1;
            for (int i12 = 0; i7 != -1 && i12 < this.f7165a; i12++) {
                int i13 = this.f7168e[i7];
                int i14 = gVar.f7198b;
                if (i13 == i14) {
                    float[] fArr = this.f7170g;
                    float f10 = fArr[i7] + f2;
                    if (f10 > -0.001f && f10 < 0.001f) {
                        f10 = 0.0f;
                    }
                    fArr[i7] = f10;
                    if (f10 == 0.0f) {
                        if (i7 == this.f7171h) {
                            this.f7171h = this.f7169f[i7];
                        } else {
                            int[] iArr2 = this.f7169f;
                            iArr2[i11] = iArr2[i7];
                        }
                        if (z10) {
                            gVar.b(bVar);
                        }
                        if (this.j) {
                            this.f7172i = i7;
                        }
                        gVar.f7205k--;
                        this.f7165a--;
                        return;
                    }
                    return;
                }
                if (i13 < i14) {
                    i11 = i7;
                }
                i7 = this.f7169f[i7];
            }
            int length = this.f7172i;
            int i15 = length + 1;
            if (this.j) {
                int[] iArr3 = this.f7168e;
                if (iArr3[length] != -1) {
                    length = iArr3.length;
                }
            } else {
                length = i15;
            }
            int[] iArr4 = this.f7168e;
            if (length >= iArr4.length && this.f7165a < iArr4.length) {
                int i16 = 0;
                while (true) {
                    int[] iArr5 = this.f7168e;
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
            int[] iArr6 = this.f7168e;
            if (length >= iArr6.length) {
                length = iArr6.length;
                int i17 = this.d * 2;
                this.d = i17;
                this.j = false;
                this.f7172i = length - 1;
                this.f7170g = Arrays.copyOf(this.f7170g, i17);
                this.f7168e = Arrays.copyOf(this.f7168e, this.d);
                this.f7169f = Arrays.copyOf(this.f7169f, this.d);
            }
            this.f7168e[length] = gVar.f7198b;
            this.f7170g[length] = f2;
            if (i11 != -1) {
                int[] iArr7 = this.f7169f;
                iArr7[length] = iArr7[i11];
                iArr7[i11] = length;
            } else {
                this.f7169f[length] = this.f7171h;
                this.f7171h = length;
            }
            gVar.f7205k++;
            gVar.a(bVar);
            this.f7165a++;
            if (!this.j) {
                this.f7172i++;
            }
            int i18 = this.f7172i;
            int[] iArr8 = this.f7168e;
            if (i18 >= iArr8.length) {
                this.j = true;
                this.f7172i = iArr8.length - 1;
            }
        }
    }

    public final void b() {
        int i7 = this.f7171h;
        for (int i10 = 0; i7 != -1 && i10 < this.f7165a; i10++) {
            g gVar = ((g[]) this.f7167c.d)[this.f7168e[i7]];
            if (gVar != null) {
                gVar.b(this.f7166b);
            }
            i7 = this.f7169f[i7];
        }
        this.f7171h = -1;
        this.f7172i = -1;
        this.j = false;
        this.f7165a = 0;
    }

    public final float c(g gVar) {
        int i7 = this.f7171h;
        for (int i10 = 0; i7 != -1 && i10 < this.f7165a; i10++) {
            if (this.f7168e[i7] == gVar.f7198b) {
                return this.f7170g[i7];
            }
            i7 = this.f7169f[i7];
        }
        return 0.0f;
    }

    public final int d() {
        return this.f7165a;
    }

    public final g e(int i7) {
        int i10 = this.f7171h;
        for (int i11 = 0; i10 != -1 && i11 < this.f7165a; i11++) {
            if (i11 == i7) {
                return ((g[]) this.f7167c.d)[this.f7168e[i10]];
            }
            i10 = this.f7169f[i10];
        }
        return null;
    }

    public final float f(int i7) {
        int i10 = this.f7171h;
        for (int i11 = 0; i10 != -1 && i11 < this.f7165a; i11++) {
            if (i11 == i7) {
                return this.f7170g[i10];
            }
            i10 = this.f7169f[i10];
        }
        return 0.0f;
    }

    public final void g(g gVar, float f2) {
        if (f2 == 0.0f) {
            h(gVar, true);
            return;
        }
        int i7 = this.f7171h;
        b bVar = this.f7166b;
        if (i7 == -1) {
            this.f7171h = 0;
            this.f7170g[0] = f2;
            this.f7168e[0] = gVar.f7198b;
            this.f7169f[0] = -1;
            gVar.f7205k++;
            gVar.a(bVar);
            this.f7165a++;
            if (this.j) {
                return;
            }
            int i10 = this.f7172i + 1;
            this.f7172i = i10;
            int[] iArr = this.f7168e;
            if (i10 >= iArr.length) {
                this.j = true;
                this.f7172i = iArr.length - 1;
                return;
            }
            return;
        }
        int i11 = -1;
        for (int i12 = 0; i7 != -1 && i12 < this.f7165a; i12++) {
            int i13 = this.f7168e[i7];
            int i14 = gVar.f7198b;
            if (i13 == i14) {
                this.f7170g[i7] = f2;
                return;
            }
            if (i13 < i14) {
                i11 = i7;
            }
            i7 = this.f7169f[i7];
        }
        int length = this.f7172i;
        int i15 = length + 1;
        if (this.j) {
            int[] iArr2 = this.f7168e;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length = i15;
        }
        int[] iArr3 = this.f7168e;
        if (length >= iArr3.length && this.f7165a < iArr3.length) {
            int i16 = 0;
            while (true) {
                int[] iArr4 = this.f7168e;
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
        int[] iArr5 = this.f7168e;
        if (length >= iArr5.length) {
            length = iArr5.length;
            int i17 = this.d * 2;
            this.d = i17;
            this.j = false;
            this.f7172i = length - 1;
            this.f7170g = Arrays.copyOf(this.f7170g, i17);
            this.f7168e = Arrays.copyOf(this.f7168e, this.d);
            this.f7169f = Arrays.copyOf(this.f7169f, this.d);
        }
        this.f7168e[length] = gVar.f7198b;
        this.f7170g[length] = f2;
        if (i11 != -1) {
            int[] iArr6 = this.f7169f;
            iArr6[length] = iArr6[i11];
            iArr6[i11] = length;
        } else {
            this.f7169f[length] = this.f7171h;
            this.f7171h = length;
        }
        gVar.f7205k++;
        gVar.a(bVar);
        int i18 = this.f7165a + 1;
        this.f7165a = i18;
        if (!this.j) {
            this.f7172i++;
        }
        int[] iArr7 = this.f7168e;
        if (i18 >= iArr7.length) {
            this.j = true;
        }
        if (this.f7172i >= iArr7.length) {
            this.j = true;
            this.f7172i = iArr7.length - 1;
        }
    }

    public final float h(g gVar, boolean z10) {
        int i7 = this.f7171h;
        if (i7 == -1) {
            return 0.0f;
        }
        int i10 = 0;
        int i11 = -1;
        while (i7 != -1 && i10 < this.f7165a) {
            if (this.f7168e[i7] == gVar.f7198b) {
                if (i7 == this.f7171h) {
                    this.f7171h = this.f7169f[i7];
                } else {
                    int[] iArr = this.f7169f;
                    iArr[i11] = iArr[i7];
                }
                if (z10) {
                    gVar.b(this.f7166b);
                }
                gVar.f7205k--;
                this.f7165a--;
                this.f7168e[i7] = -1;
                if (this.j) {
                    this.f7172i = i7;
                }
                return this.f7170g[i7];
            }
            i10++;
            i11 = i7;
            i7 = this.f7169f[i7];
        }
        return 0.0f;
    }

    public final String toString() {
        int i7 = this.f7171h;
        String string = "";
        for (int i10 = 0; i7 != -1 && i10 < this.f7165a; i10++) {
            StringBuilder sbA = f.a(a0.c.n(string, " -> "));
            sbA.append(this.f7170g[i7]);
            sbA.append(" : ");
            StringBuilder sbA2 = f.a(sbA.toString());
            sbA2.append(((g[]) this.f7167c.d)[this.f7168e[i7]]);
            string = sbA2.toString();
            i7 = this.f7169f[i7];
        }
        return string;
    }
}
