package io.protostuff.runtime;

import io.protostuff.WireFormat$FieldType;
import java.lang.reflect.Field;
import java.math.BigDecimal;

/* JADX INFO: loaded from: classes2.dex */
public final class l2 extends p1 {
    @Override // io.protostuff.runtime.k
    public final Object a(io.protostuff.b bVar) {
        return new BigDecimal(bVar.q());
    }

    @Override // io.protostuff.runtime.k
    public final Class b() {
        return BigDecimal.class;
    }

    @Override // io.protostuff.runtime.k
    public final WireFormat$FieldType c() {
        return WireFormat$FieldType.STRING;
    }

    @Override // io.protostuff.runtime.k
    public final void d(io.protostuff.p pVar, int i9, Object obj, boolean z10) {
        pVar.j(i9, ((BigDecimal) obj).toString());
    }

    @Override // io.protostuff.runtime.p1
    public final o e(int i9, String str, Field field, n0 n0Var) {
        WireFormat$FieldType wireFormat$FieldType = WireFormat$FieldType.DOUBLE;
        return new a2(i9, str, (io.protostuff.t) field.getAnnotation(io.protostuff.t.class), field, 2);
    }
}
