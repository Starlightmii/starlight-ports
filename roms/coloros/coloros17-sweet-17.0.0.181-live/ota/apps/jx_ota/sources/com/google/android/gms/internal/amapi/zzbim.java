package com.google.android.gms.internal.amapi;

import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
final class zzbim implements Runnable {
    final /* synthetic */ long zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzbiz zzc;

    public zzbim(zzbiz zzbizVar, long j2, String str) {
        this.zza = j2;
        this.zzb = str;
        Objects.requireNonNull(zzbizVar);
        this.zzc = zzbizVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j2 = this.zza;
        long jAbs = Math.abs(j2);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        long nanos = jAbs / timeUnit.toNanos(1L);
        long jAbs2 = Math.abs(j2) % timeUnit.toNanos(1L);
        StringBuilder sb2 = new StringBuilder();
        if (j2 < 0) {
            sb2.append("ClientCall started after ");
            sb2.append(this.zzb);
            sb2.append(" deadline was exceeded. Deadline has been exceeded for ");
        } else {
            sb2.append("Deadline ");
            sb2.append(this.zzb);
            sb2.append(" was exceeded after ");
        }
        sb2.append(nanos);
        sb2.append(String.format(Locale.US, ".%09d", Long.valueOf(jAbs2)));
        sb2.append("s");
        this.zzc.zzn(zzbcf.zzd.zzh(sb2.toString()), true);
    }
}
