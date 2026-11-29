package g1;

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
import com.airbnb.lottie.a0;
import com.airbnb.lottie.x;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class i implements f, h1.a, l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f5902b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m1.b f5903c;
    public final l.e d = new l.e();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l.e f5904e = new l.e();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Path f5905f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f1.a f5906g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final RectF f5907h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f5908i;
    public final int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final h1.i f5909k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final h1.e f5910l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final h1.i f5911m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final h1.i f5912n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public h1.r f5913o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public h1.r f5914p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final x f5915q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f5916r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public h1.d f5917s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f5918t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final h1.g f5919u;

    public i(x xVar, com.airbnb.lottie.j jVar, m1.b bVar, l1.d dVar) {
        Path path = new Path();
        this.f5905f = path;
        this.f5906g = new f1.a(1, 0);
        this.f5907h = new RectF();
        this.f5908i = new ArrayList();
        this.f5918t = 0.0f;
        this.f5903c = bVar;
        this.f5901a = dVar.f6887g;
        this.f5902b = dVar.f6888h;
        this.f5915q = xVar;
        this.j = dVar.f6882a;
        path.setFillType(dVar.f6883b);
        this.f5916r = (int) (jVar.b() / 32.0f);
        h1.d dVarA = dVar.f6884c.a();
        this.f5909k = (h1.i) dVarA;
        dVarA.a(this);
        bVar.d(dVarA);
        h1.d dVarA2 = dVar.d.a();
        this.f5910l = (h1.e) dVarA2;
        dVarA2.a(this);
        bVar.d(dVarA2);
        h1.d dVarA3 = dVar.f6885e.a();
        this.f5911m = (h1.i) dVarA3;
        dVarA3.a(this);
        bVar.d(dVarA3);
        h1.d dVarA4 = dVar.f6886f.a();
        this.f5912n = (h1.i) dVarA4;
        dVarA4.a(this);
        bVar.d(dVarA4);
        if (bVar.k() != null) {
            h1.d dVarA5 = ((k1.b) bVar.k().f7224b).a();
            this.f5917s = dVarA5;
            dVarA5.a(this);
            bVar.d(this.f5917s);
        }
        if (bVar.l() != null) {
            this.f5919u = new h1.g(this, bVar, bVar.l());
        }
    }

    @Override // g1.f
    public final void a(RectF rectF, Matrix matrix, boolean z10) {
        Path path = this.f5905f;
        path.reset();
        int i7 = 0;
        while (true) {
            ArrayList arrayList = this.f5908i;
            if (i7 >= arrayList.size()) {
                path.computeBounds(rectF, false);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                return;
            } else {
                path.addPath(((n) arrayList.get(i7)).f(), matrix);
                i7++;
            }
        }
    }

    @Override // h1.a
    public final void b() {
        this.f5915q.invalidateSelf();
    }

    @Override // g1.d
    public final void c(List list, List list2) {
        for (int i7 = 0; i7 < list2.size(); i7++) {
            d dVar = (d) list2.get(i7);
            if (dVar instanceof n) {
                this.f5908i.add((n) dVar);
            }
        }
    }

    public final int[] d(int[] iArr) {
        h1.r rVar = this.f5914p;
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

    @Override // g1.f
    public final void e(Canvas canvas, Matrix matrix, int i7) {
        Shader shader;
        Shader radialGradient;
        if (this.f5902b) {
            return;
        }
        Path path = this.f5905f;
        path.reset();
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f5908i;
            if (i10 >= arrayList.size()) {
                break;
            }
            path.addPath(((n) arrayList.get(i10)).f(), matrix);
            i10++;
        }
        path.computeBounds(this.f5907h, false);
        int i11 = this.j;
        h1.i iVar = this.f5909k;
        h1.i iVar2 = this.f5912n;
        h1.i iVar3 = this.f5911m;
        if (i11 == 1) {
            long jI = i();
            l.e eVar = this.d;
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
            l.e eVar2 = this.f5904e;
            shader = (RadialGradient) eVar2.c(jI2, null);
            if (shader == null) {
                PointF pointF3 = (PointF) iVar3.e();
                PointF pointF4 = (PointF) iVar2.e();
                l1.c cVar2 = (l1.c) iVar.e();
                int[] iArrD = d(cVar2.f6881b);
                float f2 = pointF3.x;
                float f10 = pointF3.y;
                float fHypot = (float) Math.hypot(pointF4.x - f2, pointF4.y - f10);
                if (fHypot <= 0.0f) {
                    fHypot = 0.001f;
                }
                radialGradient = new RadialGradient(f2, f10, fHypot, iArrD, cVar2.f6880a, Shader.TileMode.CLAMP);
                eVar2.e(radialGradient, jI2);
                shader = radialGradient;
            }
        }
        shader.setLocalMatrix(matrix);
        f1.a aVar = this.f5906g;
        aVar.setShader(shader);
        h1.r rVar = this.f5913o;
        if (rVar != null) {
            aVar.setColorFilter((ColorFilter) rVar.e());
        }
        h1.d dVar = this.f5917s;
        if (dVar != null) {
            float fFloatValue = ((Float) dVar.e()).floatValue();
            if (fFloatValue == 0.0f) {
                aVar.setMaskFilter(null);
            } else if (fFloatValue != this.f5918t) {
                aVar.setMaskFilter(new BlurMaskFilter(fFloatValue, BlurMaskFilter.Blur.NORMAL));
            }
            this.f5918t = fFloatValue;
        }
        h1.g gVar = this.f5919u;
        if (gVar != null) {
            gVar.a(aVar);
        }
        int iIntValue = (int) ((((i7 / 255.0f) * ((Integer) this.f5910l.e()).intValue()) / 100.0f) * 255.0f);
        PointF pointF5 = q1.f.f8409a;
        aVar.setAlpha(Math.max(0, Math.min(255, iIntValue)));
        canvas.drawPath(path, aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // j1.f
    public final void g(ColorFilter colorFilter, q8.b bVar) {
        PointF pointF = a0.f2762a;
        if (colorFilter == 4) {
            this.f5910l.j(bVar);
            return;
        }
        ColorFilter colorFilter2 = a0.F;
        m1.b bVar2 = this.f5903c;
        if (colorFilter == colorFilter2) {
            h1.r rVar = this.f5913o;
            if (rVar != null) {
                bVar2.o(rVar);
            }
            h1.r rVar2 = new h1.r(bVar, null);
            this.f5913o = rVar2;
            rVar2.a(this);
            bVar2.d(this.f5913o);
            return;
        }
        if (colorFilter == a0.G) {
            h1.r rVar3 = this.f5914p;
            if (rVar3 != null) {
                bVar2.o(rVar3);
            }
            this.d.a();
            this.f5904e.a();
            h1.r rVar4 = new h1.r(bVar, null);
            this.f5914p = rVar4;
            rVar4.a(this);
            bVar2.d(this.f5914p);
            return;
        }
        if (colorFilter == a0.f2765e) {
            h1.d dVar = this.f5917s;
            if (dVar != null) {
                dVar.j(bVar);
                return;
            }
            h1.r rVar5 = new h1.r(bVar, null);
            this.f5917s = rVar5;
            rVar5.a(this);
            bVar2.d(this.f5917s);
            return;
        }
        h1.g gVar = this.f5919u;
        if (colorFilter == 5 && gVar != null) {
            gVar.f6133b.j(bVar);
            return;
        }
        if (colorFilter == a0.B && gVar != null) {
            gVar.c(bVar);
            return;
        }
        if (colorFilter == a0.C && gVar != null) {
            gVar.d.j(bVar);
            return;
        }
        if (colorFilter == a0.D && gVar != null) {
            gVar.f6135e.j(bVar);
        } else {
            if (colorFilter != a0.E || gVar == null) {
                return;
            }
            gVar.f6136f.j(bVar);
        }
    }

    @Override // g1.d
    public final String getName() {
        return this.f5901a;
    }

    @Override // j1.f
    public final void h(j1.e eVar, int i7, ArrayList arrayList, j1.e eVar2) {
        q1.f.f(eVar, i7, arrayList, eVar2, this);
    }

    public final int i() {
        float f2 = this.f5911m.d;
        float f10 = this.f5916r;
        int iRound = Math.round(f2 * f10);
        int iRound2 = Math.round(this.f5912n.d * f10);
        int iRound3 = Math.round(this.f5909k.d * f10);
        int i7 = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i7 = i7 * 31 * iRound2;
        }
        return iRound3 != 0 ? i7 * 31 * iRound3 : i7;
    }
}
