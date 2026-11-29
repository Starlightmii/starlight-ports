package io.protostuff.runtime;

import io.protostuff.ProtobufException;
import java.lang.reflect.Field;
import java.util.Collection;

/* JADX INFO: loaded from: classes2.dex */
public final class a3 extends g1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c7.g f10023e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ io.protostuff.e f10024f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Class f10025g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Field f10026h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3(g gVar, int i9, String str, io.protostuff.t tVar, c7.g gVar2, io.protostuff.e eVar, Class cls, Field field) {
        super(gVar, i9, str, true, tVar);
        this.f10023e = gVar2;
        this.f10024f = eVar;
        this.f10025g = cls;
        this.f10026h = field;
    }

    @Override // io.protostuff.runtime.o
    public final void b(io.protostuff.b bVar, Object obj) throws ProtobufException {
        Object objC = bVar.c(null, ((g) this.d).a());
        c7.g gVar = this.f10023e;
        Collection collectionNewMessage = (Collection) gVar.k(obj);
        if (collectionNewMessage == null) {
            collectionNewMessage = this.f10024f.newMessage();
            gVar.p(obj, collectionNewMessage);
        }
        collectionNewMessage.add(objC);
    }

    @Override // io.protostuff.runtime.o
    public final void c(io.protostuff.p pVar, Object obj) {
        Collection collection = (Collection) this.f10023e.k(obj);
        if (collection == null || collection.isEmpty()) {
            return;
        }
        io.protostuff.q qVarA = ((g) this.d).a();
        for (Object obj2 : collection) {
            if (obj2 != null) {
                Class<?> cls = obj2.getClass();
                Class cls2 = this.f10025g;
                if (!cls2.isAssignableFrom(cls)) {
                    StringBuilder sb2 = new StringBuilder();
                    Field field = this.f10026h;
                    sb2.append(field.getDeclaringClass().getName());
                    sb2.append("::");
                    sb2.append(field.getName());
                    sb2.append(" - ");
                    sb2.append(obj2.getClass().getName());
                    sb2.append(" is not assignable to ");
                    sb2.append(cls2.getName());
                    throw new RuntimeException(sb2.toString());
                }
                pVar.i(this.f10140a, obj2, qVarA);
            }
        }
    }
}
