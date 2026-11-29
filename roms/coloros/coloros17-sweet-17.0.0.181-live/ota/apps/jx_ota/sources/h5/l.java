package h5;

import com.google.android.managementapi.device.model.SoftwareInfo$SecurityPatchInfo$SecurityPatchComponent;
import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SoftwareInfo$SecurityPatchInfo$SecurityPatchComponent f9414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f9415b;
    public final ImmutableList c;
    public final b d;

    public l(SoftwareInfo$SecurityPatchInfo$SecurityPatchComponent softwareInfo$SecurityPatchInfo$SecurityPatchComponent, b bVar, ImmutableList immutableList, b bVar2) {
        this.f9414a = softwareInfo$SecurityPatchInfo$SecurityPatchComponent;
        this.f9415b = bVar;
        this.c = immutableList;
        this.d = bVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof l) {
            l lVar = (l) obj;
            if (this.f9414a.equals(lVar.f9414a)) {
                b bVar = lVar.f9415b;
                b bVar2 = this.f9415b;
                if (bVar2 != null ? bVar2.equals(bVar) : bVar == null) {
                    if (this.c.equals(lVar.c)) {
                        b bVar3 = lVar.d;
                        b bVar4 = this.d;
                        if (bVar4 != null ? bVar4.equals(bVar3) : bVar3 == null) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f9414a.hashCode() ^ 1000003;
        b bVar = this.f9415b;
        int iHashCode2 = ((((iHashCode * 1000003) ^ (bVar == null ? 0 : bVar.hashCode())) * 1000003) ^ this.c.hashCode()) * 1000003;
        b bVar2 = this.d;
        return iHashCode2 ^ (bVar2 != null ? bVar2.hashCode() : 0);
    }

    public final String toString() {
        String string = this.f9414a.toString();
        String strValueOf = String.valueOf(this.f9415b);
        return dc.a.i(dc.a.l("SecurityPatchInfo{component=", string, ", internalComponentMetadata=", strValueOf, ", securityPatchLevel="), this.c.toString(), ", internalSecurityPatchLevelMetadata=", String.valueOf(this.d), "}");
    }
}
