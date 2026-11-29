package io.protostuff.runtime;

import io.protostuff.ProtobufException;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
public final class r3 extends g1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f10174e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r3(Class cls, int i9, String str, io.protostuff.t tVar, r0 r0Var, n0 n0Var, long j2, Field field) {
        super(cls, i9, str, false, tVar, r0Var, n0Var);
        this.f10174e = j2;
    }

    @Override // io.protostuff.runtime.s0
    public final void a(Object obj, Object obj2) {
        s4.f10180a.putObject(obj2, this.f10174e, obj);
    }

    @Override // io.protostuff.runtime.o
    public final void b(io.protostuff.b bVar, Object obj) throws ProtobufException {
        bVar.c(obj, (t0) this.d);
    }

    @Override // io.protostuff.runtime.o
    public final void c(io.protostuff.p pVar, Object obj) {
        Object object = s4.f10180a.getObject(obj, this.f10174e);
        if (object != null) {
            pVar.i(this.f10140a, object, (t0) this.d);
        }
    }
}
