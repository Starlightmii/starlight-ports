package c5;

import com.google.android.managementapi.accountsetup.model.AccountSetupAttempt$EnterpriseAccount$AuthenticationType;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2742b;
    public final String c;
    public final AccountSetupAttempt$EnterpriseAccount$AuthenticationType d;

    public k(String str, String str2, String str3, AccountSetupAttempt$EnterpriseAccount$AuthenticationType accountSetupAttempt$EnterpriseAccount$AuthenticationType) {
        this.f2741a = str;
        this.f2742b = str2;
        this.c = str3;
        this.d = accountSetupAttempt$EnterpriseAccount$AuthenticationType;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k) {
            k kVar = (k) obj;
            if (this.f2741a.equals(kVar.f2741a) && this.f2742b.equals(kVar.f2742b) && this.c.equals(kVar.c) && this.d.equals(kVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode() ^ ((((((this.f2741a.hashCode() ^ 1000003) * 1000003) ^ this.f2742b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003);
    }

    public final String toString() {
        String string = this.d.toString();
        StringBuilder sb2 = new StringBuilder("EnterpriseAccount{emailAddress=");
        sb2.append(this.f2741a);
        sb2.append(", userId=");
        sb2.append(this.f2742b);
        sb2.append(", deviceId=");
        return dc.a.i(sb2, this.c, ", authenticationType=", string, "}");
    }
}
