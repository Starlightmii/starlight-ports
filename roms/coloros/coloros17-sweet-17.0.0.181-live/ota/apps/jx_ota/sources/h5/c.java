package h5;

import com.google.android.managementapi.device.model.Metadata$DataIssue$IssueDetailsCase$Kind;

/* JADX INFO: loaded from: classes.dex */
public final class c extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f9374a;

    public c(g gVar) {
        this.f9374a = gVar;
    }

    @Override // h5.q
    public final g a() {
        return this.f9374a;
    }

    @Override // h5.q
    public final Metadata$DataIssue$IssueDetailsCase$Kind b() {
        return Metadata$DataIssue$IssueDetailsCase$Kind.CACHED_DATA_DETAILS;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof q) {
            q qVar = (q) obj;
            if (Metadata$DataIssue$IssueDetailsCase$Kind.CACHED_DATA_DETAILS == qVar.b() && this.f9374a.equals(qVar.a())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f9374a.hashCode();
    }

    public final String toString() {
        return dc.a.u("IssueDetailsCase{cachedDataDetails=", String.valueOf(this.f9374a), "}");
    }
}
