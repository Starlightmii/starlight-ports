package com.google.android.gms.internal.amapi;

import com.google.common.util.concurrent.v;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbet implements v {
    final /* synthetic */ zzbbj zza;
    final /* synthetic */ zzbgp zzb;
    final /* synthetic */ zzazu zzc;
    final /* synthetic */ zzbbk zzd;

    public zzbet(zzbeu zzbeuVar, zzbbj zzbbjVar, zzbgp zzbgpVar, zzazu zzazuVar, zzbbk zzbbkVar) {
        this.zza = zzbbjVar;
        this.zzb = zzbgpVar;
        this.zzc = zzazuVar;
        this.zzd = zzbbkVar;
        Objects.requireNonNull(zzbeuVar);
    }

    @Override // com.google.common.util.concurrent.v
    public final void onFailure(Throwable th) {
        this.zza.zzc(zzbcf.zzi.zzg(th).zzh("Authorization future failed"), new zzazu());
    }

    @Override // com.google.common.util.concurrent.v
    public final /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        zzbcf zzbcfVar = (zzbcf) obj;
        if (zzbcfVar.zzm()) {
            this.zzb.zzf(this.zza, this.zzc, this.zzd);
        } else {
            this.zza.zzc(zzbcfVar, new zzazu());
        }
    }
}
