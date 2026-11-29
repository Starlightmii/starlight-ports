package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzk implements zzo {
    final /* synthetic */ zzn zza;

    public zzk(zzn zznVar) {
        Objects.requireNonNull(zznVar);
        this.zza = zznVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzo
    public final void zza(zzz zzzVar) {
        this.zza.zzl.zza(zzzVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzo
    public final void zzb(zzy zzyVar) {
        zzn zznVar = this.zza;
        zznVar.zzg.set(false);
        int i9 = zznVar.zzi.get();
        int i10 = zznVar.zzn.zze;
        if (i9 < 3) {
            zzn.zzo(zznVar);
        } else {
            zznVar.zzf.set(true);
            zznVar.zzl.zzb(zzyVar);
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzo
    public final void zzc(float f3) {
        this.zza.zzl.zzc(f3);
    }

    @Override // com.google.android.gms.internal.amapi.zzo
    public final void zzd(zzz zzzVar) {
        this.zza.zzl.zzd(zzzVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzo
    public final void zze(zzy zzyVar) {
        zzn zznVar = this.zza;
        zznVar.zzg.set(false);
        int i9 = zznVar.zzi.get();
        int i10 = zznVar.zzn.zze;
        if (i9 < 3 && zzyVar != zzy.PLAY_STORE_SELF_UPDATE_TIMEOUT) {
            zzn.zzo(zznVar);
        } else {
            zznVar.zzf.set(true);
            zznVar.zzl.zze(zzyVar);
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzo
    public final void zzf(zzy zzyVar, Throwable th) {
        zzn zznVar = this.zza;
        zznVar.zzg.set(false);
        int i9 = zznVar.zzi.get();
        int i10 = zznVar.zzn.zze;
        if (i9 < 3) {
            zzn.zzo(zznVar);
        } else {
            zznVar.zzf.set(true);
            zznVar.zzl.zzf(zzyVar, th);
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzo
    public final void zzg() {
        zzn zznVar = this.zza;
        zznVar.zzg.set(false);
        if (!zznVar.zzn.zza || zznVar.zzd.zza() >= 83600000 || zznVar.zzj.get() > 0) {
            zznVar.zzf.set(true);
            zznVar.zzl.zzg();
        } else {
            zznVar.zzk.zzd(zzz.PLAY_STORE_SELF_UPDATE_INTERMEDIATE_JUMP);
            zzn.zzn(zznVar);
        }
    }
}
