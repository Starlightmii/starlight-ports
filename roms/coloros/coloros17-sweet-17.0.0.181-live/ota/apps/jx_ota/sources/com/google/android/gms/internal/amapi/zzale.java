package com.google.android.gms.internal.amapi;

import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
final class zzale extends zzalb {
    private static final zzakp zzb = new zzalc();
    private static final ThreadLocal zze = new zzald();
    final AtomicInteger zza = new AtomicInteger();

    public static zzalb zza(zzalu zzaluVar, zzakn zzaknVar) {
        Integer num = (Integer) zzaluVar.zzc(zzakg.zzc);
        if (num == null || num.intValue() <= 0) {
            return null;
        }
        zzale zzaleVar = (zzale) zzb.zzb(zzaknVar, zzaluVar);
        return (((Random) zze.get()).nextInt(num.intValue()) == 0 ? zzaleVar.zza.incrementAndGet() : zzaleVar.zza.get()) > 0 ? zzaleVar : zzalb.zzc;
    }

    @Override // com.google.android.gms.internal.amapi.zzalb
    public final void zzb() {
        this.zza.decrementAndGet();
    }
}
