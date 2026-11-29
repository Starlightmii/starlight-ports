package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbhs extends zzbij {
    final /* synthetic */ zzazu zza;
    final /* synthetic */ zzbhw zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbhs(zzbhw zzbhwVar, zzbvz zzbvzVar, zzazu zzazuVar) {
        super(zzbhwVar.zza.zzg);
        this.zza = zzazuVar;
        Objects.requireNonNull(zzbhwVar);
        this.zzb = zzbhwVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzbij
    public final void zza() {
        int i9 = zzbwa.zza;
        zzbhw zzbhwVar = this.zzb;
        if (zzbhwVar.zzc == null) {
            try {
                zzbhwVar.zzb.zzb(this.zza);
            } catch (Throwable th) {
                zzbhw.zzc(this.zzb, zzbcf.zzb.zzg(th).zzh("Failed to read headers"));
            }
        }
    }
}
