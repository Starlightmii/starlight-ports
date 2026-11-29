package g5;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f9150a;

    public f(d dVar) {
        this.f9150a = dVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        return this.f9150a.equals(((f) obj).f9150a);
    }

    public final int hashCode() {
        return this.f9150a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return dc.a.u("BundleValue{value=", this.f9150a.toString(), "}");
    }
}
