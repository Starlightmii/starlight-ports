package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbji implements Runnable {
    final /* synthetic */ int zza;
    final /* synthetic */ zzbjz zzb;

    public zzbji(zzbjz zzbjzVar, int i9) {
        this.zza = i9;
        Objects.requireNonNull(zzbjzVar);
        this.zzb = zzbjzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzd.zzf(this.zza);
    }
}
