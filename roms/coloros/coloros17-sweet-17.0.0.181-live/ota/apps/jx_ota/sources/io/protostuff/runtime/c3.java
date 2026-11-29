package io.protostuff.runtime;

import io.protostuff.ProtobufException;
import java.lang.reflect.Field;
import java.util.Collection;

/* JADX INFO: loaded from: classes2.dex */
public final class c3 extends g1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c7.g f10049e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ io.protostuff.e f10050f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3(Class cls, int i9, String str, io.protostuff.t tVar, r0 r0Var, n0 n0Var, c7.g gVar, io.protostuff.e eVar, Field field, Class cls2, r0 r0Var2) {
        super(cls, i9, str, true, tVar, r0Var, n0Var);
        this.f10049e = gVar;
        this.f10050f = eVar;
    }

    @Override // io.protostuff.runtime.s0
    public final void a(Object obj, Object obj2) {
        c7.g gVar = this.f10049e;
        Collection collectionNewMessage = (Collection) gVar.k(obj2);
        if (collectionNewMessage == null) {
            collectionNewMessage = this.f10050f.newMessage();
            gVar.p(obj2, collectionNewMessage);
        }
        collectionNewMessage.add(obj);
    }

    @Override // io.protostuff.runtime.o
    public final void b(io.protostuff.b bVar, Object obj) throws ProtobufException {
        bVar.c(obj, (t0) this.d);
    }

    @Override // io.protostuff.runtime.o
    public final void c(io.protostuff.p pVar, Object obj) {
        Collection collection = (Collection) this.f10049e.k(obj);
        if (collection == null || collection.isEmpty()) {
            return;
        }
        for (Object obj2 : collection) {
            if (obj2 != null) {
                pVar.i(this.f10140a, obj2, (t0) this.d);
            }
        }
    }
}
