package com.google.common.reflect;

import java.io.Serializable;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class Types$GenericArrayTypeImpl implements GenericArrayType, Serializable {
    private static final long serialVersionUID = 0;
    private final Type componentType;

    public Types$GenericArrayTypeImpl(Type type) {
        this.componentType = Types$JavaVersion.CURRENT.usedInGenericType(type);
    }

    public boolean equals(Object obj) {
        if (obj instanceof GenericArrayType) {
            return Objects.equals(getGenericComponentType(), ((GenericArrayType) obj).getGenericComponentType());
        }
        return false;
    }

    @Override // java.lang.reflect.GenericArrayType
    public Type getGenericComponentType() {
        return this.componentType;
    }

    public int hashCode() {
        return this.componentType.hashCode();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        Type type = this.componentType;
        com.google.common.base.r rVar = y.f6711a;
        return androidx.view.e.p(sb2, type instanceof Class ? ((Class) type).getName() : type.toString(), "[]");
    }
}
