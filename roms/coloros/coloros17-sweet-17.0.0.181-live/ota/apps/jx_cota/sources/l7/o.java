package l7;

import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.PointF;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matrix f7038a = new Matrix();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Matrix f7039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix f7040c;
    public final Matrix d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float[] f7041e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f7042f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f7043g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c f7044h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public c f7045i;
    public c j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public g f7046k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public g f7047l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public c f7048m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public c f7049n;

    public o(o7.d dVar) {
        g1.c cVar = dVar.f7590a;
        this.f7042f = cVar == null ? null : cVar.a();
        o7.e eVar = dVar.f7591b;
        this.f7043g = eVar == null ? null : eVar.a();
        o7.a aVar = dVar.f7592c;
        this.f7044h = aVar == null ? null : aVar.a();
        o7.b bVar = dVar.d;
        this.f7045i = bVar == null ? null : bVar.a();
        o7.b bVar2 = dVar.f7594f;
        g gVar = bVar2 == null ? null : (g) bVar2.a();
        this.f7046k = gVar;
        if (gVar != null) {
            this.f7039b = new Matrix();
            this.f7040c = new Matrix();
            this.d = new Matrix();
            this.f7041e = new float[9];
        } else {
            this.f7039b = null;
            this.f7040c = null;
            this.d = null;
            this.f7041e = null;
        }
        o7.b bVar3 = dVar.f7595g;
        this.f7047l = bVar3 == null ? null : (g) bVar3.a();
        o7.a aVar2 = dVar.f7593e;
        if (aVar2 != null) {
            this.j = aVar2.a();
        }
        o7.b bVar4 = dVar.f7596h;
        if (bVar4 != null) {
            this.f7048m = bVar4.a();
        } else {
            this.f7048m = null;
        }
        o7.b bVar5 = dVar.f7597i;
        if (bVar5 != null) {
            this.f7049n = bVar5.a();
        } else {
            this.f7049n = null;
        }
    }

    public final void a(q7.b bVar) {
        bVar.d(this.j);
        bVar.d(this.f7048m);
        bVar.d(this.f7049n);
        bVar.d(this.f7042f);
        bVar.d(this.f7043g);
        bVar.d(this.f7044h);
        bVar.d(this.f7045i);
        bVar.d(this.f7046k);
        bVar.d(this.f7047l);
    }

    public final void b(a aVar) {
        c cVar = this.j;
        if (cVar != null) {
            cVar.a(aVar);
        }
        c cVar2 = this.f7048m;
        if (cVar2 != null) {
            cVar2.a(aVar);
        }
        c cVar3 = this.f7049n;
        if (cVar3 != null) {
            cVar3.a(aVar);
        }
        c cVar4 = this.f7042f;
        if (cVar4 != null) {
            cVar4.a(aVar);
        }
        c cVar5 = this.f7043g;
        if (cVar5 != null) {
            cVar5.a(aVar);
        }
        c cVar6 = this.f7044h;
        if (cVar6 != null) {
            cVar6.a(aVar);
        }
        c cVar7 = this.f7045i;
        if (cVar7 != null) {
            cVar7.a(aVar);
        }
        g gVar = this.f7046k;
        if (gVar != null) {
            gVar.a(aVar);
        }
        g gVar2 = this.f7047l;
        if (gVar2 != null) {
            gVar2.a(aVar);
        }
    }

    public final boolean c(ColorFilter colorFilter, q8.b bVar) {
        if (colorFilter == com.oplus.anim.k.f5185a) {
            c cVar = this.f7042f;
            if (cVar == null) {
                this.f7042f = new p(bVar, new PointF());
                return true;
            }
            cVar.k(bVar);
            return true;
        }
        if (colorFilter == com.oplus.anim.k.f5186b) {
            c cVar2 = this.f7043g;
            if (cVar2 == null) {
                this.f7043g = new p(bVar, new PointF());
                return true;
            }
            cVar2.k(bVar);
            return true;
        }
        if (colorFilter == com.oplus.anim.k.f5187c) {
            c cVar3 = this.f7043g;
            if (cVar3 instanceof m) {
                m mVar = (m) cVar3;
                q8.b bVar2 = mVar.f7033m;
                mVar.f7033m = bVar;
                return true;
            }
        }
        if (colorFilter == com.oplus.anim.k.d) {
            c cVar4 = this.f7043g;
            if (cVar4 instanceof m) {
                m mVar2 = (m) cVar4;
                q8.b bVar3 = mVar2.f7034n;
                mVar2.f7034n = bVar;
                return true;
            }
        }
        if (colorFilter == com.oplus.anim.k.j) {
            c cVar5 = this.f7044h;
            if (cVar5 == null) {
                this.f7044h = new p(bVar, new v7.b());
                return true;
            }
            cVar5.k(bVar);
            return true;
        }
        if (colorFilter == com.oplus.anim.k.f5193k) {
            c cVar6 = this.f7045i;
            if (cVar6 == null) {
                this.f7045i = new p(bVar, Float.valueOf(0.0f));
                return true;
            }
            cVar6.k(bVar);
            return true;
        }
        if (colorFilter == 3) {
            c cVar7 = this.j;
            if (cVar7 == null) {
                this.j = new p(bVar, 100);
                return true;
            }
            cVar7.k(bVar);
            return true;
        }
        if (colorFilter == com.oplus.anim.k.f5206x) {
            c cVar8 = this.f7048m;
            if (cVar8 == null) {
                this.f7048m = new p(bVar, Float.valueOf(100.0f));
                return true;
            }
            cVar8.k(bVar);
            return true;
        }
        if (colorFilter == com.oplus.anim.k.f5207y) {
            c cVar9 = this.f7049n;
            if (cVar9 == null) {
                this.f7049n = new p(bVar, Float.valueOf(100.0f));
                return true;
            }
            cVar9.k(bVar);
            return true;
        }
        if (colorFilter == com.oplus.anim.k.f5194l) {
            if (this.f7046k == null) {
                this.f7046k = new g(Collections.singletonList(new v7.a(Float.valueOf(0.0f))));
            }
            this.f7046k.k(bVar);
            return true;
        }
        if (colorFilter != com.oplus.anim.k.f5195m) {
            return false;
        }
        if (this.f7047l == null) {
            this.f7047l = new g(Collections.singletonList(new v7.a(Float.valueOf(0.0f))));
        }
        this.f7047l.k(bVar);
        return true;
    }

    public final void d() {
        for (int i7 = 0; i7 < 9; i7++) {
            this.f7041e[i7] = 0.0f;
        }
    }

    public final Matrix e() {
        PointF pointF;
        PointF pointF2;
        Matrix matrix = this.f7038a;
        matrix.reset();
        c cVar = this.f7043g;
        if (cVar != null && (pointF2 = (PointF) cVar.f()) != null) {
            float f2 = pointF2.x;
            if (f2 != 0.0f || pointF2.y != 0.0f) {
                matrix.preTranslate(f2, pointF2.y);
            }
        }
        c cVar2 = this.f7045i;
        if (cVar2 != null) {
            float fFloatValue = cVar2 instanceof p ? ((Float) cVar2.f()).floatValue() : ((g) cVar2).l();
            if (fFloatValue != 0.0f) {
                matrix.preRotate(fFloatValue);
            }
        }
        g gVar = this.f7046k;
        if (gVar != null) {
            g gVar2 = this.f7047l;
            float fCos = gVar2 == null ? 0.0f : (float) Math.cos(Math.toRadians((-gVar2.l()) + 90.0f));
            g gVar3 = this.f7047l;
            float fSin = gVar3 == null ? 1.0f : (float) Math.sin(Math.toRadians((-gVar3.l()) + 90.0f));
            float fTan = (float) Math.tan(Math.toRadians(gVar.l()));
            d();
            float[] fArr = this.f7041e;
            fArr[0] = fCos;
            fArr[1] = fSin;
            float f10 = -fSin;
            fArr[3] = f10;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            Matrix matrix2 = this.f7039b;
            matrix2.setValues(fArr);
            d();
            fArr[0] = 1.0f;
            fArr[3] = fTan;
            fArr[4] = 1.0f;
            fArr[8] = 1.0f;
            Matrix matrix3 = this.f7040c;
            matrix3.setValues(fArr);
            d();
            fArr[0] = fCos;
            fArr[1] = f10;
            fArr[3] = fSin;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            Matrix matrix4 = this.d;
            matrix4.setValues(fArr);
            matrix3.preConcat(matrix2);
            matrix4.preConcat(matrix3);
            matrix.preConcat(matrix4);
        }
        c cVar3 = this.f7044h;
        if (cVar3 != null) {
            v7.b bVar = (v7.b) cVar3.f();
            float f11 = bVar.f9871a;
            if (f11 != 1.0f || bVar.f9872b != 1.0f) {
                matrix.preScale(f11, bVar.f9872b);
            }
        }
        c cVar4 = this.f7042f;
        if (cVar4 != null && (pointF = (PointF) cVar4.f()) != null) {
            float f12 = pointF.x;
            if (f12 != 0.0f || pointF.y != 0.0f) {
                matrix.preTranslate(-f12, -pointF.y);
            }
        }
        return matrix;
    }

    public final Matrix f(float f2) {
        c cVar = this.f7043g;
        PointF pointF = cVar == null ? null : (PointF) cVar.f();
        c cVar2 = this.f7044h;
        v7.b bVar = cVar2 == null ? null : (v7.b) cVar2.f();
        Matrix matrix = this.f7038a;
        matrix.reset();
        if (pointF != null) {
            matrix.preTranslate(pointF.x * f2, pointF.y * f2);
        }
        if (bVar != null) {
            double d = f2;
            matrix.preScale((float) Math.pow(bVar.f9871a, d), (float) Math.pow(bVar.f9872b, d));
        }
        c cVar3 = this.f7045i;
        if (cVar3 != null) {
            float fFloatValue = ((Float) cVar3.f()).floatValue();
            c cVar4 = this.f7042f;
            PointF pointF2 = cVar4 != null ? (PointF) cVar4.f() : null;
            matrix.preRotate(fFloatValue * f2, pointF2 == null ? 0.0f : pointF2.x, pointF2 != null ? pointF2.y : 0.0f);
        }
        return matrix;
    }
}
