package com.google.android.gms.internal.amapi;

import java.util.concurrent.Executor;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
final class zzbmx extends zzaxh {
    private final zzaxx zza;
    private final zzavn zzb;
    private final Executor zzc;
    private final zzazz zzd;
    private final zzawu zze;
    private zzavm zzf;
    private zzavr zzg;

    public zzbmx(zzaxx zzaxxVar, zzavn zzavnVar, Executor executor, zzazz zzazzVar, zzavm zzavmVar) {
        this.zza = zzaxxVar;
        this.zzb = zzavnVar;
        this.zzd = zzazzVar;
        executor = zzavmVar.zzn() != null ? zzavmVar.zzn() : executor;
        this.zzc = executor;
        this.zzf = zzavmVar.zzb(executor);
        this.zze = zzawu.zzo();
    }

    @Override // com.google.android.gms.internal.amapi.zzbax, com.google.android.gms.internal.amapi.zzavr
    public final void zza(@Nullable String str, @Nullable Throwable th) {
        zzavr zzavrVar = this.zzg;
        if (zzavrVar != null) {
            zzavrVar.zza(str, th);
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzaxh, com.google.android.gms.internal.amapi.zzavr
    public final void zze(zzavq zzavqVar, zzazu zzazuVar) {
        zzavm zzavmVar = this.zzf;
        zzays zzaysVar = zzbnv.zzh;
        zzazz zzazzVar = this.zzd;
        zzaxv zzaxvVarZza = this.zza.zza(new zzbpj(zzazzVar, zzazuVar, zzavmVar, zzaysVar));
        zzbcf zzbcfVarZzb = zzaxvVarZza.zzb();
        if (!zzbcfVarZzb.zzm()) {
            this.zzc.execute(new zzbmw(this, zzavqVar, zzblf.zza(zzbcfVarZzb)));
            this.zzg = zzbnv.zzi;
        } else {
            zzboe zzboeVarZzb = ((zzboh) zzaxvVarZza.zzc()).zzb(zzazzVar);
            if (zzboeVarZzb != null) {
                this.zzf = this.zzf.zze(zzboe.zza, zzboeVarZzb);
            }
            zzavr zzavrVarZza = this.zzb.zza(zzazzVar, this.zzf);
            this.zzg = zzavrVarZza;
            zzavrVarZza.zze(zzavqVar, zzazuVar);
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzaxh, com.google.android.gms.internal.amapi.zzbax
    public final zzavr zzg() {
        return this.zzg;
    }
}
