package com.google.common.reflect;

import com.google.common.collect.u3;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class e extends c7.g {
    public final /* synthetic */ int c;
    public final Object d;

    public /* synthetic */ e(Object obj, int i9) {
        this.c = i9;
        this.d = obj;
    }

    @Override // c7.g
    public void s(Class cls) {
        switch (this.c) {
            case 0:
                r(cls.getGenericSuperclass());
                r(cls.getGenericInterfaces());
                break;
            case 2:
                ((u3) this.d).a(cls);
                break;
        }
    }

    @Override // c7.g
    public void t(GenericArrayType genericArrayType) {
        switch (this.c) {
            case 1:
                r(genericArrayType.getGenericComponentType());
                break;
            case 2:
                Class<? super Object> rawType = TypeToken.of(genericArrayType.getGenericComponentType()).getRawType();
                com.google.common.base.r rVar = y.f6711a;
                ((u3) this.d).a(Array.newInstance(rawType, 0).getClass());
                break;
        }
    }

    @Override // c7.g
    public final void u(ParameterizedType parameterizedType) {
        switch (this.c) {
            case 0:
                Class cls = (Class) parameterizedType.getRawType();
                TypeVariable[] typeParameters = cls.getTypeParameters();
                Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                com.google.common.base.y.q(typeParameters.length == actualTypeArguments.length);
                for (int i9 = 0; i9 < typeParameters.length; i9++) {
                    g gVar = new g(typeParameters[i9]);
                    Type type = actualTypeArguments[i9];
                    HashMap map = (HashMap) this.d;
                    if (!map.containsKey(gVar)) {
                        Type type2 = type;
                        while (true) {
                            if (type2 == null) {
                                map.put(gVar, type);
                            }
                            boolean z10 = type2 instanceof TypeVariable;
                            g gVar2 = null;
                            if (z10 ? gVar.a((TypeVariable) type2) : false) {
                                while (type != null) {
                                    type = (Type) map.remove(type instanceof TypeVariable ? new g((TypeVariable) type) : null);
                                }
                            } else {
                                if (z10) {
                                    gVar2 = new g((TypeVariable) type2);
                                }
                                type2 = (Type) map.get(gVar2);
                            }
                            break;
                            break;
                        }
                    }
                }
                r(cls);
                r(parameterizedType.getOwnerType());
                break;
            case 1:
                r(parameterizedType.getActualTypeArguments());
                r(parameterizedType.getOwnerType());
                break;
            default:
                ((u3) this.d).a((Class) parameterizedType.getRawType());
                break;
        }
    }

    @Override // c7.g
    public final void v(TypeVariable typeVariable) {
        switch (this.c) {
            case 0:
                r(typeVariable.getBounds());
                return;
            case 1:
                throw new IllegalArgumentException(((TypeToken) this.d).runtimeType + "contains a type variable and is not safe for the operation");
            default:
                r(typeVariable.getBounds());
                return;
        }
    }

    @Override // c7.g
    public final void w(WildcardType wildcardType) {
        switch (this.c) {
            case 0:
                r(wildcardType.getUpperBounds());
                break;
            case 1:
                r(wildcardType.getLowerBounds());
                r(wildcardType.getUpperBounds());
                break;
            default:
                r(wildcardType.getUpperBounds());
                break;
        }
    }

    public e() {
        this.c = 0;
        this.d = new HashMap();
    }
}
