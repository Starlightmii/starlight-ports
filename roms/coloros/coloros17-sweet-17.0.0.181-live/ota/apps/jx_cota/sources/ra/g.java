package ra;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import x9.t;

/* JADX INFO: loaded from: classes.dex */
public abstract class g extends i {
    public static List p(d dVar) {
        Iterator it = dVar.iterator();
        if (!it.hasNext()) {
            return t.f10713a;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return t2.d.n(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
