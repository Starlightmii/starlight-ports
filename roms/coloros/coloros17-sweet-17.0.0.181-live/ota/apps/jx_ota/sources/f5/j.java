package f5;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8830a;

    public j(String str) {
        this.f8830a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        return this.f8830a.equals(((j) obj).f8830a);
    }

    public final int hashCode() {
        return this.f8830a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return androidx.view.e.p(new StringBuilder("Eid{eid="), this.f8830a, "}");
    }
}
