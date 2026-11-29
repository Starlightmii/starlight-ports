package k7;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class g implements e, l7.a, k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f6639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f1.a f6640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q7.b f6641c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f6642e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f6643f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final l7.d f6644g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final l7.d f6645h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public l7.p f6646i;
    public final com.oplus.anim.i j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public l7.c f6647k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f6648l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final l7.f f6649m;

    public g(com.oplus.anim.i iVar, q7.b bVar, p7.l lVar) {
        Path path = new Path();
        this.f6639a = path;
        this.f6640b = new f1.a(1, 1);
        this.f6643f = new ArrayList();
        this.f6641c = bVar;
        this.d = lVar.f8267c;
        this.f6642e = lVar.f8269f;
        this.j = iVar;
        if (bVar.l() != null) {
            l7.c cVarA = ((o7.b) bVar.l().f8511a).a();
            this.f6647k = cVarA;
            cVarA.a(this);
            bVar.d(this.f6647k);
        }
        if (bVar.m() != null) {
            this.f6649m = new l7.f(this, bVar, bVar.m());
        }
        o7.a aVar = lVar.d;
        if (aVar == null) {
            this.f6644g = null;
            this.f6645h = null;
            return;
        }
        o7.a aVar2 = lVar.f8268e;
        path.setFillType(lVar.f8266b);
        l7.c cVarA2 = aVar.a();
        this.f6644g = (l7.d) cVarA2;
        cVarA2.a(this);
        bVar.d(cVarA2);
        l7.c cVarA3 = aVar2.a();
        this.f6645h = (l7.d) cVarA3;
        cVarA3.a(this);
        bVar.d(cVarA3);
    }

    @Override // k7.e
    public final void a(RectF rectF, Matrix matrix, boolean z10) {
        Path path = this.f6639a;
        path.reset();
        int i7 = 0;
        while (true) {
            ArrayList arrayList = this.f6643f;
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
        this.j.invalidateSelf();
    }

    @Override // k7.c
    public final void c(List list, List list2) {
        for (int i7 = 0; i7 < list2.size(); i7++) {
            c cVar = (c) list2.get(i7);
            if (cVar instanceof m) {
                this.f6643f.add((m) cVar);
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
    @Override // k7.e
    public final void e(Canvas canvas, Matrix matrix, int i7) {
        BlurMaskFilter blurMaskFilter;
        if (this.f6642e) {
            return;
        }
        l7.d dVar = this.f6644g;
        int iL = dVar.l(dVar.b(), dVar.d());
        int iIntValue = (int) ((((i7 / 255.0f) * ((Integer) this.f6645h.f()).intValue()) / 100.0f) * 255.0f);
        PointF pointF = u7.e.f9682a;
        int i10 = 0;
        int iMax = (Math.max(0, Math.min(255, iIntValue)) << 24) | (iL & 16777215);
        f1.a aVar = this.f6640b;
        aVar.setColor(iMax);
        l7.p pVar = this.f6646i;
        if (pVar != null) {
            aVar.setColorFilter((ColorFilter) pVar.f());
        }
        l7.c cVar = this.f6647k;
        if (cVar != null) {
            float fFloatValue = ((Float) cVar.f()).floatValue();
            if (fFloatValue == 0.0f) {
                aVar.setMaskFilter(null);
            } else if (fFloatValue != this.f6648l) {
                q7.b bVar = this.f6641c;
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
            this.f6648l = fFloatValue;
        }
        l7.f fVar = this.f6649m;
        if (fVar != null) {
            fVar.a(aVar);
        }
        Path path = this.f6639a;
        path.reset();
        while (true) {
            ArrayList arrayList = this.f6643f;
            if (i10 >= arrayList.size()) {
                canvas.drawPath(path, aVar);
                pa.d.e();
                return;
            } else {
                path.addPath(((m) arrayList.get(i10)).f(), matrix);
                i10++;
            }
        }
    }

    @Override // n7.g
    public final void g(n7.f fVar, int i7, ArrayList arrayList, n7.f fVar2) {
        u7.e.e(fVar, i7, arrayList, fVar2, this);
    }

    @Override // k7.c
    public final String getName() {
        return this.d;
    }

    @Override // n7.g
    public final void h(ColorFilter colorFilter, q8.b bVar) {
        PointF pointF = com.oplus.anim.k.f5185a;
        if (colorFilter == 1) {
            this.f6644g.k(bVar);
            return;
        }
        if (colorFilter == 4) {
            this.f6645h.k(bVar);
            return;
        }
        ColorFilter colorFilter2 = com.oplus.anim.k.F;
        q7.b bVar2 = this.f6641c;
        if (colorFilter == colorFilter2) {
            l7.p pVar = this.f6646i;
            if (pVar != null) {
                bVar2.p(pVar);
            }
            l7.p pVar2 = new l7.p(bVar, null);
            this.f6646i = pVar2;
            pVar2.a(this);
            bVar2.d(this.f6646i);
            return;
        }
        if (colorFilter == com.oplus.anim.k.f5188e) {
            l7.c cVar = this.f6647k;
            if (cVar != null) {
                cVar.k(bVar);
                return;
            }
            l7.p pVar3 = new l7.p(bVar, null);
            this.f6647k = pVar3;
            pVar3.a(this);
            bVar2.d(this.f6647k);
            return;
        }
        l7.f fVar = this.f6649m;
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
