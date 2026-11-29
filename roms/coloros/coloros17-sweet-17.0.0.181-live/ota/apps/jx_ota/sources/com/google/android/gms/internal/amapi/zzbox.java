package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
final class zzbox extends zzayy {
    final /* synthetic */ zzbpb zza;
    private final zzbpb zzb;
    private final AtomicBoolean zzc;

    public zzbox(zzbpb zzbpbVar, zzbpb zzbpbVar2) {
        Objects.requireNonNull(zzbpbVar);
        this.zza = zzbpbVar;
        this.zzc = new AtomicBoolean(false);
        y.l(zzbpbVar2, "pickFirstLeafLoadBalancer");
        this.zzb = zzbpbVar2;
    }

    @Override // com.google.android.gms.internal.amapi.zzayy
    public final zzayt zza(zzayu zzayuVar) {
        if (this.zzc.compareAndSet(false, true)) {
            zzbco zzbcoVarZzb = this.zza.zzj.zzb();
            final zzbpb zzbpbVar = this.zzb;
            Objects.requireNonNull(zzbpbVar);
            zzbcoVarZzb.zzc(new Runnable() { // from class: com.google.android.gms.internal.amapi.zzbow
                @Override // java.lang.Runnable
                public final void run() {
                    zzbpbVar.zzc();
                }
            });
            zzbcoVarZzb.zzb();
        }
        return zzayt.zzc();
    }
}
