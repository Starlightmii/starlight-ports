package com.google.android.gms.internal.amapi;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
final class zzbqk {
    private final AtomicLong zza = new AtomicLong();

    public final long zza(long j2) {
        return this.zza.addAndGet(j2);
    }
}
