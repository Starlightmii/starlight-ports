package k7;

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
public final class p implements e, m, j, l7.a, k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matrix f6704a = new Matrix();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path f6705b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.oplus.anim.i f6706c;
    public final q7.b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f6707e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f6708f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final l7.g f6709g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final l7.g f6710h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final l7.o f6711i;
    public d j;

    public p(com.oplus.anim.i iVar, q7.b bVar, p7.i iVar2) {
        this.f6706c = iVar;
        this.d = bVar;
        this.f6707e = iVar2.f8257b;
        this.f6708f = iVar2.d;
        l7.c cVarA = iVar2.f8258c.a();
        this.f6709g = (l7.g) cVarA;
        bVar.d(cVarA);
        cVarA.a(this);
        l7.c cVarA2 = ((o7.b) iVar2.f8259e).a();
        this.f6710h = (l7.g) cVarA2;
        bVar.d(cVarA2);
        cVarA2.a(this);
        o7.d dVar = (o7.d) iVar2.f8260f;
        dVar.getClass();
        l7.o oVar = new l7.o(dVar);
        this.f6711i = oVar;
        oVar.a(bVar);
        oVar.b(this);
    }

    @Override // k7.e
    public final void a(RectF rectF, Matrix matrix, boolean z10) {
        this.j.a(rectF, matrix, z10);
    }

    @Override // l7.a
    public final void b() {
        this.f6706c.invalidateSelf();
    }

    @Override // k7.c
    public final void c(List list, List list2) {
        this.j.c(list, list2);
    }

    @Override // k7.j
    public final void d(ListIterator listIterator) {
        if (this.j != null) {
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
        this.j = new d(this.f6706c, this.d, "Repeater", this.f6708f, arrayList, null);
    }

    @Override // k7.e
    public final void e(Canvas canvas, Matrix matrix, int i7) {
        float fFloatValue = ((Float) this.f6709g.f()).floatValue();
        float fFloatValue2 = ((Float) this.f6710h.f()).floatValue();
        l7.o oVar = this.f6711i;
        float fFloatValue3 = ((Float) oVar.f7048m.f()).floatValue() / 100.0f;
        float fFloatValue4 = ((Float) oVar.f7049n.f()).floatValue() / 100.0f;
        for (int i10 = ((int) fFloatValue) - 1; i10 >= 0; i10--) {
            Matrix matrix2 = this.f6704a;
            matrix2.set(matrix);
            float f2 = i10;
            matrix2.preConcat(oVar.f(f2 + fFloatValue2));
            this.j.e(canvas, matrix2, (int) (u7.e.d(fFloatValue3, fFloatValue4, f2 / fFloatValue) * i7));
        }
    }

    @Override // k7.m
    public final Path f() {
        Path pathF = this.j.f();
        Path path = this.f6705b;
        path.reset();
        float fFloatValue = ((Float) this.f6709g.f()).floatValue();
        float fFloatValue2 = ((Float) this.f6710h.f()).floatValue();
        for (int i7 = ((int) fFloatValue) - 1; i7 >= 0; i7--) {
            Matrix matrix = this.f6704a;
            matrix.set(this.f6711i.f(i7 + fFloatValue2));
            path.addPath(pathF, matrix);
        }
        return path;
    }

    @Override // n7.g
    public final void g(n7.f fVar, int i7, ArrayList arrayList, n7.f fVar2) {
        u7.e.e(fVar, i7, arrayList, fVar2, this);
        for (int i10 = 0; i10 < this.j.f6629h.size(); i10++) {
            c cVar = (c) this.j.f6629h.get(i10);
            if (cVar instanceof k) {
                u7.e.e(fVar, i7, arrayList, fVar2, (k) cVar);
            }
        }
    }

    @Override // k7.c
    public final String getName() {
        return this.f6707e;
    }

    @Override // n7.g
    public final void h(ColorFilter colorFilter, q8.b bVar) {
        if (this.f6711i.c(colorFilter, bVar)) {
            return;
        }
        if (colorFilter == com.oplus.anim.k.f5198p) {
            this.f6709g.k(bVar);
        } else if (colorFilter == com.oplus.anim.k.f5199q) {
            this.f6710h.k(bVar);
        }
    }
}
