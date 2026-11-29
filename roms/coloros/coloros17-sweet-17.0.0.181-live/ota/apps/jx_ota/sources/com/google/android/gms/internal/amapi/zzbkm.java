package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import java.util.Random;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class zzbkm {
    private final Random zza = new Random();
    private final long zzb;
    private final long zzc;
    private long zzd;

    public zzbkm() {
        long nanos = TimeUnit.SECONDS.toNanos(1L);
        this.zzb = nanos;
        this.zzc = TimeUnit.MINUTES.toNanos(2L);
        this.zzd = nanos;
    }

    public final long zza() {
        long j2 = this.zzd;
        double d = j2;
        this.zzd = Math.min((long) (1.6d * d), this.zzc);
        double d10 = 0.2d * d;
        double d11 = d * (-0.2d);
        y.g(d10 >= d11);
        return j2 + ((long) ((this.zza.nextDouble() * (d10 - d11)) + d11));
    }
}
