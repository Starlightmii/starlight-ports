package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f12829a = new h();

    @Override // retrofit2.d
    public final e get(Type type, Annotation[] annotationArr, n0 n0Var) {
        if (d.getRawType(type) != CompletableFuture.class) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            throw new IllegalStateException("CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>");
        }
        Type parameterUpperBound = d.getParameterUpperBound(0, (ParameterizedType) type);
        if (d.getRawType(parameterUpperBound) != k0.class) {
            return new j8.b(parameterUpperBound, 12);
        }
        if (parameterUpperBound instanceof ParameterizedType) {
            return new com.google.gson.internal.c(d.getParameterUpperBound(0, (ParameterizedType) parameterUpperBound));
        }
        throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
    }
}
