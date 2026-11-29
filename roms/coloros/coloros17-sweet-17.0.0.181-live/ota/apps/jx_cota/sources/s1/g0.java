package s1;

import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class g0 implements c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ConcurrentHashMap f8792f = new ConcurrentHashMap(128, 0.75f, 1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b0[] f8794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x1.k0 f8795c;
    public final v1.l d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f8796e;

    public g0(String str, x1.k0 k0Var, v1.l lVar) {
        if (str == null || str.length() == 0) {
            throw new h0("json-path can not be null or empty");
        }
        this.f8793a = str;
        this.f8795c = k0Var;
        this.d = lVar;
        this.f8796e = true;
    }

    public static int b(Object obj, Object obj2) {
        Object d;
        Object f2;
        if (obj.getClass() == obj2.getClass()) {
            return ((Comparable) obj).compareTo(obj2);
        }
        Class<?> cls = obj.getClass();
        Class<?> cls2 = obj2.getClass();
        if (cls == BigDecimal.class) {
            if (cls2 == Integer.class) {
                f2 = new BigDecimal(((Integer) obj2).intValue());
            } else if (cls2 == Long.class) {
                f2 = new BigDecimal(((Long) obj2).longValue());
            } else if (cls2 == Float.class) {
                f2 = new BigDecimal(((Float) obj2).floatValue());
            } else if (cls2 == Double.class) {
                f2 = new BigDecimal(((Double) obj2).doubleValue());
            }
            obj2 = f2;
        } else if (cls == Long.class) {
            if (cls2 == Integer.class) {
                f2 = new Long(((Integer) obj2).intValue());
                obj2 = f2;
            } else {
                if (cls2 == BigDecimal.class) {
                    d = new BigDecimal(((Long) obj).longValue());
                } else if (cls2 == Float.class) {
                    d = new Float(((Long) obj).longValue());
                } else if (cls2 == Double.class) {
                    d = new Double(((Long) obj).longValue());
                }
                obj = d;
            }
        } else if (cls == Integer.class) {
            if (cls2 == Long.class) {
                d = new Long(((Integer) obj).intValue());
            } else if (cls2 == BigDecimal.class) {
                d = new BigDecimal(((Integer) obj).intValue());
            } else if (cls2 == Float.class) {
                d = new Float(((Integer) obj).intValue());
            } else if (cls2 == Double.class) {
                d = new Double(((Integer) obj).intValue());
            }
            obj = d;
        } else if (cls == Double.class) {
            if (cls2 == Integer.class) {
                f2 = new Double(((Integer) obj2).intValue());
            } else if (cls2 == Long.class) {
                f2 = new Double(((Long) obj2).longValue());
            } else if (cls2 == Float.class) {
                f2 = new Double(((Float) obj2).floatValue());
            }
            obj2 = f2;
        } else if (cls == Float.class) {
            if (cls2 == Integer.class) {
                f2 = new Float(((Integer) obj2).intValue());
            } else if (cls2 == Long.class) {
                f2 = new Float(((Long) obj2).longValue());
            } else if (cls2 == Double.class) {
                d = new Double(((Float) obj).floatValue());
                obj = d;
            }
            obj2 = f2;
        }
        return ((Comparable) obj).compareTo(obj2);
    }

    public static g0 c(String str) {
        if (str == null) {
            throw new h0("jsonpath can not be null");
        }
        ConcurrentHashMap concurrentHashMap = f8792f;
        g0 g0Var = (g0) concurrentHashMap.get(str);
        if (g0Var == null) {
            g0Var = new g0(str);
            if (concurrentHashMap.size() < 1024) {
                concurrentHashMap.putIfAbsent(str, g0Var);
                return (g0) concurrentHashMap.get(str);
            }
        }
        return g0Var;
    }

    public static Object f(int i7, Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            if (i7 >= 0) {
                if (i7 < list.size()) {
                    return list.get(i7);
                }
                return null;
            }
            if (Math.abs(i7) <= list.size()) {
                return list.get(list.size() + i7);
            }
            return null;
        }
        if (obj.getClass().isArray()) {
            int length = Array.getLength(obj);
            if (i7 >= 0) {
                if (i7 < length) {
                    return Array.get(obj, i7);
                }
                return null;
            }
            if (Math.abs(i7) <= length) {
                return Array.get(obj, length + i7);
            }
            return null;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            Object obj2 = map.get(Integer.valueOf(i7));
            return obj2 == null ? map.get(Integer.toString(i7)) : obj2;
        }
        if (!(obj instanceof Collection)) {
            if (i7 == 0) {
                return obj;
            }
            throw new UnsupportedOperationException();
        }
        int i10 = 0;
        for (Object obj3 : (Collection) obj) {
            if (i10 == i7) {
                return obj3;
            }
            i10++;
        }
        return null;
    }

    @Override // s1.c
    public final String a() {
        return a.h(this.f8793a);
    }

    public final void d(Object obj, ArrayList arrayList) {
        Collection collectionJ;
        Class<?> cls = obj.getClass();
        x1.y yVarG = g(cls);
        if (yVarG != null) {
            try {
                collectionJ = yVarG.j(obj);
            } catch (Exception e10) {
                throw new h0("jsonpath error, path " + this.f8793a, e10);
            }
        } else if (obj instanceof Map) {
            collectionJ = ((Map) obj).values();
        } else {
            collectionJ = obj instanceof Collection ? (Collection) obj : null;
        }
        if (collectionJ == null) {
            throw new UnsupportedOperationException(cls.getName());
        }
        for (Object obj2 : collectionJ) {
            if (obj2 == null || v1.l.g(obj2.getClass())) {
                arrayList.add(obj2);
            } else {
                d(obj2, arrayList);
            }
        }
    }

    public final void e(Object obj, String str, ArrayList arrayList) {
        if (obj == null) {
            return;
        }
        if (obj instanceof Map) {
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                Object value = entry.getValue();
                if (str.equals(entry.getKey())) {
                    if (value instanceof Collection) {
                        arrayList.addAll((Collection) value);
                    } else {
                        arrayList.add(value);
                    }
                } else if (value != null && !v1.l.g(value.getClass())) {
                    e(value, str, arrayList);
                }
            }
            return;
        }
        if (obj instanceof Collection) {
            for (Object obj2 : (Collection) obj) {
                if (!v1.l.g(obj2.getClass())) {
                    e(obj2, str, arrayList);
                }
            }
            return;
        }
        x1.y yVarG = g(obj.getClass());
        int i7 = 0;
        if (yVarG == null) {
            if (obj instanceof List) {
                List list = (List) obj;
                while (i7 < list.size()) {
                    e(list.get(i7), str, arrayList);
                    i7++;
                }
                return;
            }
            return;
        }
        try {
            x1.t tVarH = yVarG.h(str);
            if (tVarH == null) {
                ArrayList arrayListJ = yVarG.j(obj);
                int size = arrayListJ.size();
                while (i7 < size) {
                    Object obj3 = arrayListJ.get(i7);
                    i7++;
                    e(obj3, str, arrayList);
                }
                return;
            }
            try {
                try {
                    arrayList.add(tVarH.b(obj));
                } catch (IllegalAccessException e10) {
                    throw new d("getFieldValue error." + str, e10);
                }
            } catch (InvocationTargetException e11) {
                throw new d("getFieldValue error." + str, e11);
            }
        } catch (Exception e12) {
            throw new h0("jsonpath error, path " + this.f8793a + ", segement " + str, e12);
        }
    }

    public final x1.y g(Class cls) {
        x1.f0 f0VarE = this.f8795c.e(cls);
        if (f0VarE instanceof x1.y) {
            return (x1.y) f0VarE;
        }
        return null;
    }

    public final Object h(Object obj, String str, long j) {
        b bVar = null;
        if (obj != null) {
            if (obj instanceof String) {
                try {
                    obj = (e) a.d((String) obj, this.d, a.f8772f);
                } catch (Exception unused) {
                }
            }
            if (obj instanceof Map) {
                Map map = (Map) obj;
                Object obj2 = map.get(str);
                if (obj2 == null) {
                    return (5614464919154503228L == j || -1580386065683472715L == j) ? Integer.valueOf(map.size()) : obj2;
                }
                return obj2;
            }
            x1.y yVarG = g(obj.getClass());
            if (yVarG != null) {
                try {
                    return yVarG.i(obj, str, j);
                } catch (Exception e10) {
                    throw new h0("jsonpath error, path " + this.f8793a + ", segement " + str, e10);
                }
            }
            boolean z10 = obj instanceof List;
            boolean z11 = this.f8796e;
            int i7 = 0;
            if (z10) {
                List list = (List) obj;
                if (5614464919154503228L == j || -1580386065683472715L == j) {
                    return Integer.valueOf(list.size());
                }
                while (i7 < list.size()) {
                    Object obj3 = list.get(i7);
                    if (obj3 == list) {
                        if (bVar == null) {
                            bVar = new b(list.size());
                        }
                        bVar.add(obj3);
                    } else {
                        Object objH = h(obj3, str, j);
                        if (objH instanceof Collection) {
                            Collection collection = (Collection) objH;
                            if (bVar == null) {
                                bVar = new b(list.size());
                            }
                            bVar.addAll(collection);
                        } else if (objH != null || !z11) {
                            if (bVar == null) {
                                bVar = new b(list.size());
                            }
                            bVar.add(objH);
                        }
                    }
                    i7++;
                }
                return bVar == null ? Collections.EMPTY_LIST : bVar;
            }
            if (obj instanceof Object[]) {
                Object[] objArr = (Object[]) obj;
                if (5614464919154503228L == j || -1580386065683472715L == j) {
                    return Integer.valueOf(objArr.length);
                }
                b bVar2 = new b(objArr.length);
                while (i7 < objArr.length) {
                    Object[] objArr2 = objArr[i7];
                    if (objArr2 == objArr) {
                        bVar2.add(objArr2);
                    } else {
                        Object objH2 = h(objArr2, str, j);
                        if (objH2 instanceof Collection) {
                            bVar2.addAll((Collection) objH2);
                        } else if (objH2 != null || !z11) {
                            bVar2.add(objH2);
                        }
                    }
                    i7++;
                }
                return bVar2;
            }
            if (obj instanceof Enum) {
                Enum r10 = (Enum) obj;
                if (-4270347329889690746L == j) {
                    return r10.name();
                }
                if (-1014497654951707614L == j) {
                    return Integer.valueOf(r10.ordinal());
                }
            }
            if (obj instanceof Calendar) {
                Calendar calendar = (Calendar) obj;
                if (8963398325558730460L == j) {
                    return Integer.valueOf(calendar.get(1));
                }
                if (-811277319855450459L == j) {
                    return Integer.valueOf(calendar.get(2));
                }
                if (-3851359326990528739L == j) {
                    return Integer.valueOf(calendar.get(5));
                }
                if (4647432019745535567L == j) {
                    return Integer.valueOf(calendar.get(11));
                }
                if (6607618197526598121L == j) {
                    return Integer.valueOf(calendar.get(12));
                }
                if (-6586085717218287427L == j) {
                    return Integer.valueOf(calendar.get(13));
                }
            }
        }
        return null;
    }

    public final void i() {
        if (this.f8794b != null) {
            return;
        }
        String str = this.f8793a;
        if ("*".equals(str)) {
            this.f8794b = new b0[]{f0.f8788b};
            return;
        }
        q qVar = new q(str);
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException();
        }
        b0[] b0VarArr = new b0[8];
        while (true) {
            b0 b0VarI = qVar.i();
            if (b0VarI == null) {
                break;
            }
            if (b0VarI instanceof w) {
                w wVar = (w) b0VarI;
                if (wVar.f8845c || !wVar.f8843a.equals("*")) {
                }
            }
            int i7 = qVar.d;
            if (i7 == b0VarArr.length) {
                b0[] b0VarArr2 = new b0[(i7 * 3) / 2];
                System.arraycopy(b0VarArr, 0, b0VarArr2, 0, i7);
                b0VarArr = b0VarArr2;
            }
            int i10 = qVar.d;
            qVar.d = i10 + 1;
            b0VarArr[i10] = b0VarI;
        }
        int i11 = qVar.d;
        if (i11 != b0VarArr.length) {
            b0[] b0VarArr3 = new b0[i11];
            System.arraycopy(b0VarArr, 0, b0VarArr3, 0, i11);
            b0VarArr = b0VarArr3;
        }
        this.f8794b = b0VarArr;
    }

    public final boolean j() {
        try {
            i();
            int i7 = 0;
            while (true) {
                b0[] b0VarArr = this.f8794b;
                if (i7 >= b0VarArr.length) {
                    return true;
                }
                Class<?> cls = b0VarArr[i7].getClass();
                if (cls != g.class && cls != w.class) {
                    return false;
                }
                i7++;
            }
        } catch (h0 unused) {
            return false;
        }
    }

    public g0(String str) {
        this(str, x1.k0.f10289h, v1.l.f9776p);
    }
}
