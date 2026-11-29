package b2;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f2490a;

    static {
        try {
            Class.forName("java.sql.Time");
            f2490a = true;
        } catch (Throwable unused) {
            f2490a = false;
        }
    }

    public static Object a(e eVar, Object obj) {
        if (f2490a) {
            return eVar.apply(obj);
        }
        return null;
    }
}
