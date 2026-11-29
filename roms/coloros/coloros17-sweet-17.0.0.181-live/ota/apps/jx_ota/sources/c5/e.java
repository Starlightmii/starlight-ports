package c5;

import com.google.android.managementapi.accountsetup.model.AccountSetupAttempt$StateCase$Kind;

/* JADX INFO: loaded from: classes.dex */
public final class e extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2735b;

    public /* synthetic */ e(Object obj, int i9) {
        this.f2734a = i9;
        this.f2735b = obj;
    }

    @Override // c5.g
    public i a() {
        switch (this.f2734a) {
            case 0:
                return (i) this.f2735b;
            default:
                return super.a();
        }
    }

    @Override // c5.g
    public k b() {
        switch (this.f2734a) {
            case 1:
                return (k) this.f2735b;
            default:
                return super.b();
        }
    }

    @Override // c5.g
    public j c() {
        switch (this.f2734a) {
            case 2:
                return (j) this.f2735b;
            default:
                return super.c();
        }
    }

    @Override // c5.g
    public final AccountSetupAttempt$StateCase$Kind d() {
        switch (this.f2734a) {
            case 0:
                return AccountSetupAttempt$StateCase$Kind.ACCOUNT_SETUP_ERROR;
            case 1:
                return AccountSetupAttempt$StateCase$Kind.ADDED_ACCOUNT;
            case 2:
                return AccountSetupAttempt$StateCase$Kind.AUTHENTICATION_ACTIVITY_LAUNCH_REQUIRED_INFORMATION;
            default:
                return AccountSetupAttempt$StateCase$Kind.IN_PROGRESS;
        }
    }

    @Override // c5.g
    public l e() {
        switch (this.f2734a) {
            case 3:
                return (l) this.f2735b;
            default:
                return super.e();
        }
    }

    public final boolean equals(Object obj) {
        switch (this.f2734a) {
            case 0:
                if (!(obj instanceof g)) {
                    return false;
                }
                g gVar = (g) obj;
                return AccountSetupAttempt$StateCase$Kind.ACCOUNT_SETUP_ERROR == gVar.d() && ((i) this.f2735b).equals(gVar.a());
            case 1:
                if (!(obj instanceof g)) {
                    return false;
                }
                g gVar2 = (g) obj;
                return AccountSetupAttempt$StateCase$Kind.ADDED_ACCOUNT == gVar2.d() && ((k) this.f2735b).equals(gVar2.b());
            case 2:
                if (!(obj instanceof g)) {
                    return false;
                }
                g gVar3 = (g) obj;
                return AccountSetupAttempt$StateCase$Kind.AUTHENTICATION_ACTIVITY_LAUNCH_REQUIRED_INFORMATION == gVar3.d() && ((j) this.f2735b).equals(gVar3.c());
            default:
                if (!(obj instanceof g)) {
                    return false;
                }
                g gVar4 = (g) obj;
                return AccountSetupAttempt$StateCase$Kind.IN_PROGRESS == gVar4.d() && ((l) this.f2735b).equals(gVar4.e());
        }
    }

    public final int hashCode() {
        switch (this.f2734a) {
            case 0:
                return ((i) this.f2735b).hashCode();
            case 1:
                return ((k) this.f2735b).hashCode();
            case 2:
                return ((j) this.f2735b).hashCode();
            default:
                ((l) this.f2735b).getClass();
                return 1;
        }
    }

    public final String toString() {
        switch (this.f2734a) {
            case 0:
                return dc.a.u("StateCase{accountSetupError=", String.valueOf((i) this.f2735b), "}");
            case 1:
                return dc.a.u("StateCase{addedAccount=", String.valueOf((k) this.f2735b), "}");
            case 2:
                return dc.a.u("StateCase{authenticationActivityLaunchRequiredInformation=", String.valueOf((j) this.f2735b), "}");
            default:
                return dc.a.u("StateCase{inProgress=", String.valueOf((l) this.f2735b), "}");
        }
    }
}
