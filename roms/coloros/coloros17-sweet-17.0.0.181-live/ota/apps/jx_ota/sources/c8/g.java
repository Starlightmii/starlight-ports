package c8;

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
public final class g implements e, d8.a, k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f2793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b8.a f2794b;
    public final i8.c c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f2795e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f2796f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d8.f f2797g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d8.f f2798h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public d8.r f2799i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.oplus.anim.i f2800j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public d8.e f2801k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f2802l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final d8.h f2803m;

    public g(com.oplus.anim.i iVar, i8.c cVar, h8.l lVar) {
        Path path = new Path();
        this.f2793a = path;
        this.f2794b = new b8.a(1, 0);
        this.f2796f = new ArrayList();
        this.c = cVar;
        this.d = lVar.c;
        this.f2795e = lVar.f9553f;
        this.f2800j = iVar;
        if (cVar.l() != null) {
            d8.e eVarC = ((g8.b) cVar.l().f10401b).c();
            this.f2801k = eVarC;
            eVarC.a(this);
            cVar.d(this.f2801k);
        }
        if (cVar.m() != null) {
            this.f2803m = new d8.h(this, cVar, cVar.m());
        }
        g8.a aVar = lVar.d;
        if (aVar == null) {
            this.f2797g = null;
            this.f2798h = null;
            return;
        }
        g8.a aVar2 = lVar.f9552e;
        path.setFillType(lVar.f9551b);
        d8.e eVarC2 = aVar.c();
        this.f2797g = (d8.f) eVarC2;
        eVarC2.a(this);
        cVar.d(eVarC2);
        d8.e eVarC3 = aVar2.c();
        this.f2798h = (d8.f) eVarC3;
        eVarC3.a(this);
        cVar.d(eVarC3);
    }

    @Override // c8.e
    public final void a(RectF rectF, Matrix matrix, boolean z10) {
        Path path = this.f2793a;
        path.reset();
        int i9 = 0;
        while (true) {
            ArrayList arrayList = this.f2796f;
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
        this.f2800j.invalidateSelf();
    }

    @Override // c8.c
    public final void c(List list, List list2) {
        for (int i9 = 0; i9 < list2.size(); i9++) {
            c cVar = (c) list2.get(i9);
            if (cVar instanceof n) {
                this.f2796f.add((n) cVar);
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
    @Override // c8.e
    public final void e(Canvas canvas, Matrix matrix, int i9) {
        BlurMaskFilter blurMaskFilter;
        if (this.f2795e) {
            return;
        }
        d8.f fVar = this.f2797g;
        int iL = fVar.l(fVar.b(), fVar.d());
        int iIntValue = (int) ((((i9 / 255.0f) * ((Integer) this.f2798h.f()).intValue()) / 100.0f) * 255.0f);
        PointF pointF = l8.e.f11409a;
        int i10 = 0;
        int iMax = (Math.max(0, Math.min(255, iIntValue)) << 24) | (iL & 16777215);
        b8.a aVar = this.f2794b;
        aVar.setColor(iMax);
        d8.r rVar = this.f2799i;
        if (rVar != null) {
            aVar.setColorFilter((ColorFilter) rVar.f());
        }
        d8.e eVar = this.f2801k;
        if (eVar != null) {
            float fFloatValue = ((Float) eVar.f()).floatValue();
            if (fFloatValue == 0.0f) {
                aVar.setMaskFilter(null);
            } else if (fFloatValue != this.f2802l) {
                i8.c cVar = this.c;
                if (cVar.A == fFloatValue) {
                    blurMaskFilter = cVar.B;
                } else {
                    BlurMaskFilter blurMaskFilter2 = new BlurMaskFilter(fFloatValue / 2.0f, BlurMaskFilter.Blur.NORMAL);
                    cVar.B = blurMaskFilter2;
                    cVar.A = fFloatValue;
                    blurMaskFilter = blurMaskFilter2;
                }
                aVar.setMaskFilter(blurMaskFilter);
            }
            this.f2802l = fFloatValue;
        }
        d8.h hVar = this.f2803m;
        if (hVar != null) {
            hVar.a(aVar);
        }
        Path path = this.f2793a;
        path.reset();
        while (true) {
            ArrayList arrayList = this.f2796f;
            if (i10 >= arrayList.size()) {
                canvas.drawPath(path, aVar);
                re.c.x();
                return;
            } else {
                path.addPath(((n) arrayList.get(i10)).f(), matrix);
                i10++;
            }
        }
    }

    @Override // f8.g
    public final void g(ColorFilter colorFilter, com.oplus.drs.core.rt.c cVar) {
        PointF pointF = com.oplus.anim.k.f7282a;
        if (colorFilter == 1) {
            this.f2797g.k(cVar);
            return;
        }
        if (colorFilter == 4) {
            this.f2798h.k(cVar);
            return;
        }
        ColorFilter colorFilter2 = com.oplus.anim.k.F;
        i8.c cVar2 = this.c;
        if (colorFilter == colorFilter2) {
            d8.r rVar = this.f2799i;
            if (rVar != null) {
                cVar2.p(rVar);
            }
            d8.r rVar2 = new d8.r(cVar, null);
            this.f2799i = rVar2;
            rVar2.a(this);
            cVar2.d(this.f2799i);
            return;
        }
        if (colorFilter == com.oplus.anim.k.f7284e) {
            d8.e eVar = this.f2801k;
            if (eVar != null) {
                eVar.k(cVar);
                return;
            }
            d8.r rVar3 = new d8.r(cVar, null);
            this.f2801k = rVar3;
            rVar3.a(this);
            cVar2.d(this.f2801k);
            return;
        }
        d8.h hVar = this.f2803m;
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
        return this.d;
    }

    @Override // f8.g
    public final void h(f8.f fVar, int i9, ArrayList arrayList, f8.f fVar2) {
        l8.e.e(fVar, i9, arrayList, fVar2, this);
    }
}
