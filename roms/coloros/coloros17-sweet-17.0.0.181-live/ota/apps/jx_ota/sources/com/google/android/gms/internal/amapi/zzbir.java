package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbir implements Runnable {
    final /* synthetic */ zzbiz zza;

    public zzbir(zzbiz zzbizVar) {
        Objects.requireNonNull(zzbizVar);
        this.zza = zzbizVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzi.zzb();
    }
}
