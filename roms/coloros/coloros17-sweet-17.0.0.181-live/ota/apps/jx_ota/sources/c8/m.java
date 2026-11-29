package c8;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class m implements n, j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f2832a = new Path();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path f2833b = new Path();
    public final Path c = new Path();
    public final ArrayList d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h8.g f2834e;

    public m(h8.g gVar) {
        gVar.getClass();
        this.f2834e = gVar;
    }

    public final void b(Path.Op op) {
        Matrix matrixG;
        Matrix matrixG2;
        Path path = this.f2833b;
        path.reset();
        Path path2 = this.f2832a;
        path2.reset();
        ArrayList arrayList = this.d;
        for (int size = arrayList.size() - 1; size >= 1; size--) {
            n nVar = (n) arrayList.get(size);
            if (nVar instanceof d) {
                d dVar = (d) nVar;
                ArrayList arrayList2 = (ArrayList) dVar.d();
                for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                    Path pathF = ((n) arrayList2.get(size2)).f();
                    d8.q qVar = dVar.f2786k;
                    if (qVar != null) {
                        matrixG2 = qVar.g();
                    } else {
                        matrixG2 = dVar.c;
                        matrixG2.reset();
                    }
                    pathF.transform(matrixG2);
                    path.addPath(pathF);
                }
            } else {
                path.addPath(nVar.f());
            }
        }
        int i9 = 0;
        n nVar2 = (n) arrayList.get(0);
        if (nVar2 instanceof d) {
            d dVar2 = (d) nVar2;
            List listD = dVar2.d();
            while (true) {
                ArrayList arrayList3 = (ArrayList) listD;
                if (i9 >= arrayList3.size()) {
                    break;
                }
                Path pathF2 = ((n) arrayList3.get(i9)).f();
                d8.q qVar2 = dVar2.f2786k;
                if (qVar2 != null) {
                    matrixG = qVar2.g();
                } else {
                    matrixG = dVar2.c;
                    matrixG.reset();
                }
                pathF2.transform(matrixG);
                path2.addPath(pathF2);
                i9++;
            }
        } else {
            path2.set(nVar2.f());
        }
        this.c.op(path2, path, op);
    }

    @Override // c8.c
    public final void c(List list, List list2) {
        int i9 = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i9 >= arrayList.size()) {
                return;
            }
            ((n) arrayList.get(i9)).c(list, list2);
            i9++;
        }
    }

    @Override // c8.j
    public final void d(ListIterator listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            c cVar = (c) listIterator.previous();
            if (cVar instanceof n) {
                this.d.add((n) cVar);
                listIterator.remove();
            }
        }
    }

    @Override // c8.n
    public final Path f() {
        Path path = this.c;
        path.reset();
        h8.g gVar = this.f2834e;
        if (gVar.f9533b) {
            return path;
        }
        int i9 = l.f2831a[gVar.f9532a.ordinal()];
        if (i9 == 1) {
            int i10 = 0;
            while (true) {
                ArrayList arrayList = this.d;
                if (i10 >= arrayList.size()) {
                    break;
                }
                path.addPath(((n) arrayList.get(i10)).f());
                i10++;
            }
        } else if (i9 == 2) {
            b(Path.Op.UNION);
        } else if (i9 == 3) {
            b(Path.Op.REVERSE_DIFFERENCE);
        } else if (i9 == 4) {
            b(Path.Op.INTERSECT);
        } else if (i9 == 5) {
            b(Path.Op.XOR);
        }
        return path;
    }
}
