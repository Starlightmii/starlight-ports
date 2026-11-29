package s1;

import java.io.Serializable;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class e extends a implements Map, Cloneable, Serializable, InvocationHandler {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Map f8783i;

    public e() {
        this(16, false);
    }

    @Override // java.util.Map
    public final void clear() {
        this.f8783i.clear();
    }

    public final Object clone() {
        Map map = this.f8783i;
        return new e(map instanceof LinkedHashMap ? new LinkedHashMap(map) : new HashMap(map));
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        Map map = this.f8783i;
        boolean zContainsKey = map.containsKey(obj);
        return (zContainsKey || !((obj instanceof Number) || (obj instanceof Character) || (obj instanceof Boolean) || (obj instanceof UUID))) ? zContainsKey : map.containsKey(obj.toString());
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return this.f8783i.containsValue(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return this.f8783i.entrySet();
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        boolean z10 = obj instanceof e;
        Map map = this.f8783i;
        return z10 ? map.equals(((e) obj).f8783i) : map.equals(obj);
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        Map map = this.f8783i;
        Object obj2 = map.get(obj);
        return (obj2 == null && ((obj instanceof Number) || (obj instanceof Character) || (obj instanceof Boolean) || (obj instanceof UUID))) ? map.get(obj.toString()) : obj2;
    }

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return this.f8783i.hashCode();
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        Class<?>[] parameterTypes = method.getParameterTypes();
        int length = parameterTypes.length;
        Class<?> cls = Void.TYPE;
        Map map = this.f8783i;
        String strName = null;
        if (length == 1) {
            if (method.getName().equals("equals")) {
                return Boolean.valueOf(equals(objArr[0]));
            }
            if (method.getReturnType() != cls) {
                throw new d("illegal setter");
            }
            t1.b bVar = (t1.b) b2.q.x(t1.b.class, method);
            String strName2 = (bVar == null || bVar.name().length() == 0) ? null : bVar.name();
            if (strName2 == null) {
                String name = method.getName();
                if (!name.startsWith("set")) {
                    throw new d("illegal setter");
                }
                String strSubstring = name.substring(3);
                if (strSubstring.length() == 0) {
                    throw new d("illegal setter");
                }
                strName2 = Character.toLowerCase(strSubstring.charAt(0)) + strSubstring.substring(1);
            }
            map.put(strName2, objArr[0]);
            return null;
        }
        if (parameterTypes.length != 0) {
            throw new UnsupportedOperationException(method.toGenericString());
        }
        if (method.getReturnType() == cls) {
            throw new d("illegal getter");
        }
        t1.b bVar2 = (t1.b) b2.q.x(t1.b.class, method);
        if (bVar2 != null && bVar2.name().length() != 0) {
            strName = bVar2.name();
        }
        if (strName == null) {
            String name2 = method.getName();
            if (name2.startsWith("get")) {
                String strSubstring2 = name2.substring(3);
                if (strSubstring2.length() == 0) {
                    throw new d("illegal getter");
                }
                strName = Character.toLowerCase(strSubstring2.charAt(0)) + strSubstring2.substring(1);
            } else {
                if (!name2.startsWith("is")) {
                    if (name2.startsWith("hashCode")) {
                        return Integer.valueOf(map.hashCode());
                    }
                    if (name2.startsWith("toString")) {
                        return a();
                    }
                    throw new d("illegal getter");
                }
                String strSubstring3 = name2.substring(2);
                if (strSubstring3.length() == 0) {
                    throw new d("illegal getter");
                }
                strName = Character.toLowerCase(strSubstring3.charAt(0)) + strSubstring3.substring(1);
            }
        }
        return b2.q.d(map.get(strName), method.getGenericReturnType(), v1.l.f9776p);
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f8783i.isEmpty();
    }

    public final int k(String str) {
        Integer numM = b2.q.m(get(str));
        if (numM == null) {
            return 0;
        }
        return numM.intValue();
    }

    @Override // java.util.Map
    public final Set keySet() {
        return this.f8783i.keySet();
    }

    public final b l(String str) {
        Object obj = this.f8783i.get(str);
        if (obj instanceof b) {
            return (b) obj;
        }
        if (obj instanceof List) {
            return new b((List) obj);
        }
        return obj instanceof String ? (b) a.c((String) obj) : (b) a.g(obj, x1.k0.f10289h);
    }

    public final e m(String str) {
        Object obj = this.f8783i.get(str);
        if (obj instanceof e) {
            return (e) obj;
        }
        if (obj instanceof Map) {
            return new e((Map) obj);
        }
        return obj instanceof String ? a.f((String) obj) : (e) a.g(obj, x1.k0.f10289h);
    }

    public final String n(String str) {
        Object obj = get(str);
        if (obj == null) {
            return null;
        }
        return obj.toString();
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        return this.f8783i.put((String) obj, obj2);
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        this.f8783i.putAll(map);
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        return this.f8783i.remove(obj);
    }

    @Override // java.util.Map
    public final int size() {
        return this.f8783i.size();
    }

    @Override // java.util.Map
    public final Collection values() {
        return this.f8783i.values();
    }

    public e(int i7, boolean z10) {
        if (z10) {
            this.f8783i = new LinkedHashMap(i7);
        } else {
            this.f8783i = new HashMap(i7);
        }
    }

    public e(Map map) {
        if (map != null) {
            this.f8783i = map;
            return;
        }
        throw new IllegalArgumentException("map is null.");
    }

    public e(boolean z10) {
        this(16, z10);
    }
}
