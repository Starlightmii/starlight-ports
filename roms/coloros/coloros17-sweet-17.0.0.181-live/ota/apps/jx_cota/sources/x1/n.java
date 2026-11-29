package x1;

import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class n implements w1.r {
    @Override // w1.r
    public final Object b(v1.b bVar, Type type, Object obj) {
        v1.g gVar = bVar.f9718e;
        int i7 = gVar.f9751a;
        if (i7 == 4) {
            String strS0 = gVar.s0();
            gVar.Q(16);
            return strS0.toCharArray();
        }
        if (i7 == 2) {
            Number numberH = gVar.H();
            gVar.Q(16);
            return numberH.toString().toCharArray();
        }
        Object objI = bVar.I(null);
        if (objI instanceof String) {
            return ((String) objI).toCharArray();
        }
        if (!(objI instanceof Collection)) {
            if (objI == null) {
                return null;
            }
            return s1.a.h(objI).toCharArray();
        }
        Collection collection = (Collection) objI;
        for (Object obj2 : collection) {
            if ((obj2 instanceof String) && ((String) obj2).length() != 1) {
                throw new s1.d("can not cast to char[]");
            }
        }
        char[] cArr = new char[collection.size()];
        Iterator it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            cArr[i10] = ((String) it.next()).charAt(0);
            i10++;
        }
        return cArr;
    }

    @Override // w1.r
    public final int d() {
        return 4;
    }
}
