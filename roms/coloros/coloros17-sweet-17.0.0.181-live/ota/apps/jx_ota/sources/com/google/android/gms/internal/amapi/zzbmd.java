package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbmd implements Runnable {
    final /* synthetic */ zzbme zza;

    public zzbmd(zzbme zzbmeVar) {
        Objects.requireNonNull(zzbmeVar);
        this.zza = zzbmeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbme zzbmeVar = this.zza;
        zzbmh zzbmhVar = zzbmeVar.zzc;
        zzbmhVar.zzs.remove(zzbmeVar.zza);
        if (zzbmhVar.zzw.zza() == zzawi.SHUTDOWN && zzbmhVar.zzs.isEmpty()) {
            zzbmh.zzE(zzbmhVar);
        }
    }
}
