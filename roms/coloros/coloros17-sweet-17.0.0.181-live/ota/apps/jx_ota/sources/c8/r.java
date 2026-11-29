package c8;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class r implements e, n, j, d8.a, k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matrix f2858a = new Matrix();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path f2859b = new Path();
    public final com.oplus.anim.i c;
    public final i8.c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f2860e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f2861f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d8.i f2862g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d8.i f2863h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final d8.q f2864i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public d f2865j;

    public r(com.oplus.anim.i iVar, i8.c cVar, h8.i iVar2) {
        this.c = iVar;
        this.d = cVar;
        this.f2860e = (String) iVar2.f9544b;
        this.f2861f = iVar2.d;
        d8.e eVarC = iVar2.c.c();
        this.f2862g = (d8.i) eVarC;
        cVar.d(eVarC);
        eVarC.a(this);
        d8.e eVarC2 = ((g8.b) iVar2.f9545e).c();
        this.f2863h = (d8.i) eVarC2;
        cVar.d(eVarC2);
        eVarC2.a(this);
        g8.d dVar = (g8.d) iVar2.f9546f;
        dVar.getClass();
        d8.q qVar = new d8.q(dVar);
        this.f2864i = qVar;
        qVar.a(cVar);
        qVar.b(this);
    }

    @Override // c8.e
    public final void a(RectF rectF, Matrix matrix, boolean z10) {
        this.f2865j.a(rectF, matrix, z10);
    }

    @Override // d8.a
    public final void b() {
        this.c.invalidateSelf();
    }

    @Override // c8.c
    public final void c(List list, List list2) {
        this.f2865j.c(list, list2);
    }

    @Override // c8.j
    public final void d(ListIterator listIterator) {
        if (this.f2865j != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add((c) listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.f2865j = new d(this.c, this.d, "Repeater", this.f2861f, arrayList, null);
    }

    @Override // c8.e
    public final void e(Canvas canvas, Matrix matrix, int i9) {
        float fFloatValue = ((Float) this.f2862g.f()).floatValue();
        float fFloatValue2 = ((Float) this.f2863h.f()).floatValue();
        d8.q qVar = this.f2864i;
        float fFloatValue3 = ((Float) ((d8.e) qVar.f8535k).f()).floatValue() / 100.0f;
        float fFloatValue4 = ((Float) ((d8.e) qVar.f8536l).f()).floatValue() / 100.0f;
        for (int i10 = ((int) fFloatValue) - 1; i10 >= 0; i10--) {
            Matrix matrix2 = this.f2858a;
            matrix2.set(matrix);
            float f3 = i10;
            matrix2.preConcat(qVar.h(f3 + fFloatValue2));
            this.f2865j.e(canvas, matrix2, (int) (l8.e.d(fFloatValue3, fFloatValue4, f3 / fFloatValue) * i9));
        }
    }

    @Override // c8.n
    public final Path f() {
        Path pathF = this.f2865j.f();
        Path path = this.f2859b;
        path.reset();
        float fFloatValue = ((Float) this.f2862g.f()).floatValue();
        float fFloatValue2 = ((Float) this.f2863h.f()).floatValue();
        for (int i9 = ((int) fFloatValue) - 1; i9 >= 0; i9--) {
            Matrix matrix = this.f2858a;
            matrix.set(this.f2864i.h(i9 + fFloatValue2));
            path.addPath(pathF, matrix);
        }
        return path;
    }

    @Override // f8.g
    public final void g(ColorFilter colorFilter, com.oplus.drs.core.rt.c cVar) {
        if (this.f2864i.c(colorFilter, cVar)) {
            return;
        }
        if (colorFilter == com.oplus.anim.k.f7295p) {
            this.f2862g.k(cVar);
        } else if (colorFilter == com.oplus.anim.k.f7296q) {
            this.f2863h.k(cVar);
        }
    }

    @Override // c8.c
    public final String getName() {
        return this.f2860e;
    }

    @Override // f8.g
    public final void h(f8.f fVar, int i9, ArrayList arrayList, f8.f fVar2) {
        l8.e.e(fVar, i9, arrayList, fVar2, this);
        for (int i10 = 0; i10 < this.f2865j.f2783h.size(); i10++) {
            c cVar = (c) this.f2865j.f2783h.get(i10);
            if (cVar instanceof k) {
                l8.e.e(fVar, i9, arrayList, fVar2, (k) cVar);
            }
        }
    }
}
