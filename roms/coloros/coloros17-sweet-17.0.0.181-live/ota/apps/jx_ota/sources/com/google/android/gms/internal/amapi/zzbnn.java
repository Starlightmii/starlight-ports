package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbnn extends zzbiz {
    final zzawu zza;
    final zzazz zzb;
    final zzavm zzc;
    final /* synthetic */ zzbno zzd;
    private final long zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbnn(zzbno zzbnoVar, zzawu zzawuVar, zzazz zzazzVar, zzavm zzavmVar) {
        super(zzbnv.zzN(zzbnoVar.zza, zzavmVar), zzbnoVar.zza.zzq, zzavmVar.zzi());
        Objects.requireNonNull(zzbnoVar);
        this.zzd = zzbnoVar;
        this.zza = zzawuVar;
        this.zzb = zzazzVar;
        this.zzc = zzavmVar;
        this.zze = System.nanoTime();
    }

    @Override // com.google.android.gms.internal.amapi.zzbiz
    public final void zzm() {
        zzbnm zzbnmVar = new zzbnm(this);
        zzbco zzbcoVar = this.zzd.zza.zzd;
        zzbcoVar.zzc(zzbnmVar);
        zzbcoVar.zzb();
    }

    public final void zzn() {
        zzawu zzawuVarZza = this.zza.zza();
        try {
            zzavr zzavrVarZzh = this.zzd.zzh(this.zzb, this.zzc.zze(zzavz.zza, Long.valueOf(System.nanoTime() - this.zze)));
            this.zza.zzh(zzawuVarZza);
            Runnable runnableZzi = zzi(zzavrVarZzh);
            if (runnableZzi != null) {
                zzbno zzbnoVar = this.zzd;
                zzbnv.zzN(zzbnoVar.zza, this.zzc).execute(new zzbnl(this, runnableZzi));
            } else {
                zzbno zzbnoVar2 = this.zzd;
                zzbnm zzbnmVar = new zzbnm(this);
                zzbco zzbcoVar = zzbnoVar2.zza.zzd;
                zzbcoVar.zzc(zzbnmVar);
                zzbcoVar.zzb();
            }
        } catch (Throwable th) {
            this.zza.zzh(zzawuVarZza);
            throw th;
        }
    }
}
