package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbjd implements Runnable {
    final /* synthetic */ zzbcf zza;
    final /* synthetic */ zzbjh zzb;

    public zzbjd(zzbjh zzbjhVar, zzbcf zzbcfVar) {
        this.zza = zzbcfVar;
        Objects.requireNonNull(zzbjhVar);
        this.zzb = zzbjhVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzh.zzf(this.zza, zzbta.SUBCHANNEL_SHUTDOWN);
    }
}
