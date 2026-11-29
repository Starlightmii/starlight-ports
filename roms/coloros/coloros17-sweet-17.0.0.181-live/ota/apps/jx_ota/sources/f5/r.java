package f5;

import com.google.common.collect.ImmutableMap;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImmutableMap f8840a;

    public r(ImmutableMap immutableMap) {
        this.f8840a = immutableMap;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        return this.f8840a.equals(((r) obj).f8840a);
    }

    public final int hashCode() {
        return this.f8840a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return dc.a.u("ClearAppsDataStatus{statusMap=", this.f8840a.toString(), "}");
    }
}
