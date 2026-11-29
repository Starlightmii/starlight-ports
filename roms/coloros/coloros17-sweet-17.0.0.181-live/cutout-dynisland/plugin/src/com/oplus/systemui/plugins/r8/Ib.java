package com.oplus.systemui.plugins.r8;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import com.airbnb.lottie.model.content.GradientType;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class Ib implements InterfaceC0201g9, R2, Wd {
    public final String a;
    public final boolean b;
    public final X2 c;
    public final C0179ff d = new C0179ff();
    public final C0179ff e = new C0179ff();
    public final Path f;
    public final C0123de g;
    public final RectF h;
    public final ArrayList i;
    public final GradientType j;
    public final Fb k;
    public final O6 l;
    public final Fb m;
    public final Fb n;
    public C0719yp o;
    public C0719yp p;
    public final com.airbnb.lottie.b q;
    public final int r;
    public V2 s;
    public float t;
    public final C0424o9 u;

    public Ib(com.airbnb.lottie.b bVar, C0346lf c0346lf, X2 x2, Hb hb) {
        Path path = new Path();
        this.f = path;
        this.g = new C0123de(1, 0);
        this.h = new RectF();
        this.i = new ArrayList();
        this.t = 0.0f;
        this.c = x2;
        this.a = hb.g;
        this.b = hb.h;
        this.q = bVar;
        this.j = hb.a;
        path.setFillType(hb.b);
        this.r = (int) (c0346lf.b() / 32.0f);
        V2 v2A = hb.c.a();
        this.k = (Fb) v2A;
        v2A.a(this);
        x2.e(v2A);
        V2 v2A2 = hb.d.a();
        this.l = (O6) v2A2;
        v2A2.a(this);
        x2.e(v2A2);
        V2 v2A3 = hb.e.a();
        this.m = (Fb) v2A3;
        v2A3.a(this);
        x2.e(v2A3);
        V2 v2A4 = hb.f.a();
        this.n = (Fb) v2A4;
        v2A4.a(this);
        x2.e(v2A4);
        if (x2.k() != null) {
            V2 v2A5 = ((F0) x2.k().c).a();
            this.s = v2A5;
            v2A5.a(this);
            x2.e(this.s);
        }
        if (x2.l() != null) {
            this.u = new C0424o9(this, x2, x2.l());
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0201g9
    public final void a(RectF rectF, Matrix matrix, boolean z) {
        Path path = this.f;
        path.reset();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.i;
            if (i >= arrayList.size()) {
                path.computeBounds(rectF, false);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                return;
            } else {
                path.addPath(((InterfaceC0099ci) arrayList.get(i)).h(), matrix);
                i++;
            }
        }
    }

    @Override // com.oplus.systemui.plugins.r8.R2
    public final void b() {
        this.q.invalidateSelf();
    }

    @Override // com.oplus.systemui.plugins.r8.I7
    public final void c(List list, List list2) {
        for (int i = 0; i < list2.size(); i++) {
            I7 i7 = (I7) list2.get(i);
            if (i7 instanceof InterfaceC0099ci) {
                this.i.add((InterfaceC0099ci) i7);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.systemui.plugins.r8.Vd
    public final void d(ColorFilter colorFilter, C0667x1 c0667x1) {
        PointF pointF = Ef.a;
        if (colorFilter == 4) {
            this.l.j(c0667x1);
            return;
        }
        ColorFilter colorFilter2 = Ef.F;
        X2 x2 = this.c;
        if (colorFilter == colorFilter2) {
            C0719yp c0719yp = this.o;
            if (c0719yp != null) {
                x2.o(c0719yp);
            }
            C0719yp c0719yp2 = new C0719yp(c0667x1, null);
            this.o = c0719yp2;
            c0719yp2.a(this);
            x2.e(this.o);
            return;
        }
        if (colorFilter == Ef.G) {
            C0719yp c0719yp3 = this.p;
            if (c0719yp3 != null) {
                x2.o(c0719yp3);
            }
            this.d.a();
            this.e.a();
            C0719yp c0719yp4 = new C0719yp(c0667x1, null);
            this.p = c0719yp4;
            c0719yp4.a(this);
            x2.e(this.p);
            return;
        }
        if (colorFilter == Ef.e) {
            V2 v2 = this.s;
            if (v2 != null) {
                v2.j(c0667x1);
                return;
            }
            C0719yp c0719yp5 = new C0719yp(c0667x1, null);
            this.s = c0719yp5;
            c0719yp5.a(this);
            x2.e(this.s);
            return;
        }
        C0424o9 c0424o9 = this.u;
        if (colorFilter == 5 && c0424o9 != null) {
            c0424o9.b.j(c0667x1);
            return;
        }
        if (colorFilter == Ef.B && c0424o9 != null) {
            c0424o9.c(c0667x1);
            return;
        }
        if (colorFilter == Ef.C && c0424o9 != null) {
            c0424o9.d.j(c0667x1);
            return;
        }
        if (colorFilter == Ef.D && c0424o9 != null) {
            c0424o9.e.j(c0667x1);
        } else {
            if (colorFilter != Ef.E || c0424o9 == null) {
                return;
            }
            c0424o9.f.j(c0667x1);
        }
    }

    public final int[] e(int[] iArr) {
        C0719yp c0719yp = this.p;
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

    @Override // com.oplus.systemui.plugins.r8.Vd
    public final void f(Ud ud, int i, ArrayList arrayList, Ud ud2) {
        Fg.f(ud, i, arrayList, ud2, this);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0201g9
    public final void g(Canvas canvas, Matrix matrix, int i) {
        Shader shader;
        Shader radialGradient;
        if (this.b) {
            return;
        }
        Path path = this.f;
        path.reset();
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.i;
            if (i2 >= arrayList.size()) {
                break;
            }
            path.addPath(((InterfaceC0099ci) arrayList.get(i2)).h(), matrix);
            i2++;
        }
        path.computeBounds(this.h, false);
        GradientType gradientType = GradientType.b;
        GradientType gradientType2 = this.j;
        Fb fb = this.k;
        Fb fb2 = this.n;
        Fb fb3 = this.m;
        if (gradientType2 == gradientType) {
            long jI = i();
            C0179ff c0179ff = this.d;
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
            C0179ff c0179ff2 = this.e;
            shader = (RadialGradient) c0179ff2.b(jI2);
            if (shader == null) {
                PointF pointF3 = (PointF) fb3.e();
                PointF pointF4 = (PointF) fb2.e();
                Eb eb2 = (Eb) fb.e();
                int[] iArrE = e(eb2.b);
                float f = pointF3.x;
                float f2 = pointF3.y;
                float fHypot = (float) Math.hypot(pointF4.x - f, pointF4.y - f2);
                if (fHypot <= 0.0f) {
                    fHypot = 0.001f;
                }
                radialGradient = new RadialGradient(f, f2, fHypot, iArrE, eb2.a, Shader.TileMode.CLAMP);
                c0179ff2.e(jI2, radialGradient);
                shader = radialGradient;
            }
        }
        shader.setLocalMatrix(matrix);
        C0123de c0123de = this.g;
        c0123de.setShader(shader);
        C0719yp c0719yp = this.o;
        if (c0719yp != null) {
            c0123de.setColorFilter((ColorFilter) c0719yp.e());
        }
        V2 v2 = this.s;
        if (v2 != null) {
            float fFloatValue = ((Float) v2.e()).floatValue();
            if (fFloatValue == 0.0f) {
                c0123de.setMaskFilter(null);
            } else if (fFloatValue != this.t) {
                c0123de.setMaskFilter(new BlurMaskFilter(fFloatValue, BlurMaskFilter.Blur.NORMAL));
            }
            this.t = fFloatValue;
        }
        C0424o9 c0424o9 = this.u;
        if (c0424o9 != null) {
            c0424o9.a(c0123de);
        }
        int iIntValue = (int) ((((i / 255.0f) * ((Integer) this.l.e()).intValue()) / 100.0f) * 255.0f);
        PointF pointF5 = Fg.a;
        c0123de.setAlpha(Math.max(0, Math.min(255, iIntValue)));
        canvas.drawPath(path, c0123de);
    }

    @Override // com.oplus.systemui.plugins.r8.I7
    public final String getName() {
        return this.a;
    }

    public final int i() {
        float f = this.m.d;
        float f2 = this.r;
        int iRound = Math.round(f * f2);
        int iRound2 = Math.round(this.n.d * f2);
        int iRound3 = Math.round(this.k.d * f2);
        int i = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i = i * 31 * iRound2;
        }
        return iRound3 != 0 ? i * 31 * iRound3 : i;
    }
}
