package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbiu implements Runnable {
    final /* synthetic */ zzazu zza;
    final /* synthetic */ zzbiy zzb;

    public zzbiu(zzbiy zzbiyVar, zzazu zzazuVar) {
        this.zza = zzazuVar;
        Objects.requireNonNull(zzbiyVar);
        this.zzb = zzbiyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zza.zzb(this.zza);
    }
}
