package io.protostuff.runtime;

import io.protostuff.WireFormat$FieldType;
import java.io.IOException;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
public final class w2 extends p1 {
    @Override // io.protostuff.runtime.k
    public final Object a(io.protostuff.b bVar) {
        return bVar.e() ? Boolean.TRUE : Boolean.FALSE;
    }

    @Override // io.protostuff.runtime.k
    public final Class b() {
        return Boolean.class;
    }

    @Override // io.protostuff.runtime.k
    public final WireFormat$FieldType c() {
        return WireFormat$FieldType.BOOL;
    }

    @Override // io.protostuff.runtime.k
    public final void d(io.protostuff.p pVar, int i9, Object obj, boolean z10) throws IOException {
        pVar.a(i9, ((Boolean) obj).booleanValue());
    }

    @Override // io.protostuff.runtime.p1
    public final o e(int i9, String str, Field field, n0 n0Var) {
        boolean zIsPrimitive = field.getType().isPrimitive();
        WireFormat$FieldType wireFormat$FieldType = WireFormat$FieldType.DOUBLE;
        return new z1(i9, str, (io.protostuff.t) field.getAnnotation(io.protostuff.t.class), field, zIsPrimitive, 7);
    }
}
