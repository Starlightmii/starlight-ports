package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbpt implements Runnable {
    final /* synthetic */ zzbpu zza;

    public zzbpt(zzbpu zzbpuVar) {
        Objects.requireNonNull(zzbpuVar);
        this.zza = zzbpuVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbrb zzbrbVar = this.zza.zzg;
        zzbrbVar.zzE = true;
        zzbrbVar.zzz.zzd(zzbrbVar.zzx.zza, zzbrbVar.zzx.zzb, zzbrbVar.zzx.zzc);
    }
}
