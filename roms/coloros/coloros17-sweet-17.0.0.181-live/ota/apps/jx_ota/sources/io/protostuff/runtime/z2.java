package io.protostuff.runtime;

import java.util.Collection;

/* JADX INFO: loaded from: classes2.dex */
public final class z2 extends o {
    public final /* synthetic */ int d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c7.g f10240e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ io.protostuff.e f10241f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f10242g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2(int i9, c7.g gVar, io.protostuff.e eVar, io.protostuff.t tVar, p1 p1Var, String str) {
        super(i9, str, true, tVar);
        this.f10242g = p1Var;
        this.f10240e = gVar;
        this.f10241f = eVar;
    }

    @Override // io.protostuff.runtime.o
    public final void b(io.protostuff.b bVar, Object obj) {
        switch (this.d) {
            case 0:
                Object objA = ((p1) this.f10242g).a(bVar);
                c7.g gVar = this.f10240e;
                Collection collectionNewMessage = (Collection) gVar.k(obj);
                if (collectionNewMessage == null) {
                    collectionNewMessage = this.f10241f.newMessage();
                    gVar.p(obj, collectionNewMessage);
                }
                collectionNewMessage.add(objA);
                break;
            default:
                Enum enumB = ((n) this.f10242g).b(bVar);
                c7.g gVar2 = this.f10240e;
                Collection collectionNewMessage2 = (Collection) gVar2.k(obj);
                if (collectionNewMessage2 == null) {
                    collectionNewMessage2 = this.f10241f.newMessage();
                    gVar2.p(obj, collectionNewMessage2);
                }
                collectionNewMessage2.add(enumB);
                break;
        }
    }

    @Override // io.protostuff.runtime.o
    public final void c(io.protostuff.p pVar, Object obj) {
        switch (this.d) {
            case 0:
                Collection collection = (Collection) this.f10240e.k(obj);
                if (collection != null && !collection.isEmpty()) {
                    for (Object obj2 : collection) {
                        if (obj2 != null) {
                            ((p1) this.f10242g).d(pVar, this.f10140a, obj2, true);
                        }
                    }
                    break;
                }
                break;
            default:
                Collection<Enum> collection2 = (Collection) this.f10240e.k(obj);
                if (collection2 != null && !collection2.isEmpty()) {
                    for (Enum r0 : collection2) {
                        if (r0 != null) {
                            ((n) this.f10242g).c(pVar, this.f10140a, true, r0);
                        }
                    }
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2(int i9, c7.g gVar, io.protostuff.e eVar, io.protostuff.t tVar, n nVar, n0 n0Var, String str) {
        super(i9, str, true, tVar);
        this.f10242g = nVar;
        this.f10240e = gVar;
        this.f10241f = eVar;
    }
}
