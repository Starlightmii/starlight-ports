package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbpp implements Runnable {
    final /* synthetic */ zzbpr zza;

    public /* synthetic */ zzbpp(zzbpr zzbprVar, zzbpq zzbpqVar) {
        Objects.requireNonNull(zzbprVar);
        this.zza = zzbprVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbpr zzbprVar = this.zza;
        zzbco zzbcoVar = (zzbco) zzbprVar.zzb;
        zzbcoVar.zzc(new zzbpo(zzbprVar, null));
        zzbcoVar.zzb();
    }
}
