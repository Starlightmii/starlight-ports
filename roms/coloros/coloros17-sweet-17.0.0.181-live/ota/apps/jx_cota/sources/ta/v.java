package ta;

/* JADX INFO: loaded from: classes.dex */
public abstract class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f9485a = 0;

    static {
        String property;
        int i7 = kotlinx.coroutines.internal.s.f6781a;
        try {
            property = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            property = null;
        }
        if (!(property != null ? Boolean.parseBoolean(property) : false)) {
            u uVar = u.f9482g;
            return;
        }
        kotlinx.coroutines.scheduling.d dVar = a0.f9427a;
        ua.c cVar = kotlinx.coroutines.internal.n.f6778a;
        ua.c cVar2 = cVar.f9688e;
        if (cVar == null) {
            u uVar2 = u.f9482g;
        }
    }
}
