package g1;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c implements o7.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f5873a;

    public c(int i7) {
        switch (i7) {
            case 1:
                this.f5873a = new ArrayList();
                break;
            default:
                this.f5873a = new ArrayList();
                break;
        }
    }

    @Override // o7.e
    public l7.c a() {
        ArrayList arrayList = this.f5873a;
        return ((v7.a) arrayList.get(0)).c() ? new l7.h(arrayList, 1) : new l7.k(arrayList);
    }

    @Override // o7.e
    public List b() {
        return this.f5873a;
    }

    @Override // o7.e
    public boolean c() {
        ArrayList arrayList = this.f5873a;
        return arrayList.size() == 1 && ((v7.a) arrayList.get(0)).c();
    }

    public void d(Path path) {
        ArrayList arrayList = this.f5873a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            u uVar = (u) arrayList.get(size);
            na.b bVar = q1.g.f8410a;
            if (uVar != null && !uVar.f5980a) {
                q1.g.a(path, uVar.d.k() / 100.0f, uVar.f5983e.k() / 100.0f, uVar.f5984f.k() / 360.0f);
            }
        }
    }

    public c(ArrayList arrayList) {
        this.f5873a = arrayList;
    }
}
