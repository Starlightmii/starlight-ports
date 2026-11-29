package com.google.android.gms.internal.amapi;

import com.google.common.util.concurrent.w;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
final class zzbhr implements Runnable, zzawn {
    final /* synthetic */ zzbhx zza;
    private final boolean zzb;
    private final boolean zzc;
    private final long zzd;
    private volatile ScheduledFuture zze;
    private volatile boolean zzf;

    public zzbhr(zzbhx zzbhxVar, zzawz zzawzVar, boolean z10) {
        Objects.requireNonNull(zzbhxVar);
        this.zza = zzbhxVar;
        this.zzb = z10;
        if (zzawzVar == null) {
            this.zzc = false;
            this.zzd = 0L;
        } else {
            this.zzc = true;
            this.zzd = zzawzVar.zzb(TimeUnit.NANOSECONDS);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzk.zzb(zzc());
    }

    @Override // com.google.android.gms.internal.amapi.zzawn
    public final void zza(zzawu zzawuVar) {
        if (this.zzc && this.zzb && (zzawuVar.zzc() instanceof TimeoutException)) {
            this.zza.zzk.zzb(zzc());
        } else {
            this.zza.zzk.zzb(zzawv.zza(zzawuVar));
        }
    }

    public final zzbcf zzc() {
        long j2 = this.zzd;
        long jAbs = Math.abs(j2);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        long nanos = jAbs / timeUnit.toNanos(1L);
        long jAbs2 = Math.abs(j2) % timeUnit.toNanos(1L);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(true != this.zzb ? "CallOptions" : "Context");
        sb2.append(" deadline exceeded after ");
        if (j2 < 0) {
            sb2.append('-');
        }
        sb2.append(nanos);
        Locale locale = Locale.US;
        sb2.append(String.format(locale, ".%09d", Long.valueOf(jAbs2)));
        sb2.append("s. ");
        zzbhx zzbhxVar = this.zza;
        Long l4 = (Long) zzbhxVar.zzj.zzl(zzavz.zza);
        sb2.append(String.format(locale, "Name resolution delay %.9f seconds.", Double.valueOf(l4 == null ? 0.0d : l4.longValue() / zzbhx.zzb)));
        if (zzbhxVar.zzk != null) {
            zzbli zzbliVar = new zzbli();
            zzbhxVar.zzk.zza(zzbliVar);
            sb2.append(" ");
            sb2.append(zzbliVar);
        }
        return zzbcf.zzd.zzh(sb2.toString());
    }

    public final void zzd() {
        if (this.zzf) {
            return;
        }
        if (this.zzc && !this.zzb) {
            zzbhx zzbhxVar = this.zza;
            if (zzbhxVar.zzn != null) {
                this.zze = zzbhxVar.zzn.schedule(new zzbmk(this), this.zzd, TimeUnit.NANOSECONDS);
            }
        }
        this.zza.zzg.zzg(this, w.b());
        if (this.zzf) {
            zze();
        }
    }

    public final void zze() {
        this.zzf = true;
        ScheduledFuture scheduledFuture = this.zze;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.zza.zzg.zzi(this);
    }
}
