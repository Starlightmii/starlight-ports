package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbjk implements Runnable {
    final /* synthetic */ zzawe zza;
    final /* synthetic */ zzbjz zzb;

    public zzbjk(zzbjz zzbjzVar, zzawe zzaweVar) {
        this.zza = zzaweVar;
        Objects.requireNonNull(zzbjzVar);
        this.zzb = zzbjzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzd.zzg(this.zza);
    }
}
