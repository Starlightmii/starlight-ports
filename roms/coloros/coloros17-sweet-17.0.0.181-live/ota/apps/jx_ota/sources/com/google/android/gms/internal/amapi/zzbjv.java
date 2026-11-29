package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbjv implements Runnable {
    final /* synthetic */ zzbjy zza;

    public zzbjv(zzbjy zzbjyVar) {
        Objects.requireNonNull(zzbjyVar);
        this.zza = zzbjyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zza.zzg();
    }
}
