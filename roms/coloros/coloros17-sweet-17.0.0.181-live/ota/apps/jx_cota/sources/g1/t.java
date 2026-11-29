package g1;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import com.airbnb.lottie.a0;
import com.airbnb.lottie.x;

/* JADX INFO: loaded from: classes.dex */
public final class t extends b {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final m1.b f5975r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final String f5976s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f5977t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final h1.e f5978u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public h1.r f5979v;

    /* JADX WARN: Illegal instructions before constructor call */
    public t(x xVar, m1.b bVar, l1.o oVar) {
        int iC = n.f.c(oVar.f6939g);
        Paint.Cap cap = iC != 0 ? iC != 1 ? Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        int iC2 = n.f.c(oVar.f6940h);
        super(xVar, bVar, cap, iC2 != 0 ? iC2 != 1 ? iC2 != 2 ? null : Paint.Join.BEVEL : Paint.Join.ROUND : Paint.Join.MITER, oVar.f6941i, oVar.f6937e, oVar.f6938f, oVar.f6936c, oVar.f6935b);
        this.f5975r = bVar;
        this.f5976s = oVar.f6934a;
        this.f5977t = oVar.j;
        h1.d dVarA = oVar.d.a();
        this.f5978u = (h1.e) dVarA;
        dVarA.a(this);
        bVar.d(dVarA);
    }

    @Override // g1.b, g1.f
    public final void e(Canvas canvas, Matrix matrix, int i7) {
        if (this.f5977t) {
            return;
        }
        h1.e eVar = this.f5978u;
        int iK = eVar.k(eVar.f6125c.d(), eVar.c());
        f1.a aVar = this.f5865i;
        aVar.setColor(iK);
        h1.r rVar = this.f5979v;
        if (rVar != null) {
            aVar.setColorFilter((ColorFilter) rVar.e());
        }
        super.e(canvas, matrix, i7);
    }

    @Override // g1.b, j1.f
    public final void g(ColorFilter colorFilter, q8.b bVar) {
        super.g(colorFilter, bVar);
        PointF pointF = a0.f2762a;
        h1.e eVar = this.f5978u;
        if (colorFilter == 2) {
            eVar.j(bVar);
            return;
        }
        if (colorFilter == a0.F) {
            h1.r rVar = this.f5979v;
            m1.b bVar2 = this.f5975r;
            if (rVar != null) {
                bVar2.o(rVar);
            }
            h1.r rVar2 = new h1.r(bVar, null);
            this.f5979v = rVar2;
            rVar2.a(this);
            bVar2.d(eVar);
        }
    }

    @Override // g1.d
    public final String getName() {
        return this.f5976s;
    }
}
