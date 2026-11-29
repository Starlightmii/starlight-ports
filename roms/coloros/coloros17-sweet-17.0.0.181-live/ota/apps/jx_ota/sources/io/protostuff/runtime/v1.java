package io.protostuff.runtime;

import java.lang.reflect.Field;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class v1 extends g1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f10211e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Field f10212f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Class f10213g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f10214h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f10215i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(int i9, String str, io.protostuff.t tVar, io.protostuff.l lVar, Field field, p1 p1Var, n0 n0Var, Class cls, io.protostuff.l lVar2) {
        super(i9, str, tVar, lVar);
        this.f10212f = field;
        this.f10214h = p1Var;
        this.f10215i = n0Var;
        this.f10213g = cls;
        field.setAccessible(true);
    }

    @Override // io.protostuff.runtime.o
    public final void b(io.protostuff.b bVar, Object obj) {
        switch (this.f10211e) {
            case 0:
                try {
                    Field field = this.f10212f;
                    field.set(obj, bVar.c((Map) field.get(obj), (q1) this.d));
                    return;
                } catch (Exception e3) {
                    throw new RuntimeException(e3);
                }
            case 1:
                try {
                    Field field2 = this.f10212f;
                    field2.set(obj, bVar.c((Map) field2.get(obj), (q1) this.d));
                    return;
                } catch (Exception e10) {
                    throw new RuntimeException(e10);
                }
            default:
                try {
                    Field field3 = this.f10212f;
                    field3.set(obj, bVar.c((Map) field3.get(obj), (q1) this.d));
                    return;
                } catch (Exception e11) {
                    throw new RuntimeException(e11);
                }
        }
    }

    @Override // io.protostuff.runtime.o
    public final void c(io.protostuff.p pVar, Object obj) {
        switch (this.f10211e) {
            case 0:
                try {
                    Map map = (Map) this.f10212f.get(obj);
                    if (map != null) {
                        pVar.i(this.f10140a, map, (q1) this.d);
                        return;
                    }
                    return;
                } catch (Exception e3) {
                    throw new RuntimeException(e3);
                }
            case 1:
                try {
                    Map map2 = (Map) this.f10212f.get(obj);
                    if (map2 != null) {
                        pVar.i(this.f10140a, map2, (q1) this.d);
                        return;
                    }
                    return;
                } catch (Exception e10) {
                    throw new RuntimeException(e10);
                }
            default:
                try {
                    Map map3 = (Map) this.f10212f.get(obj);
                    if (map3 != null) {
                        pVar.i(this.f10140a, map3, (q1) this.d);
                        return;
                    }
                    return;
                } catch (Exception e11) {
                    throw new RuntimeException(e11);
                }
        }
    }

    @Override // io.protostuff.runtime.g1
    public final Object g(io.protostuff.b bVar, io.protostuff.k kVar) {
        switch (this.f10211e) {
            case 0:
                return bVar.c(null, ((g) this.f10214h).a());
            case 1:
                return ((p1) this.f10214h).a(bVar);
            default:
                return ((n) this.f10214h).b(bVar);
        }
    }

    @Override // io.protostuff.runtime.g1
    public final void h(io.protostuff.p pVar, Object obj) {
        switch (this.f10211e) {
            case 0:
                Class<?> cls = obj.getClass();
                Class cls2 = this.f10213g;
                if (cls2.isAssignableFrom(cls)) {
                    pVar.i(1, obj, ((g) this.f10214h).a());
                    return;
                }
                StringBuilder sb2 = new StringBuilder();
                Field field = this.f10212f;
                sb2.append(field.getDeclaringClass().getName());
                sb2.append("::");
                sb2.append(field.getName());
                sb2.append(" - ");
                sb2.append(obj.getClass().getName());
                sb2.append(" is not assignable to ");
                sb2.append(cls2.getName());
                throw new RuntimeException(sb2.toString());
            case 1:
                ((p1) this.f10214h).d(pVar, 1, obj, false);
                return;
            default:
                ((n) this.f10214h).c(pVar, 1, false, (Enum) obj);
                return;
        }
    }

    @Override // io.protostuff.runtime.g1
    public final void i(io.protostuff.b bVar, io.protostuff.k kVar, Object obj) {
        switch (this.f10211e) {
            case 0:
                if (bVar.c(kVar, (t0) this.f10215i) != kVar) {
                    throw new ClassCastException();
                }
                if (obj != null) {
                    Object obj2 = kVar.f10001b;
                    kVar.f10001b = null;
                    kVar.a(obj, obj2);
                    return;
                }
                return;
            case 1:
                if (bVar.c(kVar, ((n0) this.f10215i).f10104b) != kVar) {
                    throw new ClassCastException();
                }
                if (obj != null) {
                    Object obj3 = kVar.f10001b;
                    kVar.f10001b = null;
                    kVar.a(obj, obj3);
                    return;
                }
                return;
            default:
                Enum r6 = (Enum) obj;
                if (bVar.c(kVar, ((n0) this.f10215i).f10104b) != kVar) {
                    throw new ClassCastException();
                }
                if (r6 != null) {
                    Object obj4 = kVar.f10001b;
                    kVar.f10001b = null;
                    kVar.a(r6, obj4);
                    return;
                }
                return;
        }
    }

    @Override // io.protostuff.runtime.g1
    public final void j(io.protostuff.p pVar, Object obj) {
        switch (this.f10211e) {
            case 0:
                pVar.i(2, obj, (t0) this.f10215i);
                return;
            case 1:
                Class<?> cls = obj.getClass();
                Class cls2 = this.f10213g;
                if (cls2.isAssignableFrom(cls)) {
                    pVar.i(2, obj, ((n0) this.f10215i).f10104b);
                    return;
                }
                StringBuilder sb2 = new StringBuilder();
                Field field = this.f10212f;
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
                Class cls4 = this.f10213g;
                if (cls4.isAssignableFrom(cls3)) {
                    pVar.i(2, obj, ((n0) this.f10215i).f10104b);
                    return;
                }
                StringBuilder sb3 = new StringBuilder();
                Field field2 = this.f10212f;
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
    public v1(int i9, String str, io.protostuff.t tVar, io.protostuff.l lVar, Field field, n nVar, n0 n0Var, Class cls, io.protostuff.l lVar2, Class cls2) {
        super(i9, str, tVar, lVar);
        this.f10212f = field;
        this.f10214h = nVar;
        this.f10215i = n0Var;
        this.f10213g = cls;
        field.setAccessible(true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(int i9, String str, io.protostuff.t tVar, io.protostuff.l lVar, Field field, g gVar, Class cls, t0 t0Var, io.protostuff.s sVar, io.protostuff.l lVar2) {
        super(i9, str, tVar, lVar);
        this.f10212f = field;
        this.f10214h = gVar;
        this.f10213g = cls;
        this.f10215i = t0Var;
        field.setAccessible(true);
    }
}
