package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzblt implements Runnable {
    final /* synthetic */ zzbcf zza;
    final /* synthetic */ zzbmh zzb;

    public zzblt(zzbmh zzbmhVar, zzbcf zzbcfVar) {
        this.zza = zzbcfVar;
        Objects.requireNonNull(zzbmhVar);
        this.zzb = zzbmhVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbmh zzbmhVar = this.zzb;
        zzawi zzawiVarZza = zzbmhVar.zzw.zza();
        zzawi zzawiVar = zzawi.SHUTDOWN;
        if (zzawiVarZza == zzawiVar) {
            return;
        }
        zzbcf zzbcfVar = this.zza;
        zzbmhVar.zzx = zzbcfVar;
        zzboj zzbojVar = zzbmhVar.zzv;
        zzbig zzbigVar = zzbmhVar.zzu;
        zzbmhVar.zzv = null;
        zzbmhVar.zzu = null;
        zzbmh.zzD(zzbmhVar, zzawiVar);
        zzbmhVar.zzm.zzd();
        if (zzbmhVar.zzs.isEmpty()) {
            zzbmh.zzE(zzbmhVar);
        }
        zzbmh.zzC(zzbmhVar);
        if (zzbmhVar.zzq != null) {
            zzbmhVar.zzq.zza();
            zzbmhVar.zzr.zzr(zzbcfVar);
            zzbmhVar.zzq = null;
            zzbmhVar.zzr = null;
        }
        if (zzbojVar != null) {
            zzbojVar.zzr(zzbcfVar);
        }
        if (zzbigVar != null) {
            zzbigVar.zzr(zzbcfVar);
        }
    }
}
