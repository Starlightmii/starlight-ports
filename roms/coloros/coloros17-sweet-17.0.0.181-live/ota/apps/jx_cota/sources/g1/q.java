package g1;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.a0;
import com.airbnb.lottie.x;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class q implements f, n, k, h1.a, l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matrix f5958a = new Matrix();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path f5959b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x f5960c;
    public final m1.b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f5961e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f5962f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final h1.h f5963g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final h1.h f5964h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final h1.q f5965i;
    public e j;

    public q(x xVar, m1.b bVar, l1.i iVar) {
        this.f5960c = xVar;
        this.d = bVar;
        this.f5961e = iVar.f6915b;
        this.f5962f = iVar.d;
        h1.d dVarA = iVar.f6916c.a();
        this.f5963g = (h1.h) dVarA;
        bVar.d(dVarA);
        dVarA.a(this);
        h1.d dVarA2 = ((k1.b) iVar.f6917e).a();
        this.f5964h = (h1.h) dVarA2;
        bVar.d(dVarA2);
        dVarA2.a(this);
        k1.d dVar = (k1.d) iVar.f6918f;
        dVar.getClass();
        h1.q qVar = new h1.q(dVar);
        this.f5965i = qVar;
        qVar.a(bVar);
        qVar.b(this);
    }

    @Override // g1.f
    public final void a(RectF rectF, Matrix matrix, boolean z10) {
        this.j.a(rectF, matrix, z10);
    }

    @Override // h1.a
    public final void b() {
        this.f5960c.invalidateSelf();
    }

    @Override // g1.d
    public final void c(List list, List list2) {
        this.j.c(list, list2);
    }

    @Override // g1.k
    public final void d(ListIterator listIterator) {
        if (this.j != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add((d) listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.j = new e(this.f5960c, this.d, "Repeater", this.f5962f, arrayList, null);
    }

    @Override // g1.f
    public final void e(Canvas canvas, Matrix matrix, int i7) {
        float fFloatValue = ((Float) this.f5963g.e()).floatValue();
        float fFloatValue2 = ((Float) this.f5964h.e()).floatValue();
        h1.q qVar = this.f5965i;
        float fFloatValue3 = ((Float) qVar.f6169m.e()).floatValue() / 100.0f;
        float fFloatValue4 = ((Float) qVar.f6170n.e()).floatValue() / 100.0f;
        for (int i10 = ((int) fFloatValue) - 1; i10 >= 0; i10--) {
            Matrix matrix2 = this.f5958a;
            matrix2.set(matrix);
            float f2 = i10;
            matrix2.preConcat(qVar.f(f2 + fFloatValue2));
            this.j.e(canvas, matrix2, (int) (q1.f.e(fFloatValue3, fFloatValue4, f2 / fFloatValue) * i7));
        }
    }

    @Override // g1.n
    public final Path f() {
        Path pathF = this.j.f();
        Path path = this.f5959b;
        path.reset();
        float fFloatValue = ((Float) this.f5963g.e()).floatValue();
        float fFloatValue2 = ((Float) this.f5964h.e()).floatValue();
        for (int i7 = ((int) fFloatValue) - 1; i7 >= 0; i7--) {
            Matrix matrix = this.f5958a;
            matrix.set(this.f5965i.f(i7 + fFloatValue2));
            path.addPath(pathF, matrix);
        }
        return path;
    }

    @Override // j1.f
    public final void g(ColorFilter colorFilter, q8.b bVar) {
        if (this.f5965i.c(colorFilter, bVar)) {
            return;
        }
        if (colorFilter == a0.f2775p) {
            this.f5963g.j(bVar);
        } else if (colorFilter == a0.f2776q) {
            this.f5964h.j(bVar);
        }
    }

    @Override // g1.d
    public final String getName() {
        return this.f5961e;
    }

    @Override // j1.f
    public final void h(j1.e eVar, int i7, ArrayList arrayList, j1.e eVar2) {
        q1.f.f(eVar, i7, arrayList, eVar2, this);
        for (int i10 = 0; i10 < this.j.f5880h.size(); i10++) {
            d dVar = (d) this.j.f5880h.get(i10);
            if (dVar instanceof l) {
                q1.f.f(eVar, i7, arrayList, eVar2, (l) dVar);
            }
        }
    }
}
