package com.oplus.systemui.plugins.r8;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.mk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0379mk implements Iterable {
    public C0295jk b;
    public C0295jk c;
    public final WeakHashMap d = new WeakHashMap();
    public int e = 0;

    public C0295jk a(Object obj) {
        C0295jk c0295jk = this.b;
        while (c0295jk != null && !c0295jk.b.equals(obj)) {
            c0295jk = c0295jk.d;
        }
        return c0295jk;
    }

    public Object b(Object obj) {
        C0295jk c0295jkA = a(obj);
        if (c0295jkA == null) {
            return null;
        }
        this.e--;
        WeakHashMap weakHashMap = this.d;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((AbstractC0351lk) it.next()).a(c0295jkA);
            }
        }
        C0295jk c0295jk = c0295jkA.e;
        if (c0295jk != null) {
            c0295jk.d = c0295jkA.d;
        } else {
            this.b = c0295jkA.d;
        }
        C0295jk c0295jk2 = c0295jkA.d;
        if (c0295jk2 != null) {
            c0295jk2.e = c0295jk;
        } else {
            this.c = c0295jk;
        }
        c0295jkA.d = null;
        c0295jkA.e = null;
        return c0295jkA.c;
    }

    public final boolean equals(Object obj) {
        C0267ik c0267ik;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0379mk)) {
            return false;
        }
        C0379mk c0379mk = (C0379mk) obj;
        if (this.e != c0379mk.e) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = c0379mk.iterator();
        while (true) {
            c0267ik = (C0267ik) it;
            if (!c0267ik.hasNext()) {
                break;
            }
            C0267ik c0267ik2 = (C0267ik) it2;
            if (!c0267ik2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) c0267ik.next();
            Object next = c0267ik2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (c0267ik.hasNext() || ((C0267ik) it2).hasNext()) ? false : true;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (true) {
            C0267ik c0267ik = (C0267ik) it;
            if (!c0267ik.hasNext()) {
                return iHashCode;
            }
            iHashCode += ((Map.Entry) c0267ik.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        C0267ik c0267ik = new C0267ik(this.b, this.c, 0);
        this.d.put(c0267ik, Boolean.FALSE);
        return c0267ik;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            C0267ik c0267ik = (C0267ik) it;
            if (!c0267ik.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) c0267ik.next()).toString());
            if (c0267ik.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
