package c8;

import android.graphics.Path;
import com.oplus.anim.model.content.ShapeTrimPath$Type;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class t implements n, d8.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f2869b;
    public final com.oplus.anim.i c;
    public final d8.n d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2870e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f2868a = new Path();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j8.c f2871f = new j8.c();

    public t(com.oplus.anim.i iVar, i8.c cVar, h8.n nVar) {
        nVar.getClass();
        this.f2869b = nVar.d;
        this.c = iVar;
        d8.n nVar2 = new d8.n((List) nVar.c.f2749b);
        this.d = nVar2;
        cVar.d(nVar2);
        nVar2.a(this);
    }

    @Override // d8.a
    public final void b() {
        this.f2870e = false;
        this.c.invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002b  */
    /* JADX WARN: Code duplicated, block: B:12:0x002f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:13:0x0031  */
    /* JADX WARN: Code duplicated, block: B:21:0x003b A[SYNTHETIC] */
    @Override // c8.c
    public final void c(List list, List list2) {
        ArrayList arrayList = null;
        int i9 = 0;
        while (true) {
            ArrayList arrayList2 = (ArrayList) list;
            if (i9 >= arrayList2.size()) {
                this.d.f8517k = arrayList;
                return;
            }
            c cVar = (c) arrayList2.get(i9);
            if (cVar instanceof v) {
                v vVar = (v) cVar;
                if (vVar.c == ShapeTrimPath$Type.SIMULTANEOUSLY) {
                    ((ArrayList) this.f2871f.f10402a).add(vVar);
                    vVar.d(this);
                } else if (!(cVar instanceof s)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((s) cVar);
                }
            } else if (!(cVar instanceof s)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add((s) cVar);
            }
            i9++;
        }
    }

    @Override // c8.n
    public final Path f() {
        boolean z10 = this.f2870e;
        Path path = this.f2868a;
        if (z10) {
            return path;
        }
        path.reset();
        if (this.f2869b) {
            this.f2870e = true;
            return path;
        }
        Path path2 = (Path) this.d.f();
        if (path2 == null) {
            return path;
        }
        path.set(path2);
        path.setFillType(Path.FillType.EVEN_ODD);
        this.f2871f.c(path);
        this.f2870e = true;
        return path;
    }
}
