package n7;

import java.io.IOException;
import java.util.Date;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f11844f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f11845g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f11847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f11848b;
    public final a c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f11843e = new a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final c f11846h = new c();

    /* JADX WARN: Type inference failed for: r0v1, types: [n7.b] */
    /* JADX WARN: Type inference failed for: r0v2, types: [n7.b] */
    static {
        final int i9 = 0;
        f11844f = new m7.d() { // from class: n7.b
            @Override // m7.a
            public final void a(Object obj, e eVar) throws IOException {
                switch (i9) {
                    case 0:
                        eVar.e();
                        eVar.f11850b.value((String) obj);
                        break;
                    default:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        eVar.e();
                        eVar.f11850b.value(zBooleanValue);
                        break;
                }
            }
        };
        final int i10 = 1;
        f11845g = new m7.d() { // from class: n7.b
            @Override // m7.a
            public final void a(Object obj, e eVar) throws IOException {
                switch (i10) {
                    case 0:
                        eVar.e();
                        eVar.f11850b.value((String) obj);
                        break;
                    default:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        eVar.e();
                        eVar.f11850b.value(zBooleanValue);
                        break;
                }
            }
        };
    }

    public d() {
        HashMap map = new HashMap();
        this.f11847a = map;
        HashMap map2 = new HashMap();
        this.f11848b = map2;
        this.c = f11843e;
        this.d = false;
        map2.put(String.class, f11844f);
        map.remove(String.class);
        map2.put(Boolean.class, f11845g);
        map.remove(Boolean.class);
        map2.put(Date.class, f11846h);
        map.remove(Date.class);
    }

    public final d a(Class cls, m7.c cVar) {
        this.f11847a.put(cls, cVar);
        this.f11848b.remove(cls);
        return this;
    }
}
