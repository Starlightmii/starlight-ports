package androidx.core.util;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1375b;

    public c(Object obj, Object obj2) {
        this.f1374a = obj;
        this.f1375b = obj2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return b.a(cVar.f1374a, this.f1374a) && b.a(cVar.f1375b, this.f1375b);
    }

    public final int hashCode() {
        Object obj = this.f1374a;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f1375b;
        return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "Pair{" + this.f1374a + " " + this.f1375b + "}";
    }
}
