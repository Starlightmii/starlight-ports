package k7;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class d implements e, m, l7.a, n7.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f1.a f6623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RectF f6624b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix f6625c;
    public final Path d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f6626e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f6627f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f6628g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f6629h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.oplus.anim.i f6630i;
    public ArrayList j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final l7.o f6631k;

    public d(com.oplus.anim.i iVar, q7.b bVar, p7.m mVar, com.oplus.anim.a aVar) {
        o7.d dVar;
        String str = mVar.f8270a;
        List list = mVar.f8271b;
        ArrayList arrayList = new ArrayList(list.size());
        int i7 = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            c cVarA = ((p7.b) list.get(i10)).a(iVar, aVar, bVar);
            if (cVarA != null) {
                arrayList.add(cVarA);
            }
        }
        while (true) {
            if (i7 >= list.size()) {
                dVar = null;
                break;
            }
            p7.b bVar2 = (p7.b) list.get(i7);
            if (bVar2 instanceof o7.d) {
                dVar = (o7.d) bVar2;
                break;
            }
            i7++;
        }
        this(iVar, bVar, str, mVar.f8272c, arrayList, dVar);
    }

    @Override // k7.e
    public final void a(RectF rectF, Matrix matrix, boolean z10) {
        Matrix matrix2 = this.f6625c;
        matrix2.set(matrix);
        l7.o oVar = this.f6631k;
        if (oVar != null) {
            matrix2.preConcat(oVar.e());
        }
        RectF rectF2 = this.f6626e;
        rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
        ArrayList arrayList = this.f6629h;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            c cVar = (c) arrayList.get(size);
            if (cVar instanceof e) {
                ((e) cVar).a(rectF2, matrix2, z10);
                rectF.union(rectF2);
            }
        }
    }

    @Override // l7.a
    public final void b() {
        this.f6630i.invalidateSelf();
    }

    @Override // k7.c
    public final void c(List list, List list2) {
        int size = list.size();
        ArrayList arrayList = this.f6629h;
        ArrayList arrayList2 = new ArrayList(arrayList.size() + size);
        arrayList2.addAll(list);
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            c cVar = (c) arrayList.get(size2);
            cVar.c(arrayList2, arrayList.subList(0, size2));
            arrayList2.add(cVar);
        }
    }

    public final List d() {
        if (this.j == null) {
            this.j = new ArrayList();
            int i7 = 0;
            while (true) {
                ArrayList arrayList = this.f6629h;
                if (i7 >= arrayList.size()) {
                    break;
                }
                c cVar = (c) arrayList.get(i7);
                if (cVar instanceof m) {
                    this.j.add((m) cVar);
                }
                i7++;
            }
        }
        return this.j;
    }

    @Override // k7.e
    public final void e(Canvas canvas, Matrix matrix, int i7) {
        if (this.f6628g) {
            return;
        }
        Matrix matrix2 = this.f6625c;
        matrix2.set(matrix);
        l7.o oVar = this.f6631k;
        if (oVar != null) {
            matrix2.preConcat(oVar.e());
            l7.c cVar = oVar.j;
            i7 = (int) (((((cVar == null ? 100 : ((Integer) cVar.f()).intValue()) / 100.0f) * i7) / 255.0f) * 255.0f);
        }
        boolean z10 = this.f6630i.f5177s;
        ArrayList arrayList = this.f6629h;
        boolean z11 = false;
        if (z10) {
            int i10 = 0;
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                if ((arrayList.get(i11) instanceof e) && (i10 = i10 + 1) >= 2) {
                    if (i7 == 255) {
                        break;
                    }
                    z11 = true;
                    break;
                }
            }
        }
        if (z11) {
            RectF rectF = this.f6624b;
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
            a(rectF, matrix2, true);
            f1.a aVar = this.f6623a;
            aVar.setAlpha(i7);
            u7.f.g(canvas, rectF, aVar);
        }
        if (z11) {
            i7 = 255;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Object obj = arrayList.get(size);
            if (obj instanceof e) {
                ((e) obj).e(canvas, matrix2, i7);
            }
        }
        if (z11) {
            canvas.restore();
        }
    }

    @Override // k7.m
    public final Path f() {
        Matrix matrix = this.f6625c;
        matrix.reset();
        l7.o oVar = this.f6631k;
        if (oVar != null) {
            matrix.set(oVar.e());
        }
        Path path = this.d;
        path.reset();
        if (!this.f6628g) {
            ArrayList arrayList = this.f6629h;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                c cVar = (c) arrayList.get(size);
                if (cVar instanceof m) {
                    path.addPath(((m) cVar).f(), matrix);
                }
            }
        }
        return path;
    }

    @Override // n7.g
    public final void g(n7.f fVar, int i7, ArrayList arrayList, n7.f fVar2) {
        String str = this.f6627f;
        if (!fVar.c(i7, str) && !"__container".equals(str)) {
            return;
        }
        if (!"__container".equals(str)) {
            n7.f fVar3 = new n7.f(fVar2);
            fVar3.f7337a.add(str);
            if (fVar.a(i7, str)) {
                n7.f fVar4 = new n7.f(fVar3);
                fVar4.f7338b = this;
                arrayList.add(fVar4);
            }
            fVar2 = fVar3;
        }
        if (!fVar.d(i7, str)) {
            return;
        }
        int iB = fVar.b(i7, str) + i7;
        int i10 = 0;
        while (true) {
            ArrayList arrayList2 = this.f6629h;
            if (i10 >= arrayList2.size()) {
                return;
            }
            c cVar = (c) arrayList2.get(i10);
            if (cVar instanceof n7.g) {
                ((n7.g) cVar).g(fVar, iB, arrayList, fVar2);
            }
            i10++;
        }
    }

    @Override // k7.c
    public final String getName() {
        throw null;
    }

    @Override // n7.g
    public final void h(ColorFilter colorFilter, q8.b bVar) {
        l7.o oVar = this.f6631k;
        if (oVar != null) {
            oVar.c(colorFilter, bVar);
        }
    }

    public d(com.oplus.anim.i iVar, q7.b bVar, String str, boolean z10, ArrayList arrayList, o7.d dVar) {
        this.f6623a = new f1.a(1);
        this.f6624b = new RectF();
        this.f6625c = new Matrix();
        this.d = new Path();
        this.f6626e = new RectF();
        this.f6627f = str;
        this.f6630i = iVar;
        this.f6628g = z10;
        this.f6629h = arrayList;
        if (dVar != null) {
            l7.o oVar = new l7.o(dVar);
            this.f6631k = oVar;
            oVar.a(bVar);
            oVar.b(this);
        }
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            c cVar = (c) arrayList.get(size);
            if (cVar instanceof j) {
                arrayList2.add((j) cVar);
            }
        }
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ((j) arrayList2.get(size2)).d(arrayList.listIterator(arrayList.size()));
        }
    }
}
