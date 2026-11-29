package ta;

/* JADX INFO: loaded from: classes.dex */
public final class x extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final aa.k f9487a;

    public x(aa.k kVar) {
        this.f9487a = kVar;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public final String getLocalizedMessage() {
        return this.f9487a.toString();
    }
}
