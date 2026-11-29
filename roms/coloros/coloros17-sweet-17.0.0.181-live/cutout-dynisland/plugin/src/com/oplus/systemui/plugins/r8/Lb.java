package com.oplus.systemui.plugins.r8;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import com.airbnb.lottie.model.content.GradientType;

/* JADX INFO: loaded from: classes2.dex */
public final class Lb extends AbstractC0028a3 {
    public final Fb A;
    public C0719yp B;
    public final String r;
    public final boolean s;
    public final C0179ff t;
    public final C0179ff u;
    public final RectF v;
    public final GradientType w;
    public final int x;
    public final Fb y;
    public final Fb z;

    /* JADX WARN: Illegal instructions before constructor call */
    public Lb(com.airbnb.lottie.b bVar, X2 x2, Kb kb) {
        int iOrdinal = kb.h.ordinal();
        Paint.Cap cap = iOrdinal != 0 ? iOrdinal != 1 ? Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        int iOrdinal2 = kb.i.ordinal();
        super(bVar, x2, cap, iOrdinal2 != 0 ? iOrdinal2 != 1 ? iOrdinal2 != 2 ? null : Paint.Join.BEVEL : Paint.Join.ROUND : Paint.Join.MITER, kb.j, kb.d, kb.g, kb.k, kb.l);
        this.t = new C0179ff();
        this.u = new C0179ff();
        this.v = new RectF();
        this.r = kb.a;
        this.w = kb.b;
        this.s = kb.m;
        this.x = (int) (bVar.b.b() / 32.0f);
        V2 v2A = kb.c.a();
        this.y = (Fb) v2A;
        v2A.a(this);
        x2.e(v2A);
        V2 v2A2 = kb.e.a();
        this.z = (Fb) v2A2;
        v2A2.a(this);
        x2.e(v2A2);
        V2 v2A3 = kb.f.a();
        this.A = (Fb) v2A3;
        v2A3.a(this);
        x2.e(v2A3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.systemui.plugins.r8.AbstractC0028a3, com.oplus.systemui.plugins.r8.Vd
    public final void d(ColorFilter colorFilter, C0667x1 c0667x1) {
        super.d(colorFilter, c0667x1);
        if (colorFilter == Ef.G) {
            C0719yp c0719yp = this.B;
            X2 x2 = this.f;
            if (c0719yp != null) {
                x2.o(c0719yp);
            }
            C0719yp c0719yp2 = new C0719yp(c0667x1, null);
            this.B = c0719yp2;
            c0719yp2.a(this);
            x2.e(this.B);
        }
    }

    public final int[] e(int[] iArr) {
        C0719yp c0719yp = this.B;
        if (c0719yp != null) {
            Integer[] numArr = (Integer[]) c0719yp.e();
            int i = 0;
            if (iArr.length == numArr.length) {
                while (i < iArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i < numArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            }
        }
        return iArr;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0028a3, com.oplus.systemui.plugins.r8.InterfaceC0201g9
    public final void g(Canvas canvas, Matrix matrix, int i) {
        Shader shader;
        Shader radialGradient;
        if (this.s) {
            return;
        }
        a(this.v, matrix, false);
        GradientType gradientType = GradientType.b;
        GradientType gradientType2 = this.w;
        Fb fb = this.y;
        Fb fb2 = this.A;
        Fb fb3 = this.z;
        if (gradientType2 == gradientType) {
            long jI = i();
            C0179ff c0179ff = this.t;
            shader = (LinearGradient) c0179ff.b(jI);
            if (shader == null) {
                PointF pointF = (PointF) fb3.e();
                PointF pointF2 = (PointF) fb2.e();
                Eb eb = (Eb) fb.e();
                radialGradient = new LinearGradient(pointF.x, pointF.y, pointF2.x, pointF2.y, e(eb.b), eb.a, Shader.TileMode.CLAMP);
                c0179ff.e(jI, radialGradient);
                shader = radialGradient;
            }
        } else {
            long jI2 = i();
            C0179ff c0179ff2 = this.u;
            shader = (RadialGradient) c0179ff2.b(jI2);
            if (shader == null) {
                PointF pointF3 = (PointF) fb3.e();
                PointF pointF4 = (PointF) fb2.e();
                Eb eb2 = (Eb) fb.e();
                int[] iArrE = e(eb2.b);
                float f = pointF3.x;
                float f2 = pointF3.y;
                radialGradient = new RadialGradient(f, f2, (float) Math.hypot(pointF4.x - f, pointF4.y - f2), iArrE, eb2.a, Shader.TileMode.CLAMP);
                c0179ff2.e(jI2, radialGradient);
                shader = radialGradient;
            }
        }
        shader.setLocalMatrix(matrix);
        this.i.setShader(shader);
        super.g(canvas, matrix, i);
    }

    @Override // com.oplus.systemui.plugins.r8.I7
    public final String getName() {
        return this.r;
    }

    public final int i() {
        float f = this.z.d;
        float f2 = this.x;
        int iRound = Math.round(f * f2);
        int iRound2 = Math.round(this.A.d * f2);
        int iRound3 = Math.round(this.y.d * f2);
        int i = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i = i * 31 * iRound2;
        }
        return iRound3 != 0 ? i * 31 * iRound3 : i;
    }
}
