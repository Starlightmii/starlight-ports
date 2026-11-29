package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbjl implements Runnable {
    final /* synthetic */ zzaxc zza;
    final /* synthetic */ zzbjz zzb;

    public zzbjl(zzbjz zzbjzVar, zzaxc zzaxcVar) {
        this.zza = zzaxcVar;
        Objects.requireNonNull(zzbjzVar);
        this.zzb = zzbjzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzd.zzi(this.zza);
    }
}
