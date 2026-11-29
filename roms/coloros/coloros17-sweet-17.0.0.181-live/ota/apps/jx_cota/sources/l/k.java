package l;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f6864a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f6865b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f6866c;

    public k(int i7) {
        this.f6865b = new float[i7 * 2];
        this.f6866c = new int[i7];
    }

    public static boolean k(Set set, Object obj) {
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

    public static boolean o(Map map, Collection collection) {
        int size = map.size();
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                it.remove();
            }
        }
        return size != map.size();
    }

    public abstract void a();

    public abstract void b();

    public abstract Object c(int i7, int i10);

    public abstract Map d();

    public abstract int e();

    public abstract int f(Object obj);

    public abstract int g(Object obj);

    public abstract void h(Object obj, Object obj2);

    public abstract void i(int i7);

    public abstract Object j(int i7, Object obj);

    public abstract void l();

    public abstract void m(s6.c cVar);

    public abstract void n();

    public abstract void p();

    public Object[] q(Object[] objArr, int i7) {
        int iE = e();
        if (objArr.length < iE) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), iE);
        }
        for (int i10 = 0; i10 < iE; i10++) {
            objArr[i10] = c(i10, i7);
        }
        if (objArr.length > iE) {
            objArr[iE] = null;
        }
        return objArr;
    }

    public abstract void r();
}
