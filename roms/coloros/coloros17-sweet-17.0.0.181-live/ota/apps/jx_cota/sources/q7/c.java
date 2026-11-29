package q7;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import com.oplus.anim.k;
import java.util.ArrayList;
import java.util.List;
import l7.p;

/* JADX INFO: loaded from: classes.dex */
public final class c extends b {
    public l7.c C;
    public final ArrayList D;
    public final RectF E;
    public final RectF F;
    public final Paint G;
    public boolean H;

    public c(com.oplus.anim.i iVar, e eVar, List list, com.oplus.anim.a aVar) {
        b bVar;
        b cVar;
        String str;
        super(iVar, eVar);
        this.D = new ArrayList();
        this.E = new RectF();
        this.F = new RectF();
        this.G = new Paint();
        this.H = true;
        o7.b bVar2 = eVar.f8464s;
        if (bVar2 != null) {
            l7.c cVarA = bVar2.a();
            this.C = cVarA;
            d(cVarA);
            this.C.a(this);
        } else {
            this.C = null;
        }
        l.e eVar2 = new l.e(aVar.f5139i.size());
        int size = list.size() - 1;
        b bVar3 = null;
        while (true) {
            if (size < 0) {
                for (int i7 = 0; i7 < eVar2.f(); i7++) {
                    b bVar4 = (b) eVar2.c(eVar2.d(i7), null);
                    if (bVar4 != null && (bVar = (b) eVar2.c(bVar4.f8437p.f8452f, null)) != null) {
                        bVar4.f8441t = bVar;
                    }
                }
                return;
            }
            e eVar3 = (e) list.get(size);
            int iC = n.f.c(eVar3.f8451e);
            if (iC == 0) {
                cVar = new c(iVar, eVar3, (List) aVar.f5134c.get(eVar3.f8453g), aVar);
            } else if (iC == 1) {
                cVar = new d(iVar, eVar3, 1);
            } else if (iC == 2) {
                cVar = new d(iVar, eVar3, 0);
            } else if (iC == 3) {
                cVar = new f(iVar, eVar3);
            } else if (iC == 4) {
                cVar = new g(iVar, eVar3, this, aVar);
            } else if (iC != 5) {
                switch (eVar3.f8451e) {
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
                u7.c.b("Unknown layer type ".concat(str));
                cVar = null;
            } else {
                cVar = new i(iVar, eVar3);
            }
            if (cVar != null) {
                eVar2.e(cVar, cVar.f8437p.d);
                if (bVar3 != null) {
                    bVar3.f8440s = cVar;
                    bVar3 = null;
                } else {
                    this.D.add(0, cVar);
                    int iC2 = n.f.c(eVar3.f8466u);
                    if (iC2 == 1 || iC2 == 2) {
                        bVar3 = cVar;
                    }
                }
            }
            size--;
        }
    }

    @Override // q7.b, k7.e
    public final void a(RectF rectF, Matrix matrix, boolean z10) {
        super.a(rectF, matrix, z10);
        ArrayList arrayList = this.D;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            RectF rectF2 = this.E;
            rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
            ((b) arrayList.get(size)).a(rectF2, this.f8435n, true);
            rectF.union(rectF2);
        }
    }

    @Override // q7.b, n7.g
    public final void h(ColorFilter colorFilter, q8.b bVar) {
        super.h(colorFilter, bVar);
        if (colorFilter == k.f5208z) {
            p pVar = new p(bVar, null);
            this.C = pVar;
            pVar.a(this);
            d(this.C);
        }
    }

    @Override // q7.b
    public final void k(Canvas canvas, Matrix matrix, int i7) {
        RectF rectF = this.F;
        e eVar = this.f8437p;
        rectF.set(0.0f, 0.0f, eVar.f8460o, eVar.f8461p);
        matrix.mapRect(rectF);
        boolean z10 = this.f8436o.f5177s;
        ArrayList arrayList = this.D;
        boolean z11 = z10 && arrayList.size() > 1 && i7 != 255;
        if (z11) {
            Paint paint = this.G;
            paint.setAlpha(i7);
            u7.f.g(canvas, rectF, paint);
        } else {
            canvas.save();
        }
        if (z11) {
            i7 = 255;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((this.H || !"__container".equals(eVar.f8450c)) && !rectF.isEmpty()) ? canvas.clipRect(rectF) : true) {
                ((b) arrayList.get(size)).e(canvas, matrix, i7);
            }
        }
        canvas.restore();
        pa.d.e();
    }

    @Override // q7.b
    public final void q(n7.f fVar, int i7, ArrayList arrayList, n7.f fVar2) {
        int i10 = 0;
        while (true) {
            ArrayList arrayList2 = this.D;
            if (i10 >= arrayList2.size()) {
                return;
            }
            ((b) arrayList2.get(i10)).g(fVar, i7, arrayList, fVar2);
            i10++;
        }
    }

    @Override // q7.b
    public final void r(boolean z10) {
        super.r(z10);
        ArrayList arrayList = this.D;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            ((b) obj).r(z10);
        }
    }

    @Override // q7.b
    public final void s(float f2) {
        super.s(f2);
        l7.c cVar = this.C;
        e eVar = this.f8437p;
        if (cVar != null) {
            com.oplus.anim.a aVar = this.f8436o.f5161a;
            f2 = ((((Float) cVar.f()).floatValue() * eVar.f8449b.f5142m) - eVar.f8449b.f5140k) / ((aVar.f5141l - aVar.f5140k) + 0.01f);
        }
        if (this.C == null) {
            com.oplus.anim.a aVar2 = eVar.f8449b;
            f2 -= eVar.f8459n / (aVar2.f5141l - aVar2.f5140k);
        }
        if (eVar.f8458m != 0.0f && !"__container".equals(eVar.f8450c)) {
            f2 /= eVar.f8458m;
        }
        ArrayList arrayList = this.D;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((b) arrayList.get(size)).s(f2);
        }
    }
}
