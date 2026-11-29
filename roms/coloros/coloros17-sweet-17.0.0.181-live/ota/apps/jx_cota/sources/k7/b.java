package k7;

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
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements l7.a, k, e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.oplus.anim.i f6611e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q7.b f6612f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f6614h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final f1.a f6615i;
    public final l7.g j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final l7.d f6616k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f6617l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final l7.g f6618m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public l7.p f6619n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public l7.c f6620o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f6621p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final l7.f f6622q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PathMeasure f6608a = new PathMeasure();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path f6609b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Path f6610c = new Path();
    public final RectF d = new RectF();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f6613g = new ArrayList();

    public b(com.oplus.anim.i iVar, q7.b bVar, Paint.Cap cap, Paint.Join join, float f2, o7.a aVar, o7.b bVar2, ArrayList arrayList, o7.b bVar3) {
        f1.a aVar2 = new f1.a(1, 1);
        this.f6615i = aVar2;
        this.f6621p = 0.0f;
        this.f6611e = iVar;
        this.f6612f = bVar;
        aVar2.setStyle(Paint.Style.STROKE);
        aVar2.setStrokeCap(cap);
        aVar2.setStrokeJoin(join);
        aVar2.setStrokeMiter(f2);
        this.f6616k = (l7.d) aVar.a();
        this.j = (l7.g) bVar2.a();
        if (bVar3 == null) {
            this.f6618m = null;
        } else {
            this.f6618m = (l7.g) bVar3.a();
        }
        this.f6617l = new ArrayList(arrayList.size());
        this.f6614h = new float[arrayList.size()];
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            this.f6617l.add(((o7.b) arrayList.get(i7)).a());
        }
        bVar.d(this.f6616k);
        bVar.d(this.j);
        for (int i10 = 0; i10 < this.f6617l.size(); i10++) {
            bVar.d((l7.c) this.f6617l.get(i10));
        }
        l7.g gVar = this.f6618m;
        if (gVar != null) {
            bVar.d(gVar);
        }
        this.f6616k.a(this);
        this.j.a(this);
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            ((l7.c) this.f6617l.get(i11)).a(this);
        }
        l7.g gVar2 = this.f6618m;
        if (gVar2 != null) {
            gVar2.a(this);
        }
        if (bVar.l() != null) {
            l7.c cVarA = ((o7.b) bVar.l().f8511a).a();
            this.f6620o = cVarA;
            cVarA.a(this);
            bVar.d(this.f6620o);
        }
        if (bVar.m() != null) {
            this.f6622q = new l7.f(this, bVar, bVar.m());
        }
    }

    @Override // k7.e
    public final void a(RectF rectF, Matrix matrix, boolean z10) {
        Path path = this.f6609b;
        path.reset();
        int i7 = 0;
        while (true) {
            ArrayList arrayList = this.f6613g;
            if (i7 >= arrayList.size()) {
                RectF rectF2 = this.d;
                path.computeBounds(rectF2, false);
                float fL = this.j.l() / 2.0f;
                rectF2.set(rectF2.left - fL, rectF2.top - fL, rectF2.right + fL, rectF2.bottom + fL);
                rectF.set(rectF2);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                pa.d.e();
                return;
            }
            a aVar = (a) arrayList.get(i7);
            for (int i10 = 0; i10 < aVar.f6606a.size(); i10++) {
                path.addPath(((m) aVar.f6606a.get(i10)).f(), matrix);
            }
            i7++;
        }
    }

    @Override // l7.a
    public final void b() {
        this.f6611e.invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0050  */
    /* JADX WARN: Code duplicated, block: B:25:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0056  */
    /* JADX WARN: Code duplicated, block: B:39:0x0062 A[SYNTHETIC] */
    @Override // k7.c
    public final void c(List list, List list2) {
        ArrayList arrayList;
        ArrayList arrayList2 = (ArrayList) list;
        a aVar = null;
        t tVar = null;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            c cVar = (c) arrayList2.get(size);
            if (cVar instanceof t) {
                t tVar2 = (t) cVar;
                if (tVar2.f6727c == 2) {
                    tVar = tVar2;
                }
            }
        }
        if (tVar != null) {
            tVar.d(this);
        }
        int size2 = list2.size();
        while (true) {
            size2--;
            arrayList = this.f6613g;
            if (size2 < 0) {
                break;
            }
            c cVar2 = (c) list2.get(size2);
            if (cVar2 instanceof t) {
                t tVar3 = (t) cVar2;
                if (tVar3.f6727c == 2) {
                    if (aVar != null) {
                        arrayList.add(aVar);
                    }
                    a aVar2 = new a(tVar3);
                    tVar3.d(this);
                    aVar = aVar2;
                } else if (!(cVar2 instanceof m)) {
                    if (aVar == null) {
                        aVar = new a(tVar);
                    }
                    aVar.f6606a.add((m) cVar2);
                }
            } else if (!(cVar2 instanceof m)) {
                if (aVar == null) {
                    aVar = new a(tVar);
                }
                aVar.f6606a.add((m) cVar2);
            }
        }
        if (aVar != null) {
            arrayList.add(aVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:80:0x0214  */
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
    @Override // k7.e
    public void e(Canvas canvas, Matrix matrix, int i7) {
        float[] fArr;
        int i10;
        float f2;
        BlurMaskFilter blurMaskFilter;
        b bVar = this;
        int i11 = 1;
        float[] fArr2 = (float[]) u7.f.d.get();
        boolean z10 = false;
        fArr2[0] = 0.0f;
        fArr2[1] = 0.0f;
        fArr2[2] = 37394.73f;
        fArr2[3] = 39575.234f;
        matrix.mapPoints(fArr2);
        if (fArr2[0] == fArr2[2] || fArr2[1] == fArr2[3]) {
            pa.d.e();
            return;
        }
        l7.d dVar = bVar.f6616k;
        float fL = (i7 / 255.0f) * dVar.l(dVar.b(), dVar.d());
        float f10 = 100.0f;
        PointF pointF = u7.e.f9682a;
        int iMax = Math.max(0, Math.min(255, (int) ((fL / 100.0f) * 255.0f)));
        f1.a aVar = bVar.f6615i;
        aVar.setAlpha(iMax);
        aVar.setStrokeWidth(u7.f.e(matrix) * bVar.j.l());
        if (aVar.getStrokeWidth() <= 0.0f) {
            pa.d.e();
            return;
        }
        ArrayList arrayList = bVar.f6617l;
        if (arrayList.isEmpty()) {
            pa.d.e();
        } else {
            float fE = u7.f.e(matrix);
            int i12 = 0;
            while (true) {
                int size = arrayList.size();
                fArr = bVar.f6614h;
                if (i12 >= size) {
                    break;
                }
                float fFloatValue = ((Float) ((l7.c) arrayList.get(i12)).f()).floatValue();
                fArr[i12] = fFloatValue;
                if (i12 % 2 == 0) {
                    if (fFloatValue < 1.0f) {
                        fArr[i12] = 1.0f;
                    }
                } else if (fFloatValue < 0.1f) {
                    fArr[i12] = 0.1f;
                }
                fArr[i12] = fArr[i12] * fE;
                i12++;
            }
            l7.g gVar = bVar.f6618m;
            aVar.setPathEffect(new DashPathEffect(fArr, gVar == null ? 0.0f : ((Float) gVar.f()).floatValue() * fE));
            pa.d.e();
        }
        l7.p pVar = bVar.f6619n;
        if (pVar != null) {
            aVar.setColorFilter((ColorFilter) pVar.f());
        }
        l7.c cVar = bVar.f6620o;
        if (cVar != null) {
            float fFloatValue2 = ((Float) cVar.f()).floatValue();
            if (fFloatValue2 == 0.0f) {
                aVar.setMaskFilter(null);
            } else if (fFloatValue2 != bVar.f6621p) {
                q7.b bVar2 = bVar.f6612f;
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
            bVar.f6621p = fFloatValue2;
        }
        l7.f fVar = bVar.f6622q;
        if (fVar != null) {
            fVar.a(aVar);
        }
        int i13 = 0;
        while (true) {
            ArrayList arrayList2 = bVar.f6613g;
            if (i13 >= arrayList2.size()) {
                pa.d.e();
                return;
            }
            a aVar2 = (a) arrayList2.get(i13);
            t tVar = aVar2.f6607b;
            Path path = bVar.f6609b;
            ArrayList arrayList3 = aVar2.f6606a;
            if (tVar != null) {
                path.reset();
                for (int size2 = arrayList3.size() - i11; size2 >= 0; size2--) {
                    path.addPath(((m) arrayList3.get(size2)).f(), matrix);
                }
                t tVar2 = aVar2.f6607b;
                float fFloatValue3 = ((Float) tVar2.d.f()).floatValue() / f10;
                float fFloatValue4 = ((Float) tVar2.f6728e.f()).floatValue() / f10;
                float fFloatValue5 = ((Float) tVar2.f6729f.f()).floatValue() / 360.0f;
                if (fFloatValue3 >= 0.01f || fFloatValue4 <= 0.99f) {
                    PathMeasure pathMeasure = bVar.f6608a;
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
                        Path path2 = bVar.f6610c;
                        path2.set(((m) arrayList3.get(size3)).f());
                        path2.transform(matrix);
                        pathMeasure.setPath(path2, z10);
                        float length2 = pathMeasure.getLength();
                        if (fMin > length) {
                            float f14 = fMin - length;
                            if (f14 >= f13 + length2 || f13 >= f14) {
                                f2 = f13 + length2;
                                if (f2 < f12 && f13 <= fMin) {
                                    if (f2 > fMin || f12 >= f13) {
                                        u7.f.a(path2, f12 < f13 ? 0.0f : (f12 - f13) / length2, fMin > f2 ? 1.0f : (fMin - f13) / length2, 0.0f);
                                        canvas.drawPath(path2, aVar);
                                    } else {
                                        canvas.drawPath(path2, aVar);
                                    }
                                }
                            } else {
                                u7.f.a(path2, f12 > length ? (f12 - length) / length2 : 0.0f, Math.min(f14 / length2, 1.0f), 0.0f);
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
                    i10 = i11;
                    pa.d.e();
                } else {
                    canvas.drawPath(path, aVar);
                    pa.d.e();
                    i10 = i11;
                }
            } else {
                i10 = i11;
                path.reset();
                for (int size4 = arrayList3.size() - 1; size4 >= 0; size4--) {
                    path.addPath(((m) arrayList3.get(size4)).f(), matrix);
                }
                pa.d.e();
                canvas.drawPath(path, aVar);
                pa.d.e();
            }
            i13++;
            bVar = this;
            i11 = i10;
            z10 = false;
            f10 = 100.0f;
        }
    }

    @Override // n7.g
    public final void g(n7.f fVar, int i7, ArrayList arrayList, n7.f fVar2) {
        u7.e.e(fVar, i7, arrayList, fVar2, this);
    }

    @Override // n7.g
    public void h(ColorFilter colorFilter, q8.b bVar) {
        PointF pointF = com.oplus.anim.k.f5185a;
        if (colorFilter == 4) {
            this.f6616k.k(bVar);
            return;
        }
        if (colorFilter == com.oplus.anim.k.f5196n) {
            this.j.k(bVar);
            return;
        }
        ColorFilter colorFilter2 = com.oplus.anim.k.F;
        q7.b bVar2 = this.f6612f;
        if (colorFilter == colorFilter2) {
            l7.p pVar = this.f6619n;
            if (pVar != null) {
                bVar2.p(pVar);
            }
            l7.p pVar2 = new l7.p(bVar, null);
            this.f6619n = pVar2;
            pVar2.a(this);
            bVar2.d(this.f6619n);
            return;
        }
        if (colorFilter == com.oplus.anim.k.f5188e) {
            l7.c cVar = this.f6620o;
            if (cVar != null) {
                cVar.k(bVar);
                return;
            }
            l7.p pVar3 = new l7.p(bVar, null);
            this.f6620o = pVar3;
            pVar3.a(this);
            bVar2.d(this.f6620o);
            return;
        }
        l7.f fVar = this.f6622q;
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
}
