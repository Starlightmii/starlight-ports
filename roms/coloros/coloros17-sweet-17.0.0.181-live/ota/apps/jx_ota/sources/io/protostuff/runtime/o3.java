package io.protostuff.runtime;

import io.protostuff.WireFormat$FieldType;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
public final class o3 extends p1 {
    public o3() {
        super(127);
    }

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
        long jObjectFieldOffset = s4.f10180a.objectFieldOffset(field);
        g gVarD = n0Var.d(type, true);
        WireFormat$FieldType wireFormat$FieldType = WireFormat$FieldType.DOUBLE;
        return new n3(gVarD, i9, str, (io.protostuff.t) field.getAnnotation(io.protostuff.t.class), jObjectFieldOffset, field);
    }
}
