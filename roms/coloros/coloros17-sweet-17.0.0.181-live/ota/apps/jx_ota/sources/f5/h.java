package f5;

import com.google.android.managementapi.commands.model.Command$RequestDeviceInfoStatus$Status;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Command$RequestDeviceInfoStatus$Status f8827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f8828b;

    public h(Command$RequestDeviceInfoStatus$Status command$RequestDeviceInfoStatus$Status, l lVar) {
        this.f8827a = command$RequestDeviceInfoStatus$Status;
        this.f8828b = lVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (this.f8827a.equals(hVar.f8827a) && this.f8828b.equals(hVar.f8828b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f8828b.hashCode() ^ ((this.f8827a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return androidx.view.e.m("RequestDeviceInfoStatus{status=", this.f8827a.toString(), ", deviceInfo=", this.f8828b.toString(), "}");
    }
}
