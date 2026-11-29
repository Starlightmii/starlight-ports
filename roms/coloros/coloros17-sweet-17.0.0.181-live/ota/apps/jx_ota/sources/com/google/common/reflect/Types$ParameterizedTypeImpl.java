package com.google.common.reflect;

import com.google.common.base.Optional;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.h4;
import java.io.Serializable;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class Types$ParameterizedTypeImpl implements ParameterizedType, Serializable {
    private static final long serialVersionUID = 0;
    private final ImmutableList<Type> argumentsList;
    private final Type ownerType;
    private final Class<?> rawType;

    public Types$ParameterizedTypeImpl(Type type, Class<?> cls, Type[] typeArr) {
        cls.getClass();
        com.google.common.base.y.g(typeArr.length == cls.getTypeParameters().length);
        y.b(typeArr, "type parameter");
        this.ownerType = type;
        this.rawType = cls;
        this.argumentsList = Types$JavaVersion.CURRENT.usedInGenericType(typeArr);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ParameterizedType)) {
            return false;
        }
        ParameterizedType parameterizedType = (ParameterizedType) obj;
        return getRawType().equals(parameterizedType.getRawType()) && Objects.equals(getOwnerType(), parameterizedType.getOwnerType()) && Arrays.equals(getActualTypeArguments(), parameterizedType.getActualTypeArguments());
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type[] getActualTypeArguments() {
        ImmutableList<Type> immutableList = this.argumentsList;
        com.google.common.base.r rVar = y.f6711a;
        return (Type[]) immutableList.toArray(new Type[0]);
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
        Type type = this.ownerType;
        return this.rawType.hashCode() ^ ((type == null ? 0 : type.hashCode()) ^ this.argumentsList.hashCode());
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (this.ownerType != null) {
            Types$JavaVersion types$JavaVersion = Types$JavaVersion.CURRENT;
            if (types$JavaVersion.jdkTypeDuplicatesOwnerName()) {
                sb2.append(types$JavaVersion.typeName(this.ownerType));
                sb2.append('.');
            }
        }
        sb2.append(this.rawType.getName());
        sb2.append('<');
        com.google.common.base.r rVar = y.f6711a;
        ImmutableList<Type> immutableList = this.argumentsList;
        final Types$JavaVersion types$JavaVersion2 = Types$JavaVersion.CURRENT;
        Objects.requireNonNull(types$JavaVersion2);
        com.google.common.base.o oVar = new com.google.common.base.o() { // from class: com.google.common.reflect.v
            @Override // com.google.common.base.o
            public final Object apply(Object obj) {
                return types$JavaVersion2.typeName((Type) obj);
            }
        };
        immutableList.getClass();
        Optional.absent();
        rVar.getClass();
        h4 h4Var = new h4(immutableList.iterator(), oVar, 0);
        StringBuilder sb3 = new StringBuilder();
        rVar.a(sb3, h4Var);
        sb2.append(sb3.toString());
        sb2.append('>');
        return sb2.toString();
    }
}
