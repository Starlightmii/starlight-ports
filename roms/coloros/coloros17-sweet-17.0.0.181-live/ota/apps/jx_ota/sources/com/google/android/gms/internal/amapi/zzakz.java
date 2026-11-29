package com.google.android.gms.internal.amapi;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
final class zzakz {
    private static final zzakp zza = new zzaky();
    private final AtomicBoolean zzb = new AtomicBoolean();
    private final AtomicInteger zzc = new AtomicInteger();

    private zzakz() {
    }

    public static int zza(zzalb zzalbVar, zzakn zzaknVar, zzalu zzaluVar) {
        zzakz zzakzVar = (zzakz) zza.zzb(zzaknVar, zzaluVar);
        int iIncrementAndGet = zzakzVar.zzc.incrementAndGet();
        if (zzalbVar == zzalb.zzc || !zzakzVar.zzb.compareAndSet(false, true)) {
            return -1;
        }
        try {
            zzalbVar.zzb();
            zzakzVar.zzb.set(false);
            zzakzVar.zzc.addAndGet(-iIncrementAndGet);
            return iIncrementAndGet - 1;
        } catch (Throwable th) {
            zzakzVar.zzb.set(false);
            throw th;
        }
    }

    public /* synthetic */ zzakz(zzala zzalaVar) {
    }
}
