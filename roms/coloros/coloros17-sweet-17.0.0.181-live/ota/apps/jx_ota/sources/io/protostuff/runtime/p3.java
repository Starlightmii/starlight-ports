package io.protostuff.runtime;

import io.protostuff.ProtobufException;
import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
public final class p3 extends g1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f10166e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p3(int i9, String str, io.protostuff.t tVar, n0 n0Var, long j2, Field field) {
        super(i9, str, false, tVar, n0Var);
        this.f10166e = j2;
    }

    @Override // io.protostuff.runtime.o
    public final void b(io.protostuff.b bVar, Object obj) throws ProtobufException {
        bVar.c(obj, (l1) this.d);
    }

    @Override // io.protostuff.runtime.o
    public final void c(io.protostuff.p pVar, Object obj) {
        Object object = s4.f10180a.getObject(obj, this.f10166e);
        if (object != null) {
            pVar.i(this.f10140a, object, (l1) this.d);
        }
    }

    @Override // io.protostuff.runtime.g1
    public final void e(io.protostuff.b bVar, io.protostuff.q qVar, Object obj) {
        Unsafe unsafe = s4.f10180a;
        long j2 = this.f10166e;
        Object object = unsafe.getObject(obj, j2);
        if (object == null || object.getClass() != qVar.b()) {
            object = qVar.newMessage();
        }
        qVar.d(bVar, object);
        unsafe.putObject(obj, j2, object);
    }
}
