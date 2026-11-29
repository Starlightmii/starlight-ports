package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzm implements zzo {
    final /* synthetic */ zzn zza;

    public zzm(zzn zznVar) {
        Objects.requireNonNull(zznVar);
        this.zza = zznVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzo
    public final void zza(zzz zzzVar) {
        this.zza.zzk.zza(zzzVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzo
    public final void zzb(zzy zzyVar) {
        this.zza.zzk.zzb(zzyVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzo
    public final void zzc(float f3) {
        this.zza.zzk.zzc(f3);
    }

    @Override // com.google.android.gms.internal.amapi.zzo
    public final void zzd(zzz zzzVar) {
        this.zza.zzk.zzd(zzzVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzo
    public final void zze(zzy zzyVar) {
        this.zza.zzk.zze(zzyVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzo
    public final void zzf(zzy zzyVar, Throwable th) {
        this.zza.zzk.zzf(zzyVar, th);
    }

    @Override // com.google.android.gms.internal.amapi.zzo
    public final void zzg() {
        zzn zznVar = this.zza;
        zznVar.zzk.zza(zzz.PLAY_STORE_PIN_INSTALL);
        zznVar.zzg.set(false);
        if (zznVar.zzn.zza) {
            zznVar.zzr();
        } else {
            zznVar.zzk.zzg();
        }
    }
}
