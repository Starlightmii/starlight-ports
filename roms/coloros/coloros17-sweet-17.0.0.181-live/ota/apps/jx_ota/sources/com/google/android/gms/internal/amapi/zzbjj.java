package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbjj implements Runnable {
    final /* synthetic */ zzbjz zza;

    public zzbjj(zzbjz zzbjzVar) {
        Objects.requireNonNull(zzbjzVar);
        this.zza = zzbjzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzd.zze();
    }
}
