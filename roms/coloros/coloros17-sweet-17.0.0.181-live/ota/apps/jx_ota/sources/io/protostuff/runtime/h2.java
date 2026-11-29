package io.protostuff.runtime;

import io.protostuff.ProtobufException;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
public final class h2 extends g1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Field f10074e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(int i9, String str, io.protostuff.t tVar, n0 n0Var, Field field) {
        super(i9, str, false, tVar, n0Var);
        this.f10074e = field;
        field.setAccessible(true);
    }

    @Override // io.protostuff.runtime.o
    public final void b(io.protostuff.b bVar, Object obj) throws ProtobufException {
        bVar.c(obj, (l1) this.d);
    }

    @Override // io.protostuff.runtime.o
    public final void c(io.protostuff.p pVar, Object obj) {
        try {
            Object obj2 = this.f10074e.get(obj);
            if (obj2 != null) {
                pVar.i(this.f10140a, obj2, (l1) this.d);
            }
        } catch (Exception e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // io.protostuff.runtime.g1
    public final void e(io.protostuff.b bVar, io.protostuff.q qVar, Object obj) {
        Field field = this.f10074e;
        try {
            Object objNewMessage = field.get(obj);
            if (objNewMessage == null || objNewMessage.getClass() != qVar.b()) {
                objNewMessage = qVar.newMessage();
            }
            qVar.d(bVar, objNewMessage);
            field.set(obj, objNewMessage);
        } catch (Exception e3) {
            throw new RuntimeException(e3);
        }
    }
}
