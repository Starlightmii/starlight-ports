package com.google.common.reflect;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.a3;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* JADX INFO: loaded from: classes.dex */
enum Types$JavaVersion {
    JAVA6 { // from class: com.google.common.reflect.Types$JavaVersion.1
        @Override // com.google.common.reflect.Types$JavaVersion
        public Type usedInGenericType(Type type) {
            type.getClass();
            if (!(type instanceof Class)) {
                return type;
            }
            Class cls = (Class) type;
            return cls.isArray() ? new Types$GenericArrayTypeImpl(cls.getComponentType()) : type;
        }

        @Override // com.google.common.reflect.Types$JavaVersion
        public GenericArrayType newArrayType(Type type) {
            return new Types$GenericArrayTypeImpl(type);
        }
    },
    JAVA7 { // from class: com.google.common.reflect.Types$JavaVersion.2
        @Override // com.google.common.reflect.Types$JavaVersion
        public Type newArrayType(Type type) {
            if (!(type instanceof Class)) {
                return new Types$GenericArrayTypeImpl(type);
            }
            com.google.common.base.r rVar = y.f6711a;
            return Array.newInstance((Class<?>) type, 0).getClass();
        }

        @Override // com.google.common.reflect.Types$JavaVersion
        public Type usedInGenericType(Type type) {
            type.getClass();
            return type;
        }
    },
    JAVA8 { // from class: com.google.common.reflect.Types$JavaVersion.3
        @Override // com.google.common.reflect.Types$JavaVersion
        public Type newArrayType(Type type) {
            return Types$JavaVersion.JAVA7.newArrayType(type);
        }

        @Override // com.google.common.reflect.Types$JavaVersion
        public String typeName(Type type) {
            return type.getTypeName();
        }

        @Override // com.google.common.reflect.Types$JavaVersion
        public Type usedInGenericType(Type type) {
            return Types$JavaVersion.JAVA7.usedInGenericType(type);
        }
    },
    JAVA9 { // from class: com.google.common.reflect.Types$JavaVersion.4
        @Override // com.google.common.reflect.Types$JavaVersion
        public boolean jdkTypeDuplicatesOwnerName() {
            return false;
        }

        @Override // com.google.common.reflect.Types$JavaVersion
        public Type newArrayType(Type type) {
            return Types$JavaVersion.JAVA8.newArrayType(type);
        }

        @Override // com.google.common.reflect.Types$JavaVersion
        public String typeName(Type type) {
            return type.getTypeName();
        }

        @Override // com.google.common.reflect.Types$JavaVersion
        public Type usedInGenericType(Type type) {
            return Types$JavaVersion.JAVA8.usedInGenericType(type);
        }
    };

    static final Types$JavaVersion CURRENT;

    static {
        Types$JavaVersion types$JavaVersion = JAVA6;
        Types$JavaVersion types$JavaVersion2 = JAVA7;
        Types$JavaVersion types$JavaVersion3 = JAVA8;
        Types$JavaVersion types$JavaVersion4 = JAVA9;
        if (AnnotatedElement.class.isAssignableFrom(TypeVariable.class)) {
            if (new t().capture().toString().contains("java.util.Map.java.util.Map")) {
                CURRENT = types$JavaVersion3;
                return;
            } else {
                CURRENT = types$JavaVersion4;
                return;
            }
        }
        if (new t().capture() instanceof Class) {
            CURRENT = types$JavaVersion2;
        } else {
            CURRENT = types$JavaVersion;
        }
    }

    Types$JavaVersion(r rVar) {
    }

    public boolean jdkTypeDuplicatesOwnerName() {
        return true;
    }

    public abstract Type newArrayType(Type type);

    public String typeName(Type type) {
        com.google.common.base.r rVar = y.f6711a;
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }

    public final ImmutableList<Type> usedInGenericType(Type[] typeArr) {
        a3 a3VarBuilder = ImmutableList.builder();
        for (Type type : typeArr) {
            a3VarBuilder.d(usedInGenericType(type));
        }
        return a3VarBuilder.b();
    }

    public abstract Type usedInGenericType(Type type);
}
