package g1;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class m implements n, k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f5929a = new Path();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path f5930b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Path f5931c = new Path();
    public final ArrayList d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l1.g f5932e;

    public m(l1.g gVar) {
        gVar.getClass();
        this.f5932e = gVar;
    }

    public final void b(Path.Op op) {
        Matrix matrixE;
        Matrix matrixE2;
        Path path = this.f5930b;
        path.reset();
        Path path2 = this.f5929a;
        path2.reset();
        ArrayList arrayList = this.d;
        for (int size = arrayList.size() - 1; size >= 1; size--) {
            n nVar = (n) arrayList.get(size);
            if (nVar instanceof e) {
                e eVar = (e) nVar;
                ArrayList arrayList2 = (ArrayList) eVar.d();
                for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                    Path pathF = ((n) arrayList2.get(size2)).f();
                    h1.q qVar = eVar.f5882k;
                    if (qVar != null) {
                        matrixE2 = qVar.e();
                    } else {
                        matrixE2 = eVar.f5876c;
                        matrixE2.reset();
                    }
                    pathF.transform(matrixE2);
                    path.addPath(pathF);
                }
            } else {
                path.addPath(nVar.f());
            }
        }
        int i7 = 0;
        n nVar2 = (n) arrayList.get(0);
        if (nVar2 instanceof e) {
            e eVar2 = (e) nVar2;
            List listD = eVar2.d();
            while (true) {
                ArrayList arrayList3 = (ArrayList) listD;
                if (i7 >= arrayList3.size()) {
                    break;
                }
                Path pathF2 = ((n) arrayList3.get(i7)).f();
                h1.q qVar2 = eVar2.f5882k;
                if (qVar2 != null) {
                    matrixE = qVar2.e();
                } else {
                    matrixE = eVar2.f5876c;
                    matrixE.reset();
                }
                pathF2.transform(matrixE);
                path2.addPath(pathF2);
                i7++;
            }
        } else {
            path2.set(nVar2.f());
        }
        this.f5931c.op(path2, path, op);
    }

    @Override // g1.d
    public final void c(List list, List list2) {
        int i7 = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i7 >= arrayList.size()) {
                return;
            }
            ((n) arrayList.get(i7)).c(list, list2);
            i7++;
        }
    }

    @Override // g1.k
    public final void d(ListIterator listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            d dVar = (d) listIterator.previous();
            if (dVar instanceof n) {
                this.d.add((n) dVar);
                listIterator.remove();
            }
        }
    }

    @Override // g1.n
    public final Path f() {
        Path path = this.f5931c;
        path.reset();
        l1.g gVar = this.f5932e;
        if (!gVar.f6904b) {
            int iC = n.f.c(gVar.f6903a);
            if (iC == 0) {
                int i7 = 0;
                while (true) {
                    ArrayList arrayList = this.d;
                    if (i7 >= arrayList.size()) {
                        break;
                    }
                    path.addPath(((n) arrayList.get(i7)).f());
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
