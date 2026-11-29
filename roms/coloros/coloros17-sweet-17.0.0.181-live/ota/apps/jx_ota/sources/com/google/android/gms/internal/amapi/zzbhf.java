package com.google.android.gms.internal.amapi;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
final class zzbhf implements zzbml {
    private final AtomicLong zza = new AtomicLong();

    @Override // com.google.android.gms.internal.amapi.zzbml
    public final void zza(long j2) {
        this.zza.getAndAdd(1L);
    }
}
