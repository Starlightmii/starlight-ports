package io.protostuff.runtime;

import io.protostuff.WireFormat$FieldType;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
public abstract class k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f10084a = p1.f10164w;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j1 f10085b = new j1(25);

    public static i1 a(int i9, String str, Field field, io.protostuff.e eVar, Class cls, n0 n0Var) {
        g gVarD = n0Var.d(cls, true);
        c7.g gVarH = f10084a.h(field);
        WireFormat$FieldType wireFormat$FieldType = WireFormat$FieldType.DOUBLE;
        return new i1(i9, str, (io.protostuff.t) field.getAnnotation(io.protostuff.t.class), eVar, gVarH, gVarD, cls, field, eVar, 0);
    }

    public static h1 b(int i9, String str, Field field, io.protostuff.e eVar, t0 t0Var, io.protostuff.s sVar) {
        c7.g gVarH = f10084a.h(field);
        WireFormat$FieldType wireFormat$FieldType = WireFormat$FieldType.DOUBLE;
        return new h1(i9, str, (io.protostuff.t) field.getAnnotation(io.protostuff.t.class), eVar, gVarH, t0Var, sVar, field, eVar);
    }
}
