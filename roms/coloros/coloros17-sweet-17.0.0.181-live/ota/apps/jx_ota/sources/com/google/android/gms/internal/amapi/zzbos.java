package com.google.android.gms.internal.amapi;

import java.util.Objects;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes.dex */
final class zzbos implements zzayz {
    final /* synthetic */ zzbpb zza;
    private zzboy zzb;

    public /* synthetic */ zzbos(zzbpb zzbpbVar, zzbpa zzbpaVar) {
        Objects.requireNonNull(zzbpbVar);
        this.zza = zzbpbVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzayz
    public final void zza(zzawj zzawjVar) {
        zzbpb zzbpbVar = this.zza;
        if (zzbpbVar.zzr) {
            zzbpb.zzh.logp(Level.WARNING, "io.grpc.internal.PickFirstLeafLoadBalancer$HealthListener", "onSubchannelState", "Ignoring health status {0} for subchannel {1} as this is not under a petiole policy", new Object[]{zzawjVar, this.zzb.zza});
            return;
        }
        zzbpb.zzh.logp(Level.FINE, "io.grpc.internal.PickFirstLeafLoadBalancer$HealthListener", "onSubchannelState", "Received health status {0} for subchannel {1}", new Object[]{zzawjVar, this.zzb.zza});
        this.zzb.zzd = zzawjVar;
        if (zzbpbVar.zzl.zzh() && this.zzb == zzbpbVar.zzk.get(zzbpbVar.zzl.zzc())) {
            zzbpbVar.zzt(this.zzb);
        }
    }
}
