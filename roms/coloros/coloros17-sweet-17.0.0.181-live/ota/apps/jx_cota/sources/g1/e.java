package g1;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.x;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class e implements f, n, h1.a, j1.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f1.a f5874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RectF f5875b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix f5876c;
    public final Path d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f5877e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f5878f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f5879g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f5880h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final x f5881i;
    public ArrayList j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final h1.q f5882k;

    public e(x xVar, m1.b bVar, l1.m mVar, com.airbnb.lottie.j jVar) {
        k1.d dVar;
        String str = mVar.f6928a;
        List list = mVar.f6929b;
        ArrayList arrayList = new ArrayList(list.size());
        int i7 = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            d dVarA = ((l1.b) list.get(i10)).a(xVar, jVar, bVar);
            if (dVarA != null) {
                arrayList.add(dVarA);
            }
        }
        while (true) {
            if (i7 >= list.size()) {
                dVar = null;
                break;
            }
            l1.b bVar2 = (l1.b) list.get(i7);
            if (bVar2 instanceof k1.d) {
                dVar = (k1.d) bVar2;
                break;
            }
            i7++;
        }
        this(xVar, bVar, str, mVar.f6930c, arrayList, dVar);
    }

    @Override // g1.f
    public final void a(RectF rectF, Matrix matrix, boolean z10) {
        Matrix matrix2 = this.f5876c;
        matrix2.set(matrix);
        h1.q qVar = this.f5882k;
        if (qVar != null) {
            matrix2.preConcat(qVar.e());
        }
        RectF rectF2 = this.f5877e;
        rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
        ArrayList arrayList = this.f5880h;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            d dVar = (d) arrayList.get(size);
            if (dVar instanceof f) {
                ((f) dVar).a(rectF2, matrix2, z10);
                rectF.union(rectF2);
            }
        }
    }

    @Override // h1.a
    public final void b() {
        this.f5881i.invalidateSelf();
    }

    @Override // g1.d
    public final void c(List list, List list2) {
        int size = list.size();
        ArrayList arrayList = this.f5880h;
        ArrayList arrayList2 = new ArrayList(arrayList.size() + size);
        arrayList2.addAll(list);
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            d dVar = (d) arrayList.get(size2);
            dVar.c(arrayList2, arrayList.subList(0, size2));
            arrayList2.add(dVar);
        }
    }

    public final List d() {
        if (this.j == null) {
            this.j = new ArrayList();
            int i7 = 0;
            while (true) {
                ArrayList arrayList = this.f5880h;
                if (i7 >= arrayList.size()) {
                    break;
                }
                d dVar = (d) arrayList.get(i7);
                if (dVar instanceof n) {
                    this.j.add((n) dVar);
                }
                i7++;
            }
        }
        return this.j;
    }

    @Override // g1.f
    public final void e(Canvas canvas, Matrix matrix, int i7) {
        if (this.f5879g) {
            return;
        }
        Matrix matrix2 = this.f5876c;
        matrix2.set(matrix);
        h1.q qVar = this.f5882k;
        if (qVar != null) {
            matrix2.preConcat(qVar.e());
            h1.d dVar = qVar.j;
            i7 = (int) (((((dVar == null ? 100 : ((Integer) dVar.e()).intValue()) / 100.0f) * i7) / 255.0f) * 255.0f);
        }
        boolean z10 = this.f5881i.f2877s;
        ArrayList arrayList = this.f5880h;
        boolean z11 = false;
        if (z10) {
            int i10 = 0;
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                if ((arrayList.get(i11) instanceof f) && (i10 = i10 + 1) >= 2) {
                    if (i7 == 255) {
                        break;
                    }
                    z11 = true;
                    break;
                }
            }
        }
        if (z11) {
            RectF rectF = this.f5875b;
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
            a(rectF, matrix2, true);
            f1.a aVar = this.f5874a;
            aVar.setAlpha(i7);
            na.b bVar = q1.g.f8410a;
            canvas.saveLayer(rectF, aVar);
        }
        if (z11) {
            i7 = 255;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Object obj = arrayList.get(size);
            if (obj instanceof f) {
                ((f) obj).e(canvas, matrix2, i7);
            }
        }
        if (z11) {
            canvas.restore();
        }
    }

    @Override // g1.n
    public final Path f() {
        Matrix matrix = this.f5876c;
        matrix.reset();
        h1.q qVar = this.f5882k;
        if (qVar != null) {
            matrix.set(qVar.e());
        }
        Path path = this.d;
        path.reset();
        if (!this.f5879g) {
            ArrayList arrayList = this.f5880h;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                d dVar = (d) arrayList.get(size);
                if (dVar instanceof n) {
                    path.addPath(((n) dVar).f(), matrix);
                }
            }
        }
        return path;
    }

    @Override // j1.f
    public final void g(ColorFilter colorFilter, q8.b bVar) {
        h1.q qVar = this.f5882k;
        if (qVar != null) {
            qVar.c(colorFilter, bVar);
        }
    }

    @Override // g1.d
    public final String getName() {
        throw null;
    }

    @Override // j1.f
    public final void h(j1.e eVar, int i7, ArrayList arrayList, j1.e eVar2) {
        String str = this.f5878f;
        if (!eVar.c(i7, str) && !"__container".equals(str)) {
            return;
        }
        if (!"__container".equals(str)) {
            j1.e eVar3 = new j1.e(eVar2);
            eVar3.f6433a.add(str);
            if (eVar.a(i7, str)) {
                j1.e eVar4 = new j1.e(eVar3);
                eVar4.f6434b = this;
                arrayList.add(eVar4);
            }
            eVar2 = eVar3;
        }
        if (!eVar.d(i7, str)) {
            return;
        }
        int iB = eVar.b(i7, str) + i7;
        int i10 = 0;
        while (true) {
            ArrayList arrayList2 = this.f5880h;
            if (i10 >= arrayList2.size()) {
                return;
            }
            d dVar = (d) arrayList2.get(i10);
            if (dVar instanceof j1.f) {
                ((j1.f) dVar).h(eVar, iB, arrayList, eVar2);
            }
            i10++;
        }
    }

    public e(x xVar, m1.b bVar, String str, boolean z10, ArrayList arrayList, k1.d dVar) {
        this.f5874a = new f1.a(0);
        this.f5875b = new RectF();
        this.f5876c = new Matrix();
        this.d = new Path();
        this.f5877e = new RectF();
        this.f5878f = str;
        this.f5881i = xVar;
        this.f5879g = z10;
        this.f5880h = arrayList;
        if (dVar != null) {
            h1.q qVar = new h1.q(dVar);
            this.f5882k = qVar;
            qVar.a(bVar);
            qVar.b(this);
        }
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            d dVar2 = (d) arrayList.get(size);
            if (dVar2 instanceof k) {
                arrayList2.add((k) dVar2);
            }
        }
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ((k) arrayList2.get(size2)).d(arrayList.listIterator(arrayList.size()));
        }
    }
}
