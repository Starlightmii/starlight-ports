package h5;

import com.google.android.managementapi.device.model.Metadata$DataIssue$IssueLevel;
import com.google.android.managementapi.device.model.Metadata$DataIssue$IssueType;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Metadata$DataIssue$IssueType f9377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Metadata$DataIssue$IssueLevel f9378b;
    public final q c;

    public f(Metadata$DataIssue$IssueType metadata$DataIssue$IssueType, Metadata$DataIssue$IssueLevel metadata$DataIssue$IssueLevel, q qVar) {
        this.f9377a = metadata$DataIssue$IssueType;
        this.f9378b = metadata$DataIssue$IssueLevel;
        this.c = qVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f9377a.equals(fVar.f9377a) && this.f9378b.equals(fVar.f9378b) && this.c.equals(fVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() ^ ((((this.f9377a.hashCode() ^ 1000003) * 1000003) ^ this.f9378b.hashCode()) * 1000003);
    }

    public final String toString() {
        String string = this.f9377a.toString();
        String string2 = this.f9378b.toString();
        return androidx.view.e.p(dc.a.l("DataIssue{issueType=", string, ", issueLevel=", string2, ", issueDetails="), this.c.toString(), "}");
    }
}
