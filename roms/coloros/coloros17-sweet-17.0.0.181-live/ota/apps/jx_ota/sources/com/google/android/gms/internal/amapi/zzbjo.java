package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbjo implements Runnable {
    final /* synthetic */ zzawz zza;
    final /* synthetic */ zzbjz zzb;

    public zzbjo(zzbjz zzbjzVar, zzawz zzawzVar) {
        this.zza = zzawzVar;
        Objects.requireNonNull(zzbjzVar);
        this.zzb = zzbjzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzd.zzh(this.zza);
    }
}
