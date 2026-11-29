package io.protostuff.runtime;

import io.protostuff.WireFormat$FieldType;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
public final class n4 extends p1 {
    public n4() {
        super(8);
    }

    @Override // io.protostuff.runtime.k
    public final Object a(io.protostuff.b bVar) {
        return new Double(bVar.h());
    }

    @Override // io.protostuff.runtime.k
    public final Class b() {
        return Double.class;
    }

    @Override // io.protostuff.runtime.k
    public final WireFormat$FieldType c() {
        return WireFormat$FieldType.DOUBLE;
    }

    @Override // io.protostuff.runtime.k
    public final void d(io.protostuff.p pVar, int i9, Object obj, boolean z10) {
        pVar.d(i9, ((Double) obj).doubleValue());
    }

    @Override // io.protostuff.runtime.p1
    public final o e(int i9, String str, Field field, n0 n0Var) {
        boolean zIsPrimitive = field.getType().isPrimitive();
        long jObjectFieldOffset = s4.f10180a.objectFieldOffset(field);
        WireFormat$FieldType wireFormat$FieldType = WireFormat$FieldType.DOUBLE;
        return new m4(i9, str, (io.protostuff.t) field.getAnnotation(io.protostuff.t.class), zIsPrimitive, jObjectFieldOffset);
    }
}
