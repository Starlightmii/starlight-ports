package h5;

import androidx.appcompat.widget.c0;
import com.google.android.managementapi.device.model.NetworkInfo$NetworkParams$PrivateDnsState;
import com.google.android.managementapi.device.model.NetworkInfo$NetworkParams$WifiSecurityLevel;
import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImmutableList f9382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f9383b;
    public final NetworkInfo$NetworkParams$WifiSecurityLevel c;
    public final b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final NetworkInfo$NetworkParams$PrivateDnsState f9384e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f9385f;

    public i(ImmutableList immutableList, b bVar, NetworkInfo$NetworkParams$WifiSecurityLevel networkInfo$NetworkParams$WifiSecurityLevel, b bVar2, NetworkInfo$NetworkParams$PrivateDnsState networkInfo$NetworkParams$PrivateDnsState, b bVar3) {
        this.f9382a = immutableList;
        this.f9383b = bVar;
        this.c = networkInfo$NetworkParams$WifiSecurityLevel;
        this.d = bVar2;
        this.f9384e = networkInfo$NetworkParams$PrivateDnsState;
        this.f9385f = bVar3;
    }

    public static c0 a() {
        c0 c0Var = new c0();
        ImmutableList immutableListOf = ImmutableList.of();
        if (immutableListOf == null) {
            throw new NullPointerException("Null networkTransport");
        }
        c0Var.f716a = immutableListOf;
        NetworkInfo$NetworkParams$WifiSecurityLevel networkInfo$NetworkParams$WifiSecurityLevel = NetworkInfo$NetworkParams$WifiSecurityLevel.WIFI_SECURITY_UNSPECIFIED;
        if (networkInfo$NetworkParams$WifiSecurityLevel == null) {
            throw new NullPointerException("Null wifiSecurityLevel");
        }
        c0Var.c = networkInfo$NetworkParams$WifiSecurityLevel;
        NetworkInfo$NetworkParams$PrivateDnsState networkInfo$NetworkParams$PrivateDnsState = NetworkInfo$NetworkParams$PrivateDnsState.PRIVATE_DNS_STATE_UNSPECIFIED;
        if (networkInfo$NetworkParams$PrivateDnsState == null) {
            throw new NullPointerException("Null privateDnsState");
        }
        c0Var.f718e = networkInfo$NetworkParams$PrivateDnsState;
        return c0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (this.f9382a.equals(iVar.f9382a)) {
                b bVar = iVar.f9383b;
                b bVar2 = this.f9383b;
                if (bVar2 != null ? bVar2.equals(bVar) : bVar == null) {
                    if (this.c.equals(iVar.c)) {
                        b bVar3 = iVar.d;
                        b bVar4 = this.d;
                        if (bVar4 != null ? bVar4.equals(bVar3) : bVar3 == null) {
                            if (this.f9384e.equals(iVar.f9384e)) {
                                b bVar5 = iVar.f9385f;
                                b bVar6 = this.f9385f;
                                if (bVar6 != null ? bVar6.equals(bVar5) : bVar5 == null) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f9382a.hashCode() ^ 1000003;
        b bVar = this.f9383b;
        int iHashCode2 = ((((iHashCode * 1000003) ^ (bVar == null ? 0 : bVar.hashCode())) * 1000003) ^ this.c.hashCode()) * 1000003;
        b bVar2 = this.d;
        int iHashCode3 = (((iHashCode2 ^ (bVar2 == null ? 0 : bVar2.hashCode())) * 1000003) ^ this.f9384e.hashCode()) * 1000003;
        b bVar3 = this.f9385f;
        return iHashCode3 ^ (bVar3 != null ? bVar3.hashCode() : 0);
    }

    public final String toString() {
        String string = this.f9382a.toString();
        String strValueOf = String.valueOf(this.f9383b);
        String string2 = this.c.toString();
        String strValueOf2 = String.valueOf(this.d);
        String string3 = this.f9384e.toString();
        String strValueOf3 = String.valueOf(this.f9385f);
        StringBuilder sbL = dc.a.l("NetworkParams{networkTransport=", string, ", internalNetworkTransportMetadata=", strValueOf, ", wifiSecurityLevel=");
        dc.a.s(sbL, string2, ", internalWifiSecurityLevelMetadata=", strValueOf2, ", privateDnsState=");
        return dc.a.i(sbL, string3, ", internalPrivateDnsStateMetadata=", strValueOf3, "}");
    }
}
