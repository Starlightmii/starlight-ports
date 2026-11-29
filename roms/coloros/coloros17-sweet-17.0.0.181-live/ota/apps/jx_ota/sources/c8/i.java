package c8;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import com.oplus.anim.model.content.GradientType;

/* JADX INFO: loaded from: classes.dex */
public final class i extends b {
    public final d8.j A;
    public d8.r B;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final String f2823r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f2824s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final k.e f2825t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final k.e f2826u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final RectF f2827v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final GradientType f2828w;
    public final int x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final d8.j f2829y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final d8.j f2830z;

    public i(com.oplus.anim.i iVar, i8.c cVar, h8.e eVar) {
        super(iVar, cVar, eVar.f9524h.toPaintCap(), eVar.f9525i.toPaintJoin(), eVar.f9526j, eVar.d, eVar.f9523g, eVar.f9527k, eVar.f9528l);
        this.f2825t = new k.e();
        this.f2826u = new k.e();
        this.f2827v = new RectF();
        this.f2823r = eVar.f9519a;
        this.f2828w = eVar.f9520b;
        this.f2824s = eVar.f9529m;
        this.x = (int) (iVar.f7265a.b() / 32.0f);
        d8.e eVarC = eVar.c.c();
        this.f2829y = (d8.j) eVarC;
        eVarC.a(this);
        cVar.d(eVarC);
        d8.e eVarC2 = eVar.f9521e.c();
        this.f2830z = (d8.j) eVarC2;
        eVarC2.a(this);
        cVar.d(eVarC2);
        d8.e eVarC3 = eVar.f9522f.c();
        this.A = (d8.j) eVarC3;
        eVarC3.a(this);
        cVar.d(eVarC3);
    }

    public final int[] d(int[] iArr) {
        d8.r rVar = this.B;
        if (rVar != null) {
            Integer[] numArr = (Integer[]) rVar.f();
            int i9 = 0;
            if (iArr.length == numArr.length) {
                while (i9 < iArr.length) {
                    iArr[i9] = numArr[i9].intValue();
                    i9++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i9 < numArr.length) {
                    iArr[i9] = numArr[i9].intValue();
                    i9++;
                }
            }
        }
        return iArr;
    }

    @Override // c8.b, c8.e
    public final void e(Canvas canvas, Matrix matrix, int i9) {
        Shader linearGradient;
        if (this.f2824s) {
            return;
        }
        a(this.f2827v, matrix, false);
        GradientType gradientType = GradientType.LINEAR;
        GradientType gradientType2 = this.f2828w;
        d8.j jVar = this.f2829y;
        d8.j jVar2 = this.A;
        d8.j jVar3 = this.f2830z;
        if (gradientType2 == gradientType) {
            long jI = i();
            k.e eVar = this.f2825t;
            linearGradient = (LinearGradient) eVar.d(null, jI);
            if (linearGradient == null) {
                PointF pointF = (PointF) jVar3.f();
                PointF pointF2 = (PointF) jVar2.f();
                h8.c cVar = (h8.c) jVar.f();
                linearGradient = new LinearGradient(pointF.x, pointF.y, pointF2.x, pointF2.y, d(cVar.f9512b), cVar.f9511a, Shader.TileMode.CLAMP);
                eVar.e(linearGradient, jI);
            }
        } else {
            long jI2 = i();
            k.e eVar2 = this.f2826u;
            linearGradient = (RadialGradient) eVar2.d(null, jI2);
            if (linearGradient == null) {
                PointF pointF3 = (PointF) jVar3.f();
                PointF pointF4 = (PointF) jVar2.f();
                h8.c cVar2 = (h8.c) jVar.f();
                int[] iArrD = d(cVar2.f9512b);
                float f3 = pointF3.x;
                float f10 = pointF3.y;
                RadialGradient radialGradient = new RadialGradient(f3, f10, (float) Math.hypot(pointF4.x - f3, pointF4.y - f10), iArrD, cVar2.f9511a, Shader.TileMode.CLAMP);
                eVar2.e(radialGradient, jI2);
                linearGradient = radialGradient;
            }
        }
        linearGradient.setLocalMatrix(matrix);
        this.f2769i.setShader(linearGradient);
        super.e(canvas, matrix, i9);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c8.b, f8.g
    public final void g(ColorFilter colorFilter, com.oplus.drs.core.rt.c cVar) {
        super.g(colorFilter, cVar);
        if (colorFilter == com.oplus.anim.k.G) {
            d8.r rVar = this.B;
            i8.c cVar2 = this.f2766f;
            if (rVar != null) {
                cVar2.p(rVar);
            }
            d8.r rVar2 = new d8.r(cVar, null);
            this.B = rVar2;
            rVar2.a(this);
            cVar2.d(this.B);
        }
    }

    @Override // c8.c
    public final String getName() {
        return this.f2823r;
    }

    public final int i() {
        float f3 = this.f2830z.d;
        float f10 = this.x;
        int iRound = Math.round(f3 * f10);
        int iRound2 = Math.round(this.A.d * f10);
        int iRound3 = Math.round(this.f2829y.d * f10);
        int i9 = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i9 = i9 * 31 * iRound2;
        }
        return iRound3 != 0 ? i9 * 31 * iRound3 : i9;
    }
}
