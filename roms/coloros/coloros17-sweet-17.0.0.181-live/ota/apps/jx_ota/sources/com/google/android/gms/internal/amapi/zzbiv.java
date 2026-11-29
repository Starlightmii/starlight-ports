package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbiv implements Runnable {
    final /* synthetic */ Object zza;
    final /* synthetic */ zzbiy zzb;

    public zzbiv(zzbiy zzbiyVar, Object obj) {
        this.zza = obj;
        Objects.requireNonNull(zzbiyVar);
        this.zzb = zzbiyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zza.zzc(this.zza);
    }
}
