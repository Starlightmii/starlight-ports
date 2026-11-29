package s1;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f8821a = new ConcurrentHashMap(16, 0.75f, 1);

    static {
        Type type = ((ParameterizedType) n0.class.getGenericSuperclass()).getActualTypeArguments()[0];
        ConcurrentHashMap concurrentHashMap = f8821a;
        if (((Type) concurrentHashMap.get(type)) == null) {
            concurrentHashMap.putIfAbsent(type, type);
        }
    }

    public static Type a(b2.k kVar) {
        ConcurrentHashMap concurrentHashMap = f8821a;
        Type type = (Type) concurrentHashMap.get(kVar);
        if (type != null) {
            return type;
        }
        concurrentHashMap.putIfAbsent(kVar, kVar);
        return (Type) concurrentHashMap.get(kVar);
    }
}
