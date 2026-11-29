package com.google.android.gms.internal.amapi;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
final class zzajt extends zzalb {
    private static final zzakp zza = new zzajs();
    private final AtomicLong zzb = new AtomicLong(2147483647L);

    public static zzalb zza(zzalu zzaluVar, zzakn zzaknVar) {
        Integer num = (Integer) zzaluVar.zzc(zzakg.zzb);
        if (num == null) {
            return null;
        }
        zzajt zzajtVar = (zzajt) zza.zzb(zzaknVar, zzaluVar);
        return zzajtVar.zzb.incrementAndGet() >= ((long) num.intValue()) ? zzajtVar : zzalb.zzc;
    }

    @Override // com.google.android.gms.internal.amapi.zzalb
    public final void zzb() {
        this.zzb.set(0L);
    }
}
