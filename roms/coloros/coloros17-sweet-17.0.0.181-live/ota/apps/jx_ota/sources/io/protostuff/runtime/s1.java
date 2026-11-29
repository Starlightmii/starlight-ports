package io.protostuff.runtime;

import java.lang.reflect.Field;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class s1 extends g1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f10175e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Field f10176f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ n f10177g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ g f10178h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Class f10179i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(int i9, String str, io.protostuff.t tVar, io.protostuff.l lVar, Field field, n nVar, n0 n0Var, g gVar, Class cls, io.protostuff.l lVar2, Class cls2) {
        super(i9, str, tVar, lVar);
        this.f10176f = field;
        this.f10177g = nVar;
        this.f10178h = gVar;
        this.f10179i = cls;
        field.setAccessible(true);
    }

    @Override // io.protostuff.runtime.o
    public final void b(io.protostuff.b bVar, Object obj) {
        switch (this.f10175e) {
            case 0:
                try {
                    Field field = this.f10176f;
                    field.set(obj, bVar.c((Map) field.get(obj), (q1) this.d));
                    return;
                } catch (Exception e3) {
                    throw new RuntimeException(e3);
                }
            default:
                try {
                    Field field2 = this.f10176f;
                    field2.set(obj, bVar.c((Map) field2.get(obj), (q1) this.d));
                    return;
                } catch (Exception e10) {
                    throw new RuntimeException(e10);
                }
        }
    }

    @Override // io.protostuff.runtime.o
    public final void c(io.protostuff.p pVar, Object obj) {
        switch (this.f10175e) {
            case 0:
                try {
                    Map map = (Map) this.f10176f.get(obj);
                    if (map != null) {
                        pVar.i(this.f10140a, map, (q1) this.d);
                        return;
                    }
                    return;
                } catch (Exception e3) {
                    throw new RuntimeException(e3);
                }
            default:
                try {
                    Map map2 = (Map) this.f10176f.get(obj);
                    if (map2 != null) {
                        pVar.i(this.f10140a, map2, (q1) this.d);
                        return;
                    }
                    return;
                } catch (Exception e10) {
                    throw new RuntimeException(e10);
                }
        }
    }

    @Override // io.protostuff.runtime.g1
    public final Object g(io.protostuff.b bVar, io.protostuff.k kVar) {
        switch (this.f10175e) {
            case 0:
                return bVar.c(null, this.f10178h.a());
            default:
                return this.f10177g.b(bVar);
        }
    }

    @Override // io.protostuff.runtime.g1
    public final void h(io.protostuff.p pVar, Object obj) {
        switch (this.f10175e) {
            case 0:
                Class<?> cls = obj.getClass();
                Class cls2 = this.f10179i;
                if (cls2.isAssignableFrom(cls)) {
                    pVar.i(1, obj, this.f10178h.a());
                    return;
                }
                StringBuilder sb2 = new StringBuilder();
                Field field = this.f10176f;
                sb2.append(field.getDeclaringClass().getName());
                sb2.append("::");
                sb2.append(field.getName());
                sb2.append(" - ");
                sb2.append(obj.getClass().getName());
                sb2.append(" is not assignable to ");
                sb2.append(cls2.getName());
                throw new RuntimeException(sb2.toString());
            default:
                this.f10177g.c(pVar, 1, false, (Enum) obj);
                return;
        }
    }

    @Override // io.protostuff.runtime.g1
    public final void i(io.protostuff.b bVar, io.protostuff.k kVar, Object obj) {
        switch (this.f10175e) {
            case 0:
                kVar.a(obj, this.f10177g.b(bVar));
                break;
            default:
                kVar.a((Enum) obj, bVar.c(null, this.f10178h.a()));
                break;
        }
    }

    @Override // io.protostuff.runtime.g1
    public final void j(io.protostuff.p pVar, Object obj) {
        switch (this.f10175e) {
            case 0:
                this.f10177g.c(pVar, 2, false, (Enum) obj);
                return;
            default:
                Class<?> cls = obj.getClass();
                Class cls2 = this.f10179i;
                if (cls2.isAssignableFrom(cls)) {
                    pVar.i(2, obj, this.f10178h.a());
                    return;
                }
                StringBuilder sb2 = new StringBuilder();
                Field field = this.f10176f;
                sb2.append(field.getDeclaringClass().getName());
                sb2.append("::");
                sb2.append(field.getName());
                sb2.append(" - ");
                sb2.append(obj.getClass().getName());
                sb2.append(" is not assignable to ");
                sb2.append(cls2.getName());
                throw new RuntimeException(sb2.toString());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(int i9, String str, io.protostuff.t tVar, io.protostuff.l lVar, Field field, g gVar, Class cls, n nVar, n0 n0Var, io.protostuff.l lVar2, Class cls2) {
        super(i9, str, tVar, lVar);
        this.f10176f = field;
        this.f10178h = gVar;
        this.f10179i = cls;
        this.f10177g = nVar;
        field.setAccessible(true);
    }
}
