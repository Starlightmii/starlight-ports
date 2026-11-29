package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbnl implements Runnable {
    final /* synthetic */ Runnable zza;
    final /* synthetic */ zzbnn zzb;

    public zzbnl(zzbnn zzbnnVar, Runnable runnable) {
        this.zza = runnable;
        Objects.requireNonNull(zzbnnVar);
        this.zzb = zzbnnVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.run();
        zzbnn zzbnnVar = this.zzb;
        zzbnm zzbnmVar = new zzbnm(zzbnnVar);
        zzbco zzbcoVar = zzbnnVar.zzd.zza.zzd;
        zzbcoVar.zzc(zzbnmVar);
        zzbcoVar.zzb();
    }
}
