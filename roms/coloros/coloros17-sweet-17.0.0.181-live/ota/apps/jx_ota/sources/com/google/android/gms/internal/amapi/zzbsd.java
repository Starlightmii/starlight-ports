package com.google.android.gms.internal.amapi;

import com.google.common.util.concurrent.q0;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class zzbsd extends zzbij {
    final /* synthetic */ zzawm zza;
    final /* synthetic */ zzbwb zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzbsn zzd;
    final /* synthetic */ zzbrx zze;
    final /* synthetic */ q0 zzf;
    final /* synthetic */ zzbtb zzg;
    final /* synthetic */ zzazu zzh;
    final /* synthetic */ zzbsg zzi;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbsd(zzbsg zzbsgVar, zzawm zzawmVar, zzbwb zzbwbVar, zzbvz zzbvzVar, String str, zzbsn zzbsnVar, zzbrx zzbrxVar, q0 q0Var, zzbtb zzbtbVar, zzazu zzazuVar, Executor executor) {
        super(zzawmVar);
        this.zza = zzawmVar;
        this.zzb = zzbwbVar;
        this.zzc = str;
        this.zzd = zzbsnVar;
        this.zze = zzbrxVar;
        this.zzf = q0Var;
        this.zzg = zzbtbVar;
        this.zzh = zzazuVar;
        Objects.requireNonNull(zzbsgVar);
        this.zzi = zzbsgVar;
    }

    private final void zzb() {
        try {
            zzbsg zzbsgVar = this.zzi;
            zzbsi zzbsiVar = zzbsgVar.zza;
            zzaxk zzaxkVar = zzbsiVar.zzg;
            String str = this.zzc;
            zzbbn zzbbnVarZza = zzaxkVar.zza(str, null);
            if (zzbbnVarZza == null) {
                zzbbnVarZza = zzbsiVar.zzh.zza(str, this.zzd.zzd());
            }
            if (zzbbnVarZza == null) {
                zzbcf zzbcfVarZzh = zzbcf.zzh.zzh("Method not found: " + str);
                this.zze.zzh(zzbsi.zzc);
                this.zzd.zzi(zzbcfVarZzh, new zzazu());
                this.zza.zzj(null);
                this.zzf.cancel(false);
                return;
            }
            zzbsn zzbsnVar = this.zzd;
            this.zzg.zzo(new zzbrr(zzbbnVarZza.zza(), zzbsnVar.zza(), zzbsnVar.zzd()));
            zzbbk zzbbkVarZzb = zzbbnVarZza.zzb();
            for (zzbbl zzbblVar : zzbsiVar.zzj) {
                zzbbkVarZzb = zzayh.zza(zzbblVar, zzbbkVarZzb);
            }
            zzbbn zzbbnVarZzd = zzbbnVarZza.zzd(zzbbkVarZzb);
            this.zzf.set(new zzbsf(zzbsgVar, new zzbrq(zzbsnVar, zzbbnVarZzd.zza(), this.zzh, this.zza, zzbsiVar.zzv, zzbsiVar.zzw, zzbsiVar.zzy, this.zzb), zzbbnVarZzd.zzb()));
        } catch (Throwable th) {
            this.zze.zzh(zzbsi.zzc);
            this.zzd.zzi(zzbcf.zzf(th), new zzazu());
            this.zza.zzj(null);
            this.zzf.cancel(false);
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzbij
    public final void zza() {
        int i9 = zzbwa.zza;
        zzb();
    }
}
