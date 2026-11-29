package c8;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class d implements e, n, d8.a, f8.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b8.a f2778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RectF f2779b;
    public final Matrix c;
    public final Path d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f2780e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f2781f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f2782g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f2783h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.oplus.anim.i f2784i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ArrayList f2785j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final d8.q f2786k;

    public d(com.oplus.anim.i iVar, i8.c cVar, h8.m mVar, com.oplus.anim.a aVar) {
        g8.d dVar;
        String str = mVar.f9554a;
        List list = mVar.f9555b;
        ArrayList arrayList = new ArrayList(list.size());
        int i9 = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            c cVarA = ((h8.b) list.get(i10)).a(iVar, aVar, cVar);
            if (cVarA != null) {
                arrayList.add(cVarA);
            }
        }
        while (true) {
            if (i9 >= list.size()) {
                dVar = null;
                break;
            }
            h8.b bVar = (h8.b) list.get(i9);
            if (bVar instanceof g8.d) {
                dVar = (g8.d) bVar;
                break;
            }
            i9++;
        }
        this(iVar, cVar, str, mVar.c, arrayList, dVar);
    }

    @Override // c8.e
    public final void a(RectF rectF, Matrix matrix, boolean z10) {
        Matrix matrix2 = this.c;
        matrix2.set(matrix);
        d8.q qVar = this.f2786k;
        if (qVar != null) {
            matrix2.preConcat(qVar.g());
        }
        RectF rectF2 = this.f2780e;
        rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
        ArrayList arrayList = this.f2783h;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            c cVar = (c) arrayList.get(size);
            if (cVar instanceof e) {
                ((e) cVar).a(rectF2, matrix2, z10);
                rectF.union(rectF2);
            }
        }
    }

    @Override // d8.a
    public final void b() {
        this.f2784i.invalidateSelf();
    }

    @Override // c8.c
    public final void c(List list, List list2) {
        int size = list.size();
        ArrayList arrayList = this.f2783h;
        ArrayList arrayList2 = new ArrayList(arrayList.size() + size);
        arrayList2.addAll(list);
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            c cVar = (c) arrayList.get(size2);
            cVar.c(arrayList2, arrayList.subList(0, size2));
            arrayList2.add(cVar);
        }
    }

    public final List d() {
        if (this.f2785j == null) {
            this.f2785j = new ArrayList();
            int i9 = 0;
            while (true) {
                ArrayList arrayList = this.f2783h;
                if (i9 >= arrayList.size()) {
                    break;
                }
                c cVar = (c) arrayList.get(i9);
                if (cVar instanceof n) {
                    this.f2785j.add((n) cVar);
                }
                i9++;
            }
        }
        return this.f2785j;
    }

    @Override // c8.e
    public final void e(Canvas canvas, Matrix matrix, int i9) {
        if (this.f2782g) {
            return;
        }
        Matrix matrix2 = this.c;
        matrix2.set(matrix);
        d8.q qVar = this.f2786k;
        if (qVar != null) {
            matrix2.preConcat(qVar.g());
            d8.e eVar = (d8.e) qVar.f8534j;
            i9 = (int) (((((eVar == null ? 100 : ((Integer) eVar.f()).intValue()) / 100.0f) * i9) / 255.0f) * 255.0f);
        }
        boolean z10 = this.f2784i.f7281z;
        ArrayList arrayList = this.f2783h;
        boolean z11 = false;
        if (z10) {
            int i10 = 0;
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                if ((arrayList.get(i11) instanceof e) && (i10 = i10 + 1) >= 2) {
                    if (i9 == 255) {
                        break;
                    }
                    z11 = true;
                    break;
                }
            }
        }
        if (z11) {
            RectF rectF = this.f2779b;
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
            a(rectF, matrix2, true);
            b8.a aVar = this.f2778a;
            aVar.setAlpha(i9);
            l8.f.g(canvas, rectF, aVar);
        }
        if (z11) {
            i9 = 255;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Object obj = arrayList.get(size);
            if (obj instanceof e) {
                ((e) obj).e(canvas, matrix2, i9);
            }
        }
        if (z11) {
            canvas.restore();
        }
    }

    @Override // c8.n
    public final Path f() {
        Matrix matrix = this.c;
        matrix.reset();
        d8.q qVar = this.f2786k;
        if (qVar != null) {
            matrix.set(qVar.g());
        }
        Path path = this.d;
        path.reset();
        if (this.f2782g) {
            return path;
        }
        ArrayList arrayList = this.f2783h;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            c cVar = (c) arrayList.get(size);
            if (cVar instanceof n) {
                path.addPath(((n) cVar).f(), matrix);
            }
        }
        return path;
    }

    @Override // f8.g
    public final void g(ColorFilter colorFilter, com.oplus.drs.core.rt.c cVar) {
        d8.q qVar = this.f2786k;
        if (qVar != null) {
            qVar.c(colorFilter, cVar);
        }
    }

    @Override // c8.c
    public final String getName() {
        throw null;
    }

    @Override // f8.g
    public final void h(f8.f fVar, int i9, ArrayList arrayList, f8.f fVar2) {
        String str = this.f2781f;
        if (!fVar.c(i9, str) && !"__container".equals(str)) {
            return;
        }
        if (!"__container".equals(str)) {
            fVar2.getClass();
            f8.f fVar3 = new f8.f(fVar2);
            fVar3.f8882a.add(str);
            if (fVar.a(i9, str)) {
                f8.f fVar4 = new f8.f(fVar3);
                fVar4.f8883b = this;
                arrayList.add(fVar4);
            }
            fVar2 = fVar3;
        }
        if (!fVar.d(i9, str)) {
            return;
        }
        int iB = fVar.b(i9, str) + i9;
        int i10 = 0;
        while (true) {
            ArrayList arrayList2 = this.f2783h;
            if (i10 >= arrayList2.size()) {
                return;
            }
            c cVar = (c) arrayList2.get(i10);
            if (cVar instanceof f8.g) {
                ((f8.g) cVar).h(fVar, iB, arrayList, fVar2);
            }
            i10++;
        }
    }

    public d(com.oplus.anim.i iVar, i8.c cVar, String str, boolean z10, ArrayList arrayList, g8.d dVar) {
        this.f2778a = new b8.a();
        this.f2779b = new RectF();
        this.c = new Matrix();
        this.d = new Path();
        this.f2780e = new RectF();
        this.f2781f = str;
        this.f2784i = iVar;
        this.f2782g = z10;
        this.f2783h = arrayList;
        if (dVar != null) {
            d8.q qVar = new d8.q(dVar);
            this.f2786k = qVar;
            qVar.a(cVar);
            qVar.b(this);
        }
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            c cVar2 = (c) arrayList.get(size);
            if (cVar2 instanceof j) {
                arrayList2.add((j) cVar2);
            }
        }
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ((j) arrayList2.get(size2)).d(arrayList.listIterator(arrayList.size()));
        }
    }
}
