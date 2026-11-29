package h5;

import com.google.android.managementapi.device.model.SoftwareInfo$SystemUpdateInfo$UpdateStatus;
import java.time.Instant;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SoftwareInfo$SystemUpdateInfo$UpdateStatus f9421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f9422b;
    public final Instant c;
    public final b d;

    public p(SoftwareInfo$SystemUpdateInfo$UpdateStatus softwareInfo$SystemUpdateInfo$UpdateStatus, b bVar, Instant instant, b bVar2) {
        this.f9421a = softwareInfo$SystemUpdateInfo$UpdateStatus;
        this.f9422b = bVar;
        this.c = instant;
        this.d = bVar2;
    }

    public static ta.b a() {
        ta.b bVar = new ta.b(3);
        SoftwareInfo$SystemUpdateInfo$UpdateStatus softwareInfo$SystemUpdateInfo$UpdateStatus = SoftwareInfo$SystemUpdateInfo$UpdateStatus.UPDATE_STATUS_UNKNOWN;
        if (softwareInfo$SystemUpdateInfo$UpdateStatus == null) {
            throw new NullPointerException("Null updateStatus");
        }
        bVar.f13182b = softwareInfo$SystemUpdateInfo$UpdateStatus;
        Instant instant = Instant.EPOCH;
        if (instant == null) {
            throw new NullPointerException("Null updateReceivedTime");
        }
        bVar.d = instant;
        return bVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p) {
            p pVar = (p) obj;
            if (this.f9421a.equals(pVar.f9421a)) {
                b bVar = pVar.f9422b;
                b bVar2 = this.f9422b;
                if (bVar2 != null ? bVar2.equals(bVar) : bVar == null) {
                    if (this.c.equals(pVar.c)) {
                        b bVar3 = pVar.d;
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
        int iHashCode = this.f9421a.hashCode() ^ 1000003;
        b bVar = this.f9422b;
        int iHashCode2 = ((((iHashCode * 1000003) ^ (bVar == null ? 0 : bVar.hashCode())) * 1000003) ^ this.c.hashCode()) * 1000003;
        b bVar2 = this.d;
        return iHashCode2 ^ (bVar2 != null ? bVar2.hashCode() : 0);
    }

    public final String toString() {
        String string = this.f9421a.toString();
        String strValueOf = String.valueOf(this.f9422b);
        return dc.a.i(dc.a.l("SystemUpdateInfo{updateStatus=", string, ", internalUpdateStatusMetadata=", strValueOf, ", updateReceivedTime="), this.c.toString(), ", internalUpdateReceivedTimeMetadata=", String.valueOf(this.d), "}");
    }
}
