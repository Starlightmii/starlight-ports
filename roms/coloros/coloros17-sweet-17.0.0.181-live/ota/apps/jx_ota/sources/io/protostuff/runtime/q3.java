package io.protostuff.runtime;

import io.protostuff.WireFormat$FieldType;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
public final class q3 extends p1 {
    public q3() {
        super(0);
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
        if (p1.h(field.getType(), (io.protostuff.o) field.getAnnotation(io.protostuff.o.class), n0Var)) {
            return p1.f10160s.e(i9, str, field, n0Var);
        }
        long jObjectFieldOffset = s4.f10180a.objectFieldOffset(field);
        field.getType();
        WireFormat$FieldType wireFormat$FieldType = WireFormat$FieldType.DOUBLE;
        return new p3(i9, str, (io.protostuff.t) field.getAnnotation(io.protostuff.t.class), n0Var, jObjectFieldOffset, field);
    }
}
