package com.google.android.gms.internal.amapi;

import java.util.Objects;
import java.util.concurrent.TimeoutException;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes.dex */
final class zzawl implements Runnable {
    final /* synthetic */ zzawm zza;

    public zzawl(zzawm zzawmVar) {
        Objects.requireNonNull(zzawmVar);
        this.zza = zzawmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.zza.zzj(new TimeoutException("context timed out"));
        } catch (Throwable th) {
            zzawu.zza.logp(Level.SEVERE, "io.grpc.Context$CancellableContext$1CancelOnExpiration", "run", "Cancel threw an exception, which should not happen", th);
        }
    }
}
