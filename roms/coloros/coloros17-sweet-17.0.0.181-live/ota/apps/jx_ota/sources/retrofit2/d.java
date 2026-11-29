package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d {
    public static Type getParameterUpperBound(int i9, ParameterizedType parameterizedType) {
        return o.e(i9, parameterizedType);
    }

    public static Class<?> getRawType(Type type) {
        return o.f(type);
    }

    public abstract e get(Type type, Annotation[] annotationArr, n0 n0Var);
}
