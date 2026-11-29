package com.google.android.gms.internal.amapi;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
final class zzajw extends zzalb {
    private static final zzakp zza = new zzaju();
    private final AtomicLong zzb = new AtomicLong(-1);

    public static zzalb zza(zzalu zzaluVar, zzakn zzaknVar, long j2) {
        if (((zzajv) zzaluVar.zzc(zzakg.zzd)) == null) {
            return null;
        }
        zzajw zzajwVar = (zzajw) zza.zzb(zzaknVar, zzaluVar);
        zzaog.zzc(j2 >= 0, "timestamp cannot be negative");
        AtomicLong atomicLong = zzajwVar.zzb;
        long j3 = atomicLong.get();
        if (j3 >= 0) {
            throw null;
        }
        atomicLong.compareAndSet(j3, -j2);
        return zzajwVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzalb
    public final void zzb() {
        AtomicLong atomicLong = this.zzb;
        atomicLong.set(Math.max(-atomicLong.get(), 0L));
    }
}
