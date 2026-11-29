package c8;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.PointF;

/* JADX INFO: loaded from: classes.dex */
public final class u extends b {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final i8.c f2872r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final String f2873s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f2874t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final d8.f f2875u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public d8.r f2876v;

    public u(com.oplus.anim.i iVar, i8.c cVar, h8.p pVar) {
        super(iVar, cVar, pVar.f9564g.toPaintCap(), pVar.f9565h.toPaintJoin(), pVar.f9566i, pVar.f9562e, pVar.f9563f, pVar.c, pVar.f9561b);
        this.f2872r = cVar;
        this.f2873s = pVar.f9560a;
        this.f2874t = pVar.f9567j;
        d8.e eVarC = pVar.d.c();
        this.f2875u = (d8.f) eVarC;
        eVarC.a(this);
        cVar.d(eVarC);
    }

    @Override // c8.b, c8.e
    public final void e(Canvas canvas, Matrix matrix, int i9) {
        if (this.f2874t) {
            return;
        }
        d8.f fVar = this.f2875u;
        int iL = fVar.l(fVar.b(), fVar.d());
        b8.a aVar = this.f2769i;
        aVar.setColor(iL);
        d8.r rVar = this.f2876v;
        if (rVar != null) {
            aVar.setColorFilter((ColorFilter) rVar.f());
        }
        super.e(canvas, matrix, i9);
    }

    @Override // c8.b, f8.g
    public final void g(ColorFilter colorFilter, com.oplus.drs.core.rt.c cVar) {
        super.g(colorFilter, cVar);
        PointF pointF = com.oplus.anim.k.f7282a;
        d8.f fVar = this.f2875u;
        if (colorFilter == 2) {
            fVar.k(cVar);
            return;
        }
        if (colorFilter == com.oplus.anim.k.F) {
            d8.r rVar = this.f2876v;
            i8.c cVar2 = this.f2872r;
            if (rVar != null) {
                cVar2.p(rVar);
            }
            d8.r rVar2 = new d8.r(cVar, null);
            this.f2876v = rVar2;
            rVar2.a(this);
            cVar2.d(fVar);
        }
    }

    @Override // c8.c
    public final String getName() {
        return this.f2873s;
    }
}
