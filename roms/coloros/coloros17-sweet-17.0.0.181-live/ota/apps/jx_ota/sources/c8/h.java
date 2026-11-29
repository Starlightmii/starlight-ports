package c8;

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
import com.oplus.anim.model.content.GradientType;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class h implements e, d8.a, k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f2805b;
    public final i8.c c;
    public final k.e d = new k.e();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k.e f2806e = new k.e();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Path f2807f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b8.a f2808g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final RectF f2809h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f2810i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final GradientType f2811j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final d8.j f2812k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final d8.f f2813l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final d8.j f2814m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final d8.j f2815n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public d8.r f2816o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public d8.r f2817p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final com.oplus.anim.i f2818q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f2819r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public d8.e f2820s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f2821t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final d8.h f2822u;

    public h(com.oplus.anim.i iVar, com.oplus.anim.a aVar, i8.c cVar, h8.d dVar) {
        Path path = new Path();
        this.f2807f = path;
        this.f2808g = new b8.a(1, 0);
        this.f2809h = new RectF();
        this.f2810i = new ArrayList();
        this.f2821t = 0.0f;
        this.c = cVar;
        this.f2804a = dVar.f9517g;
        this.f2805b = dVar.f9518h;
        this.f2818q = iVar;
        this.f2811j = dVar.f9513a;
        path.setFillType(dVar.f9514b);
        this.f2819r = (int) (aVar.b() / 32.0f);
        d8.e eVarC = dVar.c.c();
        this.f2812k = (d8.j) eVarC;
        eVarC.a(this);
        cVar.d(eVarC);
        d8.e eVarC2 = dVar.d.c();
        this.f2813l = (d8.f) eVarC2;
        eVarC2.a(this);
        cVar.d(eVarC2);
        d8.e eVarC3 = dVar.f9515e.c();
        this.f2814m = (d8.j) eVarC3;
        eVarC3.a(this);
        cVar.d(eVarC3);
        d8.e eVarC4 = dVar.f9516f.c();
        this.f2815n = (d8.j) eVarC4;
        eVarC4.a(this);
        cVar.d(eVarC4);
        if (cVar.l() != null) {
            d8.e eVarC5 = ((g8.b) cVar.l().f10401b).c();
            this.f2820s = eVarC5;
            eVarC5.a(this);
            cVar.d(this.f2820s);
        }
        if (cVar.m() != null) {
            this.f2822u = new d8.h(this, cVar, cVar.m());
        }
    }

    @Override // c8.e
    public final void a(RectF rectF, Matrix matrix, boolean z10) {
        Path path = this.f2807f;
        path.reset();
        int i9 = 0;
        while (true) {
            ArrayList arrayList = this.f2810i;
            if (i9 >= arrayList.size()) {
                path.computeBounds(rectF, false);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                return;
            } else {
                path.addPath(((n) arrayList.get(i9)).f(), matrix);
                i9++;
            }
        }
    }

    @Override // d8.a
    public final void b() {
        this.f2818q.invalidateSelf();
    }

    @Override // c8.c
    public final void c(List list, List list2) {
        for (int i9 = 0; i9 < list2.size(); i9++) {
            c cVar = (c) list2.get(i9);
            if (cVar instanceof n) {
                this.f2810i.add((n) cVar);
            }
        }
    }

    public final int[] d(int[] iArr) {
        d8.r rVar = this.f2817p;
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

    @Override // c8.e
    public final void e(Canvas canvas, Matrix matrix, int i9) {
        Shader linearGradient;
        if (this.f2805b) {
            return;
        }
        Path path = this.f2807f;
        path.reset();
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f2810i;
            if (i10 >= arrayList.size()) {
                break;
            }
            path.addPath(((n) arrayList.get(i10)).f(), matrix);
            i10++;
        }
        path.computeBounds(this.f2809h, false);
        GradientType gradientType = GradientType.LINEAR;
        GradientType gradientType2 = this.f2811j;
        d8.j jVar = this.f2812k;
        d8.j jVar2 = this.f2815n;
        d8.j jVar3 = this.f2814m;
        if (gradientType2 == gradientType) {
            long jI = i();
            k.e eVar = this.d;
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
            k.e eVar2 = this.f2806e;
            linearGradient = (RadialGradient) eVar2.d(null, jI2);
            if (linearGradient == null) {
                PointF pointF3 = (PointF) jVar3.f();
                PointF pointF4 = (PointF) jVar2.f();
                h8.c cVar2 = (h8.c) jVar.f();
                int[] iArrD = d(cVar2.f9512b);
                float f3 = pointF3.x;
                float f10 = pointF3.y;
                float fHypot = (float) Math.hypot(pointF4.x - f3, pointF4.y - f10);
                if (fHypot <= 0.0f) {
                    fHypot = 0.001f;
                }
                RadialGradient radialGradient = new RadialGradient(f3, f10, fHypot, iArrD, cVar2.f9511a, Shader.TileMode.CLAMP);
                eVar2.e(radialGradient, jI2);
                linearGradient = radialGradient;
            }
        }
        linearGradient.setLocalMatrix(matrix);
        b8.a aVar = this.f2808g;
        aVar.setShader(linearGradient);
        d8.r rVar = this.f2816o;
        if (rVar != null) {
            aVar.setColorFilter((ColorFilter) rVar.f());
        }
        d8.e eVar3 = this.f2820s;
        if (eVar3 != null) {
            float fFloatValue = ((Float) eVar3.f()).floatValue();
            if (fFloatValue == 0.0f) {
                aVar.setMaskFilter(null);
            } else if (fFloatValue != this.f2821t) {
                aVar.setMaskFilter(new BlurMaskFilter(fFloatValue, BlurMaskFilter.Blur.NORMAL));
            }
            this.f2821t = fFloatValue;
        }
        d8.h hVar = this.f2822u;
        if (hVar != null) {
            hVar.a(aVar);
        }
        int iIntValue = (int) ((((i9 / 255.0f) * ((Integer) this.f2813l.f()).intValue()) / 100.0f) * 255.0f);
        PointF pointF5 = l8.e.f11409a;
        aVar.setAlpha(Math.max(0, Math.min(255, iIntValue)));
        canvas.drawPath(path, aVar);
        re.c.x();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // f8.g
    public final void g(ColorFilter colorFilter, com.oplus.drs.core.rt.c cVar) {
        PointF pointF = com.oplus.anim.k.f7282a;
        if (colorFilter == 4) {
            this.f2813l.k(cVar);
            return;
        }
        ColorFilter colorFilter2 = com.oplus.anim.k.F;
        i8.c cVar2 = this.c;
        if (colorFilter == colorFilter2) {
            d8.r rVar = this.f2816o;
            if (rVar != null) {
                cVar2.p(rVar);
            }
            d8.r rVar2 = new d8.r(cVar, null);
            this.f2816o = rVar2;
            rVar2.a(this);
            cVar2.d(this.f2816o);
            return;
        }
        if (colorFilter == com.oplus.anim.k.G) {
            d8.r rVar3 = this.f2817p;
            if (rVar3 != null) {
                cVar2.p(rVar3);
            }
            this.d.b();
            this.f2806e.b();
            d8.r rVar4 = new d8.r(cVar, null);
            this.f2817p = rVar4;
            rVar4.a(this);
            cVar2.d(this.f2817p);
            return;
        }
        if (colorFilter == com.oplus.anim.k.f7284e) {
            d8.e eVar = this.f2820s;
            if (eVar != null) {
                eVar.k(cVar);
                return;
            }
            d8.r rVar5 = new d8.r(cVar, null);
            this.f2820s = rVar5;
            rVar5.a(this);
            cVar2.d(this.f2820s);
            return;
        }
        d8.h hVar = this.f2822u;
        if (colorFilter == 5 && hVar != null) {
            hVar.f8503b.k(cVar);
            return;
        }
        if (colorFilter == com.oplus.anim.k.B && hVar != null) {
            hVar.c(cVar);
            return;
        }
        if (colorFilter == com.oplus.anim.k.C && hVar != null) {
            hVar.d.k(cVar);
            return;
        }
        if (colorFilter == com.oplus.anim.k.D && hVar != null) {
            hVar.f8504e.k(cVar);
        } else {
            if (colorFilter != com.oplus.anim.k.E || hVar == null) {
                return;
            }
            hVar.f8505f.k(cVar);
        }
    }

    @Override // c8.c
    public final String getName() {
        return this.f2804a;
    }

    @Override // f8.g
    public final void h(f8.f fVar, int i9, ArrayList arrayList, f8.f fVar2) {
        l8.e.e(fVar, i9, arrayList, fVar2, this);
    }

    public final int i() {
        float f3 = this.f2814m.d;
        float f10 = this.f2819r;
        int iRound = Math.round(f3 * f10);
        int iRound2 = Math.round(this.f2815n.d * f10);
        int iRound3 = Math.round(this.f2812k.d * f10);
        int i9 = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i9 = i9 * 31 * iRound2;
        }
        return iRound3 != 0 ? i9 * 31 * iRound3 : i9;
    }
}
