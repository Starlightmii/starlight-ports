package l3;

import java.util.ArrayList;
import x2.l;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f6949a;

    public c(int i7) {
        switch (i7) {
            case 1:
                this.f6949a = new ArrayList();
                break;
            default:
                this.f6949a = new ArrayList();
                break;
        }
    }

    public synchronized l a(Class cls) {
        int size = this.f6949a.size();
        for (int i7 = 0; i7 < size; i7++) {
            n3.d dVar = (n3.d) this.f6949a.get(i7);
            if (dVar.f7233a.isAssignableFrom(cls)) {
                return dVar.f7234b;
            }
        }
        return null;
    }

    public synchronized ArrayList b(Class cls, Class cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        ArrayList arrayList2 = this.f6949a;
        int size = arrayList2.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList2.get(i7);
            i7++;
            b bVar = (b) obj;
            if ((bVar.f6946a.isAssignableFrom(cls) && cls2.isAssignableFrom(bVar.f6947b)) && !arrayList.contains(bVar.f6947b)) {
                arrayList.add(bVar.f6947b);
            }
        }
        return arrayList;
    }
}
