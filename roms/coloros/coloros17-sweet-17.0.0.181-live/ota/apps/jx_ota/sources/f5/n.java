package f5;

import com.google.android.managementapi.commands.model.Command$StatusCase$Kind;

/* JADX INFO: loaded from: classes.dex */
public final class n extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8834a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f8835b;

    public /* synthetic */ n(a aVar, int i9) {
        this.f8834a = i9;
        this.f8835b = aVar;
    }

    @Override // f5.p
    public final Command$StatusCase$Kind b() {
        switch (this.f8834a) {
            case 0:
                return Command$StatusCase$Kind.INSTALL_CUSTOM_APP_STATUS;
            default:
                return Command$StatusCase$Kind.UNINSTALL_CUSTOM_APP_STATUS;
        }
    }

    @Override // f5.p
    public a c() {
        switch (this.f8834a) {
            case 0:
                return this.f8835b;
            default:
                return super.c();
        }
    }

    @Override // f5.p
    public a e() {
        switch (this.f8834a) {
            case 1:
                return this.f8835b;
            default:
                return super.e();
        }
    }

    public final boolean equals(Object obj) {
        switch (this.f8834a) {
            case 0:
                if (!(obj instanceof p)) {
                    return false;
                }
                p pVar = (p) obj;
                return Command$StatusCase$Kind.INSTALL_CUSTOM_APP_STATUS == pVar.b() && this.f8835b.equals(pVar.c());
            default:
                if (!(obj instanceof p)) {
                    return false;
                }
                p pVar2 = (p) obj;
                return Command$StatusCase$Kind.UNINSTALL_CUSTOM_APP_STATUS == pVar2.b() && this.f8835b.equals(pVar2.e());
        }
    }

    public final int hashCode() {
        switch (this.f8834a) {
            case 0:
                break;
        }
        return this.f8835b.hashCode();
    }

    public final String toString() {
        switch (this.f8834a) {
            case 0:
                return dc.a.u("StatusCase{installCustomAppStatus=", String.valueOf(this.f8835b), "}");
            default:
                return dc.a.u("StatusCase{uninstallCustomAppStatus=", String.valueOf(this.f8835b), "}");
        }
    }
}
