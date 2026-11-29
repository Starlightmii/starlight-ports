package n;

import java.util.ArrayList;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes.dex */
public class b {
    public final a d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f7173a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f7174b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f7175c = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f7176e = false;

    public b(t8.a aVar) {
        this.d = new a(this, aVar);
    }

    public final void a(c cVar, int i7) {
        this.d.g(cVar.j(i7), 1.0f);
        this.d.g(cVar.j(i7), -1.0f);
    }

    public final void b(g gVar, g gVar2, g gVar3, int i7) {
        boolean z10 = false;
        if (i7 != 0) {
            if (i7 < 0) {
                i7 *= -1;
                z10 = true;
            }
            this.f7174b = i7;
        }
        if (z10) {
            this.d.g(gVar, 1.0f);
            this.d.g(gVar2, -1.0f);
            this.d.g(gVar3, -1.0f);
        } else {
            this.d.g(gVar, -1.0f);
            this.d.g(gVar2, 1.0f);
            this.d.g(gVar3, 1.0f);
        }
    }

    public final void c(g gVar, g gVar2, g gVar3, int i7) {
        boolean z10 = false;
        if (i7 != 0) {
            if (i7 < 0) {
                i7 *= -1;
                z10 = true;
            }
            this.f7174b = i7;
        }
        if (z10) {
            this.d.g(gVar, 1.0f);
            this.d.g(gVar2, -1.0f);
            this.d.g(gVar3, 1.0f);
        } else {
            this.d.g(gVar, -1.0f);
            this.d.g(gVar2, 1.0f);
            this.d.g(gVar3, -1.0f);
        }
    }

    public g d(boolean[] zArr) {
        return f(zArr, null);
    }

    public boolean e() {
        return this.f7173a == null && this.f7174b == 0.0f && this.d.d() == 0;
    }

    public final g f(boolean[] zArr, g gVar) {
        int i7;
        int iD = this.d.d();
        g gVar2 = null;
        float f2 = 0.0f;
        for (int i10 = 0; i10 < iD; i10++) {
            float f10 = this.d.f(i10);
            if (f10 < 0.0f) {
                g gVarE = this.d.e(i10);
                if ((zArr == null || !zArr[gVarE.f7198b]) && gVarE != gVar && (((i7 = gVarE.f7206l) == 3 || i7 == 4) && f10 < f2)) {
                    f2 = f10;
                    gVar2 = gVarE;
                }
            }
        }
        return gVar2;
    }

    public final void g(g gVar) {
        g gVar2 = this.f7173a;
        if (gVar2 != null) {
            this.d.g(gVar2, -1.0f);
            this.f7173a.f7199c = -1;
            this.f7173a = null;
        }
        float fH = this.d.h(gVar, true) * (-1.0f);
        this.f7173a = gVar;
        if (fH == 1.0f) {
            return;
        }
        this.f7174b /= fH;
        a aVar = this.d;
        int i7 = aVar.f7171h;
        for (int i10 = 0; i7 != -1 && i10 < aVar.f7165a; i10++) {
            float[] fArr = aVar.f7170g;
            fArr[i7] = fArr[i7] / fH;
            i7 = aVar.f7169f[i7];
        }
    }

    public final void h(c cVar, g gVar, boolean z10) {
        if (gVar == null || !gVar.f7201f) {
            return;
        }
        float fC = this.d.c(gVar);
        this.f7174b = (gVar.f7200e * fC) + this.f7174b;
        this.d.h(gVar, z10);
        if (z10) {
            gVar.b(this);
        }
        if (this.d.d() == 0) {
            this.f7176e = true;
            cVar.f7179a = true;
        }
    }

    public void i(c cVar, b bVar, boolean z10) {
        a aVar = this.d;
        aVar.getClass();
        float fC = aVar.c(bVar.f7173a);
        aVar.h(bVar.f7173a, z10);
        a aVar2 = bVar.d;
        int iD = aVar2.d();
        for (int i7 = 0; i7 < iD; i7++) {
            g gVarE = aVar2.e(i7);
            aVar.a(gVarE, aVar2.c(gVarE) * fC, z10);
        }
        this.f7174b = (bVar.f7174b * fC) + this.f7174b;
        if (z10) {
            bVar.f7173a.b(this);
        }
        if (this.f7173a == null || this.d.d() != 0) {
            return;
        }
        this.f7176e = true;
        cVar.f7179a = true;
    }

    public String toString() {
        boolean z10;
        String strN = a0.c.n(this.f7173a == null ? "0" : "" + this.f7173a, " = ");
        if (this.f7174b != 0.0f) {
            StringBuilder sbA = f.a(strN);
            sbA.append(this.f7174b);
            strN = sbA.toString();
            z10 = true;
        } else {
            z10 = false;
        }
        int iD = this.d.d();
        for (int i7 = 0; i7 < iD; i7++) {
            g gVarE = this.d.e(i7);
            if (gVarE != null) {
                float f2 = this.d.f(i7);
                if (f2 != 0.0f) {
                    String string = gVarE.toString();
                    if (z10) {
                        if (f2 > 0.0f) {
                            strN = a0.c.n(strN, " + ");
                        } else {
                            strN = a0.c.n(strN, " - ");
                            f2 *= -1.0f;
                        }
                    } else if (f2 < 0.0f) {
                        strN = a0.c.n(strN, "- ");
                        f2 *= -1.0f;
                    }
                    strN = f2 == 1.0f ? a0.c.n(strN, string) : strN + f2 + StringUtils.SPACE + string;
                    z10 = true;
                }
            }
        }
        return !z10 ? a0.c.n(strN, "0.0") : strN;
    }
}
