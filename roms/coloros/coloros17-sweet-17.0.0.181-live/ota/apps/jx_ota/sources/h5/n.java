package h5;

import com.google.android.managementapi.device.model.Metadata$DataIssue$IssueDetailsCase$Kind;

/* JADX INFO: loaded from: classes.dex */
public final class n extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f9418a = new n();

    @Override // h5.q
    public final Metadata$DataIssue$IssueDetailsCase$Kind b() {
        return Metadata$DataIssue$IssueDetailsCase$Kind.NONE;
    }

    public final boolean equals(Object obj) {
        return obj == this;
    }

    public final int hashCode() {
        return System.identityHashCode(this);
    }

    public final String toString() {
        return "IssueDetailsCase{none}";
    }
}
