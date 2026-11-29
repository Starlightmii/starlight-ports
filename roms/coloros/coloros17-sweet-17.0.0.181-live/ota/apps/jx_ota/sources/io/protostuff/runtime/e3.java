package io.protostuff.runtime;

import io.protostuff.WireFormat$FieldType;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f10057a = p1.f10164w;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d3 f10058b = new d3(25);

    public static a3 a(int i9, String str, Field field, io.protostuff.e eVar, Class cls, n0 n0Var) {
        c7.g gVarH = f10057a.h(field);
        g gVarD = n0Var.d(cls, true);
        WireFormat$FieldType wireFormat$FieldType = WireFormat$FieldType.DOUBLE;
        return new a3(gVarD, i9, str, (io.protostuff.t) field.getAnnotation(io.protostuff.t.class), gVarH, eVar, cls, field);
    }

    public static c3 b(int i9, String str, Field field, io.protostuff.e eVar, Class cls, r0 r0Var, n0 n0Var) {
        c7.g gVarH = f10057a.h(field);
        WireFormat$FieldType wireFormat$FieldType = WireFormat$FieldType.DOUBLE;
        return new c3(cls, i9, str, (io.protostuff.t) field.getAnnotation(io.protostuff.t.class), r0Var, n0Var, gVarH, eVar, field, cls, r0Var);
    }
}
