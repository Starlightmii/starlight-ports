package io.protostuff.runtime;

import java.lang.reflect.Field;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public enum PolymorphicSchemaFactories implements r0 {
    ARRAY { // from class: io.protostuff.runtime.PolymorphicSchemaFactories.1
        @Override // io.protostuff.runtime.PolymorphicSchemaFactories, io.protostuff.runtime.r0
        public t0 newSchema(Class<?> cls, n0 n0Var, s0 s0Var) {
            e eVar;
            Class<?> componentType = cls.getComponentType();
            p1 p1VarF = p1.f(componentType, n0Var);
            if (p1VarF == p1.f10163v) {
                ((j) n0Var).X.get(componentType.getName()).getClass();
                throw new ClassCastException();
            }
            int i9 = p1VarF.f10165a;
            if (i9 <= 0 || i9 >= 15) {
                if (componentType.isEnum()) {
                    return new f(n0Var, s0Var, n0Var.c(componentType));
                }
                if (p1VarF != p1.f10160s && (p1VarF != p1.f10161t || !p1.h(componentType, null, n0Var))) {
                    return new u0(n0Var, s0Var);
                }
                g gVarD = n0Var.d(componentType, true);
                gVarD.getClass();
                return new f(n0Var, s0Var, gVarD);
            }
            switch (i9) {
                case 1:
                    eVar = new e(n0Var, s0Var, componentType.isPrimitive(), 0);
                    break;
                case 2:
                default:
                    throw new RuntimeException("Should not happen.");
                case 3:
                    eVar = new e(n0Var, s0Var, componentType.isPrimitive(), 1);
                    break;
                case 4:
                    eVar = new e(n0Var, s0Var, componentType.isPrimitive(), 6);
                    break;
                case 5:
                    eVar = new e(n0Var, s0Var, componentType.isPrimitive(), 4);
                    break;
                case 6:
                    eVar = new e(n0Var, s0Var, componentType.isPrimitive(), 5);
                    break;
                case 7:
                    eVar = new e(n0Var, s0Var, componentType.isPrimitive(), 3);
                    break;
                case 8:
                    eVar = new e(n0Var, s0Var, componentType.isPrimitive(), 2);
                    break;
                case 9:
                    return new d(n0Var, s0Var, 5);
                case 10:
                    return new d(n0Var, s0Var, 3);
                case 11:
                    return new d(n0Var, s0Var, 2);
                case 12:
                    return new d(n0Var, s0Var, 0);
                case 13:
                    return new d(n0Var, s0Var, 1);
                case 14:
                    return new d(n0Var, s0Var, 4);
            }
            return eVar;
        }
    },
    NUMBER { // from class: io.protostuff.runtime.PolymorphicSchemaFactories.2
        @Override // io.protostuff.runtime.PolymorphicSchemaFactories, io.protostuff.runtime.r0
        public t0 newSchema(Class<?> cls, n0 n0Var, s0 s0Var) {
            return new x0(n0Var, s0Var);
        }
    },
    CLASS { // from class: io.protostuff.runtime.PolymorphicSchemaFactories.3
        @Override // io.protostuff.runtime.PolymorphicSchemaFactories, io.protostuff.runtime.r0
        public t0 newSchema(Class<?> cls, n0 n0Var, s0 s0Var) {
            return new y0(n0Var, s0Var);
        }
    },
    ENUM { // from class: io.protostuff.runtime.PolymorphicSchemaFactories.4
        @Override // io.protostuff.runtime.PolymorphicSchemaFactories, io.protostuff.runtime.r0
        public t0 newSchema(Class<?> cls, n0 n0Var, s0 s0Var) {
            return new z0(n0Var, s0Var);
        }
    },
    COLLECTION { // from class: io.protostuff.runtime.PolymorphicSchemaFactories.5
        @Override // io.protostuff.runtime.PolymorphicSchemaFactories, io.protostuff.runtime.r0
        public t0 newSchema(Class<?> cls, n0 n0Var, s0 s0Var) {
            return new a1(n0Var, s0Var);
        }
    },
    MAP { // from class: io.protostuff.runtime.PolymorphicSchemaFactories.6
        @Override // io.protostuff.runtime.PolymorphicSchemaFactories, io.protostuff.runtime.r0
        public t0 newSchema(Class<?> cls, n0 n0Var, s0 s0Var) {
            return new b1(n0Var, s0Var);
        }
    },
    THROWABLE { // from class: io.protostuff.runtime.PolymorphicSchemaFactories.7
        @Override // io.protostuff.runtime.PolymorphicSchemaFactories, io.protostuff.runtime.r0
        public t0 newSchema(Class<?> cls, n0 n0Var, s0 s0Var) {
            return new c1(n0Var, s0Var);
        }
    },
    POJO { // from class: io.protostuff.runtime.PolymorphicSchemaFactories.8
        @Override // io.protostuff.runtime.PolymorphicSchemaFactories, io.protostuff.runtime.r0
        public t0 newSchema(Class<?> cls, n0 n0Var, s0 s0Var) {
            return new v0(n0Var, s0Var, 1);
        }
    },
    POJO_MAP { // from class: io.protostuff.runtime.PolymorphicSchemaFactories.9
        @Override // io.protostuff.runtime.PolymorphicSchemaFactories, io.protostuff.runtime.r0
        public t0 newSchema(Class<?> cls, n0 n0Var, s0 s0Var) {
            return new v0(n0Var, s0Var, 2);
        }
    },
    POJO_COLLECTION { // from class: io.protostuff.runtime.PolymorphicSchemaFactories.10
        @Override // io.protostuff.runtime.PolymorphicSchemaFactories, io.protostuff.runtime.r0
        public t0 newSchema(Class<?> cls, n0 n0Var, s0 s0Var) {
            return new v0(n0Var, s0Var, 0);
        }
    },
    OBJECT { // from class: io.protostuff.runtime.PolymorphicSchemaFactories.11
        @Override // io.protostuff.runtime.PolymorphicSchemaFactories, io.protostuff.runtime.r0
        public t0 newSchema(Class<?> cls, n0 n0Var, s0 s0Var) {
            return new w0(n0Var, s0Var);
        }
    };

    PolymorphicSchemaFactories(AnonymousClass1 anonymousClass1) {
    }

    public static r0 getFactoryFromField(Field field, n0 n0Var) {
        Class<?> type = field.getType();
        if (type.isArray()) {
            return ARRAY;
        }
        if (Number.class == type) {
            return NUMBER;
        }
        if (Class.class == type) {
            return CLASS;
        }
        if (Enum.class == type) {
            return ENUM;
        }
        if (Throwable.class.isAssignableFrom(type)) {
            return THROWABLE;
        }
        if (Map.class.isAssignableFrom(type)) {
            return (n0Var.f10103a & 256) != 0 ? POJO_MAP : MAP;
        }
        if (Collection.class.isAssignableFrom(type)) {
            return (n0Var.f10103a & 128) != 0 ? POJO_COLLECTION : COLLECTION;
        }
        return OBJECT;
    }

    public static r0 getFactoryFromRepeatedValueGenericType(Class<?> cls) {
        if (cls.isArray()) {
            return ARRAY;
        }
        if (Number.class == cls) {
            return NUMBER;
        }
        if (Class.class == cls) {
            return CLASS;
        }
        if (Enum.class == cls) {
            return ENUM;
        }
        if (Object.class == cls) {
            return OBJECT;
        }
        if (Throwable.class.isAssignableFrom(cls)) {
            return THROWABLE;
        }
        return null;
    }

    public static t0 getSchemaFromCollectionOrMapGenericType(Class<?> cls, n0 n0Var) {
        if (!cls.isArray()) {
            if (Number.class == cls) {
                return n0Var.d;
            }
            if (Class.class == cls) {
                return n0Var.f10105e;
            }
            if (Enum.class == cls) {
                return n0Var.f10106f;
            }
            if (Object.class == cls) {
                return n0Var.f10108h;
            }
            if (Throwable.class.isAssignableFrom(cls)) {
                return n0Var.f10107g;
            }
            return null;
        }
        Class<?> componentType = cls.getComponentType();
        p1 p1VarF = p1.f(componentType, n0Var);
        if (p1VarF == p1.f10163v) {
            ((j) n0Var).X.get(componentType.getName()).getClass();
            throw new ClassCastException();
        }
        int i9 = p1VarF.f10165a;
        if (i9 <= 0 || i9 >= 15) {
            if (componentType.isEnum()) {
                return n0Var.c(componentType).c;
            }
            return (p1VarF == p1.f10160s || (p1VarF == p1.f10161t && p1.h(componentType, null, n0Var))) ? n0Var.d(componentType, true).f10066b : n0Var.c;
        }
        switch (i9) {
            case 1:
                return n0Var.f10120t;
            case 2:
            default:
                throw new RuntimeException("Should not happen.");
            case 3:
                return n0Var.f10123w;
            case 4:
                return n0Var.f10125z;
            case 5:
                return n0Var.C;
            case 6:
                return n0Var.F;
            case 7:
                return n0Var.I;
            case 8:
                return n0Var.L;
            case 9:
                return n0Var.M;
            case 10:
                return n0Var.N;
            case 11:
                return n0Var.O;
            case 12:
                return n0Var.P;
            case 13:
                return n0Var.Q;
            case 14:
                return n0Var.R;
        }
    }

    @Override // io.protostuff.runtime.r0
    public abstract /* synthetic */ t0 newSchema(Class cls, n0 n0Var, s0 s0Var);
}
