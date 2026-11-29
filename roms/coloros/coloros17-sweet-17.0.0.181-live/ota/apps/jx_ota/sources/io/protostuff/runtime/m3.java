package io.protostuff.runtime;

import io.protostuff.WireFormat$FieldType;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
public final class m3 extends p1 {
    public m3() {
        super(24);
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
        n nVarC = n0Var.c(field.getType());
        long jObjectFieldOffset = s4.f10180a.objectFieldOffset(field);
        WireFormat$FieldType wireFormat$FieldType = WireFormat$FieldType.DOUBLE;
        return new l3(i9, str, (io.protostuff.t) field.getAnnotation(io.protostuff.t.class), jObjectFieldOffset, nVarC, n0Var);
    }
}
