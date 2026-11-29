package g1;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import com.airbnb.lottie.a0;
import com.airbnb.lottie.x;

/* JADX INFO: loaded from: classes.dex */
public final class j extends b {
    public final h1.i A;
    public h1.r B;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final String f5920r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f5921s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final l.e f5922t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final l.e f5923u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final RectF f5924v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f5925w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f5926x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final h1.i f5927y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final h1.i f5928z;

    /* JADX WARN: Illegal instructions before constructor call */
    public j(x xVar, m1.b bVar, l1.e eVar) {
        int iC = n.f.c(eVar.f6895h);
        Paint.Cap cap = iC != 0 ? iC != 1 ? Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        int iC2 = n.f.c(eVar.f6896i);
        super(xVar, bVar, cap, iC2 != 0 ? iC2 != 1 ? iC2 != 2 ? null : Paint.Join.BEVEL : Paint.Join.ROUND : Paint.Join.MITER, eVar.j, eVar.d, eVar.f6894g, eVar.f6897k, eVar.f6898l);
        this.f5922t = new l.e();
        this.f5923u = new l.e();
        this.f5924v = new RectF();
        this.f5920r = eVar.f6889a;
        this.f5925w = eVar.f6890b;
        this.f5921s = eVar.f6899m;
        this.f5926x = (int) (xVar.f2861a.b() / 32.0f);
        h1.d dVarA = eVar.f6891c.a();
        this.f5927y = (h1.i) dVarA;
        dVarA.a(this);
        bVar.d(dVarA);
        h1.d dVarA2 = eVar.f6892e.a();
        this.f5928z = (h1.i) dVarA2;
        dVarA2.a(this);
        bVar.d(dVarA2);
        h1.d dVarA3 = eVar.f6893f.a();
        this.A = (h1.i) dVarA3;
        dVarA3.a(this);
        bVar.d(dVarA3);
    }

    public final int[] d(int[] iArr) {
        h1.r rVar = this.B;
        if (rVar != null) {
            Integer[] numArr = (Integer[]) rVar.e();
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

    @Override // g1.b, g1.f
    public final void e(Canvas canvas, Matrix matrix, int i7) {
        Shader shader;
        Shader radialGradient;
        if (this.f5921s) {
            return;
        }
        a(this.f5924v, matrix, false);
        int i10 = this.f5925w;
        h1.i iVar = this.f5927y;
        h1.i iVar2 = this.A;
        h1.i iVar3 = this.f5928z;
        if (i10 == 1) {
            long jI = i();
            l.e eVar = this.f5922t;
            shader = (LinearGradient) eVar.c(jI, null);
            if (shader == null) {
                PointF pointF = (PointF) iVar3.e();
                PointF pointF2 = (PointF) iVar2.e();
                l1.c cVar = (l1.c) iVar.e();
                radialGradient = new LinearGradient(pointF.x, pointF.y, pointF2.x, pointF2.y, d(cVar.f6881b), cVar.f6880a, Shader.TileMode.CLAMP);
                eVar.e(radialGradient, jI);
                shader = radialGradient;
            }
        } else {
            long jI2 = i();
            l.e eVar2 = this.f5923u;
            shader = (RadialGradient) eVar2.c(jI2, null);
            if (shader == null) {
                PointF pointF3 = (PointF) iVar3.e();
                PointF pointF4 = (PointF) iVar2.e();
                l1.c cVar2 = (l1.c) iVar.e();
                int[] iArrD = d(cVar2.f6881b);
                float f2 = pointF3.x;
                float f10 = pointF3.y;
                radialGradient = new RadialGradient(f2, f10, (float) Math.hypot(pointF4.x - f2, pointF4.y - f10), iArrD, cVar2.f6880a, Shader.TileMode.CLAMP);
                eVar2.e(radialGradient, jI2);
                shader = radialGradient;
            }
        }
        shader.setLocalMatrix(matrix);
        this.f5865i.setShader(shader);
        super.e(canvas, matrix, i7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // g1.b, j1.f
    public final void g(ColorFilter colorFilter, q8.b bVar) {
        super.g(colorFilter, bVar);
        if (colorFilter == a0.G) {
            h1.r rVar = this.B;
            m1.b bVar2 = this.f5862f;
            if (rVar != null) {
                bVar2.o(rVar);
            }
            h1.r rVar2 = new h1.r(bVar, null);
            this.B = rVar2;
            rVar2.a(this);
            bVar2.d(this.B);
        }
    }

    @Override // g1.d
    public final String getName() {
        return this.f5920r;
    }

    public final int i() {
        float f2 = this.f5928z.d;
        float f10 = this.f5926x;
        int iRound = Math.round(f2 * f10);
        int iRound2 = Math.round(this.A.d * f10);
        int iRound3 = Math.round(this.f5927y.d * f10);
        int i7 = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i7 = i7 * 31 * iRound2;
        }
        return iRound3 != 0 ? i7 * 31 * iRound3 : i7;
    }
}
