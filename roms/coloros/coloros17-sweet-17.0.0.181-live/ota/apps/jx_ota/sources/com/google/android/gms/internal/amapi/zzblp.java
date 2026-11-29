package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzblp implements Runnable {
    final /* synthetic */ zzbmh zza;

    public zzblp(zzbmh zzbmhVar) {
        Objects.requireNonNull(zzbmhVar);
        this.zza = zzbmhVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbmh zzbmhVar = this.zza;
        zzbmhVar.zzp = null;
        zzbmhVar.zzi.zza(2, "CONNECTING after backoff");
        zzbmh.zzD(zzbmhVar, zzawi.CONNECTING);
        zzbmh.zzH(zzbmhVar);
    }
}
