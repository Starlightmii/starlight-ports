package w9;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f10209a;

    public g(Throwable th) {
        ka.i.e(th, "exception");
        this.f10209a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            return ka.i.a(this.f10209a, ((g) obj).f10209a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f10209a.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.f10209a + ')';
    }
}
