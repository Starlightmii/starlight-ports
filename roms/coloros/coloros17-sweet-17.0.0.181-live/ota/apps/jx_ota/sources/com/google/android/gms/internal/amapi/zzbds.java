package com.google.android.gms.internal.amapi;

import com.google.common.base.y;

/* JADX INFO: loaded from: classes.dex */
final class zzbds implements zzbsm {
    private final zzbsm zza;
    private final Runnable zzb;
    private boolean zzc = false;
    private int zzd = 0;

    public zzbds(zzbsm zzbsmVar, Runnable runnable) {
        this.zza = zzbsmVar;
        this.zzb = runnable;
    }

    public static /* bridge */ /* synthetic */ void zzb(zzbds zzbdsVar) {
        Runnable runnableZzd;
        synchronized (zzbdsVar) {
            zzbdsVar.zzd--;
            runnableZzd = zzbdsVar.zzd();
        }
        if (runnableZzd != null) {
            ((zzbeh) runnableZzd).zza.zzh();
        }
    }

    private final Runnable zzd() {
        if (this.zzc && this.zzd == 0) {
            return this.zzb;
        }
        return null;
    }

    @Override // com.google.android.gms.internal.amapi.zzbsm
    public final zzbsq zza(zzbsp zzbspVar) {
        synchronized (this) {
            y.p("Illegal transportCreated() after serverShutdown()", !this.zzc);
            this.zzd++;
        }
        return new zzbdr(this, this.zza.zza(zzbspVar));
    }

    @Override // com.google.android.gms.internal.amapi.zzbsm
    public final void zzc() {
        Runnable runnableZzd;
        this.zza.zzc();
        synchronized (this) {
            this.zzc = true;
            runnableZzd = zzd();
        }
        if (runnableZzd != null) {
            ((zzbeh) runnableZzd).zza.zzh();
        }
    }
}
