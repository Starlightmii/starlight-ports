package i8;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import d8.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class e extends c {
    public d8.e C;
    public final ArrayList D;
    public final RectF E;
    public final RectF F;
    public final Paint G;
    public boolean H;

    public e(com.oplus.anim.i iVar, g gVar, List list, com.oplus.anim.a aVar) {
        c cVar;
        c iVar2;
        super(iVar, gVar);
        this.D = new ArrayList();
        this.E = new RectF();
        this.F = new RectF();
        this.G = new Paint();
        this.H = true;
        g8.b bVar = gVar.f9910s;
        if (bVar != null) {
            d8.e eVarC = bVar.c();
            this.C = eVarC;
            d(eVarC);
            this.C.a(this);
        } else {
            this.C = null;
        }
        k.e eVar = new k.e(aVar.f7243i.size());
        int size = list.size() - 1;
        c cVar2 = null;
        while (true) {
            if (size < 0) {
                for (int i9 = 0; i9 < eVar.f(); i9++) {
                    if (eVar.f10562a) {
                        eVar.c();
                    }
                    c cVar3 = (c) eVar.d(null, eVar.f10563b[i9]);
                    if (cVar3 != null && (cVar = (c) eVar.d(null, cVar3.f9883p.f9897f)) != null) {
                        cVar3.f9887t = cVar;
                    }
                }
                return;
            }
            g gVar2 = (g) list.get(size);
            switch (b.f9868a[gVar2.f9896e.ordinal()]) {
                case 1:
                    iVar2 = new i(iVar, gVar2, this, aVar);
                    break;
                case 2:
                    iVar2 = new e(iVar, gVar2, (List) aVar.c.get(gVar2.f9898g), aVar);
                    break;
                case 3:
                    iVar2 = new f(iVar, gVar2, 1);
                    break;
                case 4:
                    iVar2 = new f(iVar, gVar2, 0);
                    break;
                case 5:
                    iVar2 = new h(iVar, gVar2);
                    break;
                case 6:
                    iVar2 = new l(iVar, gVar2);
                    break;
                default:
                    l8.c.b("Unknown layer type " + gVar2.f9896e);
                    iVar2 = null;
                    break;
            }
            if (iVar2 != null) {
                eVar.e(iVar2, iVar2.f9883p.d);
                if (cVar2 != null) {
                    cVar2.f9886s = iVar2;
                    cVar2 = null;
                } else {
                    this.D.add(0, iVar2);
                    int i10 = d.f9893a[gVar2.f9912u.ordinal()];
                    if (i10 == 1 || i10 == 2) {
                        cVar2 = iVar2;
                    }
                }
            }
            size--;
        }
    }

    @Override // i8.c, c8.e
    public final void a(RectF rectF, Matrix matrix, boolean z10) {
        super.a(rectF, matrix, z10);
        ArrayList arrayList = this.D;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            RectF rectF2 = this.E;
            rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
            ((c) arrayList.get(size)).a(rectF2, this.f9881n, true);
            rectF.union(rectF2);
        }
    }

    @Override // i8.c, f8.g
    public final void g(ColorFilter colorFilter, com.oplus.drs.core.rt.c cVar) {
        super.g(colorFilter, cVar);
        if (colorFilter == com.oplus.anim.k.f7304z) {
            r rVar = new r(cVar, null);
            this.C = rVar;
            rVar.a(this);
            d(this.C);
        }
    }

    @Override // i8.c
    public final void k(Canvas canvas, Matrix matrix, int i9) {
        RectF rectF = this.F;
        g gVar = this.f9883p;
        rectF.set(0.0f, 0.0f, gVar.f9906o, gVar.f9907p);
        matrix.mapRect(rectF);
        boolean z10 = this.f9882o.f7281z;
        ArrayList arrayList = this.D;
        boolean z11 = z10 && arrayList.size() > 1 && i9 != 255;
        if (z11) {
            Paint paint = this.G;
            paint.setAlpha(i9);
            l8.f.g(canvas, rectF, paint);
        } else {
            canvas.save();
        }
        if (z11) {
            i9 = 255;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((this.H || !"__container".equals(gVar.c)) && !rectF.isEmpty()) ? canvas.clipRect(rectF) : true) {
                ((c) arrayList.get(size)).e(canvas, matrix, i9);
            }
        }
        canvas.restore();
        re.c.x();
    }

    @Override // i8.c
    public final void q(f8.f fVar, int i9, ArrayList arrayList, f8.f fVar2) {
        int i10 = 0;
        while (true) {
            ArrayList arrayList2 = this.D;
            if (i10 >= arrayList2.size()) {
                return;
            }
            ((c) arrayList2.get(i10)).h(fVar, i9, arrayList, fVar2);
            i10++;
        }
    }

    @Override // i8.c
    public final void r(boolean z10) {
        super.r(z10);
        Iterator it = this.D.iterator();
        while (it.hasNext()) {
            ((c) it.next()).r(z10);
        }
    }

    @Override // i8.c
    public final void s(float f3) {
        super.s(f3);
        d8.e eVar = this.C;
        g gVar = this.f9883p;
        if (eVar != null) {
            com.oplus.anim.a aVar = this.f9882o.f7265a;
            f3 = ((((Float) eVar.f()).floatValue() * gVar.f9895b.f7247m) - gVar.f9895b.f7245k) / ((aVar.f7246l - aVar.f7245k) + 0.01f);
        }
        if (this.C == null) {
            com.oplus.anim.a aVar2 = gVar.f9895b;
            f3 -= gVar.f9905n / (aVar2.f7246l - aVar2.f7245k);
        }
        if (gVar.f9904m != 0.0f && !"__container".equals(gVar.c)) {
            f3 /= gVar.f9904m;
        }
        ArrayList arrayList = this.D;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((c) arrayList.get(size)).s(f3);
        }
    }
}
