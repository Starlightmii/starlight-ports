package k7;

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
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class h implements e, l7.a, k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f6651b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q7.b f6652c;
    public final l.e d = new l.e();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l.e f6653e = new l.e();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Path f6654f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f1.a f6655g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final RectF f6656h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f6657i;
    public final int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final l7.h f6658k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final l7.d f6659l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final l7.h f6660m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final l7.h f6661n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public l7.p f6662o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public l7.p f6663p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final com.oplus.anim.i f6664q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f6665r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public l7.c f6666s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f6667t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final l7.f f6668u;

    public h(com.oplus.anim.i iVar, com.oplus.anim.a aVar, q7.b bVar, p7.d dVar) {
        Path path = new Path();
        this.f6654f = path;
        this.f6655g = new f1.a(1, 1);
        this.f6656h = new RectF();
        this.f6657i = new ArrayList();
        this.f6667t = 0.0f;
        this.f6652c = bVar;
        this.f6650a = dVar.f8229g;
        this.f6651b = dVar.f8230h;
        this.f6664q = iVar;
        this.j = dVar.f8224a;
        path.setFillType(dVar.f8225b);
        this.f6665r = (int) (aVar.b() / 32.0f);
        l7.c cVarA = dVar.f8226c.a();
        this.f6658k = (l7.h) cVarA;
        cVarA.a(this);
        bVar.d(cVarA);
        l7.c cVarA2 = dVar.d.a();
        this.f6659l = (l7.d) cVarA2;
        cVarA2.a(this);
        bVar.d(cVarA2);
        l7.c cVarA3 = dVar.f8227e.a();
        this.f6660m = (l7.h) cVarA3;
        cVarA3.a(this);
        bVar.d(cVarA3);
        l7.c cVarA4 = dVar.f8228f.a();
        this.f6661n = (l7.h) cVarA4;
        cVarA4.a(this);
        bVar.d(cVarA4);
        if (bVar.l() != null) {
            l7.c cVarA5 = ((o7.b) bVar.l().f8511a).a();
            this.f6666s = cVarA5;
            cVarA5.a(this);
            bVar.d(this.f6666s);
        }
        if (bVar.m() != null) {
            this.f6668u = new l7.f(this, bVar, bVar.m());
        }
    }

    @Override // k7.e
    public final void a(RectF rectF, Matrix matrix, boolean z10) {
        Path path = this.f6654f;
        path.reset();
        int i7 = 0;
        while (true) {
            ArrayList arrayList = this.f6657i;
            if (i7 >= arrayList.size()) {
                path.computeBounds(rectF, false);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                return;
            } else {
                path.addPath(((m) arrayList.get(i7)).f(), matrix);
                i7++;
            }
        }
    }

    @Override // l7.a
    public final void b() {
        this.f6664q.invalidateSelf();
    }

    @Override // k7.c
    public final void c(List list, List list2) {
        for (int i7 = 0; i7 < list2.size(); i7++) {
            c cVar = (c) list2.get(i7);
            if (cVar instanceof m) {
                this.f6657i.add((m) cVar);
            }
        }
    }

    public final int[] d(int[] iArr) {
        l7.p pVar = this.f6663p;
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

    @Override // k7.e
    public final void e(Canvas canvas, Matrix matrix, int i7) {
        Shader shader;
        Shader radialGradient;
        if (this.f6651b) {
            return;
        }
        Path path = this.f6654f;
        path.reset();
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f6657i;
            if (i10 >= arrayList.size()) {
                break;
            }
            path.addPath(((m) arrayList.get(i10)).f(), matrix);
            i10++;
        }
        path.computeBounds(this.f6656h, false);
        int i11 = this.j;
        l7.h hVar = this.f6658k;
        l7.h hVar2 = this.f6661n;
        l7.h hVar3 = this.f6660m;
        if (i11 == 1) {
            long jI = i();
            l.e eVar = this.d;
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
            l.e eVar2 = this.f6653e;
            shader = (RadialGradient) eVar2.c(jI2, null);
            if (shader == null) {
                PointF pointF3 = (PointF) hVar3.f();
                PointF pointF4 = (PointF) hVar2.f();
                p7.c cVar2 = (p7.c) hVar.f();
                int[] iArrD = d(cVar2.f8223b);
                float f2 = pointF3.x;
                float f10 = pointF3.y;
                float fHypot = (float) Math.hypot(pointF4.x - f2, pointF4.y - f10);
                if (fHypot <= 0.0f) {
                    fHypot = 0.001f;
                }
                radialGradient = new RadialGradient(f2, f10, fHypot, iArrD, cVar2.f8222a, Shader.TileMode.CLAMP);
                eVar2.e(radialGradient, jI2);
                shader = radialGradient;
            }
        }
        shader.setLocalMatrix(matrix);
        f1.a aVar = this.f6655g;
        aVar.setShader(shader);
        l7.p pVar = this.f6662o;
        if (pVar != null) {
            aVar.setColorFilter((ColorFilter) pVar.f());
        }
        l7.c cVar3 = this.f6666s;
        if (cVar3 != null) {
            float fFloatValue = ((Float) cVar3.f()).floatValue();
            if (fFloatValue == 0.0f) {
                aVar.setMaskFilter(null);
            } else if (fFloatValue != this.f6667t) {
                aVar.setMaskFilter(new BlurMaskFilter(fFloatValue, BlurMaskFilter.Blur.NORMAL));
            }
            this.f6667t = fFloatValue;
        }
        l7.f fVar = this.f6668u;
        if (fVar != null) {
            fVar.a(aVar);
        }
        int iIntValue = (int) ((((i7 / 255.0f) * ((Integer) this.f6659l.f()).intValue()) / 100.0f) * 255.0f);
        PointF pointF5 = u7.e.f9682a;
        aVar.setAlpha(Math.max(0, Math.min(255, iIntValue)));
        canvas.drawPath(path, aVar);
        pa.d.e();
    }

    @Override // n7.g
    public final void g(n7.f fVar, int i7, ArrayList arrayList, n7.f fVar2) {
        u7.e.e(fVar, i7, arrayList, fVar2, this);
    }

    @Override // k7.c
    public final String getName() {
        return this.f6650a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // n7.g
    public final void h(ColorFilter colorFilter, q8.b bVar) {
        PointF pointF = com.oplus.anim.k.f5185a;
        if (colorFilter == 4) {
            this.f6659l.k(bVar);
            return;
        }
        ColorFilter colorFilter2 = com.oplus.anim.k.F;
        q7.b bVar2 = this.f6652c;
        if (colorFilter == colorFilter2) {
            l7.p pVar = this.f6662o;
            if (pVar != null) {
                bVar2.p(pVar);
            }
            l7.p pVar2 = new l7.p(bVar, null);
            this.f6662o = pVar2;
            pVar2.a(this);
            bVar2.d(this.f6662o);
            return;
        }
        if (colorFilter == com.oplus.anim.k.G) {
            l7.p pVar3 = this.f6663p;
            if (pVar3 != null) {
                bVar2.p(pVar3);
            }
            this.d.a();
            this.f6653e.a();
            l7.p pVar4 = new l7.p(bVar, null);
            this.f6663p = pVar4;
            pVar4.a(this);
            bVar2.d(this.f6663p);
            return;
        }
        if (colorFilter == com.oplus.anim.k.f5188e) {
            l7.c cVar = this.f6666s;
            if (cVar != null) {
                cVar.k(bVar);
                return;
            }
            l7.p pVar5 = new l7.p(bVar, null);
            this.f6666s = pVar5;
            pVar5.a(this);
            bVar2.d(this.f6666s);
            return;
        }
        l7.f fVar = this.f6668u;
        if (colorFilter == 5 && fVar != null) {
            fVar.f7017b.k(bVar);
            return;
        }
        if (colorFilter == com.oplus.anim.k.B && fVar != null) {
            fVar.c(bVar);
            return;
        }
        if (colorFilter == com.oplus.anim.k.C && fVar != null) {
            fVar.d.k(bVar);
            return;
        }
        if (colorFilter == com.oplus.anim.k.D && fVar != null) {
            fVar.f7019e.k(bVar);
        } else {
            if (colorFilter != com.oplus.anim.k.E || fVar == null) {
                return;
            }
            fVar.f7020f.k(bVar);
        }
    }

    public final int i() {
        float f2 = this.f6660m.d;
        float f10 = this.f6665r;
        int iRound = Math.round(f2 * f10);
        int iRound2 = Math.round(this.f6661n.d * f10);
        int iRound3 = Math.round(this.f6658k.d * f10);
        int i7 = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i7 = i7 * 31 * iRound2;
        }
        return iRound3 != 0 ? i7 * 31 * iRound3 : i7;
    }
}
