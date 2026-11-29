package io.protostuff.runtime;

import io.protostuff.WireFormat$FieldType;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
public final class s3 extends p1 {
    public s3() {
        super(16);
    }

    @Override // io.protostuff.runtime.k
    public final Object a(io.protostuff.b bVar) {
        throw new UnsupportedOperationException();
    }

    @Override // io.protostuff.runtime.k
    public final Class b() {
        return Object.class;
    }

    @Override // io.protostuff.runtime.k
    public final WireFormat$FieldType c() {
        return WireFormat$FieldType.MESSAGE;
    }

    @Override // io.protostuff.runtime.k
    public final void d(io.protostuff.p pVar, int i9, Object obj, boolean z10) {
        throw new UnsupportedOperationException();
    }

    @Override // io.protostuff.runtime.p1
    public final o e(int i9, String str, Field field, n0 n0Var) {
        long jObjectFieldOffset = s4.f10180a.objectFieldOffset(field);
        Class<?> type = field.getType();
        WireFormat$FieldType wireFormat$FieldType = WireFormat$FieldType.DOUBLE;
        return new r3(type, i9, str, (io.protostuff.t) field.getAnnotation(io.protostuff.t.class), PolymorphicSchemaFactories.getFactoryFromField(field, n0Var), n0Var, jObjectFieldOffset, field);
    }
}
