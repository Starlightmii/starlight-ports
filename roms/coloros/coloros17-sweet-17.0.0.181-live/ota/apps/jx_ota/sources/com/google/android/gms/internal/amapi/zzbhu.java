package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbhu extends zzbij {
    final /* synthetic */ zzbcf zza;
    final /* synthetic */ zzazu zzb;
    final /* synthetic */ zzbhw zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbhu(zzbhw zzbhwVar, zzbvz zzbvzVar, zzbcf zzbcfVar, zzazu zzazuVar) {
        super(zzbhwVar.zza.zzg);
        this.zza = zzbcfVar;
        this.zzb = zzazuVar;
        Objects.requireNonNull(zzbhwVar);
        this.zzc = zzbhwVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzbij
    public final void zza() {
        int i9 = zzbwa.zza;
        zzbhw zzbhwVar = this.zzc;
        zzbhx zzbhxVar = zzbhwVar.zza;
        zzbhxVar.zzh.zze();
        zzbcf zzbcfVar = this.zza;
        zzazu zzazuVar = this.zzb;
        if (zzbhwVar.zzc != null) {
            zzbcfVar = zzbhwVar.zzc;
            zzazuVar = new zzazu();
        }
        try {
            zzbhx.zzr(zzbhxVar, zzbhwVar.zzb, zzbcfVar, zzazuVar);
        } finally {
            this.zzc.zza.zzf.zza(zzbcfVar.zzm());
        }
    }
}
