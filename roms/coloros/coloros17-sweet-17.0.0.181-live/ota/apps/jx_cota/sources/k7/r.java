package k7;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class r implements m, l7.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f6716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.oplus.anim.i f6717c;
    public final l7.l d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f6718e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f6715a = new Path();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.coui.appcompat.progressbar.q f6719f = new com.coui.appcompat.progressbar.q(11);

    public r(com.oplus.anim.i iVar, q7.b bVar, p7.n nVar) {
        nVar.getClass();
        this.f6716b = nVar.d;
        this.f6717c = iVar;
        l7.l lVar = new l7.l(nVar.f8275c.f6489b);
        this.d = lVar;
        bVar.d(lVar);
        lVar.a(this);
    }

    @Override // l7.a
    public final void b() {
        this.f6718e = false;
        this.f6717c.invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002a  */
    /* JADX WARN: Code duplicated, block: B:12:0x002e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:13:0x0030  */
    /* JADX WARN: Code duplicated, block: B:21:0x003a A[SYNTHETIC] */
    @Override // k7.c
    public final void c(List list, List list2) {
        ArrayList arrayList = null;
        int i7 = 0;
        while (true) {
            ArrayList arrayList2 = (ArrayList) list;
            if (i7 >= arrayList2.size()) {
                this.d.f7029k = arrayList;
                return;
            }
            c cVar = (c) arrayList2.get(i7);
            if (cVar instanceof t) {
                t tVar = (t) cVar;
                if (tVar.f6727c == 1) {
                    ((ArrayList) this.f6719f.f3684b).add(tVar);
                    tVar.d(this);
                } else if (!(cVar instanceof q)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((q) cVar);
                }
            } else if (!(cVar instanceof q)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add((q) cVar);
            }
            i7++;
        }
    }

    @Override // k7.m
    public final Path f() {
        boolean z10 = this.f6718e;
        Path path = this.f6715a;
        if (z10) {
            return path;
        }
        path.reset();
        if (this.f6716b) {
            this.f6718e = true;
            return path;
        }
        Path path2 = (Path) this.d.f();
        if (path2 == null) {
            return path;
        }
        path.set(path2);
        path.setFillType(Path.FillType.EVEN_ODD);
        this.f6719f.g(path);
        this.f6718e = true;
        return path;
    }
}
