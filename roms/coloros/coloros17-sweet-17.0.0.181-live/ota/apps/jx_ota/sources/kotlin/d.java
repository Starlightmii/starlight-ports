package kotlin;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d {
    public static final Result.Failure a(Throwable exception) {
        kotlin.jvm.internal.j.g(exception, "exception");
        return new Result.Failure(exception);
    }

    public static final void b(Object obj) {
        if (obj instanceof Result.Failure) {
            throw ((Result.Failure) obj).exception;
        }
    }
}
