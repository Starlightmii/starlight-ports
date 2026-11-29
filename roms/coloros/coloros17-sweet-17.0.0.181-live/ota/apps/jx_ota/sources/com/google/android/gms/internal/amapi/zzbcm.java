package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: classes.dex */
public final class zzbcm {
    private final zzbcl zza;
    private final ScheduledFuture zzb;

    public /* synthetic */ zzbcm(zzbcl zzbclVar, ScheduledFuture scheduledFuture, zzbcn zzbcnVar) {
        y.l(zzbclVar, "runnable");
        this.zza = zzbclVar;
        y.l(scheduledFuture, "future");
        this.zzb = scheduledFuture;
    }

    public final void zza() {
        this.zza.zzb = true;
        this.zzb.cancel(false);
    }

    public final boolean zzb() {
        zzbcl zzbclVar = this.zza;
        return (zzbclVar.zzc || zzbclVar.zzb) ? false : true;
    }
}
