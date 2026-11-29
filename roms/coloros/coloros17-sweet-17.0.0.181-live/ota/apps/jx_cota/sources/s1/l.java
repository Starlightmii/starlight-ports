package s1;

import java.lang.reflect.Array;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class l implements b0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l f8807b = new l(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l f8808c = new l(1);
    public static final l d = new l(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final l f8809e = new l(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final l f8810f = new l(4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final l f8811g = new l(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8812a;

    public /* synthetic */ l(int i7) {
        this.f8812a = i7;
    }

    public static Integer b(g0 g0Var, Object obj) {
        g0Var.getClass();
        int length = -1;
        if (obj != null) {
            if (obj instanceof Collection) {
                length = ((Collection) obj).size();
            } else if (obj instanceof Object[]) {
                length = ((Object[]) obj).length;
            } else if (obj.getClass().isArray()) {
                length = Array.getLength(obj);
            } else {
                int i7 = 0;
                if (obj instanceof Map) {
                    Iterator it = ((Map) obj).values().iterator();
                    length = 0;
                    while (it.hasNext()) {
                        if (it.next() != null) {
                            length++;
                        }
                    }
                } else {
                    x1.y yVarG = g0Var.g(obj.getClass());
                    if (yVarG != null) {
                        try {
                            for (x1.t tVar : yVarG.j) {
                                if (tVar.b(obj) != null) {
                                    i7++;
                                }
                            }
                            length = i7;
                        } catch (Exception e10) {
                            throw new h0("evalSize error : " + g0Var.f8793a, e10);
                        }
                    }
                }
            }
        }
        return Integer.valueOf(length);
    }

    public static Object c(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Float) {
            return Double.valueOf(Math.floor(((Float) obj).floatValue()));
        }
        if (obj instanceof Double) {
            return Double.valueOf(Math.floor(((Double) obj).doubleValue()));
        }
        if (obj instanceof BigDecimal) {
            return ((BigDecimal) obj).setScale(0, RoundingMode.FLOOR);
        }
        if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof BigInteger)) {
            return obj;
        }
        throw new UnsupportedOperationException();
    }

    @Override // s1.b0
    public final Object a(g0 g0Var, Object obj, Object obj2) {
        x1.y yVarG;
        switch (this.f8812a) {
            case 0:
                if (!(obj2 instanceof b)) {
                    return c(obj2);
                }
                b bVar = (b) ((b) obj2).clone();
                int i7 = 0;
                while (true) {
                    List list = bVar.f8777i;
                    if (i7 >= list.size()) {
                        return bVar;
                    }
                    Object obj3 = list.get(i7);
                    Object objC = c(obj3);
                    if (objC != obj3) {
                        bVar.set(i7, objC);
                    }
                    i7++;
                }
                break;
            case 1:
                g0Var.getClass();
                if (obj2 == null) {
                    return null;
                }
                if (obj2 instanceof Map) {
                    return ((Map) obj2).keySet();
                }
                if ((obj2 instanceof Collection) || (obj2 instanceof Object[]) || obj2.getClass().isArray() || (yVarG = g0Var.g(obj2.getClass())) == null) {
                    return null;
                }
                try {
                    HashSet hashSet = new HashSet();
                    for (x1.t tVar : yVarG.j) {
                        if (tVar.b(obj2) != null) {
                            hashSet.add(tVar.f10358a.f2441a);
                        }
                    }
                    return hashSet;
                } catch (Exception e10) {
                    throw new h0("evalKeySet error : " + g0Var.f8793a, e10);
                }
            case 2:
                if (!(obj2 instanceof Collection)) {
                    throw new UnsupportedOperationException();
                }
                Object obj4 = null;
                for (Object obj5 : (Collection) obj2) {
                    if (obj5 != null && (obj4 == null || g0.b(obj4, obj5) < 0)) {
                        obj4 = obj5;
                    }
                }
                return obj4;
            case 3:
                if (!(obj2 instanceof Collection)) {
                    throw new UnsupportedOperationException();
                }
                Object obj6 = null;
                for (Object obj7 : (Collection) obj2) {
                    if (obj7 != null && (obj6 == null || g0.b(obj6, obj7) > 0)) {
                        obj6 = obj7;
                    }
                }
                return obj6;
            case 4:
                return b(g0Var, obj2);
            default:
                if (obj2 == null) {
                    return "null";
                }
                if (obj2 instanceof Collection) {
                    return "array";
                }
                if (obj2 instanceof Number) {
                    return "number";
                }
                if (obj2 instanceof Boolean) {
                    return "boolean";
                }
                return ((obj2 instanceof String) || (obj2 instanceof UUID) || (obj2 instanceof Enum)) ? "string" : "object";
        }
    }
}
