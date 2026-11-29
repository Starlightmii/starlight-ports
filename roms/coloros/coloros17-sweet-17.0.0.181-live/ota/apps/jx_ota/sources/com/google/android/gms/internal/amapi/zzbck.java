package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbck implements Runnable {
    final /* synthetic */ zzbcl zza;
    final /* synthetic */ Runnable zzb;
    final /* synthetic */ zzbco zzc;

    public zzbck(zzbco zzbcoVar, zzbcl zzbclVar, Runnable runnable) {
        this.zza = zzbclVar;
        this.zzb = runnable;
        Objects.requireNonNull(zzbcoVar);
        this.zzc = zzbcoVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbco zzbcoVar = this.zzc;
        zzbcoVar.zzc(this.zza);
        zzbcoVar.zzb();
    }

    public final String toString() {
        return String.valueOf(this.zzb.toString()).concat("(scheduled in SynchronizationContext)");
    }
}
