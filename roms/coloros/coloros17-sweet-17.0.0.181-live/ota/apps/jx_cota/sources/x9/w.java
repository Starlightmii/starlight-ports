package x9;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f10717b;

    public w(int i7, Object obj) {
        this.f10716a = i7;
        this.f10717b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return this.f10716a == wVar.f10716a && ka.i.a(this.f10717b, wVar.f10717b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f10716a) * 31;
        Object obj = this.f10717b;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        return "IndexedValue(index=" + this.f10716a + ", value=" + this.f10717b + ')';
    }
}
