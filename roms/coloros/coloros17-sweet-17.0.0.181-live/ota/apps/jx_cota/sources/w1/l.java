package w1;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b2.d f9906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class f9907b;

    public l(Class cls, b2.d dVar) {
        this.f9907b = cls;
        this.f9906a = dVar;
    }

    public static void a(Field field, Method method, Object obj, Object obj2) throws IllegalAccessException {
        if (field != null && !Modifier.isFinal(field.getModifiers())) {
            field.set(obj, obj2);
            return;
        }
        try {
            obj.getClass().getDeclaredMethod("set" + method.getName().substring(3), method.getReturnType()).invoke(obj, obj2);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
    }

    public int b() {
        return 0;
    }

    public abstract void c(v1.b bVar, Object obj, Type type, HashMap map);

    public void d(Object obj, Object obj2) {
        String str;
        b2.d dVar = this.f9906a;
        if (obj2 == null && dVar.f2444e.isPrimitive()) {
            return;
        }
        if (dVar.f2444e == String.class && (str = dVar.f2455q) != null && str.equals("trim")) {
            obj2 = ((String) obj2).trim();
        }
        try {
            Method method = dVar.f2442b;
            Class cls = dVar.f2444e;
            boolean z10 = dVar.f2447h;
            Field field = dVar.f2443c;
            if (method == null) {
                if (!z10) {
                    if (field != null) {
                        field.set(obj, obj2);
                        return;
                    }
                    return;
                }
                if (cls == AtomicInteger.class) {
                    AtomicInteger atomicInteger = (AtomicInteger) field.get(obj);
                    if (atomicInteger != null) {
                        atomicInteger.set(((AtomicInteger) obj2).get());
                        return;
                    }
                    return;
                }
                if (cls == AtomicLong.class) {
                    AtomicLong atomicLong = (AtomicLong) field.get(obj);
                    if (atomicLong != null) {
                        atomicLong.set(((AtomicLong) obj2).get());
                        return;
                    }
                    return;
                }
                if (cls == AtomicBoolean.class) {
                    AtomicBoolean atomicBoolean = (AtomicBoolean) field.get(obj);
                    if (atomicBoolean != null) {
                        atomicBoolean.set(((AtomicBoolean) obj2).get());
                        return;
                    }
                    return;
                }
                if (Map.class.isAssignableFrom(cls)) {
                    Map map = (Map) field.get(obj);
                    if (map != null && map != Collections.EMPTY_MAP && !map.getClass().getName().startsWith("java.util.Collections$Unmodifiable")) {
                        map.putAll((Map) obj2);
                        return;
                    }
                    return;
                }
                Collection collection = (Collection) field.get(obj);
                if (collection != null && obj2 != null && collection != Collections.EMPTY_SET && collection != Collections.EMPTY_LIST && !collection.getClass().getName().startsWith("java.util.Collections$Unmodifiable")) {
                    collection.clear();
                    collection.addAll((Collection) obj2);
                    return;
                }
                return;
            }
            if (!z10) {
                method.invoke(obj, obj2);
                return;
            }
            if (cls == AtomicInteger.class) {
                AtomicInteger atomicInteger2 = (AtomicInteger) method.invoke(obj, null);
                if (atomicInteger2 != null) {
                    atomicInteger2.set(((AtomicInteger) obj2).get());
                    return;
                } else {
                    a(field, method, obj, obj2);
                    return;
                }
            }
            if (cls == AtomicLong.class) {
                AtomicLong atomicLong2 = (AtomicLong) method.invoke(obj, null);
                if (atomicLong2 != null) {
                    atomicLong2.set(((AtomicLong) obj2).get());
                    return;
                } else {
                    a(field, method, obj, obj2);
                    return;
                }
            }
            if (cls == AtomicBoolean.class) {
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) method.invoke(obj, null);
                if (atomicBoolean2 != null) {
                    atomicBoolean2.set(((AtomicBoolean) obj2).get());
                    return;
                } else {
                    a(field, method, obj, obj2);
                    return;
                }
            }
            if (Map.class.isAssignableFrom(method.getReturnType())) {
                try {
                    Map map2 = (Map) method.invoke(obj, null);
                    if (map2 == null) {
                        if (obj2 != null) {
                            a(field, method, obj, obj2);
                            return;
                        }
                        return;
                    } else {
                        if (map2 == Collections.EMPTY_MAP) {
                            return;
                        }
                        if (map2.isEmpty() && ((Map) obj2).isEmpty()) {
                            return;
                        }
                        String name = map2.getClass().getName();
                        if (!name.equals("java.util.ImmutableCollections$Map1") && !name.equals("java.util.ImmutableCollections$MapN") && !name.startsWith("java.util.Collections$Unmodifiable")) {
                            if (map2.getClass().getName().equals("x9.u")) {
                                a(field, method, obj, obj2);
                                return;
                            } else {
                                map2.putAll((Map) obj2);
                                return;
                            }
                        }
                        return;
                    }
                } catch (InvocationTargetException unused) {
                    a(field, method, obj, obj2);
                    return;
                }
            }
            try {
                Collection collection2 = (Collection) method.invoke(obj, null);
                if (collection2 == null || obj2 == null) {
                    if (collection2 != null || obj2 == null) {
                        return;
                    }
                    a(field, method, obj, obj2);
                    return;
                }
                String name2 = collection2.getClass().getName();
                if (collection2 != Collections.EMPTY_SET && collection2 != Collections.EMPTY_LIST && name2 != "java.util.ImmutableCollections$ListN" && name2 != "java.util.ImmutableCollections$List12" && !name2.startsWith("java.util.Collections$Unmodifiable")) {
                    if (!collection2.isEmpty()) {
                        collection2.clear();
                    } else if (((Collection) obj2).isEmpty()) {
                        return;
                    }
                    if (!name2.equals("x9.t") && !name2.equals("x9.v")) {
                        collection2.addAll((Collection) obj2);
                        return;
                    }
                    a(field, method, obj, obj2);
                    return;
                }
                return;
            } catch (InvocationTargetException unused2) {
                a(field, method, obj, obj2);
                return;
            }
            throw new s1.d("set property error, " + this.f9907b.getName() + "#" + dVar.f2441a, e);
        } catch (Exception e10) {
            throw new s1.d("set property error, " + this.f9907b.getName() + "#" + dVar.f2441a, e10);
        }
    }

    public final void e(Object obj, String str) {
        d(obj, str);
    }
}
