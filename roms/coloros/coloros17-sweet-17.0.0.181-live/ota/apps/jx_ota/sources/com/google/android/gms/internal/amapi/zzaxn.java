package com.google.android.gms.internal.amapi;

import com.coui.appcompat.poplist.d;
import com.google.common.base.y;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.Map;
import java.util.Objects;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class zzaxn extends zzbbd {
    private final SocketAddress zza;
    private final InetSocketAddress zzb;
    private final Map zzc;

    @Nullable
    private final String zzd;

    @Nullable
    private final String zze;

    public /* synthetic */ zzaxn(SocketAddress socketAddress, InetSocketAddress inetSocketAddress, Map map, String str, String str2, zzaxm zzaxmVar) {
        y.l(socketAddress, "proxyAddress");
        y.l(inetSocketAddress, "targetAddress");
        if (socketAddress instanceof InetSocketAddress) {
            y.s(!((InetSocketAddress) socketAddress).isUnresolved(), "The proxy address %s is not resolved", socketAddress);
        }
        this.zza = socketAddress;
        this.zzb = inetSocketAddress;
        this.zzc = map;
        this.zzd = str;
        this.zze = str2;
    }

    public static zzaxl zza() {
        return new zzaxl(null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzaxn)) {
            return false;
        }
        zzaxn zzaxnVar = (zzaxn) obj;
        return Objects.equals(this.zza, zzaxnVar.zza) && Objects.equals(this.zzb, zzaxnVar.zzb) && Objects.equals(this.zzc, zzaxnVar.zzc) && Objects.equals(this.zzd, zzaxnVar.zzd) && Objects.equals(this.zze, zzaxnVar.zze);
    }

    public final int hashCode() {
        return Objects.hash(this.zza, this.zzb, this.zzd, this.zze, this.zzc);
    }

    public final String toString() {
        d dVarE = y.E(this);
        dVarE.b(this.zza, "proxyAddr");
        dVarE.b(this.zzb, "targetAddr");
        dVarE.b(this.zzc, "headers");
        dVarE.b(this.zzd, "username");
        dVarE.e("hasPassword", this.zze != null);
        return dVarE.toString();
    }

    public final InetSocketAddress zzb() {
        return this.zzb;
    }
}
