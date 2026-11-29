package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f12876a;

    public l(Executor executor) {
        this.f12876a = executor;
    }

    @Override // retrofit2.d
    public final e get(Type type, Annotation[] annotationArr, n0 n0Var) {
        if (d.getRawType(type) != c.class) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            return new com.oplus.drs.core.rt.c(15, o.e(0, (ParameterizedType) type), o.i(annotationArr, o0.class) ? null : this.f12876a);
        }
        throw new IllegalArgumentException("Call return type must be parameterized as Call<Foo> or Call<? extends Foo>");
    }
}
