package io.protostuff.runtime;

import java.lang.reflect.Field;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class x1 extends g1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f10216e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Field f10217f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ n f10218g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p1 f10219h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(int i9, String str, io.protostuff.t tVar, io.protostuff.l lVar, Field field, p1 p1Var, n nVar, n0 n0Var) {
        super(i9, str, tVar, lVar);
        this.f10217f = field;
        this.f10219h = p1Var;
        this.f10218g = nVar;
        field.setAccessible(true);
    }

    @Override // io.protostuff.runtime.o
    public final void b(io.protostuff.b bVar, Object obj) {
        switch (this.f10216e) {
            case 0:
                try {
                    Field field = this.f10217f;
                    field.set(obj, bVar.c((Map) field.get(obj), (q1) this.d));
                    return;
                } catch (Exception e3) {
                    throw new RuntimeException(e3);
                }
            default:
                try {
                    Field field2 = this.f10217f;
                    field2.set(obj, bVar.c((Map) field2.get(obj), (q1) this.d));
                    return;
                } catch (Exception e10) {
                    throw new RuntimeException(e10);
                }
        }
    }

    @Override // io.protostuff.runtime.o
    public final void c(io.protostuff.p pVar, Object obj) {
        switch (this.f10216e) {
            case 0:
                try {
                    Map map = (Map) this.f10217f.get(obj);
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
                    Map map2 = (Map) this.f10217f.get(obj);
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
        switch (this.f10216e) {
            case 0:
                return this.f10219h.a(bVar);
            default:
                return this.f10218g.b(bVar);
        }
    }

    @Override // io.protostuff.runtime.g1
    public final void h(io.protostuff.p pVar, Object obj) {
        switch (this.f10216e) {
            case 0:
                this.f10219h.d(pVar, 1, obj, false);
                break;
            default:
                this.f10218g.c(pVar, 1, false, (Enum) obj);
                break;
        }
    }

    @Override // io.protostuff.runtime.g1
    public final void i(io.protostuff.b bVar, io.protostuff.k kVar, Object obj) {
        switch (this.f10216e) {
            case 0:
                kVar.a(obj, this.f10218g.b(bVar));
                break;
            default:
                kVar.a((Enum) obj, this.f10219h.a(bVar));
                break;
        }
    }

    @Override // io.protostuff.runtime.g1
    public final void j(io.protostuff.p pVar, Object obj) {
        switch (this.f10216e) {
            case 0:
                this.f10218g.c(pVar, 2, false, (Enum) obj);
                break;
            default:
                this.f10219h.d(pVar, 2, obj, false);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(int i9, String str, io.protostuff.t tVar, io.protostuff.l lVar, Field field, n nVar, n0 n0Var, p1 p1Var) {
        super(i9, str, tVar, lVar);
        this.f10217f = field;
        this.f10218g = nVar;
        this.f10219h = p1Var;
        field.setAccessible(true);
    }
}
