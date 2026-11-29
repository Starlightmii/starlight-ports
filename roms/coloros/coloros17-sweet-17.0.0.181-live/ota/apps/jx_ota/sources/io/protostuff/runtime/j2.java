package io.protostuff.runtime;

import io.protostuff.ProtobufException;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
public final class j2 extends g1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Field f10083e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(Class cls, int i9, String str, io.protostuff.t tVar, r0 r0Var, n0 n0Var, Field field) {
        super(cls, i9, str, false, tVar, r0Var, n0Var);
        this.f10083e = field;
        field.setAccessible(true);
    }

    @Override // io.protostuff.runtime.s0
    public final void a(Object obj, Object obj2) {
        try {
            this.f10083e.set(obj2, obj);
        } catch (Exception e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // io.protostuff.runtime.o
    public final void b(io.protostuff.b bVar, Object obj) throws ProtobufException {
        bVar.c(obj, (t0) this.d);
    }

    @Override // io.protostuff.runtime.o
    public final void c(io.protostuff.p pVar, Object obj) {
        try {
            Object obj2 = this.f10083e.get(obj);
            if (obj2 != null) {
                pVar.i(this.f10140a, obj2, (t0) this.d);
            }
        } catch (Exception e3) {
            throw new RuntimeException(e3);
        }
    }
}
