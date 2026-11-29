package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbjx implements Runnable {
    final /* synthetic */ zzbcf zza;
    final /* synthetic */ zzbhz zzb;
    final /* synthetic */ zzazu zzc;
    final /* synthetic */ zzbjy zzd;

    public zzbjx(zzbjy zzbjyVar, zzbcf zzbcfVar, zzbhz zzbhzVar, zzazu zzazuVar) {
        this.zza = zzbcfVar;
        this.zzb = zzbhzVar;
        this.zzc = zzazuVar;
        Objects.requireNonNull(zzbjyVar);
        this.zzd = zzbjyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzd.zza.zzd(this.zza, this.zzb, this.zzc);
    }
}
