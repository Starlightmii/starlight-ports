package com.google.android.gms.internal.amapi;

import java.time.Instant;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
final class zzblj implements zzbtg {
    @Override // com.google.android.gms.internal.amapi.zzbtg
    public final long zza() {
        Instant instantNow = Instant.now();
        long nanos = TimeUnit.SECONDS.toNanos(instantNow.getEpochSecond());
        long nano = instantNow.getNano();
        long j2 = nanos + nano;
        return (((nano ^ nanos) > 0L ? 1 : ((nano ^ nanos) == 0L ? 0 : -1)) < 0) | ((nanos ^ j2) >= 0) ? j2 : ((j2 >>> 63) ^ 1) + Long.MAX_VALUE;
    }
}
