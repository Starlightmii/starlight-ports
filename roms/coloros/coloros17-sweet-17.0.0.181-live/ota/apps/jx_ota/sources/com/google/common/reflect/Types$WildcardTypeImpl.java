package com.google.common.reflect;

import com.google.common.base.Optional;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.g4;
import com.google.common.collect.h9;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
final class Types$WildcardTypeImpl implements WildcardType, Serializable {
    private static final long serialVersionUID = 0;
    private final ImmutableList<Type> lowerBounds;
    private final ImmutableList<Type> upperBounds;

    public Types$WildcardTypeImpl(Type[] typeArr, Type[] typeArr2) {
        y.b(typeArr, "lower bound for wildcard");
        y.b(typeArr2, "upper bound for wildcard");
        Types$JavaVersion types$JavaVersion = Types$JavaVersion.CURRENT;
        this.lowerBounds = types$JavaVersion.usedInGenericType(typeArr);
        this.upperBounds = types$JavaVersion.usedInGenericType(typeArr2);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof WildcardType)) {
            return false;
        }
        WildcardType wildcardType = (WildcardType) obj;
        return this.lowerBounds.equals(Arrays.asList(wildcardType.getLowerBounds())) && this.upperBounds.equals(Arrays.asList(wildcardType.getUpperBounds()));
    }

    @Override // java.lang.reflect.WildcardType
    public Type[] getLowerBounds() {
        ImmutableList<Type> immutableList = this.lowerBounds;
        com.google.common.base.r rVar = y.f6711a;
        return (Type[]) immutableList.toArray(new Type[0]);
    }

    @Override // java.lang.reflect.WildcardType
    public Type[] getUpperBounds() {
        ImmutableList<Type> immutableList = this.upperBounds;
        com.google.common.base.r rVar = y.f6711a;
        return (Type[]) immutableList.toArray(new Type[0]);
    }

    public int hashCode() {
        return this.upperBounds.hashCode() ^ this.lowerBounds.hashCode();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("?");
        h9 it = this.lowerBounds.iterator();
        while (it.hasNext()) {
            Type type = (Type) it.next();
            sb2.append(" super ");
            sb2.append(Types$JavaVersion.CURRENT.typeName(type));
        }
        ImmutableList<Type> immutableList = this.upperBounds;
        com.google.common.base.r rVar = y.f6711a;
        com.google.common.base.w wVarA = com.google.common.base.y.A(com.google.common.base.y.v(Object.class));
        immutableList.getClass();
        Optional.absent();
        Iterator<Type> it2 = immutableList.iterator();
        it2.getClass();
        g4 g4Var = new g4(it2, wVarA);
        while (g4Var.hasNext()) {
            Type type2 = (Type) g4Var.next();
            sb2.append(" extends ");
            sb2.append(Types$JavaVersion.CURRENT.typeName(type2));
        }
        return sb2.toString();
    }
}
