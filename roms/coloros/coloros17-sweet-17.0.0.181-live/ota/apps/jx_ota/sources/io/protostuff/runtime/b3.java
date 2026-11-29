package io.protostuff.runtime;

import io.protostuff.ProtobufException;
import java.lang.reflect.Field;
import java.util.Collection;

/* JADX INFO: loaded from: classes2.dex */
public final class b3 extends g1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c7.g f10044e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ io.protostuff.e f10045f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Class f10046g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Field f10047h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b3(int i9, String str, io.protostuff.t tVar, n0 n0Var, c7.g gVar, io.protostuff.e eVar, Class cls, Field field) {
        super(i9, str, true, tVar, n0Var);
        this.f10044e = gVar;
        this.f10045f = eVar;
        this.f10046g = cls;
        this.f10047h = field;
    }

    @Override // io.protostuff.runtime.o
    public final void b(io.protostuff.b bVar, Object obj) throws ProtobufException {
        bVar.c(obj, (l1) this.d);
    }

    @Override // io.protostuff.runtime.o
    public final void c(io.protostuff.p pVar, Object obj) {
        Collection collection = (Collection) this.f10044e.k(obj);
        if (collection == null || collection.isEmpty()) {
            return;
        }
        for (Object obj2 : collection) {
            if (obj2 != null) {
                Class<?> cls = obj2.getClass();
                Class cls2 = this.f10046g;
                if (!cls2.isAssignableFrom(cls)) {
                    StringBuilder sb2 = new StringBuilder();
                    Field field = this.f10047h;
                    sb2.append(field.getDeclaringClass());
                    sb2.append("::");
                    sb2.append(field.getName());
                    sb2.append(" - ");
                    sb2.append(obj2.getClass());
                    sb2.append(" is not assignable to ");
                    sb2.append(cls2);
                    throw new RuntimeException(sb2.toString());
                }
                pVar.i(this.f10140a, obj2, (l1) this.d);
            }
        }
    }

    @Override // io.protostuff.runtime.g1
    public final void e(io.protostuff.b bVar, io.protostuff.q qVar, Object obj) {
        Object objNewMessage = qVar.newMessage();
        qVar.d(bVar, objNewMessage);
        c7.g gVar = this.f10044e;
        Collection collectionNewMessage = (Collection) gVar.k(obj);
        if (collectionNewMessage == null) {
            collectionNewMessage = this.f10045f.newMessage();
            gVar.p(obj, collectionNewMessage);
        }
        collectionNewMessage.add(objNewMessage);
    }
}
