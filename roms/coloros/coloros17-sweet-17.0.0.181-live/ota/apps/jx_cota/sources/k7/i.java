package k7;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;

/* JADX INFO: loaded from: classes.dex */
public final class i extends b {
    public final l7.h A;
    public l7.p B;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final String f6669r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f6670s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final l.e f6671t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final l.e f6672u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final RectF f6673v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f6674w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f6675x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final l7.h f6676y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final l7.h f6677z;

    /* JADX WARN: Illegal instructions before constructor call */
    public i(com.oplus.anim.i iVar, q7.b bVar, p7.e eVar) {
        int iC = n.f.c(eVar.f8237h);
        Paint.Cap cap = iC != 0 ? iC != 1 ? Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        int iC2 = n.f.c(eVar.f8238i);
        super(iVar, bVar, cap, iC2 != 0 ? iC2 != 1 ? iC2 != 2 ? null : Paint.Join.BEVEL : Paint.Join.ROUND : Paint.Join.MITER, eVar.j, eVar.d, eVar.f8236g, eVar.f8239k, eVar.f8240l);
        this.f6671t = new l.e();
        this.f6672u = new l.e();
        this.f6673v = new RectF();
        this.f6669r = eVar.f8231a;
        this.f6674w = eVar.f8232b;
        this.f6670s = eVar.f8241m;
        this.f6675x = (int) (iVar.f5161a.b() / 32.0f);
        l7.c cVarA = eVar.f8233c.a();
        this.f6676y = (l7.h) cVarA;
        cVarA.a(this);
        bVar.d(cVarA);
        l7.c cVarA2 = eVar.f8234e.a();
        this.f6677z = (l7.h) cVarA2;
        cVarA2.a(this);
        bVar.d(cVarA2);
        l7.c cVarA3 = eVar.f8235f.a();
        this.A = (l7.h) cVarA3;
        cVarA3.a(this);
        bVar.d(cVarA3);
    }

    public final int[] d(int[] iArr) {
        l7.p pVar = this.B;
        if (pVar != null) {
            Integer[] numArr = (Integer[]) pVar.f();
            int i7 = 0;
            if (iArr.length == numArr.length) {
                while (i7 < iArr.length) {
                    iArr[i7] = numArr[i7].intValue();
                    i7++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i7 < numArr.length) {
                    iArr[i7] = numArr[i7].intValue();
                    i7++;
                }
            }
        }
        return iArr;
    }

    @Override // k7.b, k7.e
    public final void e(Canvas canvas, Matrix matrix, int i7) {
        Shader shader;
        Shader radialGradient;
        if (this.f6670s) {
            return;
        }
        a(this.f6673v, matrix, false);
        int i10 = this.f6674w;
        l7.h hVar = this.f6676y;
        l7.h hVar2 = this.A;
        l7.h hVar3 = this.f6677z;
        if (i10 == 1) {
            long jI = i();
            l.e eVar = this.f6671t;
            shader = (LinearGradient) eVar.c(jI, null);
            if (shader == null) {
                PointF pointF = (PointF) hVar3.f();
                PointF pointF2 = (PointF) hVar2.f();
                p7.c cVar = (p7.c) hVar.f();
                radialGradient = new LinearGradient(pointF.x, pointF.y, pointF2.x, pointF2.y, d(cVar.f8223b), cVar.f8222a, Shader.TileMode.CLAMP);
                eVar.e(radialGradient, jI);
                shader = radialGradient;
            }
        } else {
            long jI2 = i();
            l.e eVar2 = this.f6672u;
            shader = (RadialGradient) eVar2.c(jI2, null);
            if (shader == null) {
                PointF pointF3 = (PointF) hVar3.f();
                PointF pointF4 = (PointF) hVar2.f();
                p7.c cVar2 = (p7.c) hVar.f();
                int[] iArrD = d(cVar2.f8223b);
                float f2 = pointF3.x;
                float f10 = pointF3.y;
                radialGradient = new RadialGradient(f2, f10, (float) Math.hypot(pointF4.x - f2, pointF4.y - f10), iArrD, cVar2.f8222a, Shader.TileMode.CLAMP);
                eVar2.e(radialGradient, jI2);
                shader = radialGradient;
            }
        }
        shader.setLocalMatrix(matrix);
        this.f6615i.setShader(shader);
        super.e(canvas, matrix, i7);
    }

    @Override // k7.c
    public final String getName() {
        return this.f6669r;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // k7.b, n7.g
    public final void h(ColorFilter colorFilter, q8.b bVar) {
        super.h(colorFilter, bVar);
        if (colorFilter == com.oplus.anim.k.G) {
            l7.p pVar = this.B;
            q7.b bVar2 = this.f6612f;
            if (pVar != null) {
                bVar2.p(pVar);
            }
            l7.p pVar2 = new l7.p(bVar, null);
            this.B = pVar2;
            pVar2.a(this);
            bVar2.d(this.B);
        }
    }

    public final int i() {
        float f2 = this.f6677z.d;
        float f10 = this.f6675x;
        int iRound = Math.round(f2 * f10);
        int iRound2 = Math.round(this.A.d * f10);
        int iRound3 = Math.round(this.f6676y.d * f10);
        int i7 = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i7 = i7 * 31 * iRound2;
        }
        return iRound3 != 0 ? i7 * 31 * iRound3 : i7;
    }
}
