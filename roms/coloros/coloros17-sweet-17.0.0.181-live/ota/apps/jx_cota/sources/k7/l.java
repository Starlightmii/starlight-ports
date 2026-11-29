package k7;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class l implements m, j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f6678a = new Path();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path f6679b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Path f6680c = new Path();
    public final ArrayList d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p7.g f6681e;

    public l(p7.g gVar) {
        gVar.getClass();
        this.f6681e = gVar;
    }

    public final void b(Path.Op op) {
        Matrix matrixE;
        Matrix matrixE2;
        Path path = this.f6679b;
        path.reset();
        Path path2 = this.f6678a;
        path2.reset();
        ArrayList arrayList = this.d;
        for (int size = arrayList.size() - 1; size >= 1; size--) {
            m mVar = (m) arrayList.get(size);
            if (mVar instanceof d) {
                d dVar = (d) mVar;
                ArrayList arrayList2 = (ArrayList) dVar.d();
                for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                    Path pathF = ((m) arrayList2.get(size2)).f();
                    l7.o oVar = dVar.f6631k;
                    if (oVar != null) {
                        matrixE2 = oVar.e();
                    } else {
                        matrixE2 = dVar.f6625c;
                        matrixE2.reset();
                    }
                    pathF.transform(matrixE2);
                    path.addPath(pathF);
                }
            } else {
                path.addPath(mVar.f());
            }
        }
        int i7 = 0;
        m mVar2 = (m) arrayList.get(0);
        if (mVar2 instanceof d) {
            d dVar2 = (d) mVar2;
            List listD = dVar2.d();
            while (true) {
                ArrayList arrayList3 = (ArrayList) listD;
                if (i7 >= arrayList3.size()) {
                    break;
                }
                Path pathF2 = ((m) arrayList3.get(i7)).f();
                l7.o oVar2 = dVar2.f6631k;
                if (oVar2 != null) {
                    matrixE = oVar2.e();
                } else {
                    matrixE = dVar2.f6625c;
                    matrixE.reset();
                }
                pathF2.transform(matrixE);
                path2.addPath(pathF2);
                i7++;
            }
        } else {
            path2.set(mVar2.f());
        }
        this.f6680c.op(path2, path, op);
    }

    @Override // k7.c
    public final void c(List list, List list2) {
        int i7 = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i7 >= arrayList.size()) {
                return;
            }
            ((m) arrayList.get(i7)).c(list, list2);
            i7++;
        }
    }

    @Override // k7.j
    public final void d(ListIterator listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            c cVar = (c) listIterator.previous();
            if (cVar instanceof m) {
                this.d.add((m) cVar);
                listIterator.remove();
            }
        }
    }

    @Override // k7.m
    public final Path f() {
        Path path = this.f6680c;
        path.reset();
        p7.g gVar = this.f6681e;
        if (!gVar.f8246b) {
            int iC = n.f.c(gVar.f8245a);
            if (iC == 0) {
                int i7 = 0;
                while (true) {
                    ArrayList arrayList = this.d;
                    if (i7 >= arrayList.size()) {
                        break;
                    }
                    path.addPath(((m) arrayList.get(i7)).f());
                    i7++;
                }
            } else {
                if (iC == 1) {
                    b(Path.Op.UNION);
                    return path;
                }
                if (iC == 2) {
                    b(Path.Op.REVERSE_DIFFERENCE);
                    return path;
                }
                if (iC == 3) {
                    b(Path.Op.INTERSECT);
                    return path;
                }
                if (iC == 4) {
                    b(Path.Op.XOR);
                    return path;
                }
            }
        }
        return path;
    }
}
