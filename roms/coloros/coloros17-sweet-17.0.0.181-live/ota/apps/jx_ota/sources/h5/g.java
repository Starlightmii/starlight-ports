package h5;

import java.time.Instant;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Instant f9379a;

    public g(Instant instant) {
        this.f9379a = instant;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        return this.f9379a.equals(((g) obj).f9379a);
    }

    public final int hashCode() {
        return this.f9379a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return dc.a.u("CachedDataDetails{cacheFreshnessTime=", this.f9379a.toString(), "}");
    }
}
