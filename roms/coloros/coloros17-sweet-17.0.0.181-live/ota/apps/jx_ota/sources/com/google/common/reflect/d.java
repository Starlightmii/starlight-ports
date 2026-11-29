package com.google.common.reflect;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class d extends c7.g {
    public final /* synthetic */ HashMap c;
    public final /* synthetic */ Type d;

    public d(HashMap map, Type type) {
        this.c = map;
        this.d = type;
    }

    @Override // c7.g
    public final void s(Class cls) {
        Type type = this.d;
        if (type instanceof WildcardType) {
            return;
        }
        throw new IllegalArgumentException("No type mapping from " + cls + " to " + type);
    }

    @Override // c7.g
    public final void t(GenericArrayType genericArrayType) {
        Type type = this.d;
        if (type instanceof WildcardType) {
            return;
        }
        Type typeC = y.c(type);
        com.google.common.base.y.i(typeC != null, "%s is not an array type.", type);
        j.a(this.c, genericArrayType.getGenericComponentType(), typeC);
    }

    @Override // c7.g
    public final void u(ParameterizedType parameterizedType) {
        Type type = this.d;
        if (type instanceof WildcardType) {
            return;
        }
        try {
            ParameterizedType parameterizedType2 = (ParameterizedType) ParameterizedType.class.cast(type);
            Type ownerType = parameterizedType.getOwnerType();
            HashMap map = this.c;
            if (ownerType != null && parameterizedType2.getOwnerType() != null) {
                j.a(map, parameterizedType.getOwnerType(), parameterizedType2.getOwnerType());
            }
            com.google.common.base.y.j(parameterizedType.getRawType().equals(parameterizedType2.getRawType()), "Inconsistent raw type: %s vs. %s", parameterizedType, type);
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            Type[] actualTypeArguments2 = parameterizedType2.getActualTypeArguments();
            com.google.common.base.y.j(actualTypeArguments.length == actualTypeArguments2.length, "%s not compatible with %s", parameterizedType, parameterizedType2);
            for (int i9 = 0; i9 < actualTypeArguments.length; i9++) {
                j.a(map, actualTypeArguments[i9], actualTypeArguments2[i9]);
            }
        } catch (ClassCastException unused) {
            throw new IllegalArgumentException(type + " is not a ParameterizedType");
        }
    }

    @Override // c7.g
    public final void v(TypeVariable typeVariable) {
        this.c.put(new g(typeVariable), this.d);
    }

    @Override // c7.g
    public final void w(WildcardType wildcardType) {
        HashMap map;
        Type type = this.d;
        if (type instanceof WildcardType) {
            WildcardType wildcardType2 = (WildcardType) type;
            Type[] upperBounds = wildcardType.getUpperBounds();
            Type[] upperBounds2 = wildcardType2.getUpperBounds();
            Type[] lowerBounds = wildcardType.getLowerBounds();
            Type[] lowerBounds2 = wildcardType2.getLowerBounds();
            com.google.common.base.y.j(upperBounds.length == upperBounds2.length && lowerBounds.length == lowerBounds2.length, "Incompatible type: %s vs. %s", wildcardType, type);
            int i9 = 0;
            while (true) {
                int length = upperBounds.length;
                map = this.c;
                if (i9 >= length) {
                    break;
                }
                j.a(map, upperBounds[i9], upperBounds2[i9]);
                i9++;
            }
            for (int i10 = 0; i10 < lowerBounds.length; i10++) {
                j.a(map, lowerBounds[i10], lowerBounds2[i10]);
            }
        }
    }
}
