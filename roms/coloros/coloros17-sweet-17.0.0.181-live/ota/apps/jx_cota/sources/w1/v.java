package w1;

import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class v extends l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9942c;
    public final List d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final v1.b f9943e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f9944f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Map f9945g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Collection f9946h;

    public v(v1.b bVar, List list, int i7) {
        super(null, null);
        this.f9943e = bVar;
        this.f9942c = i7;
        this.d = list;
        this.f9944f = null;
        this.f9945g = null;
        this.f9946h = null;
    }

    @Override // w1.l
    public final void c(v1.b bVar, Object obj, Type type, HashMap map) {
    }

    @Override // w1.l
    public final void d(Object obj, Object obj2) {
        s1.b bVar;
        Object obj3;
        Map map = this.f9945g;
        if (map != null) {
            map.put(this.f9944f, obj2);
            return;
        }
        Collection collection = this.f9946h;
        if (collection != null) {
            collection.add(obj2);
            return;
        }
        List list = this.d;
        int i7 = this.f9942c;
        list.set(i7, obj2);
        if (!(list instanceof s1.b) || (obj3 = (bVar = (s1.b) list).j) == null || Array.getLength(obj3) <= i7) {
            return;
        }
        Class cls = bVar.f8778k;
        if (cls != null) {
            obj2 = b2.q.d(obj2, cls, this.f9943e.f9716b);
        }
        Array.set(obj3, i7, obj2);
    }

    public v(Object obj, Map map) {
        super(null, null);
        this.f9943e = null;
        this.f9942c = -1;
        this.d = null;
        this.f9944f = obj;
        this.f9945g = map;
        this.f9946h = null;
    }

    public v(Collection collection) {
        super(null, null);
        this.f9943e = null;
        this.f9942c = -1;
        this.d = null;
        this.f9944f = null;
        this.f9945g = null;
        this.f9946h = collection;
    }
}
