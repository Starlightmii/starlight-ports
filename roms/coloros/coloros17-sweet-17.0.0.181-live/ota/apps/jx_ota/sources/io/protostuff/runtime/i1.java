package io.protostuff.runtime;

import io.protostuff.ProtobufException;
import java.lang.reflect.Field;
import java.util.Collection;

/* JADX INFO: loaded from: classes2.dex */
public final class i1 extends g1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f10077e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c7.g f10078f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Class f10079g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Field f10080h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f10081i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i1(int i9, String str, io.protostuff.t tVar, io.protostuff.e eVar, c7.g gVar, Object obj, Class cls, Field field, io.protostuff.e eVar2, int i10) {
        super(i9, str, tVar, eVar);
        this.f10077e = i10;
        this.f10078f = gVar;
        this.f10081i = obj;
        this.f10079g = cls;
        this.f10080h = field;
    }

    @Override // io.protostuff.runtime.o
    public final void b(io.protostuff.b bVar, Object obj) {
        switch (this.f10077e) {
            case 0:
                c7.g gVar = this.f10078f;
                gVar.p(obj, bVar.c(gVar.k(obj), (f1) this.d));
                break;
            default:
                c7.g gVar2 = this.f10078f;
                gVar2.p(obj, bVar.c(gVar2.k(obj), (f1) this.d));
                break;
        }
    }

    @Override // io.protostuff.runtime.o
    public final void c(io.protostuff.p pVar, Object obj) {
        switch (this.f10077e) {
            case 0:
                Collection collection = (Collection) this.f10078f.k(obj);
                if (collection != null) {
                    pVar.i(this.f10140a, collection, (f1) this.d);
                }
                break;
            default:
                Collection collection2 = (Collection) this.f10078f.k(obj);
                if (collection2 != null) {
                    pVar.i(this.f10140a, collection2, (f1) this.d);
                }
                break;
        }
    }

    @Override // io.protostuff.runtime.g1
    public final void d(io.protostuff.b bVar, Collection collection) throws ProtobufException {
        switch (this.f10077e) {
            case 0:
                collection.add(bVar.c(null, ((g) this.f10081i).a()));
                break;
            default:
                bVar.c(collection, ((n0) this.f10081i).f10104b);
                break;
        }
    }

    @Override // io.protostuff.runtime.g1
    public final void k(io.protostuff.p pVar, Object obj) {
        switch (this.f10077e) {
            case 0:
                Class<?> cls = obj.getClass();
                Class cls2 = this.f10079g;
                if (cls2.isAssignableFrom(cls)) {
                    pVar.i(1, obj, ((g) this.f10081i).a());
                    return;
                }
                StringBuilder sb2 = new StringBuilder();
                Field field = this.f10080h;
                sb2.append(field.getDeclaringClass().getName());
                sb2.append("::");
                sb2.append(field.getName());
                sb2.append(" - ");
                sb2.append(obj.getClass().getName());
                sb2.append(" is not assignable to ");
                sb2.append(cls2.getName());
                throw new RuntimeException(sb2.toString());
            default:
                Class<?> cls3 = obj.getClass();
                Class cls4 = this.f10079g;
                if (cls4.isAssignableFrom(cls3)) {
                    pVar.i(1, obj, ((n0) this.f10081i).f10104b);
                    return;
                }
                StringBuilder sb3 = new StringBuilder();
                Field field2 = this.f10080h;
                sb3.append(field2.getDeclaringClass().getName());
                sb3.append("::");
                sb3.append(field2.getName());
                sb3.append(" - ");
                sb3.append(obj.getClass().getName());
                sb3.append(" is not assignable to ");
                sb3.append(cls4.getName());
                throw new RuntimeException(sb3.toString());
        }
    }
}
