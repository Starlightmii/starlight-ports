package com.google.android.gms.internal.amapi;

import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
final class zzbqm implements Runnable {
    final /* synthetic */ zzbqz zza;
    final /* synthetic */ zzbqn zzb;

    public zzbqm(zzbqn zzbqnVar, zzbqz zzbqzVar) {
        this.zza = zzbqzVar;
        Objects.requireNonNull(zzbqnVar);
        this.zzb = zzbqnVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbql zzbqlVar;
        boolean z10;
        zzbqn zzbqnVar = this.zzb;
        zzbrb zzbrbVar = zzbqnVar.zzb;
        synchronized (zzbrbVar.zzn) {
            try {
                zzbqlVar = null;
                if (zzbqnVar.zza.zzc) {
                    z10 = true;
                } else {
                    zzbrbVar.zzt = zzbrbVar.zzt.zza(this.zza);
                    if (zzbrbVar.zzak(zzbrbVar.zzt) && (zzbrbVar.zzr == null || zzbrbVar.zzr.zza())) {
                        zzbqlVar = new zzbql(zzbrbVar.zzn);
                        zzbrbVar.zzB = zzbqlVar;
                    } else {
                        zzbrbVar.zzt = zzbrbVar.zzt.zzb();
                        zzbrbVar.zzB = null;
                    }
                    z10 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            zzbqz zzbqzVar = this.zza;
            zzbqzVar.zza.zzl(new zzbqy(this.zzb.zzb, zzbqzVar));
            zzbqzVar.zza.zzb(zzbcf.zzb.zzh("Unneeded hedging"));
            return;
        }
        if (zzbqlVar != null) {
            zzbrb zzbrbVar2 = this.zzb.zzb;
            zzbqlVar.zzb(zzbrbVar2.zzi.schedule(new zzbqn(zzbrbVar2, zzbqlVar), zzbrbVar2.zzl.zzb, TimeUnit.NANOSECONDS));
        }
        this.zzb.zzb.zzah(this.zza);
    }
}
