package defpackage;

import java.lang.reflect.Array;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class p3 {
    public u9 a;
    public u9 b;
    public w9 c;
    public final /* synthetic */ int d;
    public /* synthetic */ Object e;

    public static boolean h(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set2 = (Set) obj;
        try {
            return set.size() == set2.size() && set.containsAll(set2);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public final void a() {
        switch (this.d) {
            case 0:
                ((q3) this.e).clear();
                break;
            default:
                ((r3) this.e).clear();
                break;
        }
    }

    public final Object b(int i, int i2) {
        switch (this.d) {
            case 0:
                return ((q3) this.e).b[(i << 1) + i2];
            default:
                return ((r3) this.e).b[i];
        }
    }

    public final Map c() {
        switch (this.d) {
            case 0:
                return (q3) this.e;
            default:
                throw new UnsupportedOperationException("not a map");
        }
    }

    public final int d() {
        switch (this.d) {
            case 0:
                return ((q3) this.e).c;
            default:
                return ((r3) this.e).c;
        }
    }

    public final int e(Object obj) {
        switch (this.d) {
            case 0:
                return ((q3) this.e).d(obj);
            default:
                r3 r3Var = (r3) this.e;
                return obj == null ? r3Var.d() : r3Var.c(obj, obj.hashCode());
        }
    }

    public final int f(Object obj) {
        switch (this.d) {
            case 0:
                return ((q3) this.e).f(obj);
            default:
                r3 r3Var = (r3) this.e;
                return obj == null ? r3Var.d() : r3Var.c(obj, obj.hashCode());
        }
    }

    public final void g(int i) {
        switch (this.d) {
            case 0:
                ((q3) this.e).g(i);
                break;
            default:
                ((r3) this.e).e(i);
                break;
        }
    }

    public final Object[] i(Object[] objArr, int i) {
        int iD = d();
        if (objArr.length < iD) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), iD);
        }
        for (int i2 = 0; i2 < iD; i2++) {
            objArr[i2] = b(i2, i);
        }
        if (objArr.length > iD) {
            objArr[iD] = null;
        }
        return objArr;
    }
}
