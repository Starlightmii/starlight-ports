package f5;

import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImmutableList f8829a;

    public i(ImmutableList immutableList) {
        this.f8829a = immutableList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        return this.f8829a.equals(((i) obj).f8829a);
    }

    public final int hashCode() {
        return this.f8829a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return dc.a.u("EidInfo{eids=", this.f8829a.toString(), "}");
    }
}
