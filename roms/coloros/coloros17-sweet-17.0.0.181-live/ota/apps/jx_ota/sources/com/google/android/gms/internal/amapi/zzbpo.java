package com.google.android.gms.internal.amapi;

import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
final class zzbpo implements Runnable {
    final /* synthetic */ zzbpr zza;

    public /* synthetic */ zzbpo(zzbpr zzbprVar, zzbpq zzbpqVar) {
        Objects.requireNonNull(zzbprVar);
        this.zza = zzbprVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbpr zzbprVar = this.zza;
        zzbpq zzbpqVar = null;
        if (!zzbprVar.zzf) {
            zzbprVar.zzg = null;
            return;
        }
        long jZzk = zzbprVar.zzk();
        if (zzbprVar.zze - jZzk > 0) {
            zzbprVar.zzg = zzbprVar.zza.schedule(new zzbpp(zzbprVar, zzbpqVar), zzbprVar.zze - jZzk, TimeUnit.NANOSECONDS);
            return;
        }
        zzbprVar.zzf = false;
        zzbprVar.zzg = null;
        zzbprVar.zzc.run();
    }
}
