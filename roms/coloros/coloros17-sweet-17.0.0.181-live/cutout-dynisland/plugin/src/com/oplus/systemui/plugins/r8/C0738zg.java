package com.oplus.systemui.plugins.r8;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.zg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0738zg implements InterfaceC0099ci, Pb {
    public final Path a = new Path();
    public final Path b = new Path();
    public final Path c = new Path();
    public final ArrayList d = new ArrayList();
    public final C0710yg e;

    public C0738zg(C0710yg c0710yg) {
        c0710yg.getClass();
        this.e = c0710yg;
    }

    public final void b(Path.Op op) {
        Matrix matrixE;
        Matrix matrixE2;
        Path path = this.b;
        path.reset();
        Path path2 = this.a;
        path2.reset();
        ArrayList arrayList = this.d;
        for (int size = arrayList.size() - 1; size >= 1; size--) {
            InterfaceC0099ci interfaceC0099ci = (InterfaceC0099ci) arrayList.get(size);
            if (interfaceC0099ci instanceof L7) {
                L7 l7 = (L7) interfaceC0099ci;
                ArrayList arrayList2 = (ArrayList) l7.e();
                for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                    Path pathH = ((InterfaceC0099ci) arrayList2.get(size2)).h();
                    C0244ho c0244ho = l7.k;
                    if (c0244ho != null) {
                        matrixE2 = c0244ho.e();
                    } else {
                        matrixE2 = l7.c;
                        matrixE2.reset();
                    }
                    pathH.transform(matrixE2);
                    path.addPath(pathH);
                }
            } else {
                path.addPath(interfaceC0099ci.h());
            }
        }
        int i = 0;
        InterfaceC0099ci interfaceC0099ci2 = (InterfaceC0099ci) arrayList.get(0);
        if (interfaceC0099ci2 instanceof L7) {
            L7 l8 = (L7) interfaceC0099ci2;
            List listE = l8.e();
            while (true) {
                ArrayList arrayList3 = (ArrayList) listE;
                if (i >= arrayList3.size()) {
                    break;
                }
                Path pathH2 = ((InterfaceC0099ci) arrayList3.get(i)).h();
                C0244ho c0244ho2 = l8.k;
                if (c0244ho2 != null) {
                    matrixE = c0244ho2.e();
                } else {
                    matrixE = l8.c;
                    matrixE.reset();
                }
                pathH2.transform(matrixE);
                path2.addPath(pathH2);
                i++;
            }
        } else {
            path2.set(interfaceC0099ci2.h());
        }
        this.c.op(path2, path, op);
    }

    @Override // com.oplus.systemui.plugins.r8.I7
    public final void c(List list, List list2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i >= arrayList.size()) {
                return;
            }
            ((InterfaceC0099ci) arrayList.get(i)).c(list, list2);
            i++;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.Pb
    public final void e(ListIterator listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            I7 i7 = (I7) listIterator.previous();
            if (i7 instanceof InterfaceC0099ci) {
                this.d.add((InterfaceC0099ci) i7);
                listIterator.remove();
            }
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0099ci
    public final Path h() {
        Path path = this.c;
        path.reset();
        C0710yg c0710yg = this.e;
        if (!c0710yg.b) {
            int iOrdinal = c0710yg.a.ordinal();
            if (iOrdinal == 0) {
                int i = 0;
                while (true) {
                    ArrayList arrayList = this.d;
                    if (i >= arrayList.size()) {
                        break;
                    }
                    path.addPath(((InterfaceC0099ci) arrayList.get(i)).h());
                    i++;
                }
            } else {
                if (iOrdinal == 1) {
                    b(Path.Op.UNION);
                    return path;
                }
                if (iOrdinal == 2) {
                    b(Path.Op.REVERSE_DIFFERENCE);
                    return path;
                }
                if (iOrdinal == 3) {
                    b(Path.Op.INTERSECT);
                    return path;
                }
                if (iOrdinal == 4) {
                    b(Path.Op.XOR);
                    return path;
                }
            }
        }
        return path;
    }
}
