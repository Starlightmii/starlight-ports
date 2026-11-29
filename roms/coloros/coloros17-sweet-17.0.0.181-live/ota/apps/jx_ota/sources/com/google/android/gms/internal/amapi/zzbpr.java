package com.google.android.gms.internal.amapi;

import com.google.common.base.d0;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
final class zzbpr {
    private final ScheduledExecutorService zza;
    private final Executor zzb;
    private final Runnable zzc;
    private final d0 zzd;
    private long zze;
    private boolean zzf;
    private ScheduledFuture zzg;

    public zzbpr(Runnable runnable, Executor executor, ScheduledExecutorService scheduledExecutorService, d0 d0Var) {
        this.zzc = runnable;
        this.zzb = executor;
        this.zza = scheduledExecutorService;
        this.zzd = d0Var;
        d0Var.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long zzk() {
        return this.zzd.a(TimeUnit.NANOSECONDS);
    }

    public final void zzh(boolean z10) {
        ScheduledFuture scheduledFuture;
        this.zzf = false;
        if (!z10 || (scheduledFuture = this.zzg) == null) {
            return;
        }
        scheduledFuture.cancel(false);
        this.zzg = null;
    }

    public final void zzi(long j2, TimeUnit timeUnit) {
        long nanos = timeUnit.toNanos(j2);
        long jZzk = zzk() + nanos;
        this.zzf = true;
        if (jZzk - this.zze < 0 || this.zzg == null) {
            ScheduledFuture scheduledFuture = this.zzg;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            this.zzg = this.zza.schedule(new zzbpp(this, null), nanos, TimeUnit.NANOSECONDS);
        }
        this.zze = jZzk;
    }
}
