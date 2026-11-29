package k7;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;

/* JADX INFO: loaded from: classes.dex */
public final class s extends b {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final q7.b f6720r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final String f6721s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f6722t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final l7.d f6723u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public l7.p f6724v;

    /* JADX WARN: Illegal instructions before constructor call */
    public s(com.oplus.anim.i iVar, q7.b bVar, p7.o oVar) {
        int iC = n.f.c(oVar.f8281g);
        Paint.Cap cap = iC != 0 ? iC != 1 ? Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        int iC2 = n.f.c(oVar.f8282h);
        super(iVar, bVar, cap, iC2 != 0 ? iC2 != 1 ? iC2 != 2 ? null : Paint.Join.BEVEL : Paint.Join.ROUND : Paint.Join.MITER, oVar.f8283i, oVar.f8279e, oVar.f8280f, oVar.f8278c, oVar.f8277b);
        this.f6720r = bVar;
        this.f6721s = oVar.f8276a;
        this.f6722t = oVar.j;
        l7.c cVarA = oVar.d.a();
        this.f6723u = (l7.d) cVarA;
        cVarA.a(this);
        bVar.d(cVarA);
    }

    @Override // k7.b, k7.e
    public final void e(Canvas canvas, Matrix matrix, int i7) {
        if (this.f6722t) {
            return;
        }
        l7.d dVar = this.f6723u;
        int iL = dVar.l(dVar.b(), dVar.d());
        f1.a aVar = this.f6615i;
        aVar.setColor(iL);
        l7.p pVar = this.f6724v;
        if (pVar != null) {
            aVar.setColorFilter((ColorFilter) pVar.f());
        }
        super.e(canvas, matrix, i7);
    }

    @Override // k7.c
    public final String getName() {
        return this.f6721s;
    }

    @Override // k7.b, n7.g
    public final void h(ColorFilter colorFilter, q8.b bVar) {
        super.h(colorFilter, bVar);
        PointF pointF = com.oplus.anim.k.f5185a;
        l7.d dVar = this.f6723u;
        if (colorFilter == 2) {
            dVar.k(bVar);
            return;
        }
        if (colorFilter == com.oplus.anim.k.F) {
            l7.p pVar = this.f6724v;
            q7.b bVar2 = this.f6720r;
            if (pVar != null) {
                bVar2.p(pVar);
            }
            l7.p pVar2 = new l7.p(bVar, null);
            this.f6724v = pVar2;
            pVar2.a(this);
            bVar2.d(dVar);
        }
    }
}
