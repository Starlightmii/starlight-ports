package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbqh implements Runnable {
    final /* synthetic */ zzbcf zza;
    final /* synthetic */ zzbhz zzb;
    final /* synthetic */ zzazu zzc;
    final /* synthetic */ zzbrb zzd;

    public zzbqh(zzbrb zzbrbVar, zzbcf zzbcfVar, zzbhz zzbhzVar, zzazu zzazuVar) {
        this.zza = zzbcfVar;
        this.zzb = zzbhzVar;
        this.zzc = zzazuVar;
        Objects.requireNonNull(zzbrbVar);
        this.zzd = zzbrbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbrb zzbrbVar = this.zzd;
        zzbrbVar.zzE = true;
        zzbrbVar.zzz.zzd(this.zza, this.zzb, this.zzc);
    }
}
