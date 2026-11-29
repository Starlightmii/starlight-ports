package h1;

import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.PointF;
import com.airbnb.lottie.a0;
import java.util.Collections;
import r8.n0;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matrix f6159a = new Matrix();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Matrix f6160b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix f6161c;
    public final Matrix d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float[] f6162e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d f6163f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public d f6164g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public d f6165h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public d f6166i;
    public d j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public h f6167k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public h f6168l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public d f6169m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public d f6170n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f6171o;

    public q(k1.d dVar) {
        n0 n0Var = dVar.f6480a;
        this.f6163f = n0Var == null ? null : n0Var.a();
        k1.e eVar = dVar.f6481b;
        this.f6164g = eVar == null ? null : eVar.a();
        k1.a aVar = dVar.f6482c;
        this.f6165h = aVar == null ? null : aVar.a();
        k1.b bVar = dVar.d;
        this.f6166i = bVar == null ? null : bVar.a();
        k1.b bVar2 = dVar.f6484f;
        h hVar = bVar2 == null ? null : (h) bVar2.a();
        this.f6167k = hVar;
        this.f6171o = dVar.j;
        if (hVar != null) {
            this.f6160b = new Matrix();
            this.f6161c = new Matrix();
            this.d = new Matrix();
            this.f6162e = new float[9];
        } else {
            this.f6160b = null;
            this.f6161c = null;
            this.d = null;
            this.f6162e = null;
        }
        k1.b bVar3 = dVar.f6485g;
        this.f6168l = bVar3 == null ? null : (h) bVar3.a();
        k1.a aVar2 = dVar.f6483e;
        if (aVar2 != null) {
            this.j = aVar2.a();
        }
        k1.b bVar4 = dVar.f6486h;
        if (bVar4 != null) {
            this.f6169m = bVar4.a();
        } else {
            this.f6169m = null;
        }
        k1.b bVar5 = dVar.f6487i;
        if (bVar5 != null) {
            this.f6170n = bVar5.a();
        } else {
            this.f6170n = null;
        }
    }

    public final void a(m1.b bVar) {
        bVar.d(this.j);
        bVar.d(this.f6169m);
        bVar.d(this.f6170n);
        bVar.d(this.f6163f);
        bVar.d(this.f6164g);
        bVar.d(this.f6165h);
        bVar.d(this.f6166i);
        bVar.d(this.f6167k);
        bVar.d(this.f6168l);
    }

    public final void b(a aVar) {
        d dVar = this.j;
        if (dVar != null) {
            dVar.a(aVar);
        }
        d dVar2 = this.f6169m;
        if (dVar2 != null) {
            dVar2.a(aVar);
        }
        d dVar3 = this.f6170n;
        if (dVar3 != null) {
            dVar3.a(aVar);
        }
        d dVar4 = this.f6163f;
        if (dVar4 != null) {
            dVar4.a(aVar);
        }
        d dVar5 = this.f6164g;
        if (dVar5 != null) {
            dVar5.a(aVar);
        }
        d dVar6 = this.f6165h;
        if (dVar6 != null) {
            dVar6.a(aVar);
        }
        d dVar7 = this.f6166i;
        if (dVar7 != null) {
            dVar7.a(aVar);
        }
        h hVar = this.f6167k;
        if (hVar != null) {
            hVar.a(aVar);
        }
        h hVar2 = this.f6168l;
        if (hVar2 != null) {
            hVar2.a(aVar);
        }
    }

    public final boolean c(ColorFilter colorFilter, q8.b bVar) {
        if (colorFilter == a0.f2762a) {
            d dVar = this.f6163f;
            if (dVar == null) {
                this.f6163f = new r(bVar, new PointF());
                return true;
            }
            dVar.j(bVar);
            return true;
        }
        if (colorFilter == a0.f2763b) {
            d dVar2 = this.f6164g;
            if (dVar2 == null) {
                this.f6164g = new r(bVar, new PointF());
                return true;
            }
            dVar2.j(bVar);
            return true;
        }
        if (colorFilter == a0.f2764c) {
            d dVar3 = this.f6164g;
            if (dVar3 instanceof o) {
                o oVar = (o) dVar3;
                q8.b bVar2 = oVar.f6154m;
                oVar.f6154m = bVar;
                return true;
            }
        }
        if (colorFilter == a0.d) {
            d dVar4 = this.f6164g;
            if (dVar4 instanceof o) {
                o oVar2 = (o) dVar4;
                q8.b bVar3 = oVar2.f6155n;
                oVar2.f6155n = bVar;
                return true;
            }
        }
        if (colorFilter == a0.j) {
            d dVar5 = this.f6165h;
            if (dVar5 == null) {
                this.f6165h = new r(bVar, new r1.c());
                return true;
            }
            dVar5.j(bVar);
            return true;
        }
        if (colorFilter == a0.f2770k) {
            d dVar6 = this.f6166i;
            if (dVar6 == null) {
                this.f6166i = new r(bVar, Float.valueOf(0.0f));
                return true;
            }
            dVar6.j(bVar);
            return true;
        }
        if (colorFilter == 3) {
            d dVar7 = this.j;
            if (dVar7 == null) {
                this.j = new r(bVar, 100);
                return true;
            }
            dVar7.j(bVar);
            return true;
        }
        if (colorFilter == a0.f2783x) {
            d dVar8 = this.f6169m;
            if (dVar8 == null) {
                this.f6169m = new r(bVar, Float.valueOf(100.0f));
                return true;
            }
            dVar8.j(bVar);
            return true;
        }
        if (colorFilter == a0.f2784y) {
            d dVar9 = this.f6170n;
            if (dVar9 == null) {
                this.f6170n = new r(bVar, Float.valueOf(100.0f));
                return true;
            }
            dVar9.j(bVar);
            return true;
        }
        if (colorFilter == a0.f2771l) {
            if (this.f6167k == null) {
                this.f6167k = new h(Collections.singletonList(new r1.a(Float.valueOf(0.0f))));
            }
            this.f6167k.j(bVar);
            return true;
        }
        if (colorFilter != a0.f2772m) {
            return false;
        }
        if (this.f6168l == null) {
            this.f6168l = new h(Collections.singletonList(new r1.a(Float.valueOf(0.0f))));
        }
        this.f6168l.j(bVar);
        return true;
    }

    public final void d() {
        for (int i7 = 0; i7 < 9; i7++) {
            this.f6162e[i7] = 0.0f;
        }
    }

    public final Matrix e() {
        PointF pointF;
        r1.c cVar;
        PointF pointF2;
        Matrix matrix = this.f6159a;
        matrix.reset();
        d dVar = this.f6164g;
        if (dVar != null && (pointF2 = (PointF) dVar.e()) != null) {
            float f2 = pointF2.x;
            if (f2 != 0.0f || pointF2.y != 0.0f) {
                matrix.preTranslate(f2, pointF2.y);
            }
        }
        if (!this.f6171o) {
            d dVar2 = this.f6166i;
            if (dVar2 != null) {
                float fFloatValue = dVar2 instanceof r ? ((Float) dVar2.e()).floatValue() : ((h) dVar2).k();
                if (fFloatValue != 0.0f) {
                    matrix.preRotate(fFloatValue);
                }
            }
        } else if (dVar != null) {
            float f10 = dVar.d;
            PointF pointF3 = (PointF) dVar.e();
            float f11 = pointF3.x;
            float f12 = pointF3.y;
            dVar.i(1.0E-4f + f10);
            PointF pointF4 = (PointF) dVar.e();
            dVar.i(f10);
            matrix.preRotate((float) Math.toDegrees(Math.atan2(pointF4.y - f12, pointF4.x - f11)));
        }
        h hVar = this.f6167k;
        if (hVar != null) {
            h hVar2 = this.f6168l;
            float fCos = hVar2 == null ? 0.0f : (float) Math.cos(Math.toRadians((-hVar2.k()) + 90.0f));
            h hVar3 = this.f6168l;
            float fSin = hVar3 == null ? 1.0f : (float) Math.sin(Math.toRadians((-hVar3.k()) + 90.0f));
            float fTan = (float) Math.tan(Math.toRadians(hVar.k()));
            d();
            float[] fArr = this.f6162e;
            fArr[0] = fCos;
            fArr[1] = fSin;
            float f13 = -fSin;
            fArr[3] = f13;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            Matrix matrix2 = this.f6160b;
            matrix2.setValues(fArr);
            d();
            fArr[0] = 1.0f;
            fArr[3] = fTan;
            fArr[4] = 1.0f;
            fArr[8] = 1.0f;
            Matrix matrix3 = this.f6161c;
            matrix3.setValues(fArr);
            d();
            fArr[0] = fCos;
            fArr[1] = f13;
            fArr[3] = fSin;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            Matrix matrix4 = this.d;
            matrix4.setValues(fArr);
            matrix3.preConcat(matrix2);
            matrix4.preConcat(matrix3);
            matrix.preConcat(matrix4);
        }
        d dVar3 = this.f6165h;
        if (dVar3 != null && (cVar = (r1.c) dVar3.e()) != null) {
            float f14 = cVar.f8497a;
            if (f14 != 1.0f || cVar.f8498b != 1.0f) {
                matrix.preScale(f14, cVar.f8498b);
            }
        }
        d dVar4 = this.f6163f;
        if (dVar4 != null && (pointF = (PointF) dVar4.e()) != null) {
            float f15 = pointF.x;
            if (f15 != 0.0f || pointF.y != 0.0f) {
                matrix.preTranslate(-f15, -pointF.y);
            }
        }
        return matrix;
    }

    public final Matrix f(float f2) {
        d dVar = this.f6164g;
        PointF pointF = dVar == null ? null : (PointF) dVar.e();
        d dVar2 = this.f6165h;
        r1.c cVar = dVar2 == null ? null : (r1.c) dVar2.e();
        Matrix matrix = this.f6159a;
        matrix.reset();
        if (pointF != null) {
            matrix.preTranslate(pointF.x * f2, pointF.y * f2);
        }
        if (cVar != null) {
            double d = f2;
            matrix.preScale((float) Math.pow(cVar.f8497a, d), (float) Math.pow(cVar.f8498b, d));
        }
        d dVar3 = this.f6166i;
        if (dVar3 != null) {
            float fFloatValue = ((Float) dVar3.e()).floatValue();
            d dVar4 = this.f6163f;
            PointF pointF2 = dVar4 != null ? (PointF) dVar4.e() : null;
            matrix.preRotate(fFloatValue * f2, pointF2 == null ? 0.0f : pointF2.x, pointF2 != null ? pointF2.y : 0.0f);
        }
        return matrix;
    }
}
