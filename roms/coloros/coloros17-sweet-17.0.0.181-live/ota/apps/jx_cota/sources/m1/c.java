package m1;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import com.airbnb.lottie.a0;
import com.airbnb.lottie.x;
import h1.r;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c extends b {
    public h1.d C;
    public final ArrayList D;
    public final RectF E;
    public final RectF F;
    public final Paint G;
    public float H;
    public boolean I;

    public c(x xVar, e eVar, List list, com.airbnb.lottie.j jVar) {
        b bVar;
        b cVar;
        String str;
        super(xVar, eVar);
        this.D = new ArrayList();
        this.E = new RectF();
        this.F = new RectF();
        this.G = new Paint();
        this.I = true;
        k1.b bVar2 = eVar.f7135s;
        if (bVar2 != null) {
            h1.d dVarA = bVar2.a();
            this.C = dVarA;
            d(dVarA);
            this.C.a(this);
        } else {
            this.C = null;
        }
        l.e eVar2 = new l.e(jVar.j.size());
        int size = list.size() - 1;
        b bVar3 = null;
        while (true) {
            if (size < 0) {
                for (int i7 = 0; i7 < eVar2.f(); i7++) {
                    b bVar4 = (b) eVar2.c(eVar2.d(i7), null);
                    if (bVar4 != null && (bVar = (b) eVar2.c(bVar4.f7108p.f7123f, null)) != null) {
                        bVar4.f7112t = bVar;
                    }
                }
                return;
            }
            e eVar3 = (e) list.get(size);
            int iC = n.f.c(eVar3.f7122e);
            if (iC == 0) {
                cVar = new c(xVar, eVar3, (List) jVar.f2816c.get(eVar3.f7124g), jVar);
            } else if (iC == 1) {
                cVar = new h(xVar, eVar3);
            } else if (iC == 2) {
                cVar = new d(xVar, eVar3);
            } else if (iC == 3) {
                cVar = new f(xVar, eVar3);
            } else if (iC == 4) {
                cVar = new g(xVar, eVar3, this, jVar);
            } else if (iC != 5) {
                switch (eVar3.f7122e) {
                    case 1:
                        str = "PRE_COMP";
                        break;
                    case 2:
                        str = "SOLID";
                        break;
                    case 3:
                        str = "IMAGE";
                        break;
                    case 4:
                        str = "NULL";
                        break;
                    case 5:
                        str = "SHAPE";
                        break;
                    case 6:
                        str = "TEXT";
                        break;
                    case 7:
                        str = "UNKNOWN";
                        break;
                    default:
                        str = "null";
                        break;
                }
                q1.b.b("Unknown layer type ".concat(str));
                cVar = null;
            } else {
                cVar = new j(xVar, eVar3);
            }
            if (cVar != null) {
                eVar2.e(cVar, cVar.f7108p.d);
                if (bVar3 != null) {
                    bVar3.f7111s = cVar;
                    bVar3 = null;
                } else {
                    this.D.add(0, cVar);
                    int iC2 = n.f.c(eVar3.f7137u);
                    if (iC2 == 1 || iC2 == 2) {
                        bVar3 = cVar;
                    }
                }
            }
            size--;
        }
    }

    @Override // m1.b, g1.f
    public final void a(RectF rectF, Matrix matrix, boolean z10) {
        super.a(rectF, matrix, z10);
        ArrayList arrayList = this.D;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            RectF rectF2 = this.E;
            rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
            ((b) arrayList.get(size)).a(rectF2, this.f7106n, true);
            rectF.union(rectF2);
        }
    }

    @Override // m1.b, j1.f
    public final void g(ColorFilter colorFilter, q8.b bVar) {
        super.g(colorFilter, bVar);
        if (colorFilter == a0.f2785z) {
            r rVar = new r(bVar, null);
            this.C = rVar;
            rVar.a(this);
            d(this.C);
        }
    }

    @Override // m1.b
    public final void j(Canvas canvas, Matrix matrix, int i7) {
        RectF rectF = this.F;
        e eVar = this.f7108p;
        rectF.set(0.0f, 0.0f, eVar.f7131o, eVar.f7132p);
        matrix.mapRect(rectF);
        boolean z10 = this.f7107o.f2877s;
        ArrayList arrayList = this.D;
        boolean z11 = z10 && arrayList.size() > 1 && i7 != 255;
        if (z11) {
            Paint paint = this.G;
            paint.setAlpha(i7);
            na.b bVar = q1.g.f8410a;
            canvas.saveLayer(rectF, paint);
        } else {
            canvas.save();
        }
        if (z11) {
            i7 = 255;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((this.I || !"__container".equals(eVar.f7121c)) && !rectF.isEmpty()) ? canvas.clipRect(rectF) : true) {
                ((b) arrayList.get(size)).e(canvas, matrix, i7);
            }
        }
        canvas.restore();
    }

    @Override // m1.b
    public final void p(j1.e eVar, int i7, ArrayList arrayList, j1.e eVar2) {
        int i10 = 0;
        while (true) {
            ArrayList arrayList2 = this.D;
            if (i10 >= arrayList2.size()) {
                return;
            }
            ((b) arrayList2.get(i10)).h(eVar, i7, arrayList, eVar2);
            i10++;
        }
    }

    @Override // m1.b
    public final void q(boolean z10) {
        super.q(z10);
        ArrayList arrayList = this.D;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            ((b) obj).q(z10);
        }
    }

    @Override // m1.b
    public final void r(float f2) {
        this.H = f2;
        super.r(f2);
        h1.d dVar = this.C;
        e eVar = this.f7108p;
        if (dVar != null) {
            com.airbnb.lottie.j jVar = this.f7107o.f2861a;
            f2 = ((((Float) dVar.e()).floatValue() * eVar.f7120b.f2825n) - eVar.f7120b.f2823l) / ((jVar.f2824m - jVar.f2823l) + 0.01f);
        }
        if (this.C == null) {
            com.airbnb.lottie.j jVar2 = eVar.f7120b;
            f2 -= eVar.f7130n / (jVar2.f2824m - jVar2.f2823l);
        }
        if (eVar.f7129m != 0.0f && !"__container".equals(eVar.f7121c)) {
            f2 /= eVar.f7129m;
        }
        ArrayList arrayList = this.D;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((b) arrayList.get(size)).r(f2);
        }
    }
}
