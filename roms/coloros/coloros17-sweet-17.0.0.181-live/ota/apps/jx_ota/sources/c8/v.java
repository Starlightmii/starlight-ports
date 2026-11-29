package c8;

import com.oplus.anim.model.content.ShapeTrimPath$Type;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class v implements c, d8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f2877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f2878b = new ArrayList();
    public final ShapeTrimPath$Type c;
    public final d8.i d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d8.i f2879e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d8.i f2880f;

    public v(i8.c cVar, h8.i iVar) {
        iVar.getClass();
        this.f2877a = iVar.d;
        this.c = (ShapeTrimPath$Type) iVar.f9544b;
        d8.e eVarC = iVar.c.c();
        this.d = (d8.i) eVarC;
        d8.e eVarC2 = ((g8.b) iVar.f9545e).c();
        this.f2879e = (d8.i) eVarC2;
        d8.e eVarC3 = ((g8.b) iVar.f9546f).c();
        this.f2880f = (d8.i) eVarC3;
        cVar.d(eVarC);
        cVar.d(eVarC2);
        cVar.d(eVarC3);
        eVarC.a(this);
        eVarC2.a(this);
        eVarC3.a(this);
    }

    @Override // d8.a
    public final void b() {
        int i9 = 0;
        while (true) {
            ArrayList arrayList = this.f2878b;
            if (i9 >= arrayList.size()) {
                return;
            }
            ((d8.a) arrayList.get(i9)).b();
            i9++;
        }
    }

    @Override // c8.c
    public final void c(List list, List list2) {
    }

    public final void d(d8.a aVar) {
        this.f2878b.add(aVar);
    }
}
