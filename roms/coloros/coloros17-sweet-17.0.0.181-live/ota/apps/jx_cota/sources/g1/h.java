package g1;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.airbnb.lottie.a0;
import com.airbnb.lottie.x;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class h implements f, h1.a, l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f5890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f1.a f5891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m1.b f5892c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f5893e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f5894f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final h1.e f5895g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final h1.e f5896h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public h1.r f5897i;
    public final x j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public h1.d f5898k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f5899l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final h1.g f5900m;

    public h(x xVar, m1.b bVar, l1.l lVar) {
        a0.a aVar;
        Path path = new Path();
        this.f5890a = path;
        f1.a aVar2 = new f1.a(1, 0);
        this.f5891b = aVar2;
        this.f5894f = new ArrayList();
        this.f5892c = bVar;
        this.d = lVar.f6925c;
        this.f5893e = lVar.f6927f;
        this.j = xVar;
        if (bVar.k() != null) {
            h1.d dVarA = ((k1.b) bVar.k().f7224b).a();
            this.f5898k = dVarA;
            dVarA.a(this);
            bVar.d(this.f5898k);
        }
        if (bVar.l() != null) {
            this.f5900m = new h1.g(this, bVar, bVar.l());
        }
        k1.a aVar3 = lVar.d;
        if (aVar3 == null) {
            this.f5895g = null;
            this.f5896h = null;
            return;
        }
        k1.a aVar4 = lVar.f6926e;
        int iC = n.f.c(bVar.f7108p.f7141y);
        if (iC == 2) {
            aVar = a0.a.f4b;
        } else if (iC == 3) {
            aVar = a0.a.f5c;
        } else if (iC == 4) {
            aVar = a0.a.d;
        } else if (iC != 5) {
            aVar = iC != 16 ? null : a0.a.f3a;
        } else {
            aVar = a0.a.f6e;
        }
        int i7 = a0.i.f13a;
        a0.h.a(aVar2, aVar != null ? a0.b.a(aVar) : null);
        path.setFillType(lVar.f6924b);
        h1.d dVarA2 = aVar3.a();
        this.f5895g = (h1.e) dVarA2;
        dVarA2.a(this);
        bVar.d(dVarA2);
        h1.d dVarA3 = aVar4.a();
        this.f5896h = (h1.e) dVarA3;
        dVarA3.a(this);
        bVar.d(dVarA3);
    }

    @Override // g1.f
    public final void a(RectF rectF, Matrix matrix, boolean z10) {
        Path path = this.f5890a;
        path.reset();
        int i7 = 0;
        while (true) {
            ArrayList arrayList = this.f5894f;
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
        this.j.invalidateSelf();
    }

    @Override // g1.d
    public final void c(List list, List list2) {
        for (int i7 = 0; i7 < list2.size(); i7++) {
            d dVar = (d) list2.get(i7);
            if (dVar instanceof n) {
                this.f5894f.add((n) dVar);
            }
        }
    }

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
    public final void e(Canvas canvas, Matrix matrix, int i7) {
        BlurMaskFilter blurMaskFilter;
        if (this.f5893e) {
            return;
        }
        h1.e eVar = this.f5895g;
        int iK = eVar.k(eVar.f6125c.d(), eVar.c());
        int iIntValue = (int) ((((i7 / 255.0f) * ((Integer) this.f5896h.e()).intValue()) / 100.0f) * 255.0f);
        PointF pointF = q1.f.f8409a;
        int i10 = 0;
        int iMax = (Math.max(0, Math.min(255, iIntValue)) << 24) | (iK & 16777215);
        f1.a aVar = this.f5891b;
        aVar.setColor(iMax);
        h1.r rVar = this.f5897i;
        if (rVar != null) {
            aVar.setColorFilter((ColorFilter) rVar.e());
        }
        h1.d dVar = this.f5898k;
        if (dVar != null) {
            float fFloatValue = ((Float) dVar.e()).floatValue();
            if (fFloatValue == 0.0f) {
                aVar.setMaskFilter(null);
            } else if (fFloatValue != this.f5899l) {
                m1.b bVar = this.f5892c;
                if (bVar.A == fFloatValue) {
                    blurMaskFilter = bVar.B;
                } else {
                    BlurMaskFilter blurMaskFilter2 = new BlurMaskFilter(fFloatValue / 2.0f, BlurMaskFilter.Blur.NORMAL);
                    bVar.B = blurMaskFilter2;
                    bVar.A = fFloatValue;
                    blurMaskFilter = blurMaskFilter2;
                }
                aVar.setMaskFilter(blurMaskFilter);
            }
            this.f5899l = fFloatValue;
        }
        h1.g gVar = this.f5900m;
        if (gVar != null) {
            gVar.a(aVar);
        }
        Path path = this.f5890a;
        path.reset();
        while (true) {
            ArrayList arrayList = this.f5894f;
            if (i10 >= arrayList.size()) {
                canvas.drawPath(path, aVar);
                return;
            } else {
                path.addPath(((n) arrayList.get(i10)).f(), matrix);
                i10++;
            }
        }
    }

    @Override // j1.f
    public final void g(ColorFilter colorFilter, q8.b bVar) {
        PointF pointF = a0.f2762a;
        if (colorFilter == 1) {
            this.f5895g.j(bVar);
            return;
        }
        if (colorFilter == 4) {
            this.f5896h.j(bVar);
            return;
        }
        ColorFilter colorFilter2 = a0.F;
        m1.b bVar2 = this.f5892c;
        if (colorFilter == colorFilter2) {
            h1.r rVar = this.f5897i;
            if (rVar != null) {
                bVar2.o(rVar);
            }
            h1.r rVar2 = new h1.r(bVar, null);
            this.f5897i = rVar2;
            rVar2.a(this);
            bVar2.d(this.f5897i);
            return;
        }
        if (colorFilter == a0.f2765e) {
            h1.d dVar = this.f5898k;
            if (dVar != null) {
                dVar.j(bVar);
                return;
            }
            h1.r rVar3 = new h1.r(bVar, null);
            this.f5898k = rVar3;
            rVar3.a(this);
            bVar2.d(this.f5898k);
            return;
        }
        h1.g gVar = this.f5900m;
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
        return this.d;
    }

    @Override // j1.f
    public final void h(j1.e eVar, int i7, ArrayList arrayList, j1.e eVar2) {
        q1.f.f(eVar, i7, arrayList, eVar2, this);
    }
}
