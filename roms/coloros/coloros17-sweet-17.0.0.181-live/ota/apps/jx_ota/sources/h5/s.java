package h5;

import com.google.android.managementapi.device.model.SoftwareInfo$SecurityPatchInfo$SecurityPatchLevel$ValueCase$Kind;

/* JADX INFO: loaded from: classes.dex */
public final class s extends t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f9425b;

    public /* synthetic */ s(Object obj, int i9) {
        this.f9424a = i9;
        this.f9425b = obj;
    }

    @Override // h5.t
    public final SoftwareInfo$SecurityPatchInfo$SecurityPatchLevel$ValueCase$Kind a() {
        switch (this.f9424a) {
            case 0:
                return SoftwareInfo$SecurityPatchInfo$SecurityPatchLevel$ValueCase$Kind.STRING;
            default:
                return SoftwareInfo$SecurityPatchInfo$SecurityPatchLevel$ValueCase$Kind.VERSION;
        }
    }

    @Override // h5.t
    public String b() {
        switch (this.f9424a) {
            case 0:
                return (String) this.f9425b;
            default:
                return super.b();
        }
    }

    @Override // h5.t
    public o c() {
        switch (this.f9424a) {
            case 1:
                return (o) this.f9425b;
            default:
                return super.c();
        }
    }

    public final boolean equals(Object obj) {
        switch (this.f9424a) {
            case 0:
                if (!(obj instanceof t)) {
                    return false;
                }
                t tVar = (t) obj;
                return SoftwareInfo$SecurityPatchInfo$SecurityPatchLevel$ValueCase$Kind.STRING == tVar.a() && ((String) this.f9425b).equals(tVar.b());
            default:
                if (!(obj instanceof t)) {
                    return false;
                }
                t tVar2 = (t) obj;
                return SoftwareInfo$SecurityPatchInfo$SecurityPatchLevel$ValueCase$Kind.VERSION == tVar2.a() && ((o) this.f9425b).equals(tVar2.c());
        }
    }

    public final int hashCode() {
        switch (this.f9424a) {
            case 0:
                return ((String) this.f9425b).hashCode();
            default:
                return ((o) this.f9425b).hashCode();
        }
    }

    public final String toString() {
        switch (this.f9424a) {
            case 0:
                return androidx.view.e.p(new StringBuilder("ValueCase{string="), (String) this.f9425b, "}");
            default:
                return dc.a.u("ValueCase{version=", String.valueOf((o) this.f9425b), "}");
        }
    }
}
