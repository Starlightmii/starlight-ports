package k8;

import android.graphics.PointF;
import com.oplus.anim.parser.moshi.JsonReader$Token;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class z implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f10747a = new z();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a8.d f10748b = a8.d.v("c", "v", "i", "o");

    @Override // k8.f0
    public final Object a(com.oplus.anim.parser.moshi.a aVar, float f3) {
        if (aVar.k() == JsonReader$Token.BEGIN_ARRAY) {
            aVar.a();
        }
        aVar.b();
        ArrayList arrayListC = null;
        ArrayList arrayListC2 = null;
        ArrayList arrayListC3 = null;
        boolean zG = false;
        while (aVar.f()) {
            int iM = aVar.m(f10748b);
            if (iM == 0) {
                zG = aVar.g();
            } else if (iM == 1) {
                arrayListC = p.c(aVar, f3);
            } else if (iM == 2) {
                arrayListC2 = p.c(aVar, f3);
            } else if (iM != 3) {
                aVar.n();
                aVar.o();
            } else {
                arrayListC3 = p.c(aVar, f3);
            }
        }
        aVar.d();
        if (aVar.k() == JsonReader$Token.END_ARRAY) {
            aVar.c();
        }
        if (arrayListC == null || arrayListC2 == null || arrayListC3 == null) {
            throw new IllegalArgumentException("Shape data was missing information.");
        }
        if (arrayListC.isEmpty()) {
            return new h8.k(new PointF(), false, Collections.emptyList());
        }
        int size = arrayListC.size();
        PointF pointF = (PointF) arrayListC.get(0);
        ArrayList arrayList = new ArrayList(size);
        for (int i9 = 1; i9 < size; i9++) {
            PointF pointF2 = (PointF) arrayListC.get(i9);
            int i10 = i9 - 1;
            arrayList.add(new f8.a(l8.e.a((PointF) arrayListC.get(i10), (PointF) arrayListC3.get(i10)), l8.e.a(pointF2, (PointF) arrayListC2.get(i9)), pointF2));
        }
        if (zG) {
            PointF pointF3 = (PointF) arrayListC.get(0);
            int i11 = size - 1;
            arrayList.add(new f8.a(l8.e.a((PointF) arrayListC.get(i11), (PointF) arrayListC3.get(i11)), l8.e.a(pointF3, (PointF) arrayListC2.get(0)), pointF3));
        }
        return new h8.k(pointF, zG, arrayList);
    }
}
