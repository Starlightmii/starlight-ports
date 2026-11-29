package q;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class g extends f {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f8338m;

    public g(o oVar) {
        super(oVar);
        if (oVar instanceof k) {
            this.f8331e = 2;
        } else {
            this.f8331e = 3;
        }
    }

    @Override // q.f
    public final void d(int i7) {
        if (this.j) {
            return;
        }
        this.j = true;
        this.f8333g = i7;
        ArrayList arrayList = this.f8336k;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            d dVar = (d) obj;
            dVar.a(dVar);
        }
    }
}
