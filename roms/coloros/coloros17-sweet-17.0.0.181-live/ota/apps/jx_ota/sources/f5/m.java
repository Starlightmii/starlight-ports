package f5;

import com.google.android.managementapi.commands.model.Command$StatusCase$Kind;

/* JADX INFO: loaded from: classes.dex */
public final class m extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f8833b;

    public /* synthetic */ m(Object obj, int i9) {
        this.f8832a = i9;
        this.f8833b = obj;
    }

    @Override // f5.p
    public r a() {
        switch (this.f8832a) {
            case 0:
                return (r) this.f8833b;
            default:
                return super.a();
        }
    }

    @Override // f5.p
    public final Command$StatusCase$Kind b() {
        switch (this.f8832a) {
            case 0:
                return Command$StatusCase$Kind.CLEAR_APPS_DATA_STATUS;
            default:
                return Command$StatusCase$Kind.REQUEST_DEVICE_INFO_STATUS;
        }
    }

    @Override // f5.p
    public h d() {
        switch (this.f8832a) {
            case 1:
                return (h) this.f8833b;
            default:
                return super.d();
        }
    }

    public final boolean equals(Object obj) {
        switch (this.f8832a) {
            case 0:
                if (!(obj instanceof p)) {
                    return false;
                }
                p pVar = (p) obj;
                return Command$StatusCase$Kind.CLEAR_APPS_DATA_STATUS == pVar.b() && ((r) this.f8833b).equals(pVar.a());
            default:
                if (!(obj instanceof p)) {
                    return false;
                }
                p pVar2 = (p) obj;
                return Command$StatusCase$Kind.REQUEST_DEVICE_INFO_STATUS == pVar2.b() && ((h) this.f8833b).equals(pVar2.d());
        }
    }

    public final int hashCode() {
        switch (this.f8832a) {
            case 0:
                return ((r) this.f8833b).hashCode();
            default:
                return ((h) this.f8833b).hashCode();
        }
    }

    public final String toString() {
        switch (this.f8832a) {
            case 0:
                return dc.a.u("StatusCase{clearAppsDataStatus=", String.valueOf((r) this.f8833b), "}");
            default:
                return dc.a.u("StatusCase{requestDeviceInfoStatus=", String.valueOf((h) this.f8833b), "}");
        }
    }
}
