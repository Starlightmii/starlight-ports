package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbjp implements Runnable {
    final /* synthetic */ zzbjz zza;

    public zzbjp(zzbjz zzbjzVar) {
        Objects.requireNonNull(zzbjzVar);
        this.zza = zzbjzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzp();
    }
}
