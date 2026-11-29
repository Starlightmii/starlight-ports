package kotlinx.coroutines.channels;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f11047a;

    public j(Throwable th) {
        this.f11047a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j) {
            if (kotlin.jvm.internal.j.b(this.f11047a, ((j) obj).f11047a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Throwable th = this.f11047a;
        if (th != null) {
            return th.hashCode();
        }
        return 0;
    }

    @Override // kotlinx.coroutines.channels.k
    public final String toString() {
        return "Closed(" + this.f11047a + ')';
    }
}
