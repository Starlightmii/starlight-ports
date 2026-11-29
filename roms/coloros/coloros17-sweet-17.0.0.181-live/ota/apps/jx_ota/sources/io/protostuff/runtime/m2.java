package io.protostuff.runtime;

import io.protostuff.WireFormat$FieldType;
import java.lang.reflect.Field;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class m2 extends p1 {
    @Override // io.protostuff.runtime.k
    public final Object a(io.protostuff.b bVar) {
        return new BigInteger(bVar.f());
    }

    @Override // io.protostuff.runtime.k
    public final Class b() {
        return BigInteger.class;
    }

    @Override // io.protostuff.runtime.k
    public final WireFormat$FieldType c() {
        return WireFormat$FieldType.BYTES;
    }

    @Override // io.protostuff.runtime.k
    public final void d(io.protostuff.p pVar, int i9, Object obj, boolean z10) {
        pVar.b(i9, ((BigInteger) obj).toByteArray());
    }

    @Override // io.protostuff.runtime.p1
    public final o e(int i9, String str, Field field, n0 n0Var) {
        WireFormat$FieldType wireFormat$FieldType = WireFormat$FieldType.DOUBLE;
        return new a2(i9, str, (io.protostuff.t) field.getAnnotation(io.protostuff.t.class), field, 3);
    }
}
