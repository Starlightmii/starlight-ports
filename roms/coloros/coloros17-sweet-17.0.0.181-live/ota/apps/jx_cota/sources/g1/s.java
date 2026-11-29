package g1;

import android.graphics.ColorFilter;
import android.graphics.Path;
import com.airbnb.lottie.a0;
import com.airbnb.lottie.x;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class s implements n, h1.a, l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5970b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f5971c;
    public final x d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h1.n f5972e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f5973f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f5969a = new Path();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f5974g = new c(0);

    public s(x xVar, m1.b bVar, l1.n nVar) {
        this.f5970b = nVar.f6931a;
        this.f5971c = nVar.d;
        this.d = xVar;
        h1.n nVar2 = new h1.n(nVar.f6933c.f6489b);
        this.f5972e = nVar2;
        bVar.d(nVar2);
        nVar2.a(this);
    }

    @Override // h1.a
    public final void b() {
        this.f5973f = false;
        this.d.invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0028  */
    /* JADX WARN: Code duplicated, block: B:12:0x002c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:13:0x002e  */
    /* JADX WARN: Code duplicated, block: B:21:0x0038 A[SYNTHETIC] */
    @Override // g1.d
    public final void c(List list, List list2) {
        ArrayList arrayList = null;
        int i7 = 0;
        while (true) {
            ArrayList arrayList2 = (ArrayList) list;
            if (i7 >= arrayList2.size()) {
                this.f5972e.f6150m = arrayList;
                return;
            }
            d dVar = (d) arrayList2.get(i7);
            if (dVar instanceof u) {
                u uVar = (u) dVar;
                if (uVar.f5982c == 1) {
                    this.f5974g.f5873a.add(uVar);
                    uVar.d(this);
                } else if (!(dVar instanceof r)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((r) dVar);
                }
            } else if (!(dVar instanceof r)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add((r) dVar);
            }
            i7++;
        }
    }

    @Override // g1.n
    public final Path f() {
        boolean z10 = this.f5973f;
        Path path = this.f5969a;
        h1.n nVar = this.f5972e;
        if (z10 && nVar.f6126e == null) {
            return path;
        }
        path.reset();
        if (this.f5971c) {
            this.f5973f = true;
            return path;
        }
        Path path2 = (Path) nVar.e();
        if (path2 == null) {
            return path;
        }
        path.set(path2);
        path.setFillType(Path.FillType.EVEN_ODD);
        this.f5974g.d(path);
        this.f5973f = true;
        return path;
    }

    @Override // j1.f
    public final void g(ColorFilter colorFilter, q8.b bVar) {
        if (colorFilter == a0.K) {
            this.f5972e.j(bVar);
        }
    }

    @Override // g1.d
    public final String getName() {
        return this.f5970b;
    }

    @Override // j1.f
    public final void h(j1.e eVar, int i7, ArrayList arrayList, j1.e eVar2) {
        q1.f.f(eVar, i7, arrayList, eVar2, this);
    }
}
