package com.google.android.gms.internal.amapi;

import java.io.InputStream;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbht extends zzbij {
    final /* synthetic */ zzbtd zza;
    final /* synthetic */ zzbhw zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbht(zzbhw zzbhwVar, zzbvz zzbvzVar, zzbtd zzbtdVar) {
        super(zzbhwVar.zza.zzg);
        this.zza = zzbtdVar;
        Objects.requireNonNull(zzbhwVar);
        this.zzb = zzbhwVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzbij
    public final void zza() {
        int i9 = zzbwa.zza;
        zzbhw zzbhwVar = this.zzb;
        zzbhx zzbhxVar = zzbhwVar.zza;
        if (zzbhwVar.zzc != null) {
            zzblf.zzd(this.zza);
            return;
        }
        while (true) {
            try {
                InputStream inputStreamZzg = this.zza.zzg();
                if (inputStreamZzg == null) {
                    return;
                }
                try {
                    zzbhwVar.zzb.zzc(zzbhxVar.zzc.zzf(inputStreamZzg));
                    inputStreamZzg.close();
                } catch (Throwable th) {
                    zzblf.zze(inputStreamZzg);
                    throw th;
                }
            } catch (Throwable th2) {
                zzblf.zzd(this.zza);
                zzbhw.zzc(this.zzb, zzbcf.zzb.zzg(th2).zzh("Failed to read message."));
                return;
            }
        }
    }
}
