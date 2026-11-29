package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbiw implements Runnable {
    final /* synthetic */ zzbcf zza;
    final /* synthetic */ zzazu zzb;
    final /* synthetic */ zzbiy zzc;

    public zzbiw(zzbiy zzbiyVar, zzbcf zzbcfVar, zzazu zzazuVar) {
        this.zza = zzbcfVar;
        this.zzb = zzazuVar;
        Objects.requireNonNull(zzbiyVar);
        this.zzc = zzbiyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzc.zza.zza(this.zza, this.zzb);
    }
}
