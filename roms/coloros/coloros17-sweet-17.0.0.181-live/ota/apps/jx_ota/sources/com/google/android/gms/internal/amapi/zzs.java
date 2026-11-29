package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzs implements Runnable {
    final /* synthetic */ zzv zza;
    final /* synthetic */ zzl zzb;

    public zzs(zzv zzvVar, zzl zzlVar) {
        this.zzb = zzlVar;
        Objects.requireNonNull(zzvVar);
        this.zza = zzvVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzv zzvVar = this.zza;
        if (zzvVar.zzl) {
            return;
        }
        zzl zzlVar = this.zzb;
        zzlVar.zza.zzk.zzc((zzv.zza(zzvVar) * 0.2f) + 0.05f);
        zzvVar.zzg.postDelayed(this, 1000L);
    }
}
