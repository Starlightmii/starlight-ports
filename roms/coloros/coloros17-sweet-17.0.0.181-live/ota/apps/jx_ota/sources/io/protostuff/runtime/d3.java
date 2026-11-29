package io.protostuff.runtime;

import io.protostuff.WireFormat$FieldType;
import java.lang.reflect.Field;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class d3 extends p1 {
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
        if (oVar != null) {
            return k1.f10085b.e(i9, str, field, n0Var);
        }
        if (EnumSet.class.isAssignableFrom(type)) {
            Class clsG = p1.g(field, 0);
            if (clsG == null) {
                return p1Var.e(i9, str, field, n0Var);
            }
            io.protostuff.e eVarA = n0Var.c(clsG).a();
            n nVarC = n0Var.c(clsG);
            c7.g gVarH = e3.f10057a.h(field);
            WireFormat$FieldType wireFormat$FieldType = WireFormat$FieldType.DOUBLE;
            return new z2(i9, gVarH, eVarA, (io.protostuff.t) field.getAnnotation(io.protostuff.t.class), nVarC, n0Var, str);
        }
        io.protostuff.e eVarA2 = n0Var.a(type);
        Class clsG2 = p1.g(field, 0);
        if (clsG2 != null) {
            if (!Map.class.isAssignableFrom(clsG2) && !Collection.class.isAssignableFrom(clsG2)) {
                n0Var.b(clsG2);
                p1 p1Var2 = (p1) p1.f10145b.get(clsG2.getName());
                if (p1Var2 != null) {
                    c7.g gVarH2 = e3.f10057a.h(field);
                    p1Var2.c();
                    return new z2(i9, gVarH2, eVarA2, (io.protostuff.t) field.getAnnotation(io.protostuff.t.class), p1Var2, str);
                }
                if (io.protostuff.n.class.isAssignableFrom(clsG2)) {
                    return e3.a(i9, str, field, eVarA2, clsG2, n0Var);
                }
                if (clsG2.isEnum()) {
                    n nVarC2 = n0Var.c(clsG2);
                    c7.g gVarH3 = e3.f10057a.h(field);
                    WireFormat$FieldType wireFormat$FieldType2 = WireFormat$FieldType.DOUBLE;
                    return new z2(i9, gVarH3, eVarA2, (io.protostuff.t) field.getAnnotation(io.protostuff.t.class), nVarC2, n0Var, str);
                }
                r0 factoryFromRepeatedValueGenericType = PolymorphicSchemaFactories.getFactoryFromRepeatedValueGenericType(clsG2);
                if (factoryFromRepeatedValueGenericType != null) {
                    return e3.b(i9, str, field, eVarA2, clsG2, factoryFromRepeatedValueGenericType, n0Var);
                }
                if (p1.h(clsG2, oVar, n0Var)) {
                    return e3.a(i9, str, field, eVarA2, clsG2, n0Var);
                }
                if (clsG2.isInterface()) {
                    return e3.b(i9, str, field, eVarA2, clsG2, PolymorphicSchemaFactories.OBJECT, n0Var);
                }
                c7.g gVarH4 = e3.f10057a.h(field);
                WireFormat$FieldType wireFormat$FieldType3 = WireFormat$FieldType.DOUBLE;
                return new b3(i9, str, (io.protostuff.t) field.getAnnotation(io.protostuff.t.class), n0Var, gVarH4, eVarA2, clsG2, field);
            }
            n0Var.e(clsG2);
        }
        return e3.b(i9, str, field, eVarA2, clsG2, PolymorphicSchemaFactories.OBJECT, n0Var);
    }
}
