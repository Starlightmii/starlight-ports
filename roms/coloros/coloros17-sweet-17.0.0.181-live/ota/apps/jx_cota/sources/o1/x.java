package o1;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class x implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f7525a = new x();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q8.b f7526b = q8.b.n("c", "v", "i", "o");

    @Override // o1.d0
    public final Object b(p1.b bVar, float f2) {
        if (bVar.J() == 1) {
            bVar.b();
        }
        bVar.j();
        ArrayList arrayListC = null;
        ArrayList arrayListC2 = null;
        ArrayList arrayListC3 = null;
        boolean zF = false;
        while (bVar.E()) {
            int iL = bVar.L(f7526b);
            if (iL == 0) {
                zF = bVar.F();
            } else if (iL == 1) {
                arrayListC = n.c(bVar, f2);
            } else if (iL == 2) {
                arrayListC2 = n.c(bVar, f2);
            } else if (iL != 3) {
                bVar.M();
                bVar.N();
            } else {
                arrayListC3 = n.c(bVar, f2);
            }
        }
        bVar.o();
        if (bVar.J() == 2) {
            bVar.n();
        }
        if (arrayListC == null || arrayListC2 == null || arrayListC3 == null) {
            throw new IllegalArgumentException("Shape data was missing information.");
        }
        if (arrayListC.isEmpty()) {
            return new l1.k(new PointF(), false, Collections.EMPTY_LIST);
        }
        int size = arrayListC.size();
        PointF pointF = (PointF) arrayListC.get(0);
        ArrayList arrayList = new ArrayList(size);
        for (int i7 = 1; i7 < size; i7++) {
            PointF pointF2 = (PointF) arrayListC.get(i7);
            int i10 = i7 - 1;
            arrayList.add(new j1.a(q1.f.a((PointF) arrayListC.get(i10), (PointF) arrayListC3.get(i10)), q1.f.a(pointF2, (PointF) arrayListC2.get(i7)), pointF2));
        }
        if (zF) {
            PointF pointF3 = (PointF) arrayListC.get(0);
            int i11 = size - 1;
            arrayList.add(new j1.a(q1.f.a((PointF) arrayListC.get(i11), (PointF) arrayListC3.get(i11)), q1.f.a(pointF3, (PointF) arrayListC2.get(0)), pointF3));
        }
        return new l1.k(pointF, zF, arrayList);
    }
}
