package androidx.constraintlayout.solver.widgets.analyzer;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p f1169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f1170b;

    public static long a(f fVar, long j2) {
        p pVar = fVar.d;
        if (pVar instanceof i) {
            return j2;
        }
        ArrayList arrayList = fVar.f1164k;
        int size = arrayList.size();
        long jMin = j2;
        for (int i9 = 0; i9 < size; i9++) {
            d dVar = (d) arrayList.get(i9);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.d != pVar) {
                    jMin = Math.min(jMin, a(fVar2, ((long) fVar2.f1159f) + j2));
                }
            }
        }
        if (fVar != pVar.f1181i) {
            return jMin;
        }
        long j3 = pVar.j();
        f fVar3 = pVar.f1180h;
        long j4 = j2 - j3;
        return Math.min(Math.min(jMin, a(fVar3, j4)), j4 - ((long) fVar3.f1159f));
    }

    public static long b(f fVar, long j2) {
        p pVar = fVar.d;
        if (pVar instanceof i) {
            return j2;
        }
        ArrayList arrayList = fVar.f1164k;
        int size = arrayList.size();
        long jMax = j2;
        for (int i9 = 0; i9 < size; i9++) {
            d dVar = (d) arrayList.get(i9);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.d != pVar) {
                    jMax = Math.max(jMax, b(fVar2, ((long) fVar2.f1159f) + j2));
                }
            }
        }
        if (fVar != pVar.f1180h) {
            return jMax;
        }
        long j3 = pVar.j();
        f fVar3 = pVar.f1181i;
        long j4 = j2 + j3;
        return Math.max(Math.max(jMax, b(fVar3, j4)), j4 - ((long) fVar3.f1159f));
    }
}
