package io.protostuff.runtime;

import java.lang.reflect.Field;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class r1 extends g1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f10170e = 4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Field f10171f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f10172g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f10173h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(int i9, String str, io.protostuff.t tVar, io.protostuff.l lVar, Field field, p1 p1Var, p1 p1Var2) {
        super(i9, str, tVar, lVar);
        this.f10171f = field;
        this.f10173h = p1Var;
        this.f10172g = p1Var2;
        field.setAccessible(true);
    }

    @Override // io.protostuff.runtime.o
    public final void b(io.protostuff.b bVar, Object obj) {
        switch (this.f10170e) {
            case 0:
                try {
                    Field field = this.f10171f;
                    field.set(obj, bVar.c((Map) field.get(obj), (q1) this.d));
                    return;
                } catch (Exception e3) {
                    throw new RuntimeException(e3);
                }
            case 1:
                try {
                    Field field2 = this.f10171f;
                    field2.set(obj, bVar.c((Map) field2.get(obj), (q1) this.d));
                    return;
                } catch (Exception e10) {
                    throw new RuntimeException(e10);
                }
            case 2:
                try {
                    Field field3 = this.f10171f;
                    field3.set(obj, bVar.c((Map) field3.get(obj), (q1) this.d));
                    return;
                } catch (Exception e11) {
                    throw new RuntimeException(e11);
                }
            case 3:
                try {
                    Field field4 = this.f10171f;
                    field4.set(obj, bVar.c((Map) field4.get(obj), (q1) this.d));
                    return;
                } catch (Exception e12) {
                    throw new RuntimeException(e12);
                }
            default:
                try {
                    Field field5 = this.f10171f;
                    field5.set(obj, bVar.c((Map) field5.get(obj), (q1) this.d));
                    return;
                } catch (Exception e13) {
                    throw new RuntimeException(e13);
                }
        }
    }

    @Override // io.protostuff.runtime.o
    public final void c(io.protostuff.p pVar, Object obj) {
        switch (this.f10170e) {
            case 0:
                try {
                    Map map = (Map) this.f10171f.get(obj);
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
                    Map map2 = (Map) this.f10171f.get(obj);
                    if (map2 != null) {
                        pVar.i(this.f10140a, map2, (q1) this.d);
                        return;
                    }
                    return;
                } catch (Exception e10) {
                    throw new RuntimeException(e10);
                }
            case 2:
                try {
                    Map map3 = (Map) this.f10171f.get(obj);
                    if (map3 != null) {
                        pVar.i(this.f10140a, map3, (q1) this.d);
                        return;
                    }
                    return;
                } catch (Exception e11) {
                    throw new RuntimeException(e11);
                }
            case 3:
                try {
                    Map map4 = (Map) this.f10171f.get(obj);
                    if (map4 != null) {
                        pVar.i(this.f10140a, map4, (q1) this.d);
                        return;
                    }
                    return;
                } catch (Exception e12) {
                    throw new RuntimeException(e12);
                }
            default:
                try {
                    Map map5 = (Map) this.f10171f.get(obj);
                    if (map5 != null) {
                        pVar.i(this.f10140a, map5, (q1) this.d);
                        return;
                    }
                    return;
                } catch (Exception e13) {
                    throw new RuntimeException(e13);
                }
        }
    }

    @Override // io.protostuff.runtime.g1
    public final Object g(io.protostuff.b bVar, io.protostuff.k kVar) {
        switch (this.f10170e) {
            case 0:
                return ((n) this.f10173h).b(bVar);
            case 1:
                if (bVar.c(kVar, (t0) this.f10172g) != kVar) {
                    throw new ClassCastException();
                }
                Object obj = kVar.f10001b;
                kVar.f10001b = null;
                return obj;
            case 2:
                return ((p1) this.f10173h).a(bVar);
            case 3:
                return ((p1) this.f10173h).a(bVar);
            default:
                return ((n) this.f10173h).b(bVar);
        }
    }

    @Override // io.protostuff.runtime.g1
    public final void h(io.protostuff.p pVar, Object obj) {
        switch (this.f10170e) {
            case 0:
                ((n) this.f10173h).c(pVar, 1, false, (Enum) obj);
                break;
            case 1:
                pVar.i(1, obj, (t0) this.f10172g);
                break;
            case 2:
                ((p1) this.f10173h).d(pVar, 1, obj, false);
                break;
            case 3:
                ((p1) this.f10173h).d(pVar, 1, obj, false);
                break;
            default:
                ((n) this.f10173h).c(pVar, 1, false, (Enum) obj);
                break;
        }
    }

    @Override // io.protostuff.runtime.g1
    public final void i(io.protostuff.b bVar, io.protostuff.k kVar, Object obj) {
        switch (this.f10170e) {
            case 0:
                Enum r6 = (Enum) obj;
                if (bVar.c(kVar, (t0) this.f10172g) != kVar) {
                    throw new ClassCastException();
                }
                if (r6 != null) {
                    Object obj2 = kVar.f10001b;
                    kVar.f10001b = null;
                    kVar.a(r6, obj2);
                    return;
                }
                return;
            case 1:
                if (bVar.c(kVar, (k0) this.f10173h) != kVar) {
                    throw new ClassCastException();
                }
                if (obj != null) {
                    Object obj3 = kVar.f10001b;
                    kVar.f10001b = null;
                    kVar.a(obj, obj3);
                    return;
                }
                return;
            case 2:
                kVar.a(obj, ((p1) this.f10172g).a(bVar));
                return;
            case 3:
                if (bVar.c(kVar, (t0) this.f10172g) != kVar) {
                    throw new ClassCastException();
                }
                if (obj != null) {
                    Object obj4 = kVar.f10001b;
                    kVar.f10001b = null;
                    kVar.a(obj, obj4);
                    return;
                }
                return;
            default:
                kVar.a((Enum) obj, ((n) this.f10172g).b(bVar));
                return;
        }
    }

    @Override // io.protostuff.runtime.g1
    public final void j(io.protostuff.p pVar, Object obj) {
        switch (this.f10170e) {
            case 0:
                pVar.i(2, obj, (t0) this.f10172g);
                break;
            case 1:
                pVar.i(2, obj, (k0) this.f10173h);
                break;
            case 2:
                ((p1) this.f10172g).d(pVar, 2, obj, false);
                break;
            case 3:
                pVar.i(2, obj, (t0) this.f10172g);
                break;
            default:
                ((n) this.f10172g).c(pVar, 2, false, (Enum) obj);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(int i9, String str, io.protostuff.t tVar, io.protostuff.l lVar, Field field, p1 p1Var, t0 t0Var, io.protostuff.s sVar, io.protostuff.l lVar2) {
        super(i9, str, tVar, lVar);
        this.f10171f = field;
        this.f10173h = p1Var;
        this.f10172g = t0Var;
        field.setAccessible(true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(int i9, String str, io.protostuff.t tVar, io.protostuff.l lVar, Field field, n nVar, n0 n0Var, n nVar2) {
        super(i9, str, tVar, lVar);
        this.f10171f = field;
        this.f10173h = nVar;
        this.f10172g = nVar2;
        field.setAccessible(true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(int i9, String str, io.protostuff.t tVar, io.protostuff.l lVar, Field field, n nVar, n0 n0Var, t0 t0Var, io.protostuff.s sVar, io.protostuff.l lVar2, Class cls) {
        super(i9, str, tVar, lVar);
        this.f10171f = field;
        this.f10173h = nVar;
        this.f10172g = t0Var;
        field.setAccessible(true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(int i9, String str, io.protostuff.t tVar, io.protostuff.l lVar, Field field, t0 t0Var, io.protostuff.s sVar, k0 k0Var, io.protostuff.j jVar, io.protostuff.l lVar2) {
        super(i9, str, tVar, lVar);
        this.f10171f = field;
        this.f10172g = t0Var;
        this.f10173h = k0Var;
        field.setAccessible(true);
    }
}
