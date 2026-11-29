package g5;

import com.google.common.collect.ImmutableMap;

/* JADX INFO: loaded from: classes.dex */
public final class e extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImmutableMap f9149a;

    public e(ImmutableMap immutableMap) {
        this.f9149a = immutableMap;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        return this.f9149a.equals(((e) ((h) obj)).f9149a);
    }

    public final int hashCode() {
        return this.f9149a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return dc.a.u("Bundle{entriesMap=", this.f9149a.toString(), "}");
    }
}
