package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbhv extends zzbij {
    final /* synthetic */ zzbhw zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbhv(zzbhw zzbhwVar, zzbvz zzbvzVar) {
        super(zzbhwVar.zza.zzg);
        Objects.requireNonNull(zzbhwVar);
        this.zza = zzbhwVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzbij
    public final void zza() {
        int i9 = zzbwa.zza;
        zzbhw zzbhwVar = this.zza;
        if (zzbhwVar.zzc == null) {
            try {
                zzbhwVar.zzb.zzd();
            } catch (Throwable th) {
                zzbhw.zzc(this.zza, zzbcf.zzb.zzg(th).zzh("Failed to call onReady."));
            }
        }
    }
}
