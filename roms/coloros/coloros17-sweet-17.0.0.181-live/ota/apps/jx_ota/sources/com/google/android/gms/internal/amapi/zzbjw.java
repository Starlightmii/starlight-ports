package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbjw implements Runnable {
    final /* synthetic */ zzazu zza;
    final /* synthetic */ zzbjy zzb;

    public zzbjw(zzbjy zzbjyVar, zzazu zzazuVar) {
        this.zza = zzazuVar;
        Objects.requireNonNull(zzbjyVar);
        this.zzb = zzbjyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zza.zze(this.zza);
    }
}
