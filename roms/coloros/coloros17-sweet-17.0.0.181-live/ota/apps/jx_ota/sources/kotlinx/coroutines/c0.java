package kotlinx.coroutines;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d0 f11003a;

    static {
        String property;
        d0 d0Var;
        int i9 = kotlinx.coroutines.internal.s.f11181a;
        try {
            property = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null ? Boolean.parseBoolean(property) : false) {
            ag.e eVar = g0.f11138a;
            kotlin.coroutines.g gVar = kotlinx.coroutines.internal.l.f11177a;
            xf.d dVar = ((xf.d) gVar).f13620f;
            d0Var = !(gVar instanceof d0) ? b0.f10997j : (d0) gVar;
        } else {
            d0Var = b0.f10997j;
        }
        f11003a = d0Var;
    }
}
