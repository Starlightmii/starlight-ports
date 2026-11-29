package com.google.android.gms.internal.amapi;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
final class zzbhj implements zzbrd {
    private static final Logger zza = Logger.getLogger(zzbhj.class.getName());
    private final ScheduledExecutorService zzb;
    private final zzbco zzc;
    private zzbcm zzd;
    private zzbkm zze;

    public zzbhj(zzbkl zzbklVar, ScheduledExecutorService scheduledExecutorService, zzbco zzbcoVar) {
        this.zzb = scheduledExecutorService;
        this.zzc = zzbcoVar;
    }

    public static /* synthetic */ void zza(zzbhj zzbhjVar) {
        zzbcm zzbcmVar = zzbhjVar.zzd;
        if (zzbcmVar != null && zzbcmVar.zzb()) {
            zzbhjVar.zzd.zza();
        }
        zzbhjVar.zze = null;
    }

    @Override // com.google.android.gms.internal.amapi.zzbrd
    public final void zzb() {
        zzbco zzbcoVar = this.zzc;
        zzbcoVar.zzd();
        zzbcoVar.zzc(new Runnable() { // from class: com.google.android.gms.internal.amapi.zzbhi
            @Override // java.lang.Runnable
            public final void run() {
                zzbhj.zza(this.zza);
            }
        });
        zzbcoVar.zzb();
    }

    @Override // com.google.android.gms.internal.amapi.zzbrd
    public final void zzc(Runnable runnable) {
        zzbco zzbcoVar = this.zzc;
        zzbcoVar.zzd();
        if (this.zze == null) {
            this.zze = new zzbkm();
        }
        zzbcm zzbcmVar = this.zzd;
        if (zzbcmVar == null || !zzbcmVar.zzb()) {
            long jZza = this.zze.zza();
            this.zzd = zzbcoVar.zza(runnable, jZza, TimeUnit.NANOSECONDS, this.zzb);
            zza.logp(Level.FINE, "io.grpc.internal.BackoffPolicyRetryScheduler", "schedule", "Scheduling DNS resolution backoff for {0}ns", Long.valueOf(jZza));
        }
    }
}
