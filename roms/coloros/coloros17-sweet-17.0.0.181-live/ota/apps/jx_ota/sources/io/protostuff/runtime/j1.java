package io.protostuff.runtime;

import io.protostuff.WireFormat$FieldType;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class j1 extends p1 {
    @Override // io.protostuff.runtime.k
    public final Object a(io.protostuff.b bVar) {
        throw new UnsupportedOperationException();
    }

    @Override // io.protostuff.runtime.k
    public final Class b() {
        throw new UnsupportedOperationException();
    }

    @Override // io.protostuff.runtime.k
    public final WireFormat$FieldType c() {
        throw new UnsupportedOperationException();
    }

    @Override // io.protostuff.runtime.k
    public final void d(io.protostuff.p pVar, int i9, Object obj, boolean z10) {
        throw new UnsupportedOperationException();
    }

    @Override // io.protostuff.runtime.p1
    public final o e(int i9, String str, Field field, n0 n0Var) {
        Class<?> type = field.getType();
        io.protostuff.o oVar = (io.protostuff.o) field.getAnnotation(io.protostuff.o.class);
        int i10 = n0Var.f10103a & 128;
        p1 p1Var = p1.f10159r;
        if (i10 != 0 && (oVar == null || oVar.value())) {
            return (type.getName().startsWith("java.util") || !p1.h(type, oVar, n0Var)) ? p1Var.e(i9, str, field, n0Var) : p1.f10160s.e(i9, str, field, n0Var);
        }
        if (Modifier.isAbstract(type.getModifiers())) {
            if (!type.isInterface()) {
                return p1Var.e(i9, str, field, n0Var);
            }
            if (oVar == null) {
                if ((n0Var.f10103a & 16) != 0) {
                    return p1Var.e(i9, str, field, n0Var);
                }
            } else if (oVar.value()) {
                return p1Var.e(i9, str, field, n0Var);
            }
        }
        if (EnumSet.class.isAssignableFrom(field.getType())) {
            Class clsG = p1.g(field, 0);
            if (clsG == null) {
                return p1Var.e(i9, str, field, n0Var);
            }
            io.protostuff.e eVarA = n0Var.c(clsG).a();
            n nVarC = n0Var.c(clsG);
            c7.g gVarH = k1.f10084a.h(field);
            WireFormat$FieldType wireFormat$FieldType = WireFormat$FieldType.DOUBLE;
            return new h1(i9, gVarH, eVarA, (io.protostuff.t) field.getAnnotation(io.protostuff.t.class), nVarC, n0Var, str);
        }
        io.protostuff.e eVarA2 = n0Var.a(field.getType());
        Class clsG2 = p1.g(field, 0);
        k0 k0Var = n0Var.f10108h;
        if (clsG2 != null) {
            if (!Map.class.isAssignableFrom(clsG2) && !Collection.class.isAssignableFrom(clsG2)) {
                n0Var.b(clsG2);
                p1 p1Var2 = (p1) p1.f10145b.get(clsG2.getName());
                if (p1Var2 != null) {
                    c7.g gVarH2 = k1.f10084a.h(field);
                    p1Var2.c();
                    return new h1(i9, gVarH2, eVarA2, (io.protostuff.t) field.getAnnotation(io.protostuff.t.class), p1Var2, str);
                }
                if (io.protostuff.n.class.isAssignableFrom(clsG2)) {
                    return k1.a(i9, str, field, eVarA2, clsG2, n0Var);
                }
                if (clsG2.isEnum()) {
                    n nVarC2 = n0Var.c(clsG2);
                    c7.g gVarH3 = k1.f10084a.h(field);
                    WireFormat$FieldType wireFormat$FieldType2 = WireFormat$FieldType.DOUBLE;
                    return new h1(i9, gVarH3, eVarA2, (io.protostuff.t) field.getAnnotation(io.protostuff.t.class), nVarC2, n0Var, str);
                }
                t0 schemaFromCollectionOrMapGenericType = PolymorphicSchemaFactories.getSchemaFromCollectionOrMapGenericType(clsG2, n0Var);
                if (schemaFromCollectionOrMapGenericType != null) {
                    return k1.b(i9, str, field, eVarA2, schemaFromCollectionOrMapGenericType, schemaFromCollectionOrMapGenericType.c());
                }
                if (p1.h(clsG2, oVar, n0Var)) {
                    return k1.a(i9, str, field, eVarA2, clsG2, n0Var);
                }
                if (clsG2.isInterface()) {
                    return k1.b(i9, str, field, eVarA2, k0Var, (io.protostuff.j) k0Var.c);
                }
                c7.g gVarH4 = k1.f10084a.h(field);
                WireFormat$FieldType wireFormat$FieldType3 = WireFormat$FieldType.DOUBLE;
                return new i1(i9, str, (io.protostuff.t) field.getAnnotation(io.protostuff.t.class), eVarA2, gVarH4, n0Var, clsG2, field, eVarA2, 1);
            }
            n0Var.e(clsG2);
        }
        return k1.b(i9, str, field, eVarA2, k0Var, (io.protostuff.j) k0Var.c);
    }
}
