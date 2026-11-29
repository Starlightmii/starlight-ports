package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzblu implements Runnable {
    final /* synthetic */ zzbmh zza;

    public zzblu(zzbmh zzbmhVar) {
        Objects.requireNonNull(zzbmhVar);
        this.zza = zzbmhVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbmh zzbmhVar = this.zza;
        zzbmhVar.zzi.zza(2, "Terminated");
        zzbnv zzbnvVar = ((zzbnq) zzbmhVar.zzc).zzb.zzj;
        zzbnvVar.zzG.remove(zzbmhVar);
        zzbnvVar.zzT.zzl(zzbmhVar);
        zzbnv.zzV(zzbnvVar);
    }
}
