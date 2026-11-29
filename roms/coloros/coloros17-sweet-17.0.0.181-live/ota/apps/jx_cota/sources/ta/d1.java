package ta;

/* JADX INFO: loaded from: classes.dex */
public abstract class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f9436a = new ThreadLocal();

    public static f0 a() {
        ThreadLocal threadLocal = f9436a;
        f0 f0Var = (f0) threadLocal.get();
        if (f0Var != null) {
            return f0Var;
        }
        c cVar = new c(Thread.currentThread());
        threadLocal.set(cVar);
        return cVar;
    }
}
