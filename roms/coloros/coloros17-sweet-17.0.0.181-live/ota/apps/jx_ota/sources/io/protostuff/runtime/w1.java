package io.protostuff.runtime;

import io.protostuff.MapSchema$MessageFactories;
import io.protostuff.WireFormat$FieldType;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.util.Collection;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class w1 extends p1 {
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
        io.protostuff.l lVar;
        Class<?> type = field.getType();
        io.protostuff.o oVar = (io.protostuff.o) field.getAnnotation(io.protostuff.o.class);
        if ((n0Var.f10103a & 256) != 0 && (oVar == null || oVar.value())) {
            return (type.getName().startsWith("java.util") || !p1.h(type, oVar, n0Var)) ? p1.f10159r.e(i9, str, field, n0Var) : p1.f10160s.e(i9, str, field, n0Var);
        }
        if (Modifier.isAbstract(type.getModifiers())) {
            if (!type.isInterface()) {
                return p1.f10159r.e(i9, str, field, n0Var);
            }
            if (oVar == null) {
                if ((n0Var.f10103a & 32) != 0) {
                    return p1.f10159r.e(i9, str, field, n0Var);
                }
            } else if (oVar.value()) {
                return p1.f10159r.e(i9, str, field, n0Var);
            }
        }
        if (EnumMap.class.isAssignableFrom(field.getType())) {
            Class clsG = p1.g(field, 0);
            if (clsG == null) {
                return p1.f10159r.e(i9, str, field, n0Var);
            }
            n nVarC = n0Var.c(clsG);
            i iVar = nVarC.f10098e;
            if (iVar == null) {
                synchronized (nVarC) {
                    iVar = nVarC.f10098e;
                    if (iVar == null) {
                        iVar = new i(nVarC);
                        nVarC.f10098e = iVar;
                    }
                }
            }
            lVar = iVar;
        } else {
            Class<?> type2 = field.getType();
            String name = type2.getName();
            ConcurrentHashMap concurrentHashMap = ((j) n0Var).W;
            io.protostuff.l iVar2 = (io.protostuff.l) concurrentHashMap.get(name);
            if (iVar2 == null) {
                if (name.startsWith("java.util") && MapSchema$MessageFactories.accept(type2.getSimpleName())) {
                    iVar2 = MapSchema$MessageFactories.valueOf(type2.getSimpleName());
                } else {
                    iVar2 = new i(type2);
                    io.protostuff.l lVar2 = (io.protostuff.l) concurrentHashMap.putIfAbsent(name, iVar2);
                    if (lVar2 != null) {
                        iVar2 = lVar2;
                    }
                }
            }
            lVar = iVar2;
        }
        Class clsG2 = p1.g(field, 0);
        if (clsG2 != null && 2 == ((ParameterizedType) field.getGenericType()).getActualTypeArguments().length) {
            if (!Map.class.isAssignableFrom(clsG2) && !Collection.class.isAssignableFrom(clsG2)) {
                Class clsG3 = p1.g(field, 1);
                if (clsG3 != null) {
                    if (!Map.class.isAssignableFrom(clsG3) && !Collection.class.isAssignableFrom(clsG3)) {
                        n0Var.b(clsG2);
                        HashMap map = p1.f10145b;
                        p1 p1Var = (p1) map.get(clsG2.getName());
                        if (p1Var != null) {
                            n0Var.b(clsG3);
                            p1 p1Var2 = (p1) map.get(clsG3.getName());
                            if (p1Var2 != null) {
                                WireFormat$FieldType wireFormat$FieldType = WireFormat$FieldType.DOUBLE;
                                return new r1(i9, str, (io.protostuff.t) field.getAnnotation(io.protostuff.t.class), lVar, field, p1Var, p1Var2);
                            }
                            if (io.protostuff.n.class.isAssignableFrom(clsG3)) {
                                return y1.a(i9, str, field, lVar, p1Var, clsG3, n0Var);
                            }
                            if (clsG3.isEnum()) {
                                n nVarC2 = n0Var.c(clsG3);
                                WireFormat$FieldType wireFormat$FieldType2 = WireFormat$FieldType.DOUBLE;
                                return new x1(i9, str, (io.protostuff.t) field.getAnnotation(io.protostuff.t.class), lVar, field, p1Var, nVarC2, n0Var);
                            }
                            t0 schemaFromCollectionOrMapGenericType = PolymorphicSchemaFactories.getSchemaFromCollectionOrMapGenericType(clsG3, n0Var);
                            if (schemaFromCollectionOrMapGenericType != null) {
                                return y1.d(i9, str, field, lVar, p1Var, schemaFromCollectionOrMapGenericType, schemaFromCollectionOrMapGenericType.c());
                            }
                            if (p1.h(clsG3, (io.protostuff.o) field.getAnnotation(io.protostuff.o.class), n0Var)) {
                                return y1.a(i9, str, field, lVar, p1Var, clsG3, n0Var);
                            }
                            if (clsG3.isInterface()) {
                                k0 k0Var = n0Var.f10108h;
                                return y1.d(i9, str, field, lVar, p1Var, k0Var, (io.protostuff.j) k0Var.c);
                            }
                            WireFormat$FieldType wireFormat$FieldType3 = WireFormat$FieldType.DOUBLE;
                            return new v1(i9, str, (io.protostuff.t) field.getAnnotation(io.protostuff.t.class), lVar, field, p1Var, n0Var, clsG3, lVar);
                        }
                        if (clsG2.isEnum()) {
                            n0Var.b(clsG3);
                            p1 p1Var3 = (p1) map.get(clsG3.getName());
                            if (p1Var3 != null) {
                                n nVarC3 = n0Var.c(clsG2);
                                WireFormat$FieldType wireFormat$FieldType4 = WireFormat$FieldType.DOUBLE;
                                return new x1(i9, str, (io.protostuff.t) field.getAnnotation(io.protostuff.t.class), lVar, field, nVarC3, n0Var, p1Var3);
                            }
                            if (io.protostuff.n.class.isAssignableFrom(clsG3)) {
                                return y1.e(i9, str, field, lVar, clsG2, clsG3, n0Var);
                            }
                            if (clsG3.isEnum()) {
                                n nVarC4 = n0Var.c(clsG2);
                                n nVarC5 = n0Var.c(clsG3);
                                WireFormat$FieldType wireFormat$FieldType5 = WireFormat$FieldType.DOUBLE;
                                return new r1(i9, str, (io.protostuff.t) field.getAnnotation(io.protostuff.t.class), lVar, field, nVarC4, n0Var, nVarC5);
                            }
                            t0 schemaFromCollectionOrMapGenericType2 = PolymorphicSchemaFactories.getSchemaFromCollectionOrMapGenericType(clsG3, n0Var);
                            if (schemaFromCollectionOrMapGenericType2 != null) {
                                return y1.f(i9, str, field, lVar, clsG2, schemaFromCollectionOrMapGenericType2, schemaFromCollectionOrMapGenericType2.c(), n0Var);
                            }
                            if (p1.h(clsG3, (io.protostuff.o) field.getAnnotation(io.protostuff.o.class), n0Var)) {
                                return y1.e(i9, str, field, lVar, clsG2, clsG3, n0Var);
                            }
                            if (clsG3.isInterface()) {
                                k0 k0Var2 = n0Var.f10108h;
                                return y1.f(i9, str, field, lVar, clsG2, k0Var2, (io.protostuff.j) k0Var2.c, n0Var);
                            }
                            n nVarC6 = n0Var.c(clsG2);
                            WireFormat$FieldType wireFormat$FieldType6 = WireFormat$FieldType.DOUBLE;
                            return new v1(i9, str, (io.protostuff.t) field.getAnnotation(io.protostuff.t.class), lVar, field, nVarC6, n0Var, clsG3, lVar, clsG2);
                        }
                        t0 schemaFromCollectionOrMapGenericType3 = PolymorphicSchemaFactories.getSchemaFromCollectionOrMapGenericType(clsG2, n0Var);
                        if (schemaFromCollectionOrMapGenericType3 != null) {
                            io.protostuff.s sVarC = schemaFromCollectionOrMapGenericType3.c();
                            k0 k0Var3 = n0Var.f10108h;
                            return y1.c(i9, str, field, lVar, schemaFromCollectionOrMapGenericType3, sVarC, k0Var3, (io.protostuff.j) k0Var3.c);
                        }
                        if (!p1.h(clsG2, (io.protostuff.o) field.getAnnotation(io.protostuff.o.class), n0Var)) {
                            k0 k0Var4 = n0Var.f10108h;
                            io.protostuff.j jVar = (io.protostuff.j) k0Var4.c;
                            return y1.c(i9, str, field, lVar, k0Var4, jVar, k0Var4, jVar);
                        }
                        n0Var.b(clsG3);
                        p1 p1Var4 = (p1) map.get(clsG3.getName());
                        if (p1Var4 != null) {
                            g gVarD = n0Var.d(clsG2, true);
                            WireFormat$FieldType wireFormat$FieldType7 = WireFormat$FieldType.DOUBLE;
                            return new t1(i9, str, (io.protostuff.t) field.getAnnotation(io.protostuff.t.class), lVar, field, gVarD, clsG2, p1Var4, lVar);
                        }
                        if (io.protostuff.n.class.isAssignableFrom(clsG3)) {
                            return y1.g(i9, str, field, lVar, clsG2, clsG3, n0Var);
                        }
                        if (clsG3.isEnum()) {
                            g gVarD2 = n0Var.d(clsG2, true);
                            n nVarC7 = n0Var.c(clsG3);
                            WireFormat$FieldType wireFormat$FieldType8 = WireFormat$FieldType.DOUBLE;
                            return new s1(i9, str, (io.protostuff.t) field.getAnnotation(io.protostuff.t.class), lVar, field, gVarD2, clsG2, nVarC7, n0Var, lVar, clsG3);
                        }
                        t0 schemaFromCollectionOrMapGenericType4 = PolymorphicSchemaFactories.getSchemaFromCollectionOrMapGenericType(clsG3, n0Var);
                        if (schemaFromCollectionOrMapGenericType4 != null) {
                            return y1.b(i9, str, field, lVar, clsG2, schemaFromCollectionOrMapGenericType4, schemaFromCollectionOrMapGenericType4.c(), n0Var);
                        }
                        if (p1.h(clsG3, (io.protostuff.o) field.getAnnotation(io.protostuff.o.class), n0Var)) {
                            return y1.g(i9, str, field, lVar, clsG2, clsG3, n0Var);
                        }
                        if (clsG3.isInterface()) {
                            k0 k0Var5 = n0Var.f10108h;
                            return y1.b(i9, str, field, lVar, clsG2, k0Var5, (io.protostuff.j) k0Var5.c, n0Var);
                        }
                        g gVarD3 = n0Var.d(clsG2, true);
                        WireFormat$FieldType wireFormat$FieldType9 = WireFormat$FieldType.DOUBLE;
                        return new u1(i9, str, (io.protostuff.t) field.getAnnotation(io.protostuff.t.class), lVar, field, gVarD3, clsG2, n0Var, clsG3, lVar);
                    }
                    n0Var.e(clsG3);
                }
                n0Var.b(clsG2);
                p1 p1Var5 = (p1) p1.f10145b.get(clsG2.getName());
                if (p1Var5 != null) {
                    k0 k0Var6 = n0Var.f10108h;
                    return y1.d(i9, str, field, lVar, p1Var5, k0Var6, (io.protostuff.j) k0Var6.c);
                }
                if (io.protostuff.n.class.isAssignableFrom(clsG2)) {
                    k0 k0Var7 = n0Var.f10108h;
                    return y1.b(i9, str, field, lVar, clsG2, k0Var7, (io.protostuff.j) k0Var7.c, n0Var);
                }
                if (clsG2.isEnum()) {
                    k0 k0Var8 = n0Var.f10108h;
                    return y1.f(i9, str, field, lVar, clsG2, k0Var8, (io.protostuff.j) k0Var8.c, n0Var);
                }
                t0 schemaFromCollectionOrMapGenericType5 = PolymorphicSchemaFactories.getSchemaFromCollectionOrMapGenericType(clsG2, n0Var);
                if (schemaFromCollectionOrMapGenericType5 != null) {
                    io.protostuff.s sVarC2 = schemaFromCollectionOrMapGenericType5.c();
                    k0 k0Var9 = n0Var.f10108h;
                    return y1.c(i9, str, field, lVar, schemaFromCollectionOrMapGenericType5, sVarC2, k0Var9, (io.protostuff.j) k0Var9.c);
                }
                if (p1.h(clsG2, oVar, n0Var)) {
                    k0 k0Var10 = n0Var.f10108h;
                    return y1.b(i9, str, field, lVar, clsG2, k0Var10, (io.protostuff.j) k0Var10.c, n0Var);
                }
                k0 k0Var11 = n0Var.f10108h;
                io.protostuff.j jVar2 = (io.protostuff.j) k0Var11.c;
                return y1.c(i9, str, field, lVar, k0Var11, jVar2, k0Var11, jVar2);
            }
            n0Var.e(clsG2);
        }
        k0 k0Var12 = n0Var.f10108h;
        io.protostuff.j jVar3 = (io.protostuff.j) k0Var12.c;
        return y1.c(i9, str, field, lVar, k0Var12, jVar3, k0Var12, jVar3);
    }
}
