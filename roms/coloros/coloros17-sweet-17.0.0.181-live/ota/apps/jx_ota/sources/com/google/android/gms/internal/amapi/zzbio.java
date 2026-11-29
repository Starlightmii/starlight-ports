package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbio implements Runnable {
    final /* synthetic */ zzbcf zza;
    final /* synthetic */ zzbiz zzb;

    public zzbio(zzbiz zzbizVar, zzbcf zzbcfVar) {
        this.zza = zzbcfVar;
        Objects.requireNonNull(zzbizVar);
        this.zzb = zzbizVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbcf zzbcfVar = this.zza;
        this.zzb.zzi.zza(zzbcfVar.zzj(), zzbcfVar.zzk());
    }
}
