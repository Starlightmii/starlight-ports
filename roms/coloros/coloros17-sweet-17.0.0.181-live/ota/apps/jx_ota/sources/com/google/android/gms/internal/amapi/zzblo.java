package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzblo extends zzblh {
    final /* synthetic */ zzbmh zza;

    public zzblo(zzbmh zzbmhVar) {
        Objects.requireNonNull(zzbmhVar);
        this.zza = zzbmhVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzblh
    public final void zza() {
        zzbmh zzbmhVar = this.zza;
        ((zzbnq) zzbmhVar.zzc).zzb.zzj.zze.zzc(zzbmhVar, true);
    }

    @Override // com.google.android.gms.internal.amapi.zzblh
    public final void zzb() {
        zzbmh zzbmhVar = this.zza;
        ((zzbnq) zzbmhVar.zzc).zzb.zzj.zze.zzc(zzbmhVar, false);
    }
}
