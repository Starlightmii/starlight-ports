package io.protostuff.runtime;

import io.protostuff.ProtobufException;
import java.lang.reflect.Field;
import java.util.Collection;

/* JADX INFO: loaded from: classes2.dex */
public final class h1 extends g1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f10071e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c7.g f10072f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f10073g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(int i9, c7.g gVar, io.protostuff.e eVar, io.protostuff.t tVar, p1 p1Var, String str) {
        super(i9, str, tVar, eVar);
        this.f10072f = gVar;
        this.f10073g = p1Var;
    }

    @Override // io.protostuff.runtime.o
    public final void b(io.protostuff.b bVar, Object obj) {
        switch (this.f10071e) {
            case 0:
                c7.g gVar = this.f10072f;
                gVar.p(obj, bVar.c(gVar.k(obj), (f1) this.d));
                break;
            case 1:
                c7.g gVar2 = this.f10072f;
                gVar2.p(obj, bVar.c(gVar2.k(obj), (f1) this.d));
                break;
            default:
                c7.g gVar3 = this.f10072f;
                gVar3.p(obj, bVar.c(gVar3.k(obj), (f1) this.d));
                break;
        }
    }

    @Override // io.protostuff.runtime.o
    public final void c(io.protostuff.p pVar, Object obj) {
        switch (this.f10071e) {
            case 0:
                Collection collection = (Collection) this.f10072f.k(obj);
                if (collection != null) {
                    pVar.i(this.f10140a, collection, (f1) this.d);
                }
                break;
            case 1:
                Collection collection2 = (Collection) this.f10072f.k(obj);
                if (collection2 != null) {
                    pVar.i(this.f10140a, collection2, (f1) this.d);
                }
                break;
            default:
                Collection collection3 = (Collection) this.f10072f.k(obj);
                if (collection3 != null) {
                    pVar.i(this.f10140a, collection3, (f1) this.d);
                }
                break;
        }
    }

    @Override // io.protostuff.runtime.g1
    public final void d(io.protostuff.b bVar, Collection collection) throws ProtobufException {
        switch (this.f10071e) {
            case 0:
                collection.add(((p1) this.f10073g).a(bVar));
                break;
            case 1:
                collection.add(((n) this.f10073g).b(bVar));
                break;
            default:
                bVar.c(collection, (t0) this.f10073g);
                break;
        }
    }

    @Override // io.protostuff.runtime.g1
    public final void k(io.protostuff.p pVar, Object obj) {
        switch (this.f10071e) {
            case 0:
                ((p1) this.f10073g).d(pVar, 1, obj, true);
                break;
            case 1:
                ((n) this.f10073g).c(pVar, 1, true, (Enum) obj);
                break;
            default:
                pVar.i(1, obj, (t0) this.f10073g);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(int i9, c7.g gVar, io.protostuff.e eVar, io.protostuff.t tVar, n nVar, n0 n0Var, String str) {
        super(i9, str, tVar, eVar);
        this.f10072f = gVar;
        this.f10073g = nVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(int i9, String str, io.protostuff.t tVar, io.protostuff.e eVar, c7.g gVar, t0 t0Var, io.protostuff.s sVar, Field field, io.protostuff.e eVar2) {
        super(i9, str, tVar, eVar);
        this.f10072f = gVar;
        this.f10073g = t0Var;
    }
}
