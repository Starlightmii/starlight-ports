package c5;

import com.google.android.managementapi.accountsetup.model.AccountSetupAttempt$StateCase$Kind;

/* JADX INFO: loaded from: classes.dex */
public final class f extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f2736a = new f();

    @Override // c5.g
    public final AccountSetupAttempt$StateCase$Kind d() {
        return AccountSetupAttempt$StateCase$Kind.NONE;
    }

    public final boolean equals(Object obj) {
        return obj == this;
    }

    public final int hashCode() {
        return System.identityHashCode(this);
    }

    public final String toString() {
        return "StateCase{none}";
    }
}
