package io.protostuff.runtime;

import java.lang.reflect.Field;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class u1 extends g1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f10204e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Field f10205f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g f10206g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Class f10207h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Class f10208i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f10209j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(int i9, String str, io.protostuff.t tVar, io.protostuff.l lVar, Field field, g gVar, Class cls, g gVar2, Class cls2, io.protostuff.l lVar2) {
        super(i9, str, tVar, lVar);
        this.f10205f = field;
        this.f10206g = gVar;
        this.f10207h = cls;
        this.f10209j = gVar2;
        this.f10208i = cls2;
        field.setAccessible(true);
    }

    @Override // io.protostuff.runtime.o
    public final void b(io.protostuff.b bVar, Object obj) {
        switch (this.f10204e) {
            case 0:
                try {
                    Field field = this.f10205f;
                    field.set(obj, bVar.c((Map) field.get(obj), (q1) this.d));
                    return;
                } catch (Exception e3) {
                    throw new RuntimeException(e3);
                }
            default:
                try {
                    Field field2 = this.f10205f;
                    field2.set(obj, bVar.c((Map) field2.get(obj), (q1) this.d));
                    return;
                } catch (Exception e10) {
                    throw new RuntimeException(e10);
                }
        }
    }

    @Override // io.protostuff.runtime.o
    public final void c(io.protostuff.p pVar, Object obj) {
        switch (this.f10204e) {
            case 0:
                try {
                    Map map = (Map) this.f10205f.get(obj);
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
                    Map map2 = (Map) this.f10205f.get(obj);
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
        switch (this.f10204e) {
            case 0:
                break;
        }
        return bVar.c(null, this.f10206g.a());
    }

    @Override // io.protostuff.runtime.g1
    public final void h(io.protostuff.p pVar, Object obj) {
        switch (this.f10204e) {
            case 0:
                Class<?> cls = obj.getClass();
                Class cls2 = this.f10207h;
                if (cls2.isAssignableFrom(cls)) {
                    pVar.i(1, obj, this.f10206g.a());
                    return;
                }
                StringBuilder sb2 = new StringBuilder();
                Field field = this.f10205f;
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
                Class cls4 = this.f10207h;
                if (cls4.isAssignableFrom(cls3)) {
                    pVar.i(1, obj, this.f10206g.a());
                    return;
                }
                StringBuilder sb3 = new StringBuilder();
                Field field2 = this.f10205f;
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

    @Override // io.protostuff.runtime.g1
    public final void i(io.protostuff.b bVar, io.protostuff.k kVar, Object obj) {
        switch (this.f10204e) {
            case 0:
                kVar.a(obj, bVar.c(null, ((g) this.f10209j).a()));
                return;
            default:
                if (bVar.c(kVar, ((n0) this.f10209j).f10104b) != kVar) {
                    throw new ClassCastException();
                }
                if (obj != null) {
                    Object obj2 = kVar.f10001b;
                    kVar.f10001b = null;
                    kVar.a(obj, obj2);
                    return;
                }
                return;
        }
    }

    @Override // io.protostuff.runtime.g1
    public final void j(io.protostuff.p pVar, Object obj) {
        switch (this.f10204e) {
            case 0:
                Class<?> cls = obj.getClass();
                Class cls2 = this.f10208i;
                if (cls2.isAssignableFrom(cls)) {
                    pVar.i(2, obj, ((g) this.f10209j).a());
                    return;
                }
                StringBuilder sb2 = new StringBuilder();
                Field field = this.f10205f;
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
                Class cls4 = this.f10208i;
                if (cls4.isAssignableFrom(cls3)) {
                    pVar.i(2, obj, ((n0) this.f10209j).f10104b);
                    return;
                }
                StringBuilder sb3 = new StringBuilder();
                Field field2 = this.f10205f;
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(int i9, String str, io.protostuff.t tVar, io.protostuff.l lVar, Field field, g gVar, Class cls, n0 n0Var, Class cls2, io.protostuff.l lVar2) {
        super(i9, str, tVar, lVar);
        this.f10205f = field;
        this.f10206g = gVar;
        this.f10207h = cls;
        this.f10209j = n0Var;
        this.f10208i = cls2;
        field.setAccessible(true);
    }
}
