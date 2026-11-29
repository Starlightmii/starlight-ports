package com.google.gson.internal;

import com.oplus.utrace.lib.SdkConfigConst;
import java.io.Serializable;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.gson.internal.$Gson$Types$GenericArrayTypeImpl, reason: invalid class name */
/* JADX INFO: loaded from: classes2.dex */
final class C$Gson$Types$GenericArrayTypeImpl implements GenericArrayType, Serializable {
    private static final long serialVersionUID = 0;
    private final Type componentType;

    public C$Gson$Types$GenericArrayTypeImpl(Type type) {
        Objects.requireNonNull(type);
        this.componentType = a.a(type);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof GenericArrayType) && a.c(this, (GenericArrayType) obj);
    }

    @Override // java.lang.reflect.GenericArrayType
    public final Type getGenericComponentType() {
        return this.componentType;
    }

    public final int hashCode() {
        return this.componentType.hashCode();
    }

    public final String toString() {
        return a.h(this.componentType) + SdkConfigConst.EMPTY_JSON_ARRAY;
    }
}
