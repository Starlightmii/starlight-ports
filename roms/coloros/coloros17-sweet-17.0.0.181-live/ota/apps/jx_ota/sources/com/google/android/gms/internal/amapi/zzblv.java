package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzblv implements Runnable {
    final /* synthetic */ zzbig zza;
    final /* synthetic */ boolean zzb;
    final /* synthetic */ zzbmh zzc;

    public zzblv(zzbmh zzbmhVar, zzbig zzbigVar, boolean z10) {
        this.zza = zzbigVar;
        this.zzb = z10;
        Objects.requireNonNull(zzbmhVar);
        this.zzc = zzbmhVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzc.zzt.zzc(this.zza, this.zzb);
    }
}
