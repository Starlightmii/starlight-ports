package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzblq implements Runnable {
    final /* synthetic */ zzbmh zza;

    public zzblq(zzbmh zzbmhVar) {
        Objects.requireNonNull(zzbmhVar);
        this.zza = zzbmhVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbmh zzbmhVar = this.zza;
        if (zzbmhVar.zzw.zza() == zzawi.IDLE) {
            zzbmhVar.zzi.zza(2, "CONNECTING as requested");
            zzbmh.zzD(zzbmhVar, zzawi.CONNECTING);
            zzbmh.zzH(zzbmhVar);
        }
    }
}
