package com.google.android.gms.internal.amapi;

import com.google.common.base.f0;
import com.google.common.base.y;
import dc.a;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class zzbmk implements Runnable {
    private static final Logger zza = Logger.getLogger(zzbmk.class.getName());
    private final Runnable zzb;

    public zzbmk(Runnable runnable) {
        y.l(runnable, "task");
        this.zzb = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.zzb.run();
        } catch (Throwable th) {
            zza.logp(Level.SEVERE, "io.grpc.internal.LogExceptionRunnable", "run", "Exception while executing runnable ".concat(String.valueOf(this.zzb)), th);
            Object obj = f0.f6026a;
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new AssertionError(th);
            }
            throw ((Error) th);
        }
    }

    public final String toString() {
        return a.u("LogExceptionRunnable(", String.valueOf(this.zzb), ")");
    }
}
