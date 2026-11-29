package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public final class t extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t f12907a = new t();

    @Override // retrofit2.i
    public final j responseBodyConverter(Type type, Annotation[] annotationArr, n0 n0Var) {
        if (i.getRawType(type) != Optional.class) {
            return null;
        }
        return new androidx.core.view.h(n0Var.d(i.getParameterUpperBound(0, (ParameterizedType) type), annotationArr));
    }
}
