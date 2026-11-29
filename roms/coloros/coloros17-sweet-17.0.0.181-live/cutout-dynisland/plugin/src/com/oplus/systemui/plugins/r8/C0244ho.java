package com.oplus.systemui.plugins.r8;

import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.PointF;
import java.util.Collections;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.ho, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0244ho {
    public final Matrix a = new Matrix();
    public final Matrix b;
    public final Matrix c;
    public final Matrix d;
    public final float[] e;
    public V2 f;
    public V2 g;
    public V2 h;
    public V2 i;
    public V2 j;
    public Ma k;
    public Ma l;
    public V2 m;
    public V2 n;
    public final boolean o;

    public C0244ho(K0 k0) {
        G0 g0 = k0.a;
        this.f = g0 == null ? null : g0.a();
        M0 m0 = k0.b;
        this.g = m0 == null ? null : m0.a();
        E0 e0 = k0.c;
        this.h = e0 == null ? null : e0.a();
        F0 f0 = k0.d;
        this.i = f0 == null ? null : f0.a();
        F0 f1 = k0.f;
        Ma ma = f1 == null ? null : (Ma) f1.a();
        this.k = ma;
        this.o = k0.j;
        if (ma != null) {
            this.b = new Matrix();
            this.c = new Matrix();
            this.d = new Matrix();
            this.e = new float[9];
        } else {
            this.b = null;
            this.c = null;
            this.d = null;
            this.e = null;
        }
        F0 f2 = k0.g;
        this.l = f2 == null ? null : (Ma) f2.a();
        E0 e1 = k0.e;
        if (e1 != null) {
            this.j = e1.a();
        }
        F0 f3 = k0.h;
        if (f3 != null) {
            this.m = f3.a();
        } else {
            this.m = null;
        }
        F0 f4 = k0.i;
        if (f4 != null) {
            this.n = f4.a();
        } else {
            this.n = null;
        }
    }

    public final void a(X2 x2) {
        x2.e(this.j);
        x2.e(this.m);
        x2.e(this.n);
        x2.e(this.f);
        x2.e(this.g);
        x2.e(this.h);
        x2.e(this.i);
        x2.e(this.k);
        x2.e(this.l);
    }

    public final void b(R2 r2) {
        V2 v2 = this.j;
        if (v2 != null) {
            v2.a(r2);
        }
        V2 v3 = this.m;
        if (v3 != null) {
            v3.a(r2);
        }
        V2 v4 = this.n;
        if (v4 != null) {
            v4.a(r2);
        }
        V2 v5 = this.f;
        if (v5 != null) {
            v5.a(r2);
        }
        V2 v6 = this.g;
        if (v6 != null) {
            v6.a(r2);
        }
        V2 v7 = this.h;
        if (v7 != null) {
            v7.a(r2);
        }
        V2 v8 = this.i;
        if (v8 != null) {
            v8.a(r2);
        }
        Ma ma = this.k;
        if (ma != null) {
            ma.a(r2);
        }
        Ma ma2 = this.l;
        if (ma2 != null) {
            ma2.a(r2);
        }
    }

    public final boolean c(ColorFilter colorFilter, C0667x1 c0667x1) {
        if (colorFilter == Ef.a) {
            V2 v2 = this.f;
            if (v2 == null) {
                this.f = new C0719yp(c0667x1, new PointF());
                return true;
            }
            v2.j(c0667x1);
            return true;
        }
        if (colorFilter == Ef.b) {
            V2 v3 = this.g;
            if (v3 == null) {
                this.g = new C0719yp(c0667x1, new PointF());
                return true;
            }
            v3.j(c0667x1);
            return true;
        }
        if (colorFilter == Ef.c) {
            V2 v4 = this.g;
            if (v4 instanceof C0297jm) {
                C0297jm c0297jm = (C0297jm) v4;
                C0667x1 c0667x2 = c0297jm.m;
                c0297jm.m = c0667x1;
                return true;
            }
        }
        if (colorFilter == Ef.d) {
            V2 v5 = this.g;
            if (v5 instanceof C0297jm) {
                C0297jm c0297jm2 = (C0297jm) v5;
                C0667x1 c0667x3 = c0297jm2.n;
                c0297jm2.n = c0667x1;
                return true;
            }
        }
        if (colorFilter == Ef.j) {
            V2 v6 = this.h;
            if (v6 == null) {
                this.h = new C0719yp(c0667x1, new C0407nk());
                return true;
            }
            v6.j(c0667x1);
            return true;
        }
        if (colorFilter == Ef.k) {
            V2 v7 = this.i;
            if (v7 == null) {
                this.i = new C0719yp(c0667x1, Float.valueOf(0.0f));
                return true;
            }
            v7.j(c0667x1);
            return true;
        }
        if (colorFilter == 3) {
            V2 v8 = this.j;
            if (v8 == null) {
                this.j = new C0719yp(c0667x1, 100);
                return true;
            }
            v8.j(c0667x1);
            return true;
        }
        if (colorFilter == Ef.x) {
            V2 v9 = this.m;
            if (v9 == null) {
                this.m = new C0719yp(c0667x1, Float.valueOf(100.0f));
                return true;
            }
            v9.j(c0667x1);
            return true;
        }
        if (colorFilter == Ef.y) {
            V2 v10 = this.n;
            if (v10 == null) {
                this.n = new C0719yp(c0667x1, Float.valueOf(100.0f));
                return true;
            }
            v10.j(c0667x1);
            return true;
        }
        if (colorFilter == Ef.l) {
            if (this.k == null) {
                this.k = new Ma(Collections.singletonList(new Xd(Float.valueOf(0.0f))));
            }
            this.k.j(c0667x1);
            return true;
        }
        if (colorFilter != Ef.m) {
            return false;
        }
        if (this.l == null) {
            this.l = new Ma(Collections.singletonList(new Xd(Float.valueOf(0.0f))));
        }
        this.l.j(c0667x1);
        return true;
    }

    public final void d() {
        for (int i = 0; i < 9; i++) {
            this.e[i] = 0.0f;
        }
    }

    public final Matrix e() {
        PointF pointF;
        C0407nk c0407nk;
        PointF pointF2;
        Matrix matrix = this.a;
        matrix.reset();
        V2 v2 = this.g;
        if (v2 != null && (pointF2 = (PointF) v2.e()) != null) {
            float f = pointF2.x;
            if (f != 0.0f || pointF2.y != 0.0f) {
                matrix.preTranslate(f, pointF2.y);
            }
        }
        if (!this.o) {
            V2 v3 = this.i;
            if (v3 != null) {
                float fFloatValue = v3 instanceof C0719yp ? ((Float) v3.e()).floatValue() : ((Ma) v3).k();
                if (fFloatValue != 0.0f) {
                    matrix.preRotate(fFloatValue);
                }
            }
        } else if (v2 != null) {
            float f2 = v2.d;
            PointF pointF3 = (PointF) v2.e();
            float f3 = pointF3.x;
            float f4 = pointF3.y;
            v2.i(1.0E-4f + f2);
            PointF pointF4 = (PointF) v2.e();
            v2.i(f2);
            matrix.preRotate((float) Math.toDegrees(Math.atan2(pointF4.y - f4, pointF4.x - f3)));
        }
        Ma ma = this.k;
        if (ma != null) {
            Ma ma2 = this.l;
            float fCos = ma2 == null ? 0.0f : (float) Math.cos(Math.toRadians((-ma2.k()) + 90.0f));
            Ma ma3 = this.l;
            float fSin = ma3 == null ? 1.0f : (float) Math.sin(Math.toRadians((-ma3.k()) + 90.0f));
            float fTan = (float) Math.tan(Math.toRadians(ma.k()));
            d();
            float[] fArr = this.e;
            fArr[0] = fCos;
            fArr[1] = fSin;
            float f5 = -fSin;
            fArr[3] = f5;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            Matrix matrix2 = this.b;
            matrix2.setValues(fArr);
            d();
            fArr[0] = 1.0f;
            fArr[3] = fTan;
            fArr[4] = 1.0f;
            fArr[8] = 1.0f;
            Matrix matrix3 = this.c;
            matrix3.setValues(fArr);
            d();
            fArr[0] = fCos;
            fArr[1] = f5;
            fArr[3] = fSin;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            Matrix matrix4 = this.d;
            matrix4.setValues(fArr);
            matrix3.preConcat(matrix2);
            matrix4.preConcat(matrix3);
            matrix.preConcat(matrix4);
        }
        V2 v4 = this.h;
        if (v4 != null && (c0407nk = (C0407nk) v4.e()) != null) {
            float f6 = c0407nk.a;
            if (f6 != 1.0f || c0407nk.b != 1.0f) {
                matrix.preScale(f6, c0407nk.b);
            }
        }
        V2 v5 = this.f;
        if (v5 != null && (pointF = (PointF) v5.e()) != null) {
            float f7 = pointF.x;
            if (f7 != 0.0f || pointF.y != 0.0f) {
                matrix.preTranslate(-f7, -pointF.y);
            }
        }
        return matrix;
    }

    public final Matrix f(float f) {
        V2 v2 = this.g;
        PointF pointF = v2 == null ? null : (PointF) v2.e();
        V2 v3 = this.h;
        C0407nk c0407nk = v3 == null ? null : (C0407nk) v3.e();
        Matrix matrix = this.a;
        matrix.reset();
        if (pointF != null) {
            matrix.preTranslate(pointF.x * f, pointF.y * f);
        }
        if (c0407nk != null) {
            double d = f;
            matrix.preScale((float) Math.pow(c0407nk.a, d), (float) Math.pow(c0407nk.b, d));
        }
        V2 v4 = this.i;
        if (v4 != null) {
            float fFloatValue = ((Float) v4.e()).floatValue();
            V2 v5 = this.f;
            PointF pointF2 = v5 != null ? (PointF) v5.e() : null;
            matrix.preRotate(fFloatValue * f, pointF2 == null ? 0.0f : pointF2.x, pointF2 != null ? pointF2.y : 0.0f);
        }
        return matrix;
    }
}
