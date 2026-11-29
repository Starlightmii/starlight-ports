package c5;

import com.google.android.managementapi.accountsetup.model.AccountSetupAttempt$AccountSetupError$AccountSetupFailureReason;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AccountSetupAttempt$AccountSetupError$AccountSetupFailureReason f2739a;

    public i(AccountSetupAttempt$AccountSetupError$AccountSetupFailureReason accountSetupAttempt$AccountSetupError$AccountSetupFailureReason) {
        this.f2739a = accountSetupAttempt$AccountSetupError$AccountSetupFailureReason;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        return this.f2739a.equals(((i) obj).f2739a);
    }

    public final int hashCode() {
        return this.f2739a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return dc.a.u("AccountSetupError{failureReason=", this.f2739a.toString(), "}");
    }
}
