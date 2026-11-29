package c8;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.RectF;
import com.oplus.anim.model.content.ShapeTrimPath$Type;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements d8.a, k, e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.oplus.anim.i f2765e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i8.c f2766f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f2768h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b8.a f2769i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final d8.i f2770j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final d8.f f2771k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f2772l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final d8.i f2773m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public d8.r f2774n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public d8.e f2775o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f2776p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final d8.h f2777q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PathMeasure f2763a = new PathMeasure();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path f2764b = new Path();
    public final Path c = new Path();
    public final RectF d = new RectF();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f2767g = new ArrayList();

    public b(com.oplus.anim.i iVar, i8.c cVar, Paint.Cap cap, Paint.Join join, float f3, g8.a aVar, g8.b bVar, ArrayList arrayList, g8.b bVar2) {
        b8.a aVar2 = new b8.a(1, 0);
        this.f2769i = aVar2;
        this.f2776p = 0.0f;
        this.f2765e = iVar;
        this.f2766f = cVar;
        aVar2.setStyle(Paint.Style.STROKE);
        aVar2.setStrokeCap(cap);
        aVar2.setStrokeJoin(join);
        aVar2.setStrokeMiter(f3);
        this.f2771k = (d8.f) aVar.c();
        this.f2770j = (d8.i) bVar.c();
        if (bVar2 == null) {
            this.f2773m = null;
        } else {
            this.f2773m = (d8.i) bVar2.c();
        }
        this.f2772l = new ArrayList(arrayList.size());
        this.f2768h = new float[arrayList.size()];
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            this.f2772l.add(((g8.b) arrayList.get(i9)).c());
        }
        cVar.d(this.f2771k);
        cVar.d(this.f2770j);
        for (int i10 = 0; i10 < this.f2772l.size(); i10++) {
            cVar.d((d8.e) this.f2772l.get(i10));
        }
        d8.i iVar2 = this.f2773m;
        if (iVar2 != null) {
            cVar.d(iVar2);
        }
        this.f2771k.a(this);
        this.f2770j.a(this);
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            ((d8.e) this.f2772l.get(i11)).a(this);
        }
        d8.i iVar3 = this.f2773m;
        if (iVar3 != null) {
            iVar3.a(this);
        }
        if (cVar.l() != null) {
            d8.e eVarC = ((g8.b) cVar.l().f10401b).c();
            this.f2775o = eVarC;
            eVarC.a(this);
            cVar.d(this.f2775o);
        }
        if (cVar.m() != null) {
            this.f2777q = new d8.h(this, cVar, cVar.m());
        }
    }

    @Override // c8.e
    public final void a(RectF rectF, Matrix matrix, boolean z10) {
        Path path = this.f2764b;
        path.reset();
        int i9 = 0;
        while (true) {
            ArrayList arrayList = this.f2767g;
            if (i9 >= arrayList.size()) {
                RectF rectF2 = this.d;
                path.computeBounds(rectF2, false);
                float fL = this.f2770j.l() / 2.0f;
                rectF2.set(rectF2.left - fL, rectF2.top - fL, rectF2.right + fL, rectF2.bottom + fL);
                rectF.set(rectF2);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                re.c.x();
                return;
            }
            a aVar = (a) arrayList.get(i9);
            for (int i10 = 0; i10 < aVar.f2761a.size(); i10++) {
                path.addPath(((n) aVar.f2761a.get(i10)).f(), matrix);
            }
            i9++;
        }
    }

    @Override // d8.a
    public final void b() {
        this.f2765e.invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0053  */
    /* JADX WARN: Code duplicated, block: B:24:0x0057 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x0059  */
    /* JADX WARN: Code duplicated, block: B:38:0x0065 A[SYNTHETIC] */
    @Override // c8.c
    public final void c(List list, List list2) {
        ArrayList arrayList;
        ArrayList arrayList2 = (ArrayList) list;
        a aVar = null;
        v vVar = null;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            c cVar = (c) arrayList2.get(size);
            if (cVar instanceof v) {
                v vVar2 = (v) cVar;
                if (vVar2.c == ShapeTrimPath$Type.INDIVIDUALLY) {
                    vVar = vVar2;
                }
            }
        }
        if (vVar != null) {
            vVar.d(this);
        }
        int size2 = list2.size();
        while (true) {
            size2--;
            arrayList = this.f2767g;
            if (size2 < 0) {
                break;
            }
            c cVar2 = (c) list2.get(size2);
            if (cVar2 instanceof v) {
                v vVar3 = (v) cVar2;
                if (vVar3.c == ShapeTrimPath$Type.INDIVIDUALLY) {
                    if (aVar != null) {
                        arrayList.add(aVar);
                    }
                    a aVar2 = new a(vVar3);
                    vVar3.d(this);
                    aVar = aVar2;
                } else if (!(cVar2 instanceof n)) {
                    if (aVar == null) {
                        aVar = new a(vVar);
                    }
                    aVar.f2761a.add((n) cVar2);
                }
            } else if (!(cVar2 instanceof n)) {
                if (aVar == null) {
                    aVar = new a(vVar);
                }
                aVar.f2761a.add((n) cVar2);
            }
        }
        if (aVar != null) {
            arrayList.add(aVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:80:0x0210  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // c8.e
    public void e(Canvas canvas, Matrix matrix, int i9) {
        float[] fArr;
        float f3;
        BlurMaskFilter blurMaskFilter;
        b bVar = this;
        int i10 = 1;
        float[] fArr2 = (float[]) l8.f.d.get();
        boolean z10 = false;
        fArr2[0] = 0.0f;
        fArr2[1] = 0.0f;
        fArr2[2] = 37394.73f;
        fArr2[3] = 39575.234f;
        matrix.mapPoints(fArr2);
        if (fArr2[0] == fArr2[2] || fArr2[1] == fArr2[3]) {
            re.c.x();
            return;
        }
        d8.f fVar = bVar.f2771k;
        float fL = (i9 / 255.0f) * fVar.l(fVar.b(), fVar.d());
        float f10 = 100.0f;
        PointF pointF = l8.e.f11409a;
        int iMax = Math.max(0, Math.min(255, (int) ((fL / 100.0f) * 255.0f)));
        b8.a aVar = bVar.f2769i;
        aVar.setAlpha(iMax);
        aVar.setStrokeWidth(l8.f.e(matrix) * bVar.f2770j.l());
        if (aVar.getStrokeWidth() <= 0.0f) {
            re.c.x();
            return;
        }
        ArrayList arrayList = bVar.f2772l;
        if (arrayList.isEmpty()) {
            re.c.x();
        } else {
            float fE = l8.f.e(matrix);
            int i11 = 0;
            while (true) {
                int size = arrayList.size();
                fArr = bVar.f2768h;
                if (i11 >= size) {
                    break;
                }
                float fFloatValue = ((Float) ((d8.e) arrayList.get(i11)).f()).floatValue();
                fArr[i11] = fFloatValue;
                if (i11 % 2 == 0) {
                    if (fFloatValue < 1.0f) {
                        fArr[i11] = 1.0f;
                    }
                } else if (fFloatValue < 0.1f) {
                    fArr[i11] = 0.1f;
                }
                fArr[i11] = fArr[i11] * fE;
                i11++;
            }
            d8.i iVar = bVar.f2773m;
            aVar.setPathEffect(new DashPathEffect(fArr, iVar == null ? 0.0f : ((Float) iVar.f()).floatValue() * fE));
            re.c.x();
        }
        d8.r rVar = bVar.f2774n;
        if (rVar != null) {
            aVar.setColorFilter((ColorFilter) rVar.f());
        }
        d8.e eVar = bVar.f2775o;
        if (eVar != null) {
            float fFloatValue2 = ((Float) eVar.f()).floatValue();
            if (fFloatValue2 == 0.0f) {
                aVar.setMaskFilter(null);
            } else if (fFloatValue2 != bVar.f2776p) {
                i8.c cVar = bVar.f2766f;
                if (cVar.A == fFloatValue2) {
                    blurMaskFilter = cVar.B;
                } else {
                    BlurMaskFilter blurMaskFilter2 = new BlurMaskFilter(fFloatValue2 / 2.0f, BlurMaskFilter.Blur.NORMAL);
                    cVar.B = blurMaskFilter2;
                    cVar.A = fFloatValue2;
                    blurMaskFilter = blurMaskFilter2;
                }
                aVar.setMaskFilter(blurMaskFilter);
            }
            bVar.f2776p = fFloatValue2;
        }
        d8.h hVar = bVar.f2777q;
        if (hVar != null) {
            hVar.a(aVar);
        }
        int i12 = 0;
        while (true) {
            ArrayList arrayList2 = bVar.f2767g;
            if (i12 >= arrayList2.size()) {
                re.c.x();
                return;
            }
            a aVar2 = (a) arrayList2.get(i12);
            v vVar = aVar2.f2762b;
            Path path = bVar.f2764b;
            ArrayList arrayList3 = aVar2.f2761a;
            if (vVar != null) {
                path.reset();
                for (int size2 = arrayList3.size() - i10; size2 >= 0; size2--) {
                    path.addPath(((n) arrayList3.get(size2)).f(), matrix);
                }
                v vVar2 = aVar2.f2762b;
                float fFloatValue3 = ((Float) vVar2.d.f()).floatValue() / f10;
                float fFloatValue4 = ((Float) vVar2.f2879e.f()).floatValue() / f10;
                float fFloatValue5 = ((Float) vVar2.f2880f.f()).floatValue() / 360.0f;
                if (fFloatValue3 >= 0.01f || fFloatValue4 <= 0.99f) {
                    PathMeasure pathMeasure = bVar.f2763a;
                    pathMeasure.setPath(path, z10);
                    float length = pathMeasure.getLength();
                    while (pathMeasure.nextContour()) {
                        length = pathMeasure.getLength() + length;
                    }
                    float f11 = fFloatValue5 * length;
                    float f12 = (fFloatValue3 * length) + f11;
                    float fMin = Math.min((fFloatValue4 * length) + f11, (f12 + length) - 1.0f);
                    int size3 = arrayList3.size() - i10;
                    float f13 = 0.0f;
                    while (size3 >= 0) {
                        Path path2 = bVar.c;
                        path2.set(((n) arrayList3.get(size3)).f());
                        path2.transform(matrix);
                        pathMeasure.setPath(path2, z10);
                        float length2 = pathMeasure.getLength();
                        if (fMin > length) {
                            float f14 = fMin - length;
                            if (f14 >= f13 + length2 || f13 >= f14) {
                                f3 = f13 + length2;
                                if (f3 < f12 && f13 <= fMin) {
                                    if (f3 > fMin || f12 >= f13) {
                                        l8.f.a(path2, f12 < f13 ? 0.0f : (f12 - f13) / length2, fMin > f3 ? 1.0f : (fMin - f13) / length2, 0.0f);
                                        canvas.drawPath(path2, aVar);
                                    } else {
                                        canvas.drawPath(path2, aVar);
                                    }
                                }
                            } else {
                                l8.f.a(path2, f12 > length ? (f12 - length) / length2 : 0.0f, Math.min(f14 / length2, 1.0f), 0.0f);
                                canvas.drawPath(path2, aVar);
                            }
                        } else {
                            f3 = f13 + length2;
                            if (f3 < f12) {
                            }
                        }
                        f13 += length2;
                        size3--;
                        bVar = this;
                        z10 = false;
                    }
                    re.c.x();
                } else {
                    canvas.drawPath(path, aVar);
                    re.c.x();
                }
            } else {
                path.reset();
                for (int size4 = arrayList3.size() - 1; size4 >= 0; size4--) {
                    path.addPath(((n) arrayList3.get(size4)).f(), matrix);
                }
                re.c.x();
                canvas.drawPath(path, aVar);
                re.c.x();
            }
            i12++;
            i10 = 1;
            z10 = false;
            f10 = 100.0f;
            bVar = this;
        }
    }

    @Override // f8.g
    public void g(ColorFilter colorFilter, com.oplus.drs.core.rt.c cVar) {
        PointF pointF = com.oplus.anim.k.f7282a;
        if (colorFilter == 4) {
            this.f2771k.k(cVar);
            return;
        }
        if (colorFilter == com.oplus.anim.k.f7293n) {
            this.f2770j.k(cVar);
            return;
        }
        ColorFilter colorFilter2 = com.oplus.anim.k.F;
        i8.c cVar2 = this.f2766f;
        if (colorFilter == colorFilter2) {
            d8.r rVar = this.f2774n;
            if (rVar != null) {
                cVar2.p(rVar);
            }
            d8.r rVar2 = new d8.r(cVar, null);
            this.f2774n = rVar2;
            rVar2.a(this);
            cVar2.d(this.f2774n);
            return;
        }
        if (colorFilter == com.oplus.anim.k.f7284e) {
            d8.e eVar = this.f2775o;
            if (eVar != null) {
                eVar.k(cVar);
                return;
            }
            d8.r rVar3 = new d8.r(cVar, null);
            this.f2775o = rVar3;
            rVar3.a(this);
            cVar2.d(this.f2775o);
            return;
        }
        d8.h hVar = this.f2777q;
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

    @Override // f8.g
    public final void h(f8.f fVar, int i9, ArrayList arrayList, f8.f fVar2) {
        l8.e.e(fVar, i9, arrayList, fVar2, this);
    }
}
