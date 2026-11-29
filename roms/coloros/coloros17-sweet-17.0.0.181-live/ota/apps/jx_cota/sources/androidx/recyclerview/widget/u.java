package androidx.recyclerview.widget;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final class u implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        w wVar = (w) obj;
        w wVar2 = (w) obj2;
        RecyclerView recyclerView = wVar.d;
        if ((recyclerView == null) == (wVar2.d == null)) {
            boolean z10 = wVar.f2075a;
            if (z10 == wVar2.f2075a) {
                int i7 = wVar2.f2076b - wVar.f2076b;
                if (i7 != 0) {
                    return i7;
                }
                int i10 = wVar.f2077c - wVar2.f2077c;
                if (i10 != 0) {
                    return i10;
                }
                return 0;
            }
            if (z10) {
                return -1;
            }
        } else if (recyclerView != null) {
            return -1;
        }
        return 1;
    }
}
