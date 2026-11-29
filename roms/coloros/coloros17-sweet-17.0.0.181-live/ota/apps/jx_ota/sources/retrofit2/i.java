package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class i {
    public static Type getParameterUpperBound(int i9, ParameterizedType parameterizedType) {
        return o.e(i9, parameterizedType);
    }

    public static Class<?> getRawType(Type type) {
        return o.f(type);
    }

    public j requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, n0 n0Var) {
        return null;
    }

    public abstract j responseBodyConverter(Type type, Annotation[] annotationArr, n0 n0Var);

    @Nullable
    public j stringConverter(Type type, Annotation[] annotationArr, n0 n0Var) {
        return null;
    }
}
