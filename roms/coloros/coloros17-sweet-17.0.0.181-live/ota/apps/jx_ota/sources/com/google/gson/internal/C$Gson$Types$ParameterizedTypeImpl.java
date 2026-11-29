package com.google.gson.internal;

import java.io.Serializable;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.gson.internal.$Gson$Types$ParameterizedTypeImpl, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
final class C$Gson$Types$ParameterizedTypeImpl implements ParameterizedType, Serializable {
    private static final long serialVersionUID = 0;
    private final Type ownerType;
    private final Type rawType;
    private final Type[] typeArguments;

    public C$Gson$Types$ParameterizedTypeImpl(Type type, Type type2, Type... typeArr) {
        Objects.requireNonNull(type2);
        if (type2 instanceof Class) {
            Class cls = (Class) type2;
            boolean z10 = true;
            boolean z11 = Modifier.isStatic(cls.getModifiers()) || cls.getEnclosingClass() == null;
            if (type == null && !z11) {
                z10 = false;
            }
            a.b(z10);
        }
        this.ownerType = type == null ? null : a.a(type);
        this.rawType = a.a(type2);
        Type[] typeArr2 = (Type[]) typeArr.clone();
        this.typeArguments = typeArr2;
        int length = typeArr2.length;
        for (int i9 = 0; i9 < length; i9++) {
            Objects.requireNonNull(this.typeArguments[i9]);
            a.c(this.typeArguments[i9]);
            Type[] typeArr3 = this.typeArguments;
            typeArr3[i9] = a.a(typeArr3[i9]);
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof ParameterizedType) && a.d(this, (ParameterizedType) obj);
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type[] getActualTypeArguments() {
        return (Type[]) this.typeArguments.clone();
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type getOwnerType() {
        return this.ownerType;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type getRawType() {
        return this.rawType;
    }

    public int hashCode() {
        int iHashCode = Arrays.hashCode(this.typeArguments) ^ this.rawType.hashCode();
        Type type = this.ownerType;
        return (type != null ? type.hashCode() : 0) ^ iHashCode;
    }

    public String toString() {
        int length = this.typeArguments.length;
        if (length == 0) {
            return a.l(this.rawType);
        }
        StringBuilder sb2 = new StringBuilder((length + 1) * 30);
        sb2.append(a.l(this.rawType));
        sb2.append("<");
        sb2.append(a.l(this.typeArguments[0]));
        for (int i9 = 1; i9 < length; i9++) {
            sb2.append(", ");
            sb2.append(a.l(this.typeArguments[i9]));
        }
        sb2.append(">");
        return sb2.toString();
    }
}
