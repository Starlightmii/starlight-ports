package u3;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f13236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f13237b;
    public final Set c;

    public b(long j2, long j3, Set set) {
        this.f13236a = j2;
        this.f13237b = j3;
        this.c = set;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f13236a == bVar.f13236a && this.f13237b == bVar.f13237b && this.c.equals(bVar.c);
    }

    public final int hashCode() {
        long j2 = this.f13236a;
        int i9 = (((int) (j2 ^ (j2 >>> 32))) ^ 1000003) * 1000003;
        long j3 = this.f13237b;
        return this.c.hashCode() ^ ((i9 ^ ((int) ((j3 >>> 32) ^ j3))) * 1000003);
    }

    public final String toString() {
        return "ConfigValue{delta=" + this.f13236a + ", maxAllowedDelay=" + this.f13237b + ", flags=" + this.c + "}";
    }
}
