package v3;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f13349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q3.b f13350b;
    public final q3.a c;

    public b(long j2, q3.b bVar, q3.a aVar) {
        this.f13349a = j2;
        this.f13350b = bVar;
        this.c = aVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f13349a == bVar.f13349a && this.f13350b.equals(bVar.f13350b) && this.c.equals(bVar.c);
    }

    public final int hashCode() {
        long j2 = this.f13349a;
        return this.c.hashCode() ^ ((((((int) ((j2 >>> 32) ^ j2)) ^ 1000003) * 1000003) ^ this.f13350b.hashCode()) * 1000003);
    }

    public final String toString() {
        return "PersistedEvent{id=" + this.f13349a + ", transportContext=" + this.f13350b + ", event=" + this.c + "}";
    }
}
