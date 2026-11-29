package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbsb implements zzawn {
    final /* synthetic */ zzbsn zza;

    public zzbsb(zzbsc zzbscVar, zzbsn zzbsnVar) {
        this.zza = zzbsnVar;
        Objects.requireNonNull(zzbscVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzawn
    public final void zza(zzawu zzawuVar) {
        zzbcf zzbcfVarZza = zzawv.zza(zzawuVar);
        if (zzbcf.zzd.zzb().equals(zzbcfVarZza.zzb())) {
            this.zza.zzh(zzbcfVarZza);
        }
    }
}
