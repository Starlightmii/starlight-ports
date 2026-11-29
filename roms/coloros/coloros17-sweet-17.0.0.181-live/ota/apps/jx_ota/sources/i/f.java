package i;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class f implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f9738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f9739b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    public c a(Object obj) {
        c cVar = this.f9738a;
        while (cVar != null && !cVar.f9734a.equals(obj)) {
            cVar = cVar.c;
        }
        return cVar;
    }

    public Object b(Object obj, Object obj2) {
        c cVarA = a(obj);
        if (cVarA != null) {
            return cVarA.f9735b;
        }
        c cVar = new c(obj, obj2);
        this.d++;
        c cVar2 = this.f9739b;
        if (cVar2 == null) {
            this.f9738a = cVar;
            this.f9739b = cVar;
            return null;
        }
        cVar2.c = cVar;
        cVar.d = cVar2;
        this.f9739b = cVar;
        return null;
    }

    public final boolean equals(Object obj) {
        b bVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (this.d != fVar.d) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = fVar.iterator();
        while (true) {
            bVar = (b) it;
            if (!bVar.hasNext()) {
                break;
            }
            b bVar2 = (b) it2;
            if (!bVar2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) bVar.next();
            Object next = bVar2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (bVar.hasNext() || ((b) it2).hasNext()) ? false : true;
    }

    public Object h(Object obj) {
        c cVarA = a(obj);
        if (cVarA == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((e) it.next()).a(cVarA);
            }
        }
        c cVar = cVarA.d;
        if (cVar != null) {
            cVar.c = cVarA.c;
        } else {
            this.f9738a = cVarA.c;
        }
        c cVar2 = cVarA.c;
        if (cVar2 != null) {
            cVar2.d = cVar;
        } else {
            this.f9739b = cVar;
        }
        cVarA.c = null;
        cVarA.d = null;
        return cVarA.f9735b;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (true) {
            b bVar = (b) it;
            if (!bVar.hasNext()) {
                return iHashCode;
            }
            iHashCode += ((Map.Entry) bVar.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        b bVar = new b(this.f9738a, this.f9739b, 0);
        this.c.put(bVar, Boolean.FALSE);
        return bVar;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            b bVar = (b) it;
            if (!bVar.hasNext()) {
                sb2.append("]");
                return sb2.toString();
            }
            sb2.append(((Map.Entry) bVar.next()).toString());
            if (bVar.hasNext()) {
                sb2.append(", ");
            }
        }
    }
}
