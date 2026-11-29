package io.protostuff.runtime;

import io.protostuff.WireFormat$FieldType;
import java.lang.reflect.Field;
import java.util.Date;

/* JADX INFO: loaded from: classes2.dex */
public final class y3 extends p1 {
    public y3() {
        super(14);
    }

    @Override // io.protostuff.runtime.k
    public final Object a(io.protostuff.b bVar) {
        return new Date(bVar.j());
    }

    @Override // io.protostuff.runtime.k
    public final Class b() {
        return Date.class;
    }

    @Override // io.protostuff.runtime.k
    public final WireFormat$FieldType c() {
        return WireFormat$FieldType.FIXED64;
    }

    @Override // io.protostuff.runtime.k
    public final void d(io.protostuff.p pVar, int i9, Object obj, boolean z10) {
        pVar.e(i9, ((Date) obj).getTime());
    }

    @Override // io.protostuff.runtime.p1
    public final o e(int i9, String str, Field field, n0 n0Var) {
        long jObjectFieldOffset = s4.f10180a.objectFieldOffset(field);
        WireFormat$FieldType wireFormat$FieldType = WireFormat$FieldType.DOUBLE;
        return new x3(i9, str, (io.protostuff.t) field.getAnnotation(io.protostuff.t.class), jObjectFieldOffset);
    }
}
