package io.protostuff.runtime;

import io.protostuff.WireFormat$FieldType;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
public abstract class y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w1 f10220a = new w1(26);

    public static t1 a(int i9, String str, Field field, io.protostuff.l lVar, p1 p1Var, Class cls, n0 n0Var) {
        g gVarD = n0Var.d(cls, true);
        WireFormat$FieldType wireFormat$FieldType = WireFormat$FieldType.DOUBLE;
        return new t1(i9, str, (io.protostuff.t) field.getAnnotation(io.protostuff.t.class), lVar, field, p1Var, gVarD, cls, lVar);
    }

    public static v1 b(int i9, String str, Field field, io.protostuff.l lVar, Class cls, t0 t0Var, io.protostuff.s sVar, n0 n0Var) {
        g gVarD = n0Var.d(cls, true);
        WireFormat$FieldType wireFormat$FieldType = WireFormat$FieldType.DOUBLE;
        return new v1(i9, str, (io.protostuff.t) field.getAnnotation(io.protostuff.t.class), lVar, field, gVarD, cls, t0Var, sVar, lVar);
    }

    public static r1 c(int i9, String str, Field field, io.protostuff.l lVar, t0 t0Var, io.protostuff.s sVar, k0 k0Var, io.protostuff.j jVar) {
        WireFormat$FieldType wireFormat$FieldType = WireFormat$FieldType.DOUBLE;
        return new r1(i9, str, (io.protostuff.t) field.getAnnotation(io.protostuff.t.class), lVar, field, t0Var, sVar, k0Var, jVar, lVar);
    }

    public static r1 d(int i9, String str, Field field, io.protostuff.l lVar, p1 p1Var, t0 t0Var, io.protostuff.s sVar) {
        WireFormat$FieldType wireFormat$FieldType = WireFormat$FieldType.DOUBLE;
        return new r1(i9, str, (io.protostuff.t) field.getAnnotation(io.protostuff.t.class), lVar, field, p1Var, t0Var, sVar, lVar);
    }

    public static s1 e(int i9, String str, Field field, io.protostuff.l lVar, Class cls, Class cls2, n0 n0Var) {
        n nVarC = n0Var.c(cls);
        g gVarD = n0Var.d(cls2, true);
        WireFormat$FieldType wireFormat$FieldType = WireFormat$FieldType.DOUBLE;
        return new s1(i9, str, (io.protostuff.t) field.getAnnotation(io.protostuff.t.class), lVar, field, nVarC, n0Var, gVarD, cls2, lVar, cls);
    }

    public static r1 f(int i9, String str, Field field, io.protostuff.l lVar, Class cls, t0 t0Var, io.protostuff.s sVar, n0 n0Var) {
        n nVarC = n0Var.c(cls);
        WireFormat$FieldType wireFormat$FieldType = WireFormat$FieldType.DOUBLE;
        return new r1(i9, str, (io.protostuff.t) field.getAnnotation(io.protostuff.t.class), lVar, field, nVarC, n0Var, t0Var, sVar, lVar, cls);
    }

    public static u1 g(int i9, String str, Field field, io.protostuff.l lVar, Class cls, Class cls2, n0 n0Var) {
        g gVarD = n0Var.d(cls, true);
        g gVarD2 = n0Var.d(cls2, true);
        WireFormat$FieldType wireFormat$FieldType = WireFormat$FieldType.DOUBLE;
        return new u1(i9, str, (io.protostuff.t) field.getAnnotation(io.protostuff.t.class), lVar, field, gVarD, cls, gVarD2, cls2, lVar);
    }
}
