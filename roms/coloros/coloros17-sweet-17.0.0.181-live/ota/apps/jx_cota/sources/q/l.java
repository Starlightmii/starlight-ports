package q;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public o f8341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f8342b;

    public static long a(f fVar, long j) {
        o oVar = fVar.d;
        if (oVar instanceof j) {
            return j;
        }
        ArrayList arrayList = fVar.f8336k;
        int size = arrayList.size();
        long jMin = j;
        for (int i7 = 0; i7 < size; i7++) {
            d dVar = (d) arrayList.get(i7);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.d != oVar) {
                    jMin = Math.min(jMin, a(fVar2, ((long) fVar2.f8332f) + j));
                }
            }
        }
        if (fVar != oVar.f8357i) {
            return jMin;
        }
        long j3 = oVar.j();
        f fVar3 = oVar.f8356h;
        long j4 = j - j3;
        return Math.min(Math.min(jMin, a(fVar3, j4)), j4 - ((long) fVar3.f8332f));
    }

    public static long b(f fVar, long j) {
        o oVar = fVar.d;
        if (oVar instanceof j) {
            return j;
        }
        ArrayList arrayList = fVar.f8336k;
        int size = arrayList.size();
        long jMax = j;
        for (int i7 = 0; i7 < size; i7++) {
            d dVar = (d) arrayList.get(i7);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.d != oVar) {
                    jMax = Math.max(jMax, b(fVar2, ((long) fVar2.f8332f) + j));
                }
            }
        }
        if (fVar != oVar.f8356h) {
            return jMax;
        }
        long j3 = oVar.j();
        f fVar3 = oVar.f8357i;
        long j4 = j + j3;
        return Math.max(Math.max(jMax, b(fVar3, j4)), j4 - ((long) fVar3.f8332f));
    }
}
