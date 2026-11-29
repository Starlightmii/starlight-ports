package com.oplus.systemui.plugins.r8;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class Go {
    public final Class a;
    public final Type b;
    public final int c;

    public Go() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        if (genericSuperclass instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) genericSuperclass;
            if (parameterizedType.getRawType() == Go.class) {
                Type typeA = com.google.gson.internal.a.a(parameterizedType.getActualTypeArguments()[0]);
                this.b = typeA;
                this.a = com.google.gson.internal.a.e(typeA);
                this.c = typeA.hashCode();
                return;
            }
        } else if (genericSuperclass == Go.class) {
            throw new IllegalStateException("TypeToken must be created with a type argument: new TypeToken<...>() {}; When using code shrinkers (ProGuard, R8, ...) make sure that generic signatures are preserved.");
        }
        throw new IllegalStateException("Must only create direct subclasses of TypeToken");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Go) {
            return com.google.gson.internal.a.c(this.b, ((Go) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        return this.c;
    }

    public final String toString() {
        return com.google.gson.internal.a.h(this.b);
    }

    public Go(Type type) {
        Objects.requireNonNull(type);
        Type typeA = com.google.gson.internal.a.a(type);
        this.b = typeA;
        this.a = com.google.gson.internal.a.e(typeA);
        this.c = typeA.hashCode();
    }
}
