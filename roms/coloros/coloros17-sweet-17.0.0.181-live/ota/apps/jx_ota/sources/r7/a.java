package r7;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f12769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Type f12770b;
    public final int c;

    public a() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        if (genericSuperclass instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) genericSuperclass;
            if (parameterizedType.getRawType() == a.class) {
                Type typeA = com.google.gson.internal.a.a(parameterizedType.getActualTypeArguments()[0]);
                this.f12770b = typeA;
                this.f12769a = com.google.gson.internal.a.g(typeA);
                this.c = typeA.hashCode();
                return;
            }
        } else if (genericSuperclass == a.class) {
            throw new IllegalStateException("TypeToken must be created with a type argument: new TypeToken<...>() {}; When using code shrinkers (ProGuard, R8, ...) make sure that generic signatures are preserved.");
        }
        throw new IllegalStateException("Must only create direct subclasses of TypeToken");
    }

    public static a a(Type... typeArr) {
        TypeVariable[] typeParameters = List.class.getTypeParameters();
        int length = typeParameters.length;
        int length2 = typeArr.length;
        if (length2 != length) {
            throw new IllegalArgumentException(List.class.getName() + " requires " + length + " type arguments, but got " + length2);
        }
        for (int i9 = 0; i9 < length; i9++) {
            Type type = typeArr[i9];
            Class<?> clsG = com.google.gson.internal.a.g(type);
            TypeVariable typeVariable = typeParameters[i9];
            for (Type type2 : typeVariable.getBounds()) {
                if (!com.google.gson.internal.a.g(type2).isAssignableFrom(clsG)) {
                    throw new IllegalArgumentException("Type argument " + type + " does not satisfy bounds for type variable " + typeVariable + " declared by " + List.class);
                }
            }
        }
        return new a(com.google.gson.internal.a.i(typeArr));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            if (com.google.gson.internal.a.d(this.f12770b, ((a) obj).f12770b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c;
    }

    public final String toString() {
        return com.google.gson.internal.a.l(this.f12770b);
    }

    public a(Type type) {
        Objects.requireNonNull(type);
        Type typeA = com.google.gson.internal.a.a(type);
        this.f12770b = typeA;
        this.f12769a = com.google.gson.internal.a.g(typeA);
        this.c = typeA.hashCode();
    }
}
