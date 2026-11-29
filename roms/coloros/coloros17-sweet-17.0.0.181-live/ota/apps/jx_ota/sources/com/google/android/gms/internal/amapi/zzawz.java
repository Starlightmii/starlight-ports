package com.google.android.gms.internal.amapi;

import androidx.view.e;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class zzawz implements Comparable {
    public static final /* synthetic */ int zza = 0;
    private static final zzawx zzb = new zzaww(null);
    private static final long zzc;
    private static final long zzd;
    private static final long zze;
    private final zzawx zzf;
    private final long zzg;
    private volatile boolean zzh;

    static {
        long nanos = TimeUnit.DAYS.toNanos(36500L);
        zzc = nanos;
        zzd = -nanos;
        zze = TimeUnit.SECONDS.toNanos(1L);
    }

    private zzawz(zzawx zzawxVar, long j2, long j3, boolean z10) {
        this.zzf = zzawxVar;
        long jMin = Math.min(zzc, Math.max(zzd, j3));
        this.zzg = j2 + jMin;
        this.zzh = jMin <= 0;
    }

    public static zzawx zzc() {
        return zzb;
    }

    public static zzawz zzd(long j2, TimeUnit timeUnit) {
        return zze(j2, timeUnit, zzb);
    }

    public static zzawz zze(long j2, TimeUnit timeUnit, zzawx zzawxVar) {
        Objects.requireNonNull(timeUnit, "units");
        return new zzawz(zzawxVar, zzawxVar.zza(), timeUnit.toNanos(j2), true);
    }

    private final void zzj(zzawz zzawzVar) {
        zzawx zzawxVar = this.zzf;
        zzawx zzawxVar2 = zzawzVar.zzf;
        if (zzawxVar != zzawxVar2) {
            throw new AssertionError(e.m("Tickers (", String.valueOf(zzawxVar), " and ", String.valueOf(zzawxVar2), ") don't match. Custom Ticker should only be used in tests!"));
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzawz)) {
            return false;
        }
        zzawz zzawzVar = (zzawz) obj;
        zzawx zzawxVar = this.zzf;
        if (zzawxVar != null ? zzawxVar == zzawzVar.zzf : zzawzVar.zzf == null) {
            return this.zzg == zzawzVar.zzg;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.zzf, Long.valueOf(this.zzg));
    }

    public final String toString() {
        long jZzb = zzb(TimeUnit.NANOSECONDS);
        long jAbs = Math.abs(jZzb);
        long j2 = zze;
        long j3 = jAbs / j2;
        long jAbs2 = Math.abs(jZzb) % j2;
        StringBuilder sb2 = new StringBuilder();
        if (jZzb < 0) {
            sb2.append('-');
        }
        sb2.append(j3);
        if (jAbs2 > 0) {
            sb2.append(String.format(Locale.US, ".%09d", Long.valueOf(jAbs2)));
        }
        sb2.append("s from now");
        zzawx zzawxVar = this.zzf;
        if (zzawxVar != zzb) {
            sb2.append(" (ticker=" + String.valueOf(zzawxVar) + ")");
        }
        return sb2.toString();
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final int compareTo(zzawz zzawzVar) {
        zzj(zzawzVar);
        return Long.compare(this.zzg, zzawzVar.zzg);
    }

    public final long zzb(TimeUnit timeUnit) {
        long jZza = this.zzf.zza();
        if (!this.zzh && this.zzg - jZza <= 0) {
            this.zzh = true;
        }
        return timeUnit.convert(this.zzg - jZza, TimeUnit.NANOSECONDS);
    }

    public final zzawz zzf(zzawz zzawzVar) {
        zzj(zzawzVar);
        return zzh(zzawzVar) ? this : zzawzVar;
    }

    public final ScheduledFuture zzg(Runnable runnable, ScheduledExecutorService scheduledExecutorService) {
        Objects.requireNonNull(runnable, "task");
        Objects.requireNonNull(scheduledExecutorService, "scheduler");
        return scheduledExecutorService.schedule(runnable, this.zzg - this.zzf.zza(), TimeUnit.NANOSECONDS);
    }

    public final boolean zzh(zzawz zzawzVar) {
        zzj(zzawzVar);
        return this.zzg - zzawzVar.zzg < 0;
    }

    public final boolean zzi() {
        if (!this.zzh) {
            if (this.zzg - this.zzf.zza() > 0) {
                return false;
            }
            this.zzh = true;
        }
        return true;
    }
}
