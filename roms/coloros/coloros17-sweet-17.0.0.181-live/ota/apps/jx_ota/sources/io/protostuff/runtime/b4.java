package io.protostuff.runtime;

import io.protostuff.WireFormat$FieldType;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
public final class b4 extends p1 {
    public b4() {
        super(3);
    }

    @Override // io.protostuff.runtime.k
    public final Object a(io.protostuff.b bVar) {
        return Character.valueOf((char) bVar.r());
    }

    @Override // io.protostuff.runtime.k
    public final Class b() {
        return Character.class;
    }

    @Override // io.protostuff.runtime.k
    public final WireFormat$FieldType c() {
        return WireFormat$FieldType.UINT32;
    }

    @Override // io.protostuff.runtime.k
    public final void d(io.protostuff.p pVar, int i9, Object obj, boolean z10) {
        pVar.k(i9, ((Character) obj).charValue());
    }

    @Override // io.protostuff.runtime.p1
    public final o e(int i9, String str, Field field, n0 n0Var) {
        boolean zIsPrimitive = field.getType().isPrimitive();
        long jObjectFieldOffset = s4.f10180a.objectFieldOffset(field);
        WireFormat$FieldType wireFormat$FieldType = WireFormat$FieldType.DOUBLE;
        return new g3(i9, str, (io.protostuff.t) field.getAnnotation(io.protostuff.t.class), zIsPrimitive, jObjectFieldOffset);
    }
}
