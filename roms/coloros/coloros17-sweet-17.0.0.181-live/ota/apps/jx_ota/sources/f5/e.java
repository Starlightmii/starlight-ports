package f5;

import com.google.android.managementapi.commands.model.Command$RequestDeviceInfoStatus$DeviceInfoCase$Kind;

/* JADX INFO: loaded from: classes.dex */
public final class e extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f8822a;

    public e(i iVar) {
        this.f8822a = iVar;
    }

    @Override // f5.l
    public final i a() {
        return this.f8822a;
    }

    @Override // f5.l
    public final Command$RequestDeviceInfoStatus$DeviceInfoCase$Kind b() {
        return Command$RequestDeviceInfoStatus$DeviceInfoCase$Kind.EID_INFO;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            l lVar = (l) obj;
            if (Command$RequestDeviceInfoStatus$DeviceInfoCase$Kind.EID_INFO == lVar.b() && this.f8822a.equals(lVar.a())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f8822a.hashCode();
    }

    public final String toString() {
        return dc.a.u("DeviceInfoCase{eidInfo=", String.valueOf(this.f8822a), "}");
    }
}
