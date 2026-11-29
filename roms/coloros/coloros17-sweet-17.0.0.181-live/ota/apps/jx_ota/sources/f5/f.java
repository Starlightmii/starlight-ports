package f5;

import com.google.android.managementapi.commands.model.Command$ClearAppsDataStatus$PerAppStatus$ClearStatus;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Command$ClearAppsDataStatus$PerAppStatus$ClearStatus f8823a;

    public f(Command$ClearAppsDataStatus$PerAppStatus$ClearStatus command$ClearAppsDataStatus$PerAppStatus$ClearStatus) {
        this.f8823a = command$ClearAppsDataStatus$PerAppStatus$ClearStatus;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        return this.f8823a.equals(((f) obj).f8823a);
    }

    public final int hashCode() {
        return this.f8823a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return dc.a.u("PerAppStatus{clearStatus=", this.f8823a.toString(), "}");
    }
}
