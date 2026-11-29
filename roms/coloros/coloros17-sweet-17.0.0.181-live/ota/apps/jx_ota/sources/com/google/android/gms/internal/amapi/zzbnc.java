package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbnc implements Runnable {
    final /* synthetic */ zzbnd zza;

    public zzbnc(zzbnd zzbndVar) {
        Objects.requireNonNull(zzbndVar);
        this.zza = zzbndVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbnv.zzW(this.zza.zzb);
    }
}
