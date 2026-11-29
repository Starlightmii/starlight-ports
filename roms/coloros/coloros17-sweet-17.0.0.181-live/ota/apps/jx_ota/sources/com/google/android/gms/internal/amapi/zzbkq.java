package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbkq extends zzazb {
    final /* synthetic */ zzbkr zzf;
    private final zzayr zzg;

    public zzbkq(zzbkr zzbkrVar, zzayr zzayrVar) {
        Objects.requireNonNull(zzbkrVar);
        this.zzf = zzbkrVar;
        Objects.requireNonNull(zzayrVar, "helper");
        this.zzg = zzayrVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzazb
    public final zzbcf zza(zzayw zzaywVar) {
        zzbkr zzbkrVar = this.zzf;
        this.zzg.zze(zzbkrVar.zza, zzbkrVar.zzb);
        return zzbkrVar.zzc;
    }

    @Override // com.google.android.gms.internal.amapi.zzazb
    public final void zzb(zzbcf zzbcfVar) {
        zzbkr zzbkrVar = this.zzf;
        this.zzg.zze(zzbkrVar.zza, zzbkrVar.zzb);
    }

    @Override // com.google.android.gms.internal.amapi.zzazb
    public final void zzd() {
    }
}
