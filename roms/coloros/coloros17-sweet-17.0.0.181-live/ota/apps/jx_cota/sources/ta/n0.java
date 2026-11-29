package ta;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class n0 extends CancellationException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient u0 f9462a;

    public n0(String str, Throwable th, u0 u0Var) {
        super(str);
        this.f9462a = u0Var;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) obj;
        return ka.i.a(n0Var.getMessage(), getMessage()) && ka.i.a(n0Var.f9462a, this.f9462a) && ka.i.a(n0Var.getCause(), getCause());
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        String message = getMessage();
        ka.i.b(message);
        int iHashCode = (this.f9462a.hashCode() + (message.hashCode() * 31)) * 31;
        Throwable cause = getCause();
        return iHashCode + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return super.toString() + "; job=" + this.f9462a;
    }
}
