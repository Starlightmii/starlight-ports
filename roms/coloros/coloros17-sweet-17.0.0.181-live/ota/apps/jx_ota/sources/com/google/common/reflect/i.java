package com.google.common.reflect;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i f6697b = new i(new AtomicInteger());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicInteger f6698a;

    public i(AtomicInteger atomicInteger) {
        this.f6698a = atomicInteger;
    }

    public final Type a(Type type) {
        type.getClass();
        if ((type instanceof Class) || (type instanceof TypeVariable)) {
            return type;
        }
        boolean z10 = type instanceof GenericArrayType;
        AtomicInteger atomicInteger = this.f6698a;
        if (z10) {
            return y.d(new i(atomicInteger).a(((GenericArrayType) type).getGenericComponentType()));
        }
        if (!(type instanceof ParameterizedType)) {
            if (!(type instanceof WildcardType)) {
                throw new AssertionError("must have been one of the known types");
            }
            WildcardType wildcardType = (WildcardType) type;
            return wildcardType.getLowerBounds().length == 0 ? b(wildcardType.getUpperBounds()) : type;
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        Class cls = (Class) parameterizedType.getRawType();
        TypeVariable[] typeParameters = cls.getTypeParameters();
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        for (int i9 = 0; i9 < actualTypeArguments.length; i9++) {
            actualTypeArguments[i9] = new h(atomicInteger, typeParameters[i9]).a(actualTypeArguments[i9]);
        }
        i iVar = new i(atomicInteger);
        Type ownerType = parameterizedType.getOwnerType();
        return y.f(ownerType == null ? null : iVar.a(ownerType), cls, actualTypeArguments);
    }

    public TypeVariable b(Type[] typeArr) {
        StringBuilder sb2 = new StringBuilder("capture#");
        sb2.append(this.f6698a.incrementAndGet());
        sb2.append("-of ? extends ");
        com.google.common.base.s sVar = new com.google.common.base.s(String.valueOf('&'));
        Iterator it = Arrays.asList(typeArr).iterator();
        StringBuilder sb3 = new StringBuilder();
        sVar.a(sb3, it);
        sb2.append(sb3.toString());
        return y.e(i.class, sb2.toString(), typeArr);
    }
}
