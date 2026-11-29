package s7;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class x implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f9095a = new x();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final x1.i f9096b = x1.i.h("c", "v", "i", "o");

    @Override // s7.d0
    public final Object a(t7.a aVar, float f2) {
        if (aVar.J() == 1) {
            aVar.b();
        }
        aVar.j();
        ArrayList arrayListC = null;
        ArrayList arrayListC2 = null;
        ArrayList arrayListC3 = null;
        boolean zF = false;
        while (aVar.E()) {
            int iL = aVar.L(f9096b);
            if (iL == 0) {
                zF = aVar.F();
            } else if (iL == 1) {
                arrayListC = o.c(aVar, f2);
            } else if (iL == 2) {
                arrayListC2 = o.c(aVar, f2);
            } else if (iL != 3) {
                aVar.M();
                aVar.N();
            } else {
                arrayListC3 = o.c(aVar, f2);
            }
        }
        aVar.o();
        if (aVar.J() == 2) {
            aVar.n();
        }
        if (arrayListC == null || arrayListC2 == null || arrayListC3 == null) {
            throw new IllegalArgumentException("Shape data was missing information.");
        }
        if (arrayListC.isEmpty()) {
            return new p7.k(new PointF(), false, Collections.EMPTY_LIST);
        }
        int size = arrayListC.size();
        PointF pointF = (PointF) arrayListC.get(0);
        ArrayList arrayList = new ArrayList(size);
        for (int i7 = 1; i7 < size; i7++) {
            PointF pointF2 = (PointF) arrayListC.get(i7);
            int i10 = i7 - 1;
            arrayList.add(new n7.a(u7.e.a((PointF) arrayListC.get(i10), (PointF) arrayListC3.get(i10)), u7.e.a(pointF2, (PointF) arrayListC2.get(i7)), pointF2));
        }
        if (zF) {
            PointF pointF3 = (PointF) arrayListC.get(0);
            int i11 = size - 1;
            arrayList.add(new n7.a(u7.e.a((PointF) arrayListC.get(i11), (PointF) arrayListC3.get(i11)), u7.e.a(pointF3, (PointF) arrayListC2.get(0)), pointF3));
        }
        return new p7.k(pointF, zF, arrayList);
    }
}
