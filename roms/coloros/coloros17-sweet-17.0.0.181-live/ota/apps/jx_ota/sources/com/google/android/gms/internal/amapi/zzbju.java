package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbju implements Runnable {
    final /* synthetic */ zzbtd zza;
    final /* synthetic */ zzbjy zzb;

    public zzbju(zzbjy zzbjyVar, zzbtd zzbtdVar) {
        this.zza = zzbtdVar;
        Objects.requireNonNull(zzbjyVar);
        this.zzb = zzbjyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zza.zzf(this.zza);
    }
}
