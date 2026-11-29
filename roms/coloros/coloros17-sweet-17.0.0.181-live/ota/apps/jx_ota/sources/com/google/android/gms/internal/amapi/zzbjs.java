package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbjs implements Runnable {
    final /* synthetic */ zzbcf zza;
    final /* synthetic */ zzbjz zzb;

    public zzbjs(zzbjz zzbjzVar, zzbcf zzbcfVar) {
        this.zza = zzbcfVar;
        Objects.requireNonNull(zzbjzVar);
        this.zzb = zzbjzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzd.zzb(this.zza);
    }
}
