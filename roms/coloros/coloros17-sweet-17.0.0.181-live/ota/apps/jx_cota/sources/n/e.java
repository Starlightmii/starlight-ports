package n;

import java.util.Arrays;
import org.apache.commons.lang3.StringUtils;
import r8.y;

/* JADX INFO: loaded from: classes.dex */
public final class e extends b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public g[] f7192f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public g[] f7193g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f7194h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public y f7195i;

    @Override // n.b
    public final g d(boolean[] zArr) {
        int i7 = -1;
        for (int i10 = 0; i10 < this.f7194h; i10++) {
            g[] gVarArr = this.f7192f;
            g gVar = gVarArr[i10];
            if (!zArr[gVar.f7198b]) {
                y yVar = this.f7195i;
                yVar.f8691b = gVar;
                int i11 = 8;
                if (i7 != -1) {
                    g gVar2 = gVarArr[i7];
                    while (i11 >= 0) {
                        float f2 = gVar2.f7203h[i11];
                        float f10 = ((g) yVar.f8691b).f7203h[i11];
                        if (f10 != f2) {
                            if (f10 >= f2) {
                                break;
                            }
                            i7 = i10;
                            break;
                            break;
                        }
                        i11--;
                    }
                } else {
                    while (i11 >= 0) {
                        float f11 = ((g) yVar.f8691b).f7203h[i11];
                        if (f11 > 0.0f) {
                            break;
                        }
                        if (f11 < 0.0f) {
                            i7 = i10;
                            break;
                        }
                        i11--;
                    }
                }
            }
        }
        if (i7 == -1) {
            return null;
        }
        return this.f7192f[i7];
    }

    @Override // n.b
    public final boolean e() {
        return this.f7194h == 0;
    }

    @Override // n.b
    public final void i(c cVar, b bVar, boolean z10) {
        g gVar = bVar.f7173a;
        if (gVar == null) {
            return;
        }
        a aVar = bVar.d;
        int iD = aVar.d();
        for (int i7 = 0; i7 < iD; i7++) {
            g gVarE = aVar.e(i7);
            float f2 = aVar.f(i7);
            y yVar = this.f7195i;
            yVar.f8691b = gVarE;
            boolean z11 = gVarE.f7197a;
            float[] fArr = gVar.f7203h;
            if (z11) {
                boolean z12 = true;
                for (int i10 = 0; i10 < 9; i10++) {
                    float[] fArr2 = ((g) yVar.f8691b).f7203h;
                    float f10 = (fArr[i10] * f2) + fArr2[i10];
                    fArr2[i10] = f10;
                    if (Math.abs(f10) < 1.0E-4f) {
                        ((g) yVar.f8691b).f7203h[i10] = 0.0f;
                    } else {
                        z12 = false;
                    }
                }
                if (z12) {
                    ((e) yVar.f8692c).k((g) yVar.f8691b);
                }
            } else {
                for (int i11 = 0; i11 < 9; i11++) {
                    float f11 = fArr[i11];
                    if (f11 != 0.0f) {
                        float f12 = f11 * f2;
                        if (Math.abs(f12) < 1.0E-4f) {
                            f12 = 0.0f;
                        }
                        ((g) yVar.f8691b).f7203h[i11] = f12;
                    } else {
                        ((g) yVar.f8691b).f7203h[i11] = 0.0f;
                    }
                }
                j(gVarE);
            }
            this.f7174b = (bVar.f7174b * f2) + this.f7174b;
        }
        k(gVar);
    }

    public final void j(g gVar) {
        int i7;
        int i10 = this.f7194h + 1;
        g[] gVarArr = this.f7192f;
        if (i10 > gVarArr.length) {
            g[] gVarArr2 = (g[]) Arrays.copyOf(gVarArr, gVarArr.length * 2);
            this.f7192f = gVarArr2;
            this.f7193g = (g[]) Arrays.copyOf(gVarArr2, gVarArr2.length * 2);
        }
        g[] gVarArr3 = this.f7192f;
        int i11 = this.f7194h;
        gVarArr3[i11] = gVar;
        int i12 = i11 + 1;
        this.f7194h = i12;
        if (i12 > 1 && gVarArr3[i11].f7198b > gVar.f7198b) {
            int i13 = 0;
            while (true) {
                i7 = this.f7194h;
                if (i13 >= i7) {
                    break;
                }
                this.f7193g[i13] = this.f7192f[i13];
                i13++;
            }
            Arrays.sort(this.f7193g, 0, i7, new androidx.viewpager2.widget.a(4));
            for (int i14 = 0; i14 < this.f7194h; i14++) {
                this.f7192f[i14] = this.f7193g[i14];
            }
        }
        gVar.f7197a = true;
        gVar.a(this);
    }

    public final void k(g gVar) {
        int i7 = 0;
        while (i7 < this.f7194h) {
            if (this.f7192f[i7] == gVar) {
                while (true) {
                    int i10 = this.f7194h;
                    if (i7 >= i10 - 1) {
                        this.f7194h = i10 - 1;
                        gVar.f7197a = false;
                        return;
                    } else {
                        g[] gVarArr = this.f7192f;
                        int i11 = i7 + 1;
                        gVarArr[i7] = gVarArr[i11];
                        i7 = i11;
                    }
                }
            } else {
                i7++;
            }
        }
    }

    @Override // n.b
    public final String toString() {
        String str = " goal -> (" + this.f7174b + ") : ";
        for (int i7 = 0; i7 < this.f7194h; i7++) {
            g gVar = this.f7192f[i7];
            y yVar = this.f7195i;
            yVar.f8691b = gVar;
            str = str + yVar + StringUtils.SPACE;
        }
        return str;
    }
}
