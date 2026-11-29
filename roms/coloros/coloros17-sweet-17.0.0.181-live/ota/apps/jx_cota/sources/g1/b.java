package g1;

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
import com.airbnb.lottie.a0;
import com.airbnb.lottie.x;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements h1.a, l, f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final x f5861e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m1.b f5862f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f5864h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final f1.a f5865i;
    public final h1.h j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final h1.e f5866k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f5867l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final h1.h f5868m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public h1.r f5869n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public h1.d f5870o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f5871p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final h1.g f5872q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PathMeasure f5858a = new PathMeasure();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path f5859b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Path f5860c = new Path();
    public final RectF d = new RectF();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f5863g = new ArrayList();

    public b(x xVar, m1.b bVar, Paint.Cap cap, Paint.Join join, float f2, k1.a aVar, k1.b bVar2, ArrayList arrayList, k1.b bVar3) {
        f1.a aVar2 = new f1.a(1, 0);
        this.f5865i = aVar2;
        this.f5871p = 0.0f;
        this.f5861e = xVar;
        this.f5862f = bVar;
        aVar2.setStyle(Paint.Style.STROKE);
        aVar2.setStrokeCap(cap);
        aVar2.setStrokeJoin(join);
        aVar2.setStrokeMiter(f2);
        this.f5866k = (h1.e) aVar.a();
        this.j = (h1.h) bVar2.a();
        if (bVar3 == null) {
            this.f5868m = null;
        } else {
            this.f5868m = (h1.h) bVar3.a();
        }
        this.f5867l = new ArrayList(arrayList.size());
        this.f5864h = new float[arrayList.size()];
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            this.f5867l.add(((k1.b) arrayList.get(i7)).a());
        }
        bVar.d(this.f5866k);
        bVar.d(this.j);
        for (int i10 = 0; i10 < this.f5867l.size(); i10++) {
            bVar.d((h1.d) this.f5867l.get(i10));
        }
        h1.h hVar = this.f5868m;
        if (hVar != null) {
            bVar.d(hVar);
        }
        this.f5866k.a(this);
        this.j.a(this);
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            ((h1.d) this.f5867l.get(i11)).a(this);
        }
        h1.h hVar2 = this.f5868m;
        if (hVar2 != null) {
            hVar2.a(this);
        }
        if (bVar.k() != null) {
            h1.d dVarA = ((k1.b) bVar.k().f7224b).a();
            this.f5870o = dVarA;
            dVarA.a(this);
            bVar.d(this.f5870o);
        }
        if (bVar.l() != null) {
            this.f5872q = new h1.g(this, bVar, bVar.l());
        }
    }

    @Override // g1.f
    public final void a(RectF rectF, Matrix matrix, boolean z10) {
        Path path = this.f5859b;
        path.reset();
        int i7 = 0;
        while (true) {
            ArrayList arrayList = this.f5863g;
            if (i7 >= arrayList.size()) {
                RectF rectF2 = this.d;
                path.computeBounds(rectF2, false);
                float fK = this.j.k() / 2.0f;
                rectF2.set(rectF2.left - fK, rectF2.top - fK, rectF2.right + fK, rectF2.bottom + fK);
                rectF.set(rectF2);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                return;
            }
            a aVar = (a) arrayList.get(i7);
            for (int i10 = 0; i10 < aVar.f5856a.size(); i10++) {
                path.addPath(((n) aVar.f5856a.get(i10)).f(), matrix);
            }
            i7++;
        }
    }

    @Override // h1.a
    public final void b() {
        this.f5861e.invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0050  */
    /* JADX WARN: Code duplicated, block: B:25:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0056  */
    /* JADX WARN: Code duplicated, block: B:39:0x0062 A[SYNTHETIC] */
    @Override // g1.d
    public final void c(List list, List list2) {
        ArrayList arrayList;
        ArrayList arrayList2 = (ArrayList) list;
        a aVar = null;
        u uVar = null;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            d dVar = (d) arrayList2.get(size);
            if (dVar instanceof u) {
                u uVar2 = (u) dVar;
                if (uVar2.f5982c == 2) {
                    uVar = uVar2;
                }
            }
        }
        if (uVar != null) {
            uVar.d(this);
        }
        int size2 = list2.size();
        while (true) {
            size2--;
            arrayList = this.f5863g;
            if (size2 < 0) {
                break;
            }
            d dVar2 = (d) list2.get(size2);
            if (dVar2 instanceof u) {
                u uVar3 = (u) dVar2;
                if (uVar3.f5982c == 2) {
                    if (aVar != null) {
                        arrayList.add(aVar);
                    }
                    a aVar2 = new a(uVar3);
                    uVar3.d(this);
                    aVar = aVar2;
                } else if (!(dVar2 instanceof n)) {
                    if (aVar == null) {
                        aVar = new a(uVar);
                    }
                    aVar.f5856a.add((n) dVar2);
                }
            } else if (!(dVar2 instanceof n)) {
                if (aVar == null) {
                    aVar = new a(uVar);
                }
                aVar.f5856a.add((n) dVar2);
            }
        }
        if (aVar != null) {
            arrayList.add(aVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:80:0x020b  */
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
    @Override // g1.f
    public void e(Canvas canvas, Matrix matrix, int i7) {
        int i10;
        float f2;
        BlurMaskFilter blurMaskFilter;
        float[] fArr;
        b bVar = this;
        int i11 = 1;
        float[] fArr2 = (float[]) q1.g.d.get();
        boolean z10 = false;
        fArr2[0] = 0.0f;
        fArr2[1] = 0.0f;
        fArr2[2] = 37394.73f;
        fArr2[3] = 39575.234f;
        matrix.mapPoints(fArr2);
        if (fArr2[0] == fArr2[2] || fArr2[1] == fArr2[3]) {
            return;
        }
        h1.e eVar = bVar.f5866k;
        float fK = (i7 / 255.0f) * eVar.k(eVar.f6125c.d(), eVar.c());
        float f10 = 100.0f;
        PointF pointF = q1.f.f8409a;
        int iMax = Math.max(0, Math.min(255, (int) ((fK / 100.0f) * 255.0f)));
        f1.a aVar = bVar.f5865i;
        aVar.setAlpha(iMax);
        aVar.setStrokeWidth(q1.g.d(matrix) * bVar.j.k());
        if (aVar.getStrokeWidth() <= 0.0f) {
            return;
        }
        ArrayList arrayList = bVar.f5867l;
        if (!arrayList.isEmpty()) {
            float fD = q1.g.d(matrix);
            int i12 = 0;
            while (true) {
                int size = arrayList.size();
                fArr = bVar.f5864h;
                if (i12 >= size) {
                    break;
                }
                float fFloatValue = ((Float) ((h1.d) arrayList.get(i12)).e()).floatValue();
                fArr[i12] = fFloatValue;
                if (i12 % 2 == 0) {
                    if (fFloatValue < 1.0f) {
                        fArr[i12] = 1.0f;
                    }
                } else if (fFloatValue < 0.1f) {
                    fArr[i12] = 0.1f;
                }
                fArr[i12] = fArr[i12] * fD;
                i12++;
            }
            h1.h hVar = bVar.f5868m;
            aVar.setPathEffect(new DashPathEffect(fArr, hVar == null ? 0.0f : ((Float) hVar.e()).floatValue() * fD));
        }
        h1.r rVar = bVar.f5869n;
        if (rVar != null) {
            aVar.setColorFilter((ColorFilter) rVar.e());
        }
        h1.d dVar = bVar.f5870o;
        if (dVar != null) {
            float fFloatValue2 = ((Float) dVar.e()).floatValue();
            if (fFloatValue2 == 0.0f) {
                aVar.setMaskFilter(null);
            } else if (fFloatValue2 != bVar.f5871p) {
                m1.b bVar2 = bVar.f5862f;
                if (bVar2.A == fFloatValue2) {
                    blurMaskFilter = bVar2.B;
                } else {
                    BlurMaskFilter blurMaskFilter2 = new BlurMaskFilter(fFloatValue2 / 2.0f, BlurMaskFilter.Blur.NORMAL);
                    bVar2.B = blurMaskFilter2;
                    bVar2.A = fFloatValue2;
                    blurMaskFilter = blurMaskFilter2;
                }
                aVar.setMaskFilter(blurMaskFilter);
            }
            bVar.f5871p = fFloatValue2;
        }
        h1.g gVar = bVar.f5872q;
        if (gVar != null) {
            gVar.a(aVar);
        }
        int i13 = 0;
        while (true) {
            ArrayList arrayList2 = bVar.f5863g;
            if (i13 >= arrayList2.size()) {
                return;
            }
            a aVar2 = (a) arrayList2.get(i13);
            u uVar = aVar2.f5857b;
            Path path = bVar.f5859b;
            ArrayList arrayList3 = aVar2.f5856a;
            if (uVar != null) {
                path.reset();
                for (int size2 = arrayList3.size() - i11; size2 >= 0; size2--) {
                    path.addPath(((n) arrayList3.get(size2)).f(), matrix);
                }
                u uVar2 = aVar2.f5857b;
                float fFloatValue3 = ((Float) uVar2.d.e()).floatValue() / f10;
                float fFloatValue4 = ((Float) uVar2.f5983e.e()).floatValue() / f10;
                float fFloatValue5 = ((Float) uVar2.f5984f.e()).floatValue() / 360.0f;
                if (fFloatValue3 >= 0.01f || fFloatValue4 <= 0.99f) {
                    PathMeasure pathMeasure = bVar.f5858a;
                    pathMeasure.setPath(path, z10);
                    float length = pathMeasure.getLength();
                    while (pathMeasure.nextContour()) {
                        length = pathMeasure.getLength() + length;
                    }
                    float f11 = fFloatValue5 * length;
                    float f12 = (fFloatValue3 * length) + f11;
                    float fMin = Math.min((fFloatValue4 * length) + f11, (f12 + length) - 1.0f);
                    int size3 = arrayList3.size() - i11;
                    float f13 = 0.0f;
                    while (size3 >= 0) {
                        int i14 = i11;
                        Path path2 = bVar.f5860c;
                        path2.set(((n) arrayList3.get(size3)).f());
                        path2.transform(matrix);
                        pathMeasure.setPath(path2, z10);
                        float length2 = pathMeasure.getLength();
                        if (fMin > length) {
                            float f14 = fMin - length;
                            if (f14 >= f13 + length2 || f13 >= f14) {
                                f2 = f13 + length2;
                                if (f2 < f12 && f13 <= fMin) {
                                    if (f2 > fMin || f12 >= f13) {
                                        q1.g.a(path2, f12 < f13 ? 0.0f : (f12 - f13) / length2, fMin > f2 ? 1.0f : (fMin - f13) / length2, 0.0f);
                                        canvas.drawPath(path2, aVar);
                                    } else {
                                        canvas.drawPath(path2, aVar);
                                    }
                                }
                            } else {
                                q1.g.a(path2, f12 > length ? (f12 - length) / length2 : 0.0f, Math.min(f14 / length2, 1.0f), 0.0f);
                                canvas.drawPath(path2, aVar);
                            }
                        } else {
                            f2 = f13 + length2;
                            if (f2 < f12) {
                            }
                        }
                        f13 += length2;
                        size3--;
                        bVar = this;
                        i11 = i14;
                        z10 = false;
                    }
                } else {
                    canvas.drawPath(path, aVar);
                }
                i10 = i11;
            } else {
                i10 = i11;
                path.reset();
                for (int size4 = arrayList3.size() - 1; size4 >= 0; size4--) {
                    path.addPath(((n) arrayList3.get(size4)).f(), matrix);
                }
                canvas.drawPath(path, aVar);
            }
            i13++;
            bVar = this;
            i11 = i10;
            z10 = false;
            f10 = 100.0f;
        }
    }

    @Override // j1.f
    public void g(ColorFilter colorFilter, q8.b bVar) {
        PointF pointF = a0.f2762a;
        if (colorFilter == 4) {
            this.f5866k.j(bVar);
            return;
        }
        if (colorFilter == a0.f2773n) {
            this.j.j(bVar);
            return;
        }
        ColorFilter colorFilter2 = a0.F;
        m1.b bVar2 = this.f5862f;
        if (colorFilter == colorFilter2) {
            h1.r rVar = this.f5869n;
            if (rVar != null) {
                bVar2.o(rVar);
            }
            h1.r rVar2 = new h1.r(bVar, null);
            this.f5869n = rVar2;
            rVar2.a(this);
            bVar2.d(this.f5869n);
            return;
        }
        if (colorFilter == a0.f2765e) {
            h1.d dVar = this.f5870o;
            if (dVar != null) {
                dVar.j(bVar);
                return;
            }
            h1.r rVar3 = new h1.r(bVar, null);
            this.f5870o = rVar3;
            rVar3.a(this);
            bVar2.d(this.f5870o);
            return;
        }
        h1.g gVar = this.f5872q;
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

    @Override // j1.f
    public final void h(j1.e eVar, int i7, ArrayList arrayList, j1.e eVar2) {
        q1.f.f(eVar, i7, arrayList, eVar2, this);
    }
}
