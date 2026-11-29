package h5;

import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: classes.dex */
public final class e extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImmutableList f9376a;

    public e(ImmutableList immutableList) {
        this.f9376a = immutableList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        return this.f9376a.equals(((e) ((b) obj)).f9376a);
    }

    public final int hashCode() {
        return this.f9376a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return dc.a.u("Metadata{dataIssues=", this.f9376a.toString(), "}");
    }
}
