package com.google.android.gms.internal.amapi;

import java.util.concurrent.Executor;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes.dex */
final class zzawp implements Runnable {
    final zzawn zza;
    private final Executor zzb;
    private final zzawu zzc;

    public zzawp(Executor executor, zzawn zzawnVar, zzawu zzawuVar) {
        this.zzb = executor;
        this.zza = zzawnVar;
        this.zzc = zzawuVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zza(this.zzc);
    }

    public final void zzb() {
        try {
            this.zzb.execute(this);
        } catch (Throwable th) {
            zzawu.zza.logp(Level.INFO, "io.grpc.Context$ExecutableListener", "deliver", "Exception notifying context listener", th);
        }
    }
}
